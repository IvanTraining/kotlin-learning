pluginManagement {
    includeBuild("../build-plugin")
    includeBuild("../plugins")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "project-modules"
include("recipe-api")
include("recipe-common")
include("recipe-mappers")

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}