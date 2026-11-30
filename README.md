# Automatización de Pruebas Web E2E - Serenity BDD & Screenplay

Proyecto de automatización de pruebas funcionales End-to-End sobre la aplicación web **SauceDemo**, implementado bajo el patrón de diseño **Screenplay** con **Serenity BDD**, **Cucumber** y **Gradle**.

## Flujos Automatizados
1. **Flujo E2E 1 - Compra exitosa de producto:** Inicio de sesión con usuario estándar, selección de producto, gestión del carrito, diligenciamiento de formulario de checkout y validación del mensaje de orden confirmada.
2. **Flujo E2E 2 - Validación de usuario bloqueado:** Intento de autenticación con usuario restringido (`locked_out_user`) y verificación del mensaje de alerta correspondiente.

## Tecnologías Utilizadas
* **Java:** JDK 17
* **Framework & Patrón:** Serenity BDD 4.2.22 + Screenplay + Cucumber
* **Gestor de Construcción:** Gradle

## Estructura del Proyecto
* `src/main/java/com/co/choucair/userinterfaces`: Mapeo de elementos web (`Target`).
* `src/main/java/com/co/choucair/models`: Modelos de datos (`SauceData`).
* `src/main/java/com/co/choucair/tasks`: Acciones de negocio (`IniciarSesionSauce`, `AgregarProductoAlCarrito`, `CompletarCompra`).
* `src/main/java/com/co/choucair/questions`: Validaciones de resultados en pantalla.
* `src/test/resources/features/sauceDemoE2E.feature`: Escenarios Gherkin con tablas de datos (`Examples`).
* `src/test/java/com/co/choucair/runners/SauceDemoRunner.java`: Runner de ejecución.

## Ejecución de las Pruebas
1. Clonar el repositorio:
   git clone https://github.com
2. Ejecutar las pruebas y generar el reporte:
   ./gradlew test aggregate
3. Abrir el reporte HTML generado en:
   target/index.html

## Evidencias de Ejecución (Reporte Serenity BDD)
![Dashboard Serenity BDD](Evidencias/evidencia-serenity-dashboard.png.jpg)
![Estadísticas de Ejecución](Evidencias/evidencia-serenity-estadisticas.png.jpg)
  