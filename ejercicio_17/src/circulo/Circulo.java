package circulo;

/**
 * Representa un círculo geométrico definido por su radio.
 *
 * <p>Se admite {@code radio == 0.0} como caso degenerado válido (un punto con
 * área y longitud de circunferencia iguales a cero).</p>
 */
public class Circulo {

    private final double radio;

    /**
     * Construye un círculo con el radio especificado.
     *
     * <p>Admite {@code radio == 0.0} como caso degenerado válido.</p>
     *
     * @param radio longitud del radio (debe ser un número finito mayor o igual que 0)
     * @throws IllegalArgumentException si el radio es negativo o no es un valor finito
     */
    public Circulo(double radio) {
        if (!Double.isFinite(radio) || radio < 0.0) {
            throw new IllegalArgumentException(
                    "El radio debe ser un número finito mayor o igual que cero.");
        }
        this.radio = radio;
    }

    /**
     * Calcula el área del círculo usando la fórmula {@code π * r²}.
     *
     * @return área del círculo
     * @throws ArithmeticException si el resultado produce desbordamiento numérico
     */
    public double calcularArea() {
        double area = Math.PI * radio * radio;
        if (!Double.isFinite(area)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular el área del círculo.");
        }
        return area;
    }

    /**
     * Calcula la longitud de la circunferencia usando la fórmula {@code 2 * π * r}.
     *
     * @return longitud de la circunferencia
     * @throws ArithmeticException si el resultado produce desbordamiento numérico
     */
    public double calcularLongitudCircunferencia() {
        double longitud = 2.0 * Math.PI * radio;
        if (!Double.isFinite(longitud)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular la longitud de la circunferencia.");
        }
        return longitud;
    }

    /**
     * Retorna el radio del círculo.
     *
     * @return valor del radio
     */
    public double getRadio() {
        return radio;
    }
}
