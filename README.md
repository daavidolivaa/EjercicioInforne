## Ejercicio Informe

# Enlace de GIT

https://github.com/daavidolivaa/EjercicioInforne

# Descripción

Programa en Java que genera un informe del sistema en formato Markdown (.md).
El programa ejecuta tres comandos del sistema operativo (ps, df y free) como procesos hijos, captura su salida y la organiza en un único archivo llamado informe_sistema.md.

# Cada comando proporciona información sobre:

Procesos activos (ps)
Uso del disco (df)
Memoria del sistema (free)

# Funcionamiento

-El programa ejecuta cada comando mediante Runtime.getRuntime().exec().
-Captura la salida estándar del proceso con BufferedReader.
-Construye un informe con formato Markdown incluyendo los resultados de cada comando.
-Escribe el contenido en un fichero llamado informe_sistema.md.
-Muestra un mensaje en consola indicando que el informe se ha generado correctamente.

# JUnit

No se han realizado pruebas automáticas con JUnit en esta práctica.