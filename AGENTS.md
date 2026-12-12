# Repository Guide

This repository is an Android and Kotlin project created from the `kotlin-android-template`. Keep these instructions useful after the template is generated as a new repository.

## Project layout

- `app/` contains the sample Android application.
- `library-android/` contains an Android library.
- `library-compose/` contains the Jetpack Compose library and sample UI.
- `library-kotlin/` contains a Kotlin-only library.
- `buildSrc/` contains shared Gradle build logic and publishing configuration.
- `gradle/libs.versions.toml` is the version catalog for dependencies and plugins.
- `.github/workflows/` contains CI and publishing workflows.

## Build and code changes

- Use Kotlin and Gradle Kotlin DSL for application, library, and build logic changes.
- Add or update dependency and plugin versions in `gradle/libs.versions.toml`; use catalog aliases in module build files instead of hard-coding versions.
- Keep Android SDK levels centralized in the version catalog. Update `compileSdk`, `targetSdk`, or `minSdk` with the compatibility and behavior implications in mind.
- Follow the existing module boundaries. Put Android-specific code in Android modules and platform-independent code in `library-kotlin/` when practical.
- Keep package declarations, source directory paths, manifests, and the application ID aligned when changing package or app identity.
- Preserve the sample modules and GitHub template cleanup behavior unless the task specifically changes them. Root-level guidance such as this file should remain useful in repositories generated from the template.

## Verification

Use the Gradle wrapper from the repository root:

- `./gradlew build` builds the modules and runs their checks, tests, and lint tasks.
- `./gradlew test` runs JVM unit tests.
- `./gradlew lint` runs Android lint checks.
- `./gradlew detekt` runs Kotlin static analysis.

For focused changes, run the relevant task for the affected module, such as `./gradlew :library-compose:build`. Check the GitHub Actions workflow results when a change affects CI or publishing workflows.

## Publishing and secrets

- Do not commit credentials, signing keys, or other secrets. Publishing credentials belong in the repository's GitHub Actions secrets.
- Changes to `.github/workflows/publish-release.yaml` or `.github/workflows/publish-snapshot.yaml` can publish artifacts. Review their triggers and permissions carefully.
- Do not create or push a release tag unless the task explicitly asks for a release.
