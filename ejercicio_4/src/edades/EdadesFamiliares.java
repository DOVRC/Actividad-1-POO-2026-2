package edades;

/**
 * Clase de dominio que calcula las edades familiares a partir de la edad de Juan.
 */
public class EdadesFamiliares {

    private final double edadJuan;

    /**
     * Crea una instancia validando que la edad de Juan sea finita y no negativa.
     *
     * @param edadJuan edad de Juan en años.
     * @throws IllegalArgumentException si la edad es negativa o no es un número finito.
     */
    public EdadesFamiliares(double edadJuan) {
        if (!Double.isFinite(edadJuan) || edadJuan < 0) {
            throw new IllegalArgumentException(
                    "La edad de Juan debe ser un número finito mayor o igual a cero."
            );
        }
        this.edadJuan = edadJuan;
    }

    public double getEdadJuan() {
        return edadJuan;
    }

    public double calcularEdadAlberto() {
        double resultado = edadJuan * (2.0 / 3.0);
        if (!Double.isFinite(resultado)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular la edad de Alberto."
            );
        }
        return resultado;
    }

    public double calcularEdadAna() {
        double resultado = edadJuan * (4.0 / 3.0);
        if (!Double.isFinite(resultado)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular la edad de Ana."
            );
        }
        return resultado;
    }

    public double calcularEdadMadre() {
        double resultado = edadJuan + calcularEdadAlberto() + calcularEdadAna();
        if (!Double.isFinite(resultado)) {
            throw new ArithmeticException(
                    "Desbordamiento numérico al calcular la edad de la madre."
            );
        }
        return resultado;
    }
}
