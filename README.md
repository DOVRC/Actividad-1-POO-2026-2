# Actividad 1 — Programación Orientada a Objetos

- **Universidad:** Universidad Nacional de Colombia — Sede Medellín
- **Asignatura:** Programación Orientada a Objetos
- **Actividad:** Actividad 1 de Programación Orientada a Objetos (Individual — 10 %)
- **Semestre:** 2026-2S
- **Estudiante:** Daniel Ossa Velásquez
- **Docente:** Walter Hugo Arboleda Mazo
- **Repositorio en GitHub:** `https://github.com/DOVRC/Actividad-1-POO-2026-2`

## Descripción de los cinco ejercicios

Implementación en **Java 21** por consola de los cinco ejercicios asignados en `Ejercicios.Actividad.1-2026-2.pdf` (basados en los enunciados reproducidos de *Lógica de Programación*, Efraín Oviedo, pp. 48–50):

1. **`ejercicio_4/` — Ejercicio resuelto N.° 4 (Edades familiares):** A partir de la edad de Juan ingresada por consola, calcula la edad de Alberto ($2/3$ de Juan), Ana ($4/3$ de Juan) y la madre (suma de las tres edades) utilizando aritmética real.
2. **`ejercicio_5/` — Ejercicio resuelto N.° 5 (Prueba de escritorio):** Ejecuta fielmente paso a paso el algoritmo secuencial con variables `suma`, `x` e `y`, utilizando potenciación y división real hasta obtener el valor final `60.5`.
3. **`ejercicio_12/` — Ejercicio propuesto N.° 12 (Cálculo del salario):** Calcula el salario bruto (`$240.000`), la retención en la fuente del 12,5 % (`$30.000`) y el salario neto (`$210.000`) para 48 horas semanales a `$5.000`/hora bajo las condiciones hipotéticas del enunciado.
4. **`ejercicio_14/` — Ejercicio propuesto N.° 14 (Cuadrado y cubo):** Lee un número real por consola (positivo, negativo, cero o decimal) y calcula su cuadrado y su cubo con validación de entrada.
5. **`ejercicio_17/` — Ejercicio propuesto N.° 17 (Círculo):** Lee el radio de un círculo por consola y calcula su área ($\pi r^2$) y longitud de circunferencia ($2\pi r$) usando `Math.PI`, rechazando radios negativos o no finitos.

## Estructura del repositorio

```text
ACTIVIDAD 1/
├── ejercicio_4/          # src/, uml/, tests/, evidencias/, README.md
├── ejercicio_5/          # src/, uml/, tests/, evidencias/, README.md
├── ejercicio_12/         # src/, uml/, tests/, evidencias/, README.md
├── ejercicio_14/         # src/, uml/, tests/, evidencias/, README.md
├── ejercicio_17/         # src/, uml/, tests/, evidencias/, README.md
├── entrega/              # Informe XeLaTeX (.tex), assets/ y PDF definitivo
├── .gitignore
└── README.md
```

## Requisitos técnicos

- **JDK:** Java 21 (OpenJDK Temurin 21 o compatible).
- **Codificación:** UTF-8 (`-encoding UTF-8`, `-Dfile.encoding=UTF-8`).
- **Dependencias externas:** Ninguna (bibliotecas estándar del JDK).

## Compilación y ejecución

Cada ejercicio es independiente y puede compilarse y ejecutarse desde su propia carpeta. Ejemplo para `ejercicio_4`:

```bash
cd ejercicio_4
javac -encoding UTF-8 -d out src/edades/*.java
java -Dfile.encoding=UTF-8 -cp out edades.Principal
```

Para ejecutar las pruebas automatizadas de un ejercicio:

```bash
cd ejercicio_4
javac -encoding UTF-8 -d out src/edades/*.java tests/*.java
java -Dfile.encoding=UTF-8 -cp out EdadesFamiliaresTest
```

Consulte el `README.md` individual de cada ejercicio para ver los comandos exactos.
