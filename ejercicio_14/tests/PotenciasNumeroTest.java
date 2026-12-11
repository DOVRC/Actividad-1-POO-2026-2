import potencias.PotenciasNumero;
import potencias.Principal;

/**
 * Pruebas unitarias para {@link PotenciasNumero} y validación de entrada en {@link Principal}.
 */
public class PotenciasNumeroTest {

    private static final double TOLERANCIA = 1e-9;
    private static int pruebasEjecutadas = 0;
    private static int pruebasExitosas = 0;

    @FunctionalInterface
    private interface CasoPrueba {
        String ejecutar();
    }

    public static void main(String[] args) {
        ejecutarPrueba(
                "E14-T01",
                "numero=5",
                "cuadrado=25.0, cubo=125.0",
                PotenciasNumeroTest::probarCinco
        );
        ejecutarPrueba(
                "E14-T02",
                "numero=-3",
                "cuadrado=9.0, cubo=-27.0",
                PotenciasNumeroTest::probarMenosTres
        );
        ejecutarPrueba(
                "E14-T03",
                "numero=0",
                "cuadrado=0.0, cubo=0.0",
                PotenciasNumeroTest::probarCero
        );
        ejecutarPrueba(
                "E14-T04",
                "numero=2.5",
                "cuadrado=6.25, cubo=15.625",
                PotenciasNumeroTest::probarDecimal
        );
        ejecutarPrueba(
                "E14-T05",
                "NaN, +Infinity, -Infinity",
                "IllegalArgumentException en los 3 casos",
                PotenciasNumeroTest::probarValoresNoFinitos
        );
        ejecutarPrueba(
                "E14-T06",
                "1e200 (cuadrado/cubo) y 1e120 (cubo)",
                "ArithmeticException por desbordamiento",
                PotenciasNumeroTest::probarDesbordamiento
        );
        ejecutarPrueba(
                "E14-T07",
                "\"texto\", \"\", \"2,5\", \" -3 \"",
                "IllegalArgumentException en no numéricas; 2.5 y -3.0 en válidas",
                PotenciasNumeroTest::probarEntradaNoNumerica
        );

        System.out.println();
        System.out.println("Resumen PotenciasNumeroTest: "
                + pruebasExitosas + "/" + pruebasEjecutadas + " pruebas exitosas.");

        if (pruebasExitosas != pruebasEjecutadas) {
            System.exit(1);
        }
    }

    private static String probarCinco() {
        PotenciasNumero p = new PotenciasNumero(5);
        afirmarIgual(5.0, p.getNumero(), "getNumero");
        double cuadrado = p.calcularCuadrado();
        double cubo = p.calcularCubo();
        afirmarIgual(25.0, cuadrado, "cuadrado de 5");
        afirmarIgual(125.0, cubo, "cubo de 5");
        return "cuadrado=" + cuadrado + ", cubo=" + cubo;
    }

    private static String probarMenosTres() {
        PotenciasNumero p = new PotenciasNumero(-3);
        afirmarIgual(-3.0, p.getNumero(), "getNumero");
        double cuadrado = p.calcularCuadrado();
        double cubo = p.calcularCubo();
        afirmarIgual(9.0, cuadrado, "cuadrado de -3");
        afirmarIgual(-27.0, cubo, "cubo de -3");
        return "cuadrado=" + cuadrado + ", cubo=" + cubo;
    }

    private static String probarCero() {
        PotenciasNumero p = new PotenciasNumero(0);
        afirmarIgual(0.0, p.getNumero(), "getNumero");
        double cuadrado = p.calcularCuadrado();
        double cubo = p.calcularCubo();
        afirmarIgual(0.0, cuadrado, "cuadrado de 0");
        afirmarIgual(0.0, cubo, "cubo de 0");
        return "cuadrado=" + cuadrado + ", cubo=" + cubo;
    }

    private static String probarDecimal() {
        PotenciasNumero p = new PotenciasNumero(2.5);
        afirmarIgual(2.5, p.getNumero(), "getNumero");
        double cuadrado = p.calcularCuadrado();
        double cubo = p.calcularCubo();
        afirmarIgual(6.25, cuadrado, "cuadrado de 2.5");
        afirmarIgual(15.625, cubo, "cubo de 2.5");
        return "cuadrado=" + cuadrado + ", cubo=" + cubo;
    }

    private static String probarValoresNoFinitos() {
        afirmarLanza(IllegalArgumentException.class, () -> new PotenciasNumero(Double.NaN), "NaN");
        afirmarLanza(IllegalArgumentException.class, () -> new PotenciasNumero(Double.POSITIVE_INFINITY),
                "POSITIVE_INFINITY");
        afirmarLanza(IllegalArgumentException.class, () -> new PotenciasNumero(Double.NEGATIVE_INFINITY),
                "NEGATIVE_INFINITY");
        return "3/3 lanzaron IllegalArgumentException";
    }

    private static String probarDesbordamiento() {
        PotenciasNumero muyGrande = new PotenciasNumero(1e200);
        afirmarLanza(ArithmeticException.class, muyGrande::calcularCuadrado, "cuadrado de 1e200");
        afirmarLanza(ArithmeticException.class, muyGrande::calcularCubo, "cubo de 1e200");

        PotenciasNumero grandeParaCubo = new PotenciasNumero(1e120);
        afirmarIgual(1e240, grandeParaCubo.calcularCuadrado(), "cuadrado de 1e120 es finito");
        afirmarLanza(ArithmeticException.class, grandeParaCubo::calcularCubo, "cubo de 1e120");
        return "ArithmeticException en 1e200^2, 1e200^3 y 1e120^3";
    }

    private static String probarEntradaNoNumerica() {
        afirmarLanza(IllegalArgumentException.class, () -> Principal.parsearNumero("texto"),
                "entrada \"texto\"");
        afirmarLanza(IllegalArgumentException.class, () -> Principal.parsearNumero(""),
                "entrada vacía \"\"");
        double conComa = Principal.parsearNumero("2,5");
        double conEspacios = Principal.parsearNumero(" -3 ");
        afirmarIgual(2.5, conComa, "coma decimal \"2,5\"");
        afirmarIgual(-3.0, conEspacios, "espacios alrededor de \"-3\"");
        return "no numéricas rechazadas; válidas=" + conComa + ", " + conEspacios;
    }

    private static void ejecutarPrueba(String id, String entrada, String esperado, CasoPrueba prueba) {
        pruebasEjecutadas++;
        try {
            String obtenido = prueba.ejecutar();
            pruebasExitosas++;
            System.out.println("[PASS] " + id + " | Entrada: " + entrada
                    + " | Esperado: " + esperado + " | Obtenido: " + obtenido);
        } catch (AssertionError | RuntimeException e) {
            System.out.println("[FAIL] " + id + " | Entrada: " + entrada
                    + " | Esperado: " + esperado + " | Obtenido: " + e.getMessage());
        }
    }

    private static void afirmarIgual(double esperado, double actual, String descripcion) {
        if (!Double.isFinite(actual) || Math.abs(esperado - actual) > TOLERANCIA) {
            throw new AssertionError(descripcion + ": se esperaba " + esperado + " pero se obtuvo " + actual);
        }
    }

    private static <T extends Throwable> void afirmarLanza(
            Class<T> tipoEsperado, Runnable accion, String descripcion) {
        try {
            accion.run();
        } catch (Throwable t) {
            if (tipoEsperado.isInstance(t)) {
                return;
            }
            throw new AssertionError("Para " + descripcion + " se esperaba "
                    + tipoEsperado.getSimpleName() + " pero se lanzó " + t.getClass().getSimpleName());
        }
        throw new AssertionError("Se esperaba " + tipoEsperado.getSimpleName() + " para: " + descripcion);
    }
}
