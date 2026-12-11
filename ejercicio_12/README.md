# Ejercicio propuesto N.° 12 — Cálculo del salario

Implementación en Java 21 del cálculo del salario bruto, la retención en la fuente y el salario neto de un empleado a partir de:

- **Horas trabajadas:** `48` horas
- **Valor por hora:** `$5.000`
- **Retención en la fuente:** `12,5 %`

> **Nota:** Este ejercicio corresponde al enunciado matemático hipotético del curso y no a una liquidación laboral colombiana actual.

## Estructura

- `src/salario/SalarioEmpleado.java`: clase de dominio con encapsulamiento, validaciones y cálculos de salario bruto, retención y salario neto.
- `src/salario/Principal.java`: punto de entrada que reproduce los valores del enunciado y muestra los resultados en consola.
- `tests/SalarioEmpleadoTest.java`: suite de pruebas unitarias sin dependencias externas.

## Compilación y ejecución

Desde la carpeta `ejercicio_12/`:

```powershell
javac -encoding UTF-8 -d out src/salario/SalarioEmpleado.java src/salario/Principal.java
java -cp out salario.Principal
```

## Compilación y ejecución de pruebas

```powershell
javac -encoding UTF-8 -cp out -d out tests/SalarioEmpleadoTest.java
java -cp out SalarioEmpleadoTest
```
