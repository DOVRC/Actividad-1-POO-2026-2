package salario;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Clase principal que ejecuta el Ejercicio propuesto N.° 12:
 * cálculo del salario bruto, la retención en la fuente y el salario neto.
 */
public class Principal {

    private static final double HORAS_ENUNCIADO = 48.0;
    private static final double VALOR_HORA_ENUNCIADO = 5000.0;
    private static final double PORCENTAJE_RETENCION_ENUNCIADO = 12.5;

    public static void main(String[] args) {
        SalarioEmpleado empleado = new SalarioEmpleado(
                HORAS_ENUNCIADO,
                VALOR_HORA_ENUNCIADO,
                PORCENTAJE_RETENCION_ENUNCIADO
        );

        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.of("es", "CO"));
        simbolos.setGroupingSeparator('.');
        simbolos.setDecimalSeparator(',');

        DecimalFormat formatoMoneda = new DecimalFormat("#,##0.##", simbolos);
        DecimalFormat formatoNumero = new DecimalFormat("#,##0.##", simbolos);

        System.out.println("=== Ejercicio propuesto N.° 12: Cálculo del salario ===");
        System.out.println("Nota: Este programa reproduce el ejercicio matemático hipotético del enunciado");
        System.out.println("y no corresponde a una liquidación laboral colombiana actual.");
        System.out.println();
        System.out.println("Datos de entrada:");
        System.out.println("  Horas trabajadas: " + formatoNumero.format(empleado.getHorasTrabajadas()) + " horas");
        System.out.println("  Valor por hora: $" + formatoMoneda.format(empleado.getValorHora()));
        System.out.println("  Porcentaje de retención en la fuente: "
                + formatoNumero.format(empleado.getPorcentajeRetencion()) + " %");
        System.out.println();
        System.out.println("Resultados:");
        System.out.println("  Salario bruto: $" + formatoMoneda.format(empleado.calcularSalarioBruto()));
        System.out.println("  Retención en la fuente ("
                + formatoNumero.format(empleado.getPorcentajeRetencion()) + " %): $"
                + formatoMoneda.format(empleado.calcularRetencion()));
        System.out.println("  Salario neto: $" + formatoMoneda.format(empleado.calcularSalarioNeto()));
    }
}
