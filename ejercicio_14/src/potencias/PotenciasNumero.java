package potencias;

/**
 * Representa un número real finito y permite calcular su cuadrado y su cubo,
 * validando posibles desbordamientos numéricos.
 */
public class PotenciasNumero {

    private final double numero;

    /**
     * Construye una instancia de {@code PotenciasNumero} verificando que el
     * número sea finito.
     *
     * @param numero número real finito
     * @throws IllegalArgumentException si {@code numero} es {@code NaN} o infinito
     */
    public PotenciasNumero(double numero) {
        if (!Double.isFinite(numero)) {
            throw new IllegalArgumentException(
                    "El número ingresado debe ser un valor real finito.");
        }
        this.numero = numero;
    }

    /**
     * Calcula el cuadrado del número ({@code numero * numero}).
     *
     * @return el cuadrado del número
     * @throws ArithmeticException si el resultado se desborda a infinito
     */
    public double calcularCuadrado() {
        double cuadrado = numero * numero;
        if (!Double.isFinite(cuadrado)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular el cuadrado de " + numero + ".");
        }
        return cuadrado;
    }

    /**
     * Calcula el cubo del número ({@code numero * numero * numero}).
     *
     * @return el cubo del número
     * @throws ArithmeticException si el resultado se desborda a infinito
     */
    public double calcularCubo() {
        double cubo = numero * numero * numero;
        if (!Double.isFinite(cubo)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular el cubo de " + numero + ".");
        }
        return cubo;
    }

    /**
     * Obtiene el número almacenado.
     *
     * @return número original
     */
    public double getNumero() {
        return numero;
    }
}
