import java.util.Scanner;

public class Menu {

    public static void exibirMenu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Conversor de Moedas");
        System.out.println("Esconha uma opção: ");
        System.out.println("1 -> Dólar para Real");
        System.out.println("2 -> Real para Dólar");
        System.out.println("3 -> Euro para Real");
        System.out.println("4 -> Real para Euro");
        System.out.println("5 -> Libra para Real");
        System.out.println("6 -> Real para Libra");
        System.out.println("0 -> Sair");
        System.out.println("Opção: ");

        int opcao = scanner.nextInt();

        if (opcao == 0) {
            System.out.println("Programa encerrado!");
            return;
        }

        System.out.println("Digite o valor que deseja converter: ");
        double valor = scanner.nextDouble();

        Conversor.realizarConversao(opcao,valor);


    }
}
