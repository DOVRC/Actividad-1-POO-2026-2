import pruebaescritorio.PruebaEscritorio;

/**
 * Suite de pruebas unitarias para el ejercicio resuelto N.° 5 (Prueba de escritorio).
 */
public class PruebaEscritorioTest {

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
        System.out.println("=== Pruebas unitarias: PruebaEscritorio ===");
        System.out.printf("%-6s | %-8s | %-28s | %-34s | %-34s%n",
                "ESTADO", "ID", "ENTRADA", "ESPERADO", "OBTENIDO");
        System.out.println("-".repeat(122));

        // T01: Estado inicial tras constructor
        {
            PruebaEscritorio pe = new PruebaEscritorio();
            boolean ok = casiIgual(pe.getSuma(), 0.0, 1e-9)
                    && casiIgual(pe.getX(), 0.0, 1e-9)
                    && casiIgual(pe.getY(), 0.0, 1e-9);
            registrarResultado("T01", "new PruebaEscritorio()",
                    "suma=0, x=0, y=0",
                    String.format("suma=%.1f, x=%.1f, y=%.1f", pe.getSuma(), pe.getX(), pe.getY()),
                    ok);
        }

        // T02: Ejecución completa (suma=60.5, x=1620.0, y=40.0)
        {
            PruebaEscritorio pe = new PruebaEscritorio();
            double resultado = pe.ejecutar();
            boolean ok = casiIgual(resultado, 60.5, 1e-9)
                    && casiIgual(pe.getSuma(), 60.5, 1e-9)
                    && casiIgual(pe.getX(), 1620.0, 1e-9)
                    && casiIgual(pe.getY(), 40.0, 1e-9);
            registrarResultado("T02", "ejecutar()",
                    "suma=60.5, x=1620.0, y=40.0",
                    String.format("suma=%.1f, x=%.1f, y=%.1f", pe.getSuma(), pe.getX(), pe.getY()),
                    ok);
        }

        // T03: División real x / y == 40.5 (no entera)
        {
            PruebaEscritorio pe = new PruebaEscritorio();
            pe.ejecutar();
            double division = pe.getX() / pe.getY();
            boolean ok = casiIgual(division, 40.5, 1e-9);
            registrarResultado("T03", "x / y tras ejecutar()",
                    "40.5",
                    String.format("%.4f", division),
                    ok);
        }

        // T04: Independencia de dos ejecuciones consecutivas sobre la misma instancia
        {
            PruebaEscritorio pe = new PruebaEscritorio();
            double primera = pe.ejecutar();
            double segunda = pe.ejecutar();
            boolean ok = casiIgual(primera, 60.5, 1e-9) && casiIgual(segunda, 60.5, 1e-9);
            registrarResultado("T04", "ejecutar() x 2",
                    "1ra=60.5, 2da=60.5",
                    String.format("1ra=%.1f, 2da=%.1f", primera, segunda),
                    ok);
        }

        // T05: ejecutarConSeguimiento() contiene pasos intermedios y no acumula estado
        {
            PruebaEscritorio pe = new PruebaEscritorio();
            pe.ejecutar();
            String seguimiento = pe.ejecutarConSeguimiento();
            boolean ok = seguimiento.contains("0")
                    && seguimiento.contains("20")
                    && seguimiento.contains("40")
                    && seguimiento.contains("1620")
                    && seguimiento.contains("60.5")
                    && casiIgual(pe.getSuma(), 60.5, 1e-9);
            registrarResultado("T05", "ejecutarConSeguimiento()",
                    "Contiene 0, 20, 40, 1620, 60.5",
                    ok ? "Todos los pasos presentes (60.5)" : "Faltan pasos o estado incorrecto",
                    ok);
        }

        // T06: A1-H04 — Tabla muestra '—' antes de asignar X e Y
        {
            PruebaEscritorio pe = new PruebaEscritorio();
            String[] lineas = pe.ejecutarConSeguimiento().split("\\R");
            // lineas[0]=encabezado, lineas[1]=separador, lineas[2..7]=pasos 1..6
            boolean ok = lineas.length >= 8
                    && lineas[2].matches("1\\s*\\|.*\\|\\s*0\\s*\\|\\s*—\\s*\\|\\s*—\\s*")
                    && lineas[3].matches("2\\s*\\|.*\\|\\s*0\\s*\\|\\s*20\\s*\\|\\s*—\\s*")
                    && lineas[4].matches("3\\s*\\|.*\\|\\s*20\\s*\\|\\s*20\\s*\\|\\s*—\\s*")
                    && !lineas[5].contains("—")
                    && !lineas[6].contains("—")
                    && !lineas[7].contains("—");
            registrarResultado("T06", "seguimiento columnas —",
                    "P1:0/—/—, P2:0/20/—, P3:20/20/—",
                    ok ? "Guiones '—' correctos en P1-P3" : "Formato de '—' incorrecto",
                    ok);
        }

        System.out.println("-".repeat(122));
        System.out.printf("Resumen: %d pruebas ejecutadas | %d aprobadas | %d fallidas%n",
                total, aprobadas, fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}
