---
sidebar_position: 1
title: Building and testing
---

# Building and testing

This page is for people changing the `ktjs-bpmn` repository. If you only consume the wrapper, you do
not need anything on this page.

## Requirements

- JDK 21 or newer; the Gradle wrapper is checked in (9.4.1).
- Node and npm are downloaded by the Kotlin Gradle plugin; `kotlin.js.yarn=false` keeps npm.
- Chromium is downloaded by Playwright the first time browser tests run.

## Build and test

```bash
./gradlew build                     # compile, Detekt, browser tests
./gradlew :ktjs-bpmn:jsBrowserTest  # the wrapper's Chromium tests only
./gradlew :demo:e2eTest             # Playwright against the bundled demo page
./gradlew :docs:docusaurusStart     # documentation dev server
./gradlew pagesSite                 # docs at /, demo at /demo/, Dokka at /api/
```

`build` does not run the demo's end-to-end suite or assemble the Pages site: both need a browser and
are separate CI steps.

## Repository layout and workflow

- `ktjs-bpmn/`: the published wrapper module and its browser tests.
- `demo/`: the demo page published under `/demo/`.
- `docs/`: the documentation site; pages live in `resources/docs/{user-guide,development}`, translations in
  `i18n/zh-Hans/`.
- `docs/development/coverage.md` and `technical-decisions.md` record the upstream coverage inventory and
  modelling decisions.
- Releases run through `.github/workflows/release.yml` (manual `workflow_dispatch`, starting at
  `release-1`) and register archives with the shared Maven Central hub.
- After adding or upgrading an npm dependency, refresh and commit the lock file with
  `./gradlew kotlinUpgradePackageLock` against the official registry.
