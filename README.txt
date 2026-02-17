---
EJECUCIÓN DEL PROYECTO del Proyecto DemoBlazeStore (Serenity BDD + Screenplay)
-----------------------------


1. PRERREQUISITOS

Antes de ejecutar el proyecto asegúrese de tener instalado:

-   Java JDK 17
-   Gradle (o usar el wrapper incluido)
-   Google Chrome
-   IntelliJ IDEA 

2. EXTRAER EL PROYECTO

Ubique el proyecto en una carpeta local, por ejemplo:

C:Projects

3. CONFIGURACIÓN DEL PROYECTO

1.  Abrir IntelliJ IDEA.
2.  Seleccionar Open Project.
3.  Elegir la carpeta raíz del proyecto.
4.  Esperar a que Gradle descargue dependencias automáticamente.


4. EJECUCIÓN DE PRUEBAS

Ejecutar Desde terminal ejecutar:

gradlew clean test

También puede ejecutarse desde el Runner ubicado en:

test/java/co/com/qa/demoblazestore/runners

5. REPORTES

Una vez finalizada la ejecución, abrir:

target/site/serenity/index.html

Aquí se visualizarán los reportes de ejecución.



------------------------------------------------------------------------

Autor: Jeison Fabián Rojas Orrego
