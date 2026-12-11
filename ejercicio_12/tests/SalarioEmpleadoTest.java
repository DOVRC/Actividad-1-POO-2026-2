import salario.SalarioEmpleado;

/**
 * Pruebas unitarias para {@link SalarioEmpleado} sin dependencias externas.
 */
public class SalarioEmpleadoTest {

    private static final double TOLERANCIA = 1e-9;
    private static int pruebasEjecutadas = 0;
    private static int pruebasExitosas = 0;

    @FunctionalInterface
    private interface CasoPrueba {
        String ejecutar();
    }

    public static void main(String[] args) {
        ejecutarPrueba(
                "E12-T01",
                "horas=48, valorHora=5000, retencion=12.5%",
                "bruto=240000.0, retencion=30000.0, neto=210000.0",
                SalarioEmpleadoTest::probarCasoEnunciado
        );
        ejecutarPrueba(
                "E12-T02",
                "horas=40, valorHora=10000, retencion=10.0%",
                "bruto=400000.0, retencion=40000.0, neto=360000.0",
                SalarioEmpleadoTest::probarCasoReutilizacion
        );
        ejecutarPrueba(
                "E12-T03",
                "horas=0 (ret=12.5%) y horas=48 (ret=0.0%)",
                "bruto=0/ret=0/neto=0; sinRetencion: neto==bruto=240000.0",
                SalarioEmpleadoTest::probarCasosBorde
        );
        ejecutarPrueba(
                "E12-T04",
                "negativos, porcentaje>100, NaN, +/-Infinity",
                "IllegalArgumentException en todos los casos",
                SalarioEmpleadoTest::probarDatosInvalidos
        );
        ejecutarPrueba(
                "E12-T05",
                "5 combinaciones válidas de horas, valorHora y retencion",
                "bruto == retencion + neto",
                SalarioEmpleadoTest::probarConsistencia
        );
        ejecutarPrueba(
                "E12-T06",
                "horas=1e200, valorHora=1e200, retencion=12.5%",
                "ArithmeticException en bruto, retencion y neto",
                SalarioEmpleadoTest::probarDesbordamiento
        );

        System.out.println();
        System.out.println("Resumen SalarioEmpleadoTest: "
                + pruebasExitosas + "/" + pruebasEjecutadas + " pruebas exitosas.");

        if (pruebasExitosas != pruebasEjecutadas) {
            System.exit(1);
        }
    }

    private static String probarCasoEnunciado() {
        SalarioEmpleado empleado = new SalarioEmpleado(48, 5000, 12.5);
        afirmarIgual(48.0, empleado.getHorasTrabajadas(), "getHorasTrabajadas");
        afirmarIgual(5000.0, empleado.getValorHora(), "getValorHora");
        afirmarIgual(12.5, empleado.getPorcentajeRetencion(), "getPorcentajeRetencion");
        double bruto = empleado.calcularSalarioBruto();
        double retencion = empleado.calcularRetencion();
        double neto = empleado.calcularSalarioNeto();
        afirmarIgual(240000.0, bruto, "salario bruto");
        afirmarIgual(30000.0, retencion, "retención");
        afirmarIgual(210000.0, neto, "salario neto");
        return "bruto=" + bruto + ", retencion=" + retencion + ", neto=" + neto;
    }

    private static String probarCasoReutilizacion() {
        SalarioEmpleado empleado = new SalarioEmpleado(40, 10000, 10.0);
        double bruto = empleado.calcularSalarioBruto();
        double retencion = empleado.calcularRetencion();
        double neto = empleado.calcularSalarioNeto();
        afirmarIgual(400000.0, bruto, "salario bruto");
        afirmarIgual(40000.0, retencion, "retención");
        afirmarIgual(360000.0, neto, "salario neto");
        return "bruto=" + bruto + ", retencion=" + retencion + ", neto=" + neto;
    }

    private static String probarCasosBorde() {
        SalarioEmpleado ceroHoras = new SalarioEmpleado(0, 5000, 12.5);
        afirmarIgual(0.0, ceroHoras.calcularSalarioBruto(), "bruto con 0 horas");
        afirmarIgual(0.0, ceroHoras.calcularRetencion(), "retención con 0 horas");
        afirmarIgual(0.0, ceroHoras.calcularSalarioNeto(), "neto con 0 horas");

        SalarioEmpleado sinRetencion = new SalarioEmpleado(48, 5000, 0.0);
        afirmarIgual(sinRetencion.calcularSalarioBruto(), sinRetencion.calcularSalarioNeto(),
                "neto igual a bruto con 0 % de retención");
        afirmarIgual(0.0, sinRetencion.calcularRetencion(), "retención con 0 %");
        return "ceroHoras=(0.0, 0.0, 0.0), sinRetencion.neto=" + sinRetencion.calcularSalarioNeto();
    }

    private static String probarDatosInvalidos() {
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(-1, 5000, 12.5), "horas negativas");
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(48, -5000, 12.5), "valorHora negativo");
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(48, 5000, -0.1), "porcentaje negativo");
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(48, 5000, 100.1), "porcentaje > 100");
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(Double.NaN, 5000, 12.5), "horas NaN");
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(48, Double.POSITIVE_INFINITY, 12.5),
                "valorHora infinito positivo");
        afirmarLanza(IllegalArgumentException.class, () -> new SalarioEmpleado(48, 5000, Double.NEGATIVE_INFINITY),
                "porcentaje infinito negativo");
        return "7/7 lanzaron IllegalArgumentException";
    }

    private static String probarConsistencia() {
        SalarioEmpleado[] casos = {
            new SalarioEmpleado(48, 5000, 12.5),
            new SalarioEmpleado(40, 10000, 10.0),
            new SalarioEmpleado(37.5, 8750.5, 7.25),
            new SalarioEmpleado(0, 5000, 12.5),
            new SalarioEmpleado(20, 4000, 100.0)
        };

        for (SalarioEmpleado empleado : casos) {
            double bruto = empleado.calcularSalarioBruto();
            double retencion = empleado.calcularRetencion();
            double neto = empleado.calcularSalarioNeto();
            afirmarIgual(bruto, retencion + neto, "bruto == retencion + neto");
        }
        return "5/5 casos consistentes";
    }

    private static String probarDesbordamiento() {
        SalarioEmpleado desbordado = new SalarioEmpleado(1e200, 1e200, 12.5);
        afirmarLanza(ArithmeticException.class, desbordado::calcularSalarioBruto, "calcularSalarioBruto");
        afirmarLanza(ArithmeticException.class, desbordado::calcularRetencion, "calcularRetencion");
        afirmarLanza(ArithmeticException.class, desbordado::calcularSalarioNeto, "calcularSalarioNeto");
        return "ArithmeticException lanzada en bruto, retencion y neto";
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
