import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ApiClient {
    private static final String API_KEY = "Digite sua chave";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public String buscaCotacao (String moedaBase) throws IOException{
        String endpoint = BASE_URL + API_KEY + "/latest/" + moedaBase;
        URL url = new URL(endpoint);
        HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
        conexao.setRequestMethod("GET");
        conexao.connect();

        int status = conexao.getResponseCode();

        if (status != 200) {
            throw new RuntimeException("Erro na requisição: código" + status);

        }

        Scanner scanner = new Scanner((url.openStream()));
        StringBuilder resposta = new StringBuilder();

        while (scanner.hasNext()) {
            resposta.append(scanner.nextLine());
        }

        scanner.close();
        return resposta.toString();

    }
}
