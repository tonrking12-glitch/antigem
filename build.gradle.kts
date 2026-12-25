// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  id("org.jetbrains.compose") version "1.13.0-beta01" apply false
  id("dev.zacsweers.metro") version "1.5.1" apply false
  id("org.jetbrains.kotlin.multiplatform") version libs.versions.kotlin.get() apply false
  id("com.android.kotlin.multiplatform.library") version libs.versions.androidGradlePlugin.get() apply false
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.android.library) apply false
  alias(libs.plugins.compose.compiler) apply false
  alias(libs.plugins.kotlin.serialization) apply false
  alias(libs.plugins.wire) apply false
}
