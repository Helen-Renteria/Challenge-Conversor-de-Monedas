package lad.com.alura.conversormoneda;

/**
 * Representa la respuesta de la API ExchangeRate.
 */
public record ConversionResult(
        String result,
        String base_code,
        String target_code,
        double conversion_rate,
        double conversion_result
) {}
