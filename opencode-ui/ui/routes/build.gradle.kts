plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("dev.zacsweers.metro")
}

kotlin {
    jvmToolchain(21)
    android {
        namespace = "io.github.eslamasabry.oc.ui.routes"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 26
    }
    compilerOptions {
        optIn.addAll("kotlin.time.ExperimentalTime", "kotlin.concurrent.atomics.ExperimentalAtomicApi")
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }
    sourceSets.commonMain.dependencies {
        api(project(":core:common"))
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
        implementation("org.jetbrains.kotlinx:kotlinx-collections-immutable:0.5.2")
        implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0")
        implementation("dev.zacsweers.metro:runtime:1.5.1")
        implementation("androidx.navigation3:navigation3-runtime:1.2.0")
        implementation("org.jetbrains.androidx.savedstate:savedstate:1.4.0")
    }
}
