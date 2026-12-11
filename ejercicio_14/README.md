# Ejercicio propuesto N.° 14 — Cuadrado y cubo de un número

Implementación en Java 21 que solicita un número real por consola y calcula su cuadrado y su cubo, validando entradas no numéricas y posibles desbordamientos aritméticos.

## Estructura

- `src/potencias/PotenciasNumero.java`: clase de dominio con encapsulamiento, validación de finitud y métodos `calcularCuadrado()` y `calcularCubo()` con detección de desbordamiento.
- `src/potencias/Principal.java`: punto de entrada por consola (`Scanner`) que acepta punto o coma decimal y maneja errores de entrada y desbordamiento con mensajes claros en español.
- `tests/PotenciasNumeroTest.java`: suite de pruebas unitarias sin dependencias externas.

## Compilación y ejecución

Desde la carpeta `ejercicio_14/`:

```powershell
javac -encoding UTF-8 -d out src/potencias/PotenciasNumero.java src/potencias/Principal.java
java -cp out potencias.Principal
```

## Compilación y ejecución de pruebas

```powershell
javac -encoding UTF-8 -cp out -d out tests/PotenciasNumeroTest.java
java -cp out PotenciasNumeroTest
```
