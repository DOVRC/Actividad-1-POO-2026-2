package pruebaescritorio;

import java.util.Locale;

/**
 * Clase de dominio que modela la prueba de escritorio del ejercicio resuelto N.° 5.
 */
public class PruebaEscritorio {

    private double suma;
    private double x;
    private double y;

    public PruebaEscritorio() {
        this.suma = 0.0;
        this.x = 0.0;
        this.y = 0.0;
    }

    public double getSuma() {
        return suma;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private void reiniciarEstado() {
        this.suma = 0.0;
        this.x = 0.0;
        this.y = 0.0;
    }

    /**
     * Reinicia el estado y ejecuta fielmente las instrucciones en el orden del enunciado.
     *
     * @return valor final de suma (60.5).
     */
    public double ejecutar() {
        reiniciarEstado();
        suma = 0;
        x = 20;
        suma = suma + x;
        y = 40;
        x = x + Math.pow(y, 2);
        suma = suma + x / y;
        return suma;
    }

    /**
     * Reinicia el estado, ejecuta las instrucciones y construye la tabla paso a paso.
     *
     * @return tabla formateada con el seguimiento de cada instrucción.
     */
    public String ejecutarConSeguimiento() {
        reiniciarEstado();
        StringBuilder tabla = new StringBuilder();
        tabla.append(String.format(Locale.US, "%-4s | %-26s | %10s | %10s | %10s%n",
                "PASO", "INSTRUCCIÓN", "SUMA", "X", "Y"));
        tabla.append("-".repeat(72)).append(System.lineSeparator());

        suma = 0;
        agregarFila(tabla, 1, "SUMA = 0", formatearNumero(suma), "—", "—");

        x = 20;
        agregarFila(tabla, 2, "X = 20", formatearNumero(suma), formatearNumero(x), "—");

        suma = suma + x;
        agregarFila(tabla, 3, "SUMA = SUMA + X", formatearNumero(suma), formatearNumero(x), "—");

        y = 40;
        agregarFila(tabla, 4, "Y = 40", formatearNumero(suma), formatearNumero(x), formatearNumero(y));

        x = x + Math.pow(y, 2);
        agregarFila(tabla, 5, "X = X + Y ** 2", formatearNumero(suma), formatearNumero(x), formatearNumero(y));

        suma = suma + x / y;
        agregarFila(tabla, 6, "SUMA = SUMA + X / Y", formatearNumero(suma), formatearNumero(x), formatearNumero(y));

        return tabla.toString();
    }

    private void agregarFila(StringBuilder tabla, int paso, String instruccion,
                             String colSuma, String colX, String colY) {
        tabla.append(String.format(Locale.US, "%-4d | %-26s | %10s | %10s | %10s%n",
                paso, instruccion, colSuma, colX, colY));
    }

    private String formatearNumero(double valor) {
        double redondeado = Math.rint(valor);
        if (Math.abs(valor - redondeado) < 1e-9) {
            return String.format(Locale.US, "%.0f", redondeado);
        }
        return String.format(Locale.US, "%.1f", valor);
    }
}
