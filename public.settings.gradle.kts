pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://developer.huawei.com/repo")
        maven("https://nexus-external.rustore.ru/repository/maven-rustore-exposed/")
    }
    versionCatalogs {
        create("pushLibs") {
            from(files("libs.versions.toml"))
        }
    }
}
