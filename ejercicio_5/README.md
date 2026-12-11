# Ejercicio resuelto N.° 5 — Prueba de escritorio

Programa de consola en Java 21 que reproduce paso a paso la prueba de escritorio del algoritmo propuesto y muestra el valor final de la suma (`60.5`).

## Estructura

- `src/pruebaescritorio/PruebaEscritorio.java`: clase de dominio con encapsulamiento, ejecución fiel del algoritmo y generación de tabla de seguimiento.
- `src/pruebaescritorio/Principal.java`: punto de entrada por consola que imprime la tabla paso a paso y el resultado final.
- `tests/PruebaEscritorioTest.java`: pruebas unitarias sin dependencias externas.

## Comandos (desde `ejercicio_5/`)

### Compilar
```powershell
javac -encoding UTF-8 -d out src\pruebaescritorio\PruebaEscritorio.java src\pruebaescritorio\Principal.java
```

### Ejecutar el programa
```powershell
java -cp out pruebaescritorio.Principal
```

### Compilar y ejecutar pruebas
```powershell
javac -encoding UTF-8 -cp out -d out tests\PruebaEscritorioTest.java
java -cp out PruebaEscritorioTest
```
