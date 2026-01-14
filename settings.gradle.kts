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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CodeChallenge1125"
include(":app")
include(":mylibrary")
include(":myfitness")
include(":myproduct")
include(":myweather")
include(":recipes")
include(":task")
include(":users")
include(":core:network")
include(":core:database")
include(":notes")
