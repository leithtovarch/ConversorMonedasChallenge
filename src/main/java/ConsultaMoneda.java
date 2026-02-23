import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda {
    public Moneda buscarMoneda(String monedaBase, String monedaTarget, double cantidad) {
        // Ingresa aquí tu clave de la API de ExchangeRate
        String apiKey = "52a852b8a1465b98be26524f";
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" +
                monedaBase + "/" + monedaTarget + "/" + cantidad);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // Usamos Gson para transformar el JSON de respuesta en nuestro Record "Moneda"
            return new Gson().fromJson(response.body(), Moneda.class);

        } catch (Exception e) {
            throw new RuntimeException("Ocurrió un error al realizar la conversión: " + e.getMessage());
        }
    }
}
