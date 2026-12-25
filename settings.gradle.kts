pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("androidx.*")
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google {
            content {
                includeGroupByRegex("androidx.*")
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
            }
        }
        mavenCentral()
        maven("https://jitpack.io")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "Gemini"
include(":app")
include(":wire-proto")
include(":i18n-core", ":chat-models", ":chat-engine", ":pet-engine")
// Keep the upstream Termux source and AntiGem's Gradle/NDK configuration in separate directories.
include(":termux-terminal-emulator")
project(":termux-terminal-emulator").projectDir = file("termux-terminal-emulator-build")
// am.apk (the `am` command's Java code) from the termux-am submodule (termux/TermuxAm), built for ai.antigem
include(":termux-am")
project(":termux-am").projectDir = file("termux-am-build")

// UI ported from opencode-mobile-next (see opencode-ui/README.md). Android targets only.
include(":core:common")
project(":core:common").projectDir = file("opencode-ui/core/common")
include(":core:model")
project(":core:model").projectDir = file("opencode-ui/core/model")
include(":core:security")
project(":core:security").projectDir = file("opencode-ui/core/security")
include(":core:markdown")
project(":core:markdown").projectDir = file("opencode-ui/core/markdown")
include(":ui:design")
project(":ui:design").projectDir = file("opencode-ui/ui/design")
include(":ui:routes")
project(":ui:routes").projectDir = file("opencode-ui/ui/routes")
include(":ui:words")
project(":ui:words").projectDir = file("opencode-ui/ui/words")
include(":ui:kit")
project(":ui:kit").projectDir = file("opencode-ui/ui/kit")
include(":ui:kit-content")
project(":ui:kit-content").projectDir = file("opencode-ui/ui/kit-content")
include(":ui:kit-chat")
project(":ui:kit-chat").projectDir = file("opencode-ui/ui/kit-chat")
include(":ui:shell")
project(":ui:shell").projectDir = file("opencode-ui/ui/shell")
include(":third_party:backdrop")
project(":third_party:backdrop").projectDir = file("opencode-ui/third_party/backdrop")
project(":core").projectDir = file("opencode-ui/core")
project(":ui").projectDir = file("opencode-ui/ui")
project(":third_party").projectDir = file("opencode-ui/third_party")
gradle.beforeProject {
    configurations.configureEach {
        resolutionStrategy.dependencySubstitution {
            substitute(module("io.github.kyant0:backdrop")).using(project(":third_party:backdrop"))
        }
    }
}
