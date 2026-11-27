# JEI STRETCH

Proyecto Android básico para comprobar la conexión y autorización de Shizuku.

## Importante: limitación real de Android
Esta versión **no estira Blood Strike**. Shizuku puede otorgar acceso a operaciones del sistema, pero Android no ofrece una interfaz universal para cambiar la proporción de pantalla de una sola app. Los cambios `wm size` o `wm density` son globales y afectarían otras aplicaciones; este proyecto deliberadamente no los ejecuta.

La app comprueba Shizuku y muestra esta limitación para evitar prometer una función que no puede aislarse de forma fiable.

## Crear el APK con GitHub
1. Crea un repositorio nuevo en GitHub.
2. Sube el contenido de esta carpeta a la raíz del repositorio (no subas la carpeta contenedora `JEI_STRETCH` como una subcarpeta).
3. Abre **Actions**.
4. Selecciona **Build JEI STRETCH APK** y pulsa **Run workflow** si no comenzó automáticamente.
5. Cuando termine, abre la ejecución y descarga el artefacto **JEI-STRETCH-debug**.
6. Descomprime el ZIP descargado e instala `app-debug.apk` en tu teléfono.

## Shizuku
1. Instala Shizuku desde su fuente oficial.
2. Inicia Shizuku con el método de depuración inalámbrica compatible con tu Android.
3. Abre JEI STRETCH y comprueba el estado.
4. Solicita el permiso desde el botón de la app.

El permiso de Shizuku no elimina las restricciones de Android sobre la proporción por aplicación.
