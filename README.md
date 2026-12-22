# Control de Asistencia 📱

Aplicación móvil desarrollada en **Kotlin** utilizando **Android Studio** y **Jetpack Compose**.

## Descripción

Control de Asistencia permite registrar de manera sencilla la entrada y salida de una jornada laboral.

La aplicación muestra:

- Nombre del usuario.
- Fecha actual.
- Hora actual.
- Estado de la asistencia.
- Registro de entrada.
- Registro de salida.
- Historial de asistencia persistente en el dispositivo mediante almacenamiento local.
- Validación del flujo de jornada: evita registrar salida sin entrada y evita duplicar entradas o salidas.
- Interfaz desarrollada con Jetpack Compose.
- Diseño basado en Material 3.

## Tecnologías utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- AndroidX
- Gradle

## Identificación de la aplicación

**Nombre:** Control de Asistencia

**Package:** `com.example.controlasistencia`

**Versión:** 1.1.0

**Min SDK:** 24

**Target SDK:** 37

## APK

El archivo APK de la aplicación se encuentra disponible en:

`ControlAsistencia-v1.0.apk`

## Autor

Carlos Di Piazza

## Captura de la aplicación

La aplicación presenta una interfaz orientada al registro de jornada laboral. El historial de jornadas completadas se conserva localmente en el dispositivo. La sesión de entrada/salida en curso no se recupera tras cerrar la aplicación.

## Objetivo

Desarrollar una aplicación móvil funcional utilizando Kotlin y Jetpack Compose, aplicando los fundamentos de desarrollo de aplicaciones Android.

## Privacidad y limitaciones

- Los registros se almacenan localmente mediante SharedPreferences; no se transmiten a un servidor.
- SharedPreferences no cifra los datos. No utilizar con información laboral real o datos personales sensibles.
- Las copias de seguridad automáticas de la aplicación están deshabilitadas.
- El proyecto es una demostración académica y no reemplaza un sistema de control de asistencia certificado.


## Pruebas automatizadas

GitHub Actions ejecuta las pruebas unitarias y compila el APK de depuración en cada actualización de `main` o pull request. La versión actual es 1.1.0; el APK histórico v1.0 no representa esta versión.
