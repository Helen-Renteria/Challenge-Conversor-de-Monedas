package lad.com.alura.conversormoneda;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Cliente HTTP para consultar la API de ExchangeRate.
 */
public class ConsultaApiMoneda {

//se agrega la api_key
    private static final String API_KEY = "tu_api_key_aqui";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    /**
     * Obtiene la tasa de conversión y el resultado entre dos monedas.
     *
     * @param monedaOrigen  Código de la moneda origen (ej: "USD")
     * @param monedaDestino Código de la moneda destino (ej: "BRL")
     * @param cantidad      Monto a convertir
     * @return ConversionResult con los datos de la conversión
     */
    public ConversionResult obtenerConversion(String monedaOrigen, String monedaDestino, double cantidad)
            throws IOException, InterruptedException {

        String url = BASE_URL + API_KEY + "/pair/" + monedaOrigen + "/" + monedaDestino + "/" + cantidad;

        HttpClient cliente = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());

        if (respuesta.statusCode() != 200) {
            throw new RuntimeException("Error al consultar la API. Código HTTP: " + respuesta.statusCode());
        }

        Gson gson = new Gson();
        ConversionResult resultado = gson.fromJson(respuesta.body(), ConversionResult.class);

        if (!resultado.result().equals("success")) {
            throw new RuntimeException("La API respondió con error. Verifica tu API key.");
        }

        return resultado;
    }
}
