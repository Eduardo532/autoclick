# AutoClick para Android

Aplicación de Auto Clicker moderna y eficiente para Android, diseñada para automatizar eventos táctiles mediante servicios de accesibilidad y ventanas superpuestas (Overlay).

## Características

* Soporte nativo para Android 13 (API 33) en adelante.
* Gestión de múltiples puntos de clic simultáneos (hasta 5 puntos).
* Configuración individual por punto (velocidad e intervalo).
* Ventana flotante (Overlay) no intrusiva y arrastrable.
* Gestión automatizada y segura de permisos del sistema.
* Interfaz de usuario moderna basada en Material Design 3.

## Requisitos del Sistema

* Android Studio (versión más reciente recomendada).
* JDK 17 o superior.
* Dispositivo físico o emulador con Android 13 (API 33) mínimo.

## Stack Tecnológico y Arquitectura

El proyecto sigue las directrices oficiales de desarrollo moderno en Android:

* **Lenguaje:** Kotlin
* **Interfaz de Usuario:** Jetpack Compose
* **Arquitectura:** MVVM (Model-View-ViewModel)
* **Gestión de Estado:** StateFlow y Coroutines
* **Gestión de Dependencias:** Kotlin DSL y Version Catalogs (libs.versions.toml)
* **Servicios:** AccessibilityService y WindowManager
