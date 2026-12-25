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
        namespace = "io.github.eslamasabry.oc.ui.kitcontent"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 26
        androidResources { enable = true }
    }
    compilerOptions {
        optIn.addAll("kotlin.time.ExperimentalTime", "kotlin.concurrent.atomics.ExperimentalAtomicApi")
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }
    sourceSets.commonMain.dependencies {
        api(project(":core:common"))
        api(project(":ui:design"))
        api(project(":ui:kit"))
        api(project(":ui:words"))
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
        implementation("io.coil-kt.coil3:coil-compose:3.6.3")
        implementation("io.coil-kt.coil3:coil-svg:3.6.3")
        implementation("org.jetbrains.compose.material3:material3:1.13.0-beta01")
    }
    sourceSets.androidMain.dependencies {
        implementation("com.github.termux.termux-app:terminal-emulator:v0.118.3")
        implementation("com.github.termux.termux-app:terminal-view:v0.118.3")
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "io.github.eslamasabry.oc.ui.kitcontent.res"
    generateResClass = always
}
