package api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaAPI {

    private static final String API_KEY = "af357180cf3a0e071ff45647";

    public String obtenerDatos() {

        URI direccion = URI.create(
                "https://v6.exchangerate-api.com/v6/"
                        + API_KEY +
                        "/latest/USD");

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .GET()
                .build();

        try {

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();

        } catch (IOException | InterruptedException e) {

            throw new RuntimeException("Error al consultar la API: " + e.getMessage());

        }
    }
}