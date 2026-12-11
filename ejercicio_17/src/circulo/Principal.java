package circulo;

import java.util.Scanner;

/**
 * Programa de consola para calcular el área y la longitud de la circunferencia
 * de un círculo a partir de su radio.
 */
public class Principal {

    /**
     * Convierte una cadena ingresada por el usuario en un valor numérico de radio,
     * aceptando coma o punto como separador decimal.
     *
     * @param entrada texto ingresado por el usuario
     * @return valor numérico del radio
     * @throws IllegalArgumentException si la entrada es nula, vacía o no numérica
     */
    public static double parsearRadio(String entrada) {
        if (entrada == null || entrada.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Entrada vacía. Debe ingresar un número válido para el radio.");
        }
        String normalizada = entrada.trim().replace(',', '.');
        try {
            return Double.parseDouble(normalizada);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Entrada no numérica: \"" + entrada.trim() + "\". Ingrese un número válido.",
                    e);
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Ejercicio propuesto N.° 17: Círculo ===");
            System.out.print("Ingrese el radio del círculo (puede usar punto o coma decimal): ");

            if (!scanner.hasNextLine()) {
                System.err.println("Error: No se recibió ninguna entrada por consola.");
                return;
            }

            String entrada = scanner.nextLine();
            double radio = parsearRadio(entrada);
            Circulo circulo = new Circulo(radio);

            System.out.println();
            System.out.println("Resultados:");
            System.out.printf("Radio: %.4f%n", circulo.getRadio());
            System.out.printf("Área del círculo: %.6f%n", circulo.calcularArea());
            System.out.printf(
                    "Longitud de la circunferencia: %.6f%n",
                    circulo.calcularLongitudCircunferencia());
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
