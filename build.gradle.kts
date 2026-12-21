plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
}

// OneDrive can mark generated files as placeholders while Gradle is inspecting them.
val oneDriveRoot = providers.environmentVariable("OneDrive").orNull
if (oneDriveRoot != null && rootDir.toPath().startsWith(file(oneDriveRoot).toPath())) {
    val checkoutId = rootDir.path.hashCode().toUInt().toString(16)
    val outputRoot = gradle.gradleUserHomeDir.resolve("local-builds/${rootProject.name}-$checkoutId")
    allprojects {
        val modulePath = path.removePrefix(":").replace(':', '/').ifEmpty { "_root" }
        layout.buildDirectory.set(outputRoot.resolve(modulePath))
    }
}
