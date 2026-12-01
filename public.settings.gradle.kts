pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        // For AppMetrica Gradle plugins
        maven("https://ads.maven.yandex.net/")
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
        // For AppMetrica Gradle plugins
        maven("https://ads.maven.yandex.net/")
    }
    versionCatalogs {
        create("pushLibs") {
            from(files("libs.versions.toml"))
        }
    }
}
