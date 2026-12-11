import edades.EdadesFamiliares;
import edades.Principal;

/**
 * Suite de pruebas unitarias para el ejercicio resuelto N.° 4 (Edades familiares).
 */
public class EdadesFamiliaresTest {

    private static int total = 0;
    private static int aprobadas = 0;
    private static int fallidas = 0;

    private static void registrarResultado(String id, String entrada, String esperado, String obtenido, boolean paso) {
        total++;
        if (paso) {
            aprobadas++;
        } else {
            fallidas++;
        }
        String estado = paso ? "[PASS]" : "[FAIL]";
        System.out.printf("%-6s | %-8s | %-28s | %-34s | %-34s%n",
                estado, id, entrada, esperado, obtenido);
    }

    private static boolean casiIgual(double actual, double esperado, double tolerancia) {
        if (!Double.isFinite(actual) || !Double.isFinite(esperado)) {
            return false;
        }
        return Math.abs(actual - esperado) <= tolerancia;
    }

    public static void main(String[] args) {
        System.out.println("=== Pruebas unitarias: EdadesFamiliares ===");
        System.out.printf("%-6s | %-8s | %-28s | %-34s | %-34s%n",
                "ESTADO", "ID", "ENTRADA", "ESPERADO", "OBTENIDO");
        System.out.println("-".repeat(122));

        // T1: Juan = 12
        {
            EdadesFamiliares ef = new EdadesFamiliares(12);
            double alberto = ef.calcularEdadAlberto();
            double ana = ef.calcularEdadAna();
            double madre = ef.calcularEdadMadre();
            boolean ok = casiIgual(alberto, 8.0, 1e-9)
                    && casiIgual(ana, 16.0, 1e-9)
                    && casiIgual(madre, 36.0, 1e-9);
            registrarResultado("T01", "Juan = 12",
                    "Alb=8, Ana=16, Mad=36",
                    String.format("Alb=%.4f, Ana=%.4f, Mad=%.4f", alberto, ana, madre),
                    ok);
        }

        // T2: Juan = 15
        {
            EdadesFamiliares ef = new EdadesFamiliares(15);
            double alberto = ef.calcularEdadAlberto();
            double ana = ef.calcularEdadAna();
            double madre = ef.calcularEdadMadre();
            boolean ok = casiIgual(alberto, 10.0, 1e-9)
                    && casiIgual(ana, 20.0, 1e-9)
                    && casiIgual(madre, 45.0, 1e-9);
            registrarResultado("T02", "Juan = 15",
                    "Alb=10, Ana=20, Mad=45",
                    String.format("Alb=%.4f, Ana=%.4f, Mad=%.4f", alberto, ana, madre),
                    ok);
        }

        // T3: Juan = 10 (fraccionarias y madre exacta sin redondeos intermedios)
        {
            EdadesFamiliares ef = new EdadesFamiliares(10);
            double alberto = ef.calcularEdadAlberto();
            double ana = ef.calcularEdadAna();
            double madre = ef.calcularEdadMadre();
            boolean ok = casiIgual(alberto, 20.0 / 3.0, 1e-9)
                    && casiIgual(ana, 40.0 / 3.0, 1e-9)
                    && casiIgual(madre, 30.0, 1e-9);
            registrarResultado("T03", "Juan = 10",
                    "Alb≈6.6667, Ana≈13.3333, Mad=30.0",
                    String.format("Alb=%.4f, Ana=%.4f, Mad=%.4f", alberto, ana, madre),
                    ok);
        }

        // T4: Juan = 0
        {
            EdadesFamiliares ef = new EdadesFamiliares(0);
            double alberto = ef.calcularEdadAlberto();
            double ana = ef.calcularEdadAna();
            double madre = ef.calcularEdadMadre();
            boolean ok = casiIgual(alberto, 0.0, 1e-9)
                    && casiIgual(ana, 0.0, 1e-9)
                    && casiIgual(madre, 0.0, 1e-9);
            registrarResultado("T04", "Juan = 0",
                    "Alb=0, Ana=0, Mad=0",
                    String.format("Alb=%.4f, Ana=%.4f, Mad=%.4f", alberto, ana, madre),
                    ok);
        }

        // T5: Edad negativa (-5) -> IllegalArgumentException
        {
            boolean lanzo = false;
            String obtenido = "No lanzó excepción";
            try {
                new EdadesFamiliares(-5);
            } catch (IllegalArgumentException e) {
                lanzo = true;
                obtenido = "IllegalArgumentException";
            }
            registrarResultado("T05", "Juan = -5",
                    "IllegalArgumentException",
                    obtenido,
                    lanzo);
        }

        // T6: Double.NaN -> IllegalArgumentException
        {
            boolean lanzo = false;
            String obtenido = "No lanzó excepción";
            try {
                new EdadesFamiliares(Double.NaN);
            } catch (IllegalArgumentException e) {
                lanzo = true;
                obtenido = "IllegalArgumentException";
            }
            registrarResultado("T06", "Juan = Double.NaN",
                    "IllegalArgumentException",
                    obtenido,
                    lanzo);
        }

        // T7: Double.POSITIVE_INFINITY -> IllegalArgumentException
        {
            boolean lanzo = false;
            String obtenido = "No lanzó excepción";
            try {
                new EdadesFamiliares(Double.POSITIVE_INFINITY);
            } catch (IllegalArgumentException e) {
                lanzo = true;
                obtenido = "IllegalArgumentException";
            }
            registrarResultado("T07", "Juan = +Infinity",
                    "IllegalArgumentException",
                    obtenido,
                    lanzo);
        }

        // T8: Entrada no numérica ("abc") mediante Principal.parsearEdad
        {
            boolean lanzo = false;
            String obtenido = "No lanzó excepción";
            try {
                Principal.parsearEdad("abc");
            } catch (IllegalArgumentException e) {
                lanzo = true;
                obtenido = "IllegalArgumentException";
            }
            registrarResultado("T08", "parsearEdad(\"abc\")",
                    "IllegalArgumentException",
                    obtenido,
                    lanzo);
        }

        // T9: Entrada negativa en texto ("-4") mediante Principal.parsearEdad
        {
            boolean lanzo = false;
            String obtenido = "No lanzó excepción";
            try {
                Principal.parsearEdad("-4");
            } catch (IllegalArgumentException e) {
                lanzo = true;
                obtenido = "IllegalArgumentException";
            }
            registrarResultado("T09", "parsearEdad(\"-4\")",
                    "IllegalArgumentException",
                    obtenido,
                    lanzo);
        }

        // T10: Regresión A1-H01 — Desbordamiento con edadJuan = 1e308 -> ArithmeticException
        {
            boolean lanzo = false;
            String obtenido = "No lanzó excepción";
            try {
                EdadesFamiliares ef = new EdadesFamiliares(1e308);
                ef.calcularEdadMadre();
            } catch (ArithmeticException e) {
                lanzo = true;
                obtenido = "ArithmeticException";
            }
            registrarResultado("T10", "Juan = 1e308 (madre)",
                    "ArithmeticException",
                    obtenido,
                    lanzo);
        }

        System.out.println("-".repeat(122));
        System.out.printf("Resumen: %d pruebas ejecutadas | %d aprobadas | %d fallidas%n",
                total, aprobadas, fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}
