plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("dev.zacsweers.metro")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.compose")
}

kotlin {
    jvmToolchain(21)
    android {
        namespace = "io.github.eslamasabry.oc.ui.shell"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 26
    }
    compilerOptions {
        optIn.addAll("kotlin.time.ExperimentalTime", "kotlin.concurrent.atomics.ExperimentalAtomicApi")
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }
    sourceSets.commonMain.dependencies {
        api(project(":core:common"))
        api(project(":ui:kit"))
        api(project(":ui:words"))
        api(project(":ui:routes"))
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
        implementation("org.jetbrains.kotlinx:kotlinx-collections-immutable:0.5.2")
        implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0")
        implementation("dev.zacsweers.metro:runtime:1.5.1")
        implementation("org.jetbrains.compose.runtime:runtime:1.13.0-beta01")
        implementation("org.jetbrains.compose.foundation:foundation:1.13.0-beta01")
        implementation("org.jetbrains.compose.ui:ui:1.13.0-beta01")
        implementation("org.jetbrains.compose.animation:animation:1.13.0-beta01")
        implementation("org.jetbrains.compose.components:components-resources:1.13.0-beta01")
        implementation("org.jetbrains.compose.ui:ui-tooling-preview:1.13.0-beta01")
        implementation("org.jetbrains.androidx.navigation3:navigation3-ui:1.2.0")
        implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-navigation3:2.11.0")
        implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
        implementation("dev.zacsweers.metro:metrox-viewmodel-compose:1.5.1")
        implementation("org.jetbrains.androidx.savedstate:savedstate:1.4.0")
        implementation("org.jetbrains.androidx.navigationevent:navigationevent-compose:1.1.0")
    }
}
