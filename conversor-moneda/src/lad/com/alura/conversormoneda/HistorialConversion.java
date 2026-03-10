package lad.com.alura.conversormoneda;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Registro de una conversión realizada, con marca de tiempo.
 */
public record HistorialConversion(
        String monedaOrigen,
        String monedaDestino,
        double cantidad,
        double resultado,
        double tasa,
        LocalDateTime fechaHora
) {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public String toString() {
        return String.format("[%s] %.2f %s → %.2f %s (tasa: %.4f)",
                fechaHora.format(FORMATTER),
                cantidad, monedaOrigen,
                resultado, monedaDestino,
                tasa);
    }
}
