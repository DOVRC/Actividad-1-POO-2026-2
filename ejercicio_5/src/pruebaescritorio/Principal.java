package pruebaescritorio;

import java.util.Locale;

/**
 * Punto de entrada por consola para el ejercicio resuelto N.° 5 (Prueba de escritorio).
 */
public class Principal {

    public static void main(String[] args) {
        PruebaEscritorio prueba = new PruebaEscritorio();

        System.out.println("=== Ejercicio resuelto N.° 5: Prueba de escritorio ===");
        System.out.print(prueba.ejecutarConSeguimiento());
        System.out.printf(Locale.US, "%nEL VALOR DE LA SUMA ES: %.1f%n", prueba.getSuma());
    }
}
