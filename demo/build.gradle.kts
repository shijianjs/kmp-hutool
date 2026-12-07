import org.jetbrains.kotlin.gradle.ExperimentalJsTestDsl

plugins {
    kotlin("multiplatform")
}

// The demo shell (`ktjs-demo-kit`) is built from Vaadin's published wrapper, which ships the
// JavaScript side of `@vaadin/vaadin-lumo-styles` but not the CSS: that is a page-level `<link>`.
// The CSS package arrives as a transitive npm dependency, and npm decides where it lives: under the
// demo's own workspace package, or hoisted to the workspace root. Both are checked, and the copy
// still filters — a package's `dist/` is not always three files.
val lumoDist = providers.provider {
    listOf(
        rootProject.layout.buildDirectory.dir("js/packages/${rootProject.name}-${project.name}/node_modules/@vaadin/vaadin-lumo-styles/dist"),
        rootProject.layout.buildDirectory.dir("js/node_modules/@vaadin/vaadin-lumo-styles/dist"),
    ).map { it.get().asFile }
        .firstOrNull { it.resolve("lumo.css").isFile }
        ?: rootProject.layout.buildDirectory.dir("js/packages/${rootProject.name}-${project.name}/node_modules/@vaadin/vaadin-lumo-styles/dist").get().asFile
}

val copyLumoStyles = tasks.register<Copy>("copyLumoStyles") {
    description = "Copies the pre-built Lumo stylesheets into the demo resources."
    dependsOn(":kotlinNpmInstall")
    from(lumoDist) {
        include("lumo.css")
        include("utility.css")
    }
    into(layout.buildDirectory.dir("generated/lumo"))
    // `Copy` treats a missing source as nothing to copy, so a wrong path used to ship an empty
    // directory and an unstyled page with no error at all.
    doFirst {
        check(lumoDist.get().resolve("lumo.css").isFile) {
            "Lumo stylesheets not found under build/js — the npm install did not bring in " +
                "@vaadin/vaadin-lumo-styles, or npm moved it somewhere else: ${lumoDist.get()}"
        }
    }
}

// The brand image lives with the site's static files and is copied in here, so the demo and the
// documentation cannot drift apart. `srcDir(task)` only contributes the directory, not the
// dependency, hence the explicit wiring below.
val brandTarget = layout.buildDirectory.dir("generated/brand")

val brandAssets = tasks.register<Copy>("brandAssets") {
    from(rootProject.file("docs/src/jsMain/resources/static/img")) {
        // Keep the same `img/` layout the site uses, so both pages reference `img/<logo>.svg`.
        into("img")
    }
    into(brandTarget)
    // A copy task leaves behind what the source no longer has, so a renamed brand asset would
    // survive in the demo resources and ship on Pages.
    doFirst {
        brandTarget.get().asFile.deleteRecursively()
    }
}

// The demo is a standalone site: a Kotlin/JS executable that runs the ported utilities in the browser,
// with the page frame, the menu and the language switch belonging to `ktjs-demo-kit`.
kotlin {
    js {
        useEsModules()

        // Custom elements need a class: at the default ES5 target Kotlin emits
        // `function X() { HTMLElement.call(this) }`, and a DOM constructor may only be invoked with
        // `new` — the tag never upgrades. The demo shell is a custom element, so ES2020 is required;
        // the opt-in is the same one the demo kit compiles with, for the `JsAny` interop it exposes.
        compilerOptions {
            target = "es2020"
            optIn.add("kotlin.js.ExperimentalWasmJsInterop")
        }

        binaries.executable()
        browser {
            // The demo's own tests are the JVM e2e suite; the JS target still needs a browser
            // environment. The Playwright runner replaces Karma, whose git dependency no longer
            // installs under npm 11.
            @OptIn(ExperimentalJsTestDsl::class)
            test {
                chromium()
            }
        }
    }

    sourceSets {
        jsMain {
            resources.srcDir(brandAssets)
            resources.srcDir(copyLumoStyles)
        }

        jsMain.dependencies {
            implementation(libs.kotlin.browser)
            // The ported utilities the demo demonstrates.
            implementation(project(":kmp-hutool-core"))
            // The shared demo shell: layout, menu, router, i18n. Published to `mavenLocal` by a
            // working tree of the `ktjs-dom-kit` repository until the release batch.
            implementation(libs.ktjs.demo.kit.js)
        }
    }
}

// `srcDir(task)` contributes the directory but not the task dependency; resource processing is what
// reads that directory, so the edge belongs there.
tasks.named("jsProcessResources") {
    dependsOn(brandAssets, copyLumoStyles)
}
