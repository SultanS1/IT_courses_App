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

rootProject.name = "IT_courses"
include(":app")
include(":presentation:presentation-auth")
include(":presentation:presentation-main")
include(":presentation:presentation-onboarding")
include(":data:data-auth")
include(":data:data-main")
include(":domain:domain-auth")
include(":domain:domain-main")
include(":common")
include(":core")
