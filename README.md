# AppEsfocar — Sistema de Evaluación y Gestión Académica (Android)

Aplicación móvil nativa para Android desarrollada en **Kotlin** con **Jetpack Compose** y **Material Design 3**, organizada bajo arquitectura por capas (**UI / Jetpack Compose**, **Repositorio**, **Persistencia Local con Room** y **Red con Retrofit**) con enfoque **offline-first** y conectada a microservicios en **Spring Boot** desplegados en **Render** con base de datos **PostgreSQL** en **Neon**.

## Integrantes del Equipo
- **Darien Lizama**
- **Jean Gutiérrez**

## Arquitectura y Funcionalidades Principales
- **Interfaz y navegación:** Pantallas construidas con Jetpack Compose y Material Design 3 (`VistaLogin`, `VistaRegistro`, `VistaRubricas`, `VistaDocumento`, `VistaNotasEstudiante`, `VistaPerfilEstudiante`, entre otras) y flujo de navegación por rol.
- **Evaluaciones por rúbrica y PDF:** Gestión de evaluaciones con soporte de rúbricas en PDF y preservación de la calificación real ingresada sin forzar notas a `1.0`.
- **Gestión de documentos:** Selección de archivos en el dispositivo, visualización, edición y eliminación con respaldo local y sincronización con el backend.
- **Modo offline-first y sincronización:** Persistencia local en SQLite/Room (`EsfocarDatabase`, entidades, DAOs y `EsfocarRepository`) con soporte sin conexión y sincronización automática de usuarios creados sin conexión al recuperar red.
- **Pruebas unitarias:** Suite de pruebas con JUnit 4 en `app/src/test/java/com/example/appesfocar/`.

## Endpoints y Servicios
- **Backend propio (Microservicios Spring Boot en Render / Neon):** `https://backend-esfocar-microservicios.onrender.com/`
- **Almacenamiento local:** Base de datos local en dispositivo mediante SQLite / Room (`EsfocarDatabase`).

## Compilación, Pruebas y Firma del APK
1. **Abrir el proyecto:** Clona o abre `App-Esfocar-EV2` en **Android Studio** y espera la sincronización de Gradle.
2. **Ejecutar pruebas unitarias:**
   ```powershell
   .\gradlew.bat app:testDebugUnitTest
