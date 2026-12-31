---
sidebar_position: 1
title: Building from source
---

# Building from source

This page is for people changing the `kmp-hutool` repository. If you only consume the library, you do
not need anything on this page.

## Requirements

- JDK 21 or newer; the Gradle wrapper is checked in (9.4.1).
- Node/npm are downloaded by the Kotlin Gradle plugin; `kotlin.js.yarn=false` keeps npm as the package
  manager.
- Python 3 runs the coverage scripts. Local Maven/npm mirrors belong in `~/.gradle/init.d` and
  `~/.npmrc`, never in the repository.

## Build and test

```bash
./gradlew :kmp-hutool-core:jvmTest   # unit tests on the JVM
./gradlew :kmp-hutool-core:jsTest    # the same tests on Node.js
./gradlew :kmp-hutool-core:allTests  # everything this host can run
./gradlew :docs:docusaurusBuild      # the documentation site
./gradlew :demo:jsBrowserDistribution # the demo bundle
./gradlew pagesSite                  # docs + demo + API for GitHub Pages
```

`build` compiles every target (JVM, JS, Wasm and all Kotlin/Native klibs) and runs the tests this host
can execute; foreign native test tasks are disabled in the build script, and CI runs one job per host
family.

## Coverage and docs

```bash
python scripts/hutool_coverage.py    # refresh the coverage report and site pages
python scripts/hutool_inventory.py   # refresh the upstream class inventory
```

`scripts/hutool_coverage.py` writes the repository's `docs/development/coverage.md` and the site's
`development/coverage.md`. After adding or changing classes, run `jvmTest` / `jsTest` / `wasmJsTest`
and then refresh coverage. See [Design](design.md) and [Coverage](coverage.md) for the background.

## Lock files and releasing

Switch to the official registry before refreshing lock files:

```bash
$env:npm_config_registry = 'https://registry.npmjs.org/'
./gradlew --stop
./gradlew kotlinUpgradePackageLock kotlinWasmUpgradePackageLock
```

Releases run through `.github/workflows/release.yml` (the version lives in `gradle.properties` as
`kmp-hutool.version`) and register archives with the shared Maven Central hub.
