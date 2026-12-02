// Keep AGP's build-time transitive dependencies on patched lines.
// This affects the build classpath only, not dependencies packaged in the app.
buildscript {
    configurations.classpath {
        resolutionStrategy.eachDependency {
            when (requested.group) {
                "io.netty" -> useVersion("4.1.137.Final")
                "org.bouncycastle" -> useVersion("1.85")
            }
        }
    }
}

plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.androidKotlinMultiplatformLibrary) apply false
    alias(libs.plugins.androidLint) apply false
    alias(libs.plugins.gmazzo.buildconfig) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.room) apply false
}
