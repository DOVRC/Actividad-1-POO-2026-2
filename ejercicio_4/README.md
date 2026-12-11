# Ejercicio resuelto N.° 4 — Edades familiares

Programa de consola en Java 21 que, a partir de la edad de Juan, calcula las edades de Alberto (`2/3` de Juan), Ana (`4/3` de Juan) y la madre (suma de las tres edades sin redondeos intermedios).

## Estructura

- `src/edades/EdadesFamiliares.java`: clase de dominio con validación y cálculos.
- `src/edades/Principal.java`: lectura por consola con `Scanner`, validación de entrada y presentación formateada.
- `tests/EdadesFamiliaresTest.java`: pruebas unitarias sin dependencias externas.

## Comandos (desde `ejercicio_4/`)

### Compilar
```powershell
javac -encoding UTF-8 -d out src\edades\EdadesFamiliares.java src\edades\Principal.java
```

### Ejecutar el programa
```powershell
java -cp out edades.Principal
```

### Compilar y ejecutar pruebas
```powershell
javac -encoding UTF-8 -cp out -d out tests\EdadesFamiliaresTest.java
java -cp out EdadesFamiliaresTest
```
