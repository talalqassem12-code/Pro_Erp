pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "Pro_Erp"
include(":app")

// Modularization Architecture Blueprint (Multi-Module Roadmap):
// Uncomment below when extracting core and feature modules:
// include(":core:model")
// include(":core:database")
// include(":core:accounting")
// include(":core:inventory")
// include(":feature:sales")
// include(":feature:purchases")
// include(":feature:accounting")
// include(":feature:inventory")

