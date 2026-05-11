rootProject.name = "license-program"

pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

include("web-app")
include("quiz")
include("user")
include("subscription")
include("partner")