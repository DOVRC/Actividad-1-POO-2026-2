# Ejercicio propuesto N.° 17 — Círculo

Programa de consola en Java 21 que solicita el radio de un círculo y calcula su área ($\pi r^2$) y la longitud de su circunferencia ($2\pi r$).

## Estructura

- `src/circulo/Circulo.java`: clase de dominio con atributo privado `radio`, validaciones en constructor y métodos `calcularArea()`, `calcularLongitudCircunferencia()` y `getRadio()`.
- `src/circulo/Principal.java`: punto de entrada por consola (`Scanner`), acepta punto o coma decimal y maneja entradas inválidas con mensajes claros en español.
- `tests/CirculoTest.java`: suite de pruebas automatizadas sin dependencias externas.

## Decisión sobre radio igual a 0

Se admite `radio == 0` como **caso degenerado válido** (un círculo reducido a un punto), cuyo área y longitud de circunferencia son exactamente `0.0`. Los valores negativos y los valores no finitos (`NaN`, `Infinity`) se rechazan con `IllegalArgumentException`.

## Compilación, ejecución y pruebas

Desde la carpeta `ejercicio_17/`:

### 1. Compilar código fuente y pruebas

```powershell
javac -encoding UTF-8 -d out src/circulo/Circulo.java src/circulo/Principal.java tests/CirculoTest.java
```

### 2. Ejecutar el programa de consola

```powershell
java -cp out circulo.Principal
```

### 3. Ejecutar la suite de pruebas

```powershell
java -cp out CirculoTest
```
