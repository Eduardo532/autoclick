// --- Configuración de Plugins ---
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// --- Configuración de Dependencias ---
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// --- Configuración del Proyecto ---
rootProject.name = "AutoClick"
include(":app")