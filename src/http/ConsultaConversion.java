package http;

import com.google.gson.Gson;
import modelos.MonedApi;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaConversion {

    public MonedApi buscaConversion (String monedaPrincipal, String monedaConvertir){
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/YOUR-API-KEY/pair/"+
                monedaPrincipal+"/"+monedaConvertir+"/");

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), MonedApi.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error al consultar la API: " + e.getMessage(), e);

        }
    }
}
