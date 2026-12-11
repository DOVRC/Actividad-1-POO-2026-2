package salario;

/**
 * Representa el cálculo del salario semanal de un empleado a partir de las
 * horas trabajadas, el valor por hora y el porcentaje de retención en la fuente.
 *
 * <p>El porcentaje de retención se expresa en el rango {@code [0, 100]}
 * (por ejemplo, {@code 12.5} representa el 12,5 %) y se aplica mediante la
 * fórmula {@code salarioBruto * (porcentajeRetencion / 100.0)}.</p>
 */
public class SalarioEmpleado {

    private final double horasTrabajadas;
    private final double valorHora;
    private final double porcentajeRetencion;

    /**
     * Construye una instancia de {@code SalarioEmpleado} validando que todos
     * los valores sean finitos y se encuentren en rangos válidos.
     *
     * @param horasTrabajadas     cantidad de horas trabajadas (debe ser >= 0 y finita)
     * @param valorHora           valor pagado por cada hora (debe ser >= 0 y finito)
     * @param porcentajeRetencion porcentaje de retención en la fuente en el rango [0, 100]
     * @throws IllegalArgumentException si algún parámetro es no finito o está fuera de rango
     */
    public SalarioEmpleado(double horasTrabajadas, double valorHora, double porcentajeRetencion) {
        if (!Double.isFinite(horasTrabajadas) || horasTrabajadas < 0) {
            throw new IllegalArgumentException(
                    "Las horas trabajadas deben ser un número finito mayor o igual a cero.");
        }
        if (!Double.isFinite(valorHora) || valorHora < 0) {
            throw new IllegalArgumentException(
                    "El valor por hora debe ser un número finito mayor o igual a cero.");
        }
        if (!Double.isFinite(porcentajeRetencion) || porcentajeRetencion < 0 || porcentajeRetencion > 100) {
            throw new IllegalArgumentException(
                    "El porcentaje de retención debe ser un número finito entre 0 y 100.");
        }

        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
        this.porcentajeRetencion = porcentajeRetencion;
    }

    /**
     * Calcula el salario bruto del empleado.
     *
     * @return salario bruto ({@code horasTrabajadas * valorHora})
     * @throws ArithmeticException si el resultado se desborda a infinito o no es finito
     */
    public double calcularSalarioBruto() {
        double salarioBruto = horasTrabajadas * valorHora;
        if (!Double.isFinite(salarioBruto)) {
            throw new ArithmeticException("Desbordamiento numérico al calcular el salario bruto.");
        }
        return salarioBruto;
    }

    /**
     * Calcula el valor de la retención en la fuente sobre el salario bruto.
     *
     * @return retención ({@code calcularSalarioBruto() * (porcentajeRetencion / 100.0)})
     * @throws ArithmeticException si el resultado se desborda a infinito o no es finito
     */
    public double calcularRetencion() {
        double retencion = calcularSalarioBruto() * (porcentajeRetencion / 100.0);
        if (!Double.isFinite(retencion)) {
            throw new ArithmeticException("Desbordamiento numérico al calcular la retención en la fuente.");
        }
        return retencion;
    }

    /**
     * Calcula el salario neto luego de descontar la retención en la fuente.
     *
     * @return salario neto ({@code calcularSalarioBruto() - calcularRetencion()})
     * @throws ArithmeticException si el resultado se desborda a infinito o no es finito
     */
    public double calcularSalarioNeto() {
        double salarioNeto = calcularSalarioBruto() - calcularRetencion();
        if (!Double.isFinite(salarioNeto)) {
            throw new ArithmeticException("Desbordamiento numérico al calcular el salario neto.");
        }
        return salarioNeto;
    }

    /**
     * Obtiene las horas trabajadas.
     *
     * @return horas trabajadas
     */
    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    /**
     * Obtiene el valor por hora.
     *
     * @return valor por hora
     */
    public double getValorHora() {
        return valorHora;
    }

    /**
     * Obtiene el porcentaje de retención en la fuente en el rango [0, 100].
     *
     * @return porcentaje de retención
     */
    public double getPorcentajeRetencion() {
        return porcentajeRetencion;
    }
}
