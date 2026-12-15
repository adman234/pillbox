plugins {
    alias(libs.plugins.android.application) apply false
    // AGP 9 compiles Kotlin itself; the Kotlin Gradle plugin is only put on the classpath here so its
    // version (and the compose and parcelize plugins) follows libs.versions.toml.
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.parcelize) apply false
    alias(libs.plugins.ksp) apply false
}
