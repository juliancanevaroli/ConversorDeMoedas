import com.google.gson.Gson;

public class Conversor {
    public static void realizarConversao(int opcao, double valor) {
        String moedaDeOrigem = "";
        String moedaDeDestino = "";

        switch (opcao) {
            case 1:
                moedaDeOrigem = "USD";
                moedaDeDestino = "BRL";
                break;

            case 2:
                moedaDeOrigem = "BRL";
                moedaDeDestino = "USD";
                break;

            case 3:
                moedaDeOrigem = "EUR";
                moedaDeDestino = "BRL";
                break;

            case 4:
                moedaDeOrigem ="BRL";
                moedaDeDestino = "EUR";
                break;

            case 5:
                moedaDeOrigem = "GBP";
                moedaDeDestino = "BRL";
                break;

            case 6:
                moedaDeOrigem = "BRL";
                moedaDeDestino = "GBP";
                break;
            default:
                System.out.println("Opção inválida!");
                return;

        }

        try {
            ApiClient api = new ApiClient();
            String json = api.buscaCotacao(moedaDeOrigem);

            Gson gson = new Gson();
            Cotacao cotacao = gson.fromJson(json, Cotacao.class);

            if (!cotacao.getResult().equals("success")){
                System.out.println("Erro ao obter cotação da API");
                return;
            }

            Double taxa = cotacao.getConversion_rates().get(moedaDeDestino);
            if (taxa == null) {
                System.out.println("Moeda de destino não encontrada");
                return;
            }

            double valorConvertido = valor * taxa;

            System.out.printf("Resultado: %.2f %s = %.2f %s%n", valor, moedaDeOrigem, valorConvertido, moedaDeDestino);


        }  catch (Exception e) {
        System.out.println("Erro ao buscar cotação: " + e.getMessage());
    }



    }
}