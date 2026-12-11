import circulo.Circulo;
import circulo.Principal;

/**
 * Suite de pruebas unitarias sin dependencias externas para {@link Circulo} y {@link Principal}.
 */
public class CirculoTest {

    private static final double TOLERANCIA = 1e-9;
    private static int pruebasEjecutadas = 0;
    private static int pruebasExitosas = 0;

    private static void ejecutarPrueba(String nombre, Runnable prueba) {
        pruebasEjecutadas++;
        try {
            prueba.run();
            pruebasExitosas++;
            System.out.println("[OK] " + nombre);
        } catch (AssertionError | Exception e) {
            System.err.println("[FALLO] " + nombre + " -> " + e.getMessage());
        }
    }

    private static void assertCercano(double esperado, double actual, String contexto) {
        if (!Double.isFinite(actual) || Math.abs(esperado - actual) > TOLERANCIA) {
            throw new AssertionError(
                    contexto + ": esperado=" + esperado + ", actual=" + actual);
        }
    }

    private static void assertIgual(double esperado, double actual, String contexto) {
        if (Double.compare(esperado, actual) != 0) {
            throw new AssertionError(
                    contexto + ": esperado=" + esperado + ", actual=" + actual);
        }
    }

    private static void assertLanzaIllegalArgument(Runnable accion, String contexto) {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            return;
        }
        throw new AssertionError(contexto + ": se esperaba IllegalArgumentException");
    }

    private static void assertLanzaArithmetic(Runnable accion, String contexto) {
        try {
            accion.run();
        } catch (ArithmeticException e) {
            return;
        }
        throw new AssertionError(contexto + ": se esperaba ArithmeticException");
    }

    public static void main(String[] args) {
        ejecutarPrueba("Radio 3: área ≈ 28.274333882308138 y longitud ≈ 18.84955592153876", () -> {
            Circulo c = new Circulo(3);
            assertCercano(28.274333882308138, c.calcularArea(), "Área radio 3");
            assertCercano(18.84955592153876, c.calcularLongitudCircunferencia(), "Longitud radio 3");
        });

        ejecutarPrueba("Radio 1: área == Math.PI y longitud == 2 * Math.PI", () -> {
            Circulo c = new Circulo(1);
            assertIgual(Math.PI, c.calcularArea(), "Área radio 1");
            assertIgual(2.0 * Math.PI, c.calcularLongitudCircunferencia(), "Longitud radio 1");
        });

        ejecutarPrueba("Radio 0 (caso degenerado): área == 0.0 y longitud == 0.0", () -> {
            Circulo c = new Circulo(0);
            assertIgual(0.0, c.getRadio(), "Radio 0");
            assertIgual(0.0, c.calcularArea(), "Área radio 0");
            assertIgual(0.0, c.calcularLongitudCircunferencia(), "Longitud radio 0");
        });

        ejecutarPrueba("Radio decimal 2.5: área ≈ 19.634954084936208 y longitud ≈ 15.707963267948966", () -> {
            Circulo c = new Circulo(2.5);
            assertCercano(19.634954084936208, c.calcularArea(), "Área radio 2.5");
            assertCercano(15.707963267948966, c.calcularLongitudCircunferencia(), "Longitud radio 2.5");
        });

        ejecutarPrueba("Radio negativo (-2) lanza IllegalArgumentException", () -> {
            assertLanzaIllegalArgument(() -> new Circulo(-2), "Radio -2");
        });

        ejecutarPrueba("Valores no finitos (NaN y POSITIVE_INFINITY) lanzan IllegalArgumentException", () -> {
            assertLanzaIllegalArgument(() -> new Circulo(Double.NaN), "Radio NaN");
            assertLanzaIllegalArgument(() -> new Circulo(Double.POSITIVE_INFINITY), "Radio +Infinity");
        });

        ejecutarPrueba("Entrada no numérica (\"abc\") rechazada sin bloquear consola", () -> {
            assertLanzaIllegalArgument(() -> Principal.parsearRadio("abc"), "Entrada \"abc\"");
        });

        ejecutarPrueba("Regresión de desbordamiento: calcularArea(1e200) y calcularLongitudCircunferencia(Double.MAX_VALUE) lanzan ArithmeticException", () -> {
            assertLanzaArithmetic(() -> new Circulo(1e200).calcularArea(), "Overflow área (1e200)");
            assertLanzaArithmetic(
                    () -> new Circulo(Double.MAX_VALUE).calcularLongitudCircunferencia(),
                    "Overflow longitud (Double.MAX_VALUE)");
        });

        System.out.println();
        System.out.printf("Resumen: %d/%d pruebas exitosas.%n", pruebasExitosas, pruebasEjecutadas);
        if (pruebasExitosas != pruebasEjecutadas) {
            System.exit(1);
        }
    }
}
