package Sistema_em_Java;

import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do usuário: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a idade do usuário: ");
        int idade = scanner.nextInt();

        System.out.print("Digite o CPF do usuário: ");
        long cpf = scanner.nextLong();

        Usuario usuario = new Usuario(nome, idade, cpf);
        usuario.exibirInformacoes();

        String[] bancos = { "Nubank", "Caixa Econômica", "Banco do Brasil", "Bradesco", "Itaú", "Santander", "C6 Bank",
                "PicPay" };

        double[] juros = { 5.91, 6.29, 6.50, 8.77, 9.49, 9.99, 7.00, 8.00 };

        int opcao = 0;
        while (opcao != 4) {
            System.out.println("\n=== Sistema de Empréstimo Bancário ===");
            System.out.println("1 - Pedir empréstimo");
            System.out.println("2 - Analisar juros");
            System.out.println("3 - Verificar empréstimos");
            System.out.println("4 - Fechar programa");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu: Pedir Empréstimo");
                    break;
                case 2:
                    System.out.println("Você escolheu: Analisar Juros");
                    System.out.println("=== Analisar as taxas ===");

                    for (int i = 0; i < bancos.length; i++) {
                        System.out.printf("%s - %.2f%% ao mês\n", bancos[i], juros[i]);
                    }

                    double menorJuros = juros[0];
                    String bancoMenorJuro = bancos[0];

                    for (int i = 1; i < juros.length; i++) {
                        if (juros[i] < menorJuros) {
                            menorJuros = juros[i];
                            bancoMenorJuro = bancos[i];
                        }
                    }

                    System.out.printf("\nMenor taxa: %s - %.2f%% ao mês\n", bancoMenorJuro, menorJuros);
                    break;

                case 3:
                    System.out.println("Você escolheu: Verificar Empréstimos");
                    break;
                case 4:
                    System.out.println("Fechando o programa... Obrigado por utilizar nosso sistema!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
