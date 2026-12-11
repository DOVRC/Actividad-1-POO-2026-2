package edades;

import java.util.Locale;
import java.util.Scanner;

/**
 * Punto de entrada por consola para el ejercicio resuelto N.° 4 (Edades familiares).
 */
public class Principal {

    /**
     * Convierte una cadena ingresada por el usuario en una edad válida.
     * Acepta punto o coma como separador decimal.
     *
     * @param entrada texto ingresado por consola.
     * @return edad numérica válida.
     * @throws IllegalArgumentException si el texto está vacío, no es numérico o representa un valor inválido.
     */
    public static double parsearEdad(String entrada) {
        if (entrada == null || entrada.trim().isEmpty()) {
            throw new IllegalArgumentException("La entrada no puede estar vacía.");
        }
        String normalizada = entrada.trim().replace(',', '.');
        double valor;
        try {
            valor = Double.parseDouble(normalizada);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Entrada no numérica: debe ingresar un número válido.");
        }
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(
                    "La edad de Juan debe ser un número finito mayor o igual a cero."
            );
        }
        return valor;
    }

    /**
     * Formatea una edad mostrando enteros sin decimales innecesarios y fracciones con 4 decimales.
     *
     * @param edad valor numérico de la edad.
     * @return representación textual formateada.
     */
    public static String formatearEdad(double edad) {
        double redondeada = Math.rint(edad);
        if (Math.abs(edad - redondeada) < 1e-9) {
            return String.format(Locale.US, "%.0f", redondeada);
        }
        return String.format(Locale.US, "%.4f", edad);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Ejercicio resuelto N.° 4: Edades familiares ===");
            System.out.print("Ingrese la edad de Juan: ");

            if (!scanner.hasNextLine()) {
                System.out.println("Error: no se recibió ninguna entrada.");
                return;
            }

            String entrada = scanner.nextLine();
            double edadJuan = parsearEdad(entrada);
            EdadesFamiliares edades = new EdadesFamiliares(edadJuan);

            System.out.println("\nResultados:");
            System.out.println("Edad de Juan:    " + formatearEdad(edades.getEdadJuan()));
            System.out.println("Edad de Alberto: " + formatearEdad(edades.calcularEdadAlberto()));
            System.out.println("Edad de Ana:     " + formatearEdad(edades.calcularEdadAna()));
            System.out.println("Edad de la madre:" + " " + formatearEdad(edades.calcularEdadMadre()));
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
