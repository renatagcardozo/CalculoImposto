import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option;

        while (true) {
            System.out.println("1. Alimentação");
            System.out.println("2. Saúde e Bem Estar");
            System.out.println("3. Vestuário");
            System.out.println("4. Cultura");
            System.out.print("Escolha uma opção: ");

            option = sc.nextInt();

            if (option >= 1 && option <= 4) {
                break;
            }

            System.out.println("Opção inválida. Tente novamente.");
        }

        System.out.print("Digite o valor do produto: ");
        float preco = sc.nextFloat();

        Imposto produto = null;

        if (option == 1) {
            produto = new Alimentacao(preco);
        } else if (option == 2) {
            produto = new SaudeBemEstar(preco);
        } else if (option == 3) {
            produto = new Vestuario(preco);
        } else if (option == 4) {
            produto = new Cultura(preco);
        }

        if (produto != null) {
            float imposto = produto.calcularImposto();
            System.out.println("O valor do imposto é: " + imposto);
        }

        sc.close();
    }
}
