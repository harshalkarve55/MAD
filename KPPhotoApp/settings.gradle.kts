pluginManagement {
    repositories {
        google()               // ✅ REQUIRED for Firebase plugins
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()               // ✅ REQUIRED for Firebase libraries
        mavenCentral()
    }
}

rootProject.name = "KP Photo App"
include(":app")