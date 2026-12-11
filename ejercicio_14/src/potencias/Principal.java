package potencias;

import java.util.Scanner;

/**
 * Clase principal que ejecuta el Ejercicio propuesto N.° 14:
 * lectura de un número por consola y cálculo de su cuadrado y su cubo.
 */
public class Principal {

    /**
     * Convierte una cadena ingresada por el usuario a {@code double},
     * aceptando tanto coma como punto como separador decimal.
     *
     * @param entrada texto ingresado por consola
     * @return número real finito equivalente
     * @throws IllegalArgumentException si la entrada está vacía, no es numérica o no es finita
     */
    public static double parsearNumero(String entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("La entrada no puede ser nula.");
        }
        String normalizada = entrada.trim().replace(',', '.');
        if (normalizada.isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar un número válido (la entrada está vacía).");
        }
        try {
            double valor = Double.parseDouble(normalizada);
            if (!Double.isFinite(valor)) {
                throw new IllegalArgumentException("El número ingresado debe ser un valor real finito.");
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Entrada no numérica: \"" + entrada.trim() + "\". Ingrese un número real válido.", e);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Ejercicio propuesto N.° 14: Cuadrado y cubo de un número ===");

        try (Scanner lector = new Scanner(System.in)) {
            System.out.print("Ingrese un número (puede usar punto o coma decimal): ");
            if (!lector.hasNextLine()) {
                System.out.println("Error: no se recibió ninguna entrada.");
                return;
            }

            String entrada = lector.nextLine();
            double valor = parsearNumero(entrada);
            PotenciasNumero potencias = new PotenciasNumero(valor);

            double cuadrado = potencias.calcularCuadrado();
            double cubo = potencias.calcularCubo();

            System.out.println();
            System.out.println("Resultados:");
            System.out.println("  Número ingresado: " + potencias.getNumero());
            System.out.println("  Cuadrado: " + cuadrado);
            System.out.println("  Cubo: " + cubo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de entrada: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error aritmético: " + e.getMessage());
        }
    }
}
