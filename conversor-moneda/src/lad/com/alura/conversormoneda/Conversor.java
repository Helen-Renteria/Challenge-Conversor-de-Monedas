package lad.com.alura.conversormoneda;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que gestiona el menú interactivo y la lógica de conversión.
 */
public class Conversor {

    private static final ConsultaApiMoneda api = new ConsultaApiMoneda();
    private static final List<HistorialConversion> historial = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Muestra el menú principal y gestiona la elección del usuario.
     */
    public static void eleccionUserMenu() throws IOException, InterruptedException {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();

            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> realizarConversion("USD", "ARS");
                case 2 -> realizarConversion("ARS", "USD");
                case 3 -> realizarConversion("USD", "BRL");
                case 4 -> realizarConversion("BRL", "USD");
                case 5 -> realizarConversion("USD", "COP");
                case 6 -> realizarConversion("COP", "USD");
                case 7 -> realizarConversion("USD", "CLP");
                case 8 -> realizarConversion("CLP", "USD");
                case 9 -> realizarConversion("USD", "BOB");
                case 10 -> realizarConversion("BOB", "USD");
                case 11 -> mostrarHistorial();
                case 0 -> System.out.println("\n ¡Gracias por usar el Conversor de Moneda! Hasta pronto.");
                default -> System.out.println("⚠ Opción no válida. Elija entre 0 y 11.");
            }
        }

        scanner.close();
    }

    /**
     * Muestra el menú de opciones en consola.
     */
    private static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("   Sea bienvenido/a al Conversor de Moneda   ");
        System.out.println("========================================");
        System.out.println(" 1)  Dólar            => Peso Argentino");
        System.out.println(" 2)  Peso Argentino   => Dólar");
        System.out.println(" 3)  Dólar            => Real Brasileño");
        System.out.println(" 4)  Real Brasileño   => Dólar");
        System.out.println(" 5) Dólar            => Peso Colombiano");
        System.out.println(" 6)  Peso Colombiano  => Dólar");
        System.out.println(" 7)  Dólar            => Peso Chileno");
        System.out.println(" 8)  Peso Chileno     => Dólar");
        System.out.println(" 9)  Dólar            => Boliviano");
        System.out.println("10)  Boliviano        => Dólar");
        System.out.println("----------------------------------------");
        System.out.println("11) Ver historial de conversiones");
        System.out.println(" 0)  Salir");
        System.out.println("========================================");
        System.out.print("Elija una opción válida: ");
    }

    /**
     * Solicita la cantidad al usuario y realiza la conversión.
     */
    private static void realizarConversion(String origen, String destino)
            throws IOException, InterruptedException {

        System.out.printf("%nIngrese el monto en %s a convertir: ", origen);
        double cantidad;

        try {
            cantidad = Double.parseDouble(scanner.nextLine().trim());
            if (cantidad <= 0) {
                System.out.println("El monto debe ser un número positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println(" Valor inválido. Ingrese un número (ej: 150.50).");
            return;
        }

        try {
            System.out.println(" Consultando tasa de cambio...");
            ConversionResult resultado = api.obtenerConversion(origen, destino, cantidad);

            System.out.printf("%n %.2f %s = %.2f %s%n",
                    cantidad, origen,
                    resultado.conversion_result(), destino);
            System.out.printf("   (Tasa de cambio: 1 %s = %.4f %s)%n",
                    origen, resultado.conversion_rate(), destino);

            // Guardar en historial
            historial.add(new HistorialConversion(
                    origen, destino, cantidad,
                    resultado.conversion_result(),
                    resultado.conversion_rate(),
                    LocalDateTime.now()
            ));

        } catch (RuntimeException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    /**
     * Muestra el historial de conversiones realizadas.
     */
    private static void mostrarHistorial() {
        System.out.println("\n HISTORIAL DE CONVERSIONES");
        System.out.println("----------------------------------------");

        if (historial.isEmpty()) {
            System.out.println("Aún no has realizado ninguna conversión.");
        } else {
            historial.forEach(System.out::println);
        }

        System.out.println("----------------------------------------");
        System.out.println("Total de conversiones: " + historial.size());
    }
}
