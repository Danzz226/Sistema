import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Cadastro do usuário: pedimos nome, idade e CPF
        System.out.print("Digite o nome do usuário: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a idade do usuário: ");
        int idade = scanner.nextInt();
        scanner.nextLine(); // limpar o buffer do teclado para próxima leitura de texto

        System.out.print("Digite o CPF do usuário: ");
        String cpf = scanner.nextLine();

        // Criamos um objeto Usuario com os dados fornecidos
        Usuario usuario = new Usuario(nome, idade, cpf);
        usuario.exibirInformacoes();

        // Criamos uma lista para armazenar os bancos disponíveis
        List<Banco> bancos = new ArrayList<>();
        bancos.add(new Banco("Nubank", 5.91));
        bancos.add(new Banco("Caixa Econômica", 6.29));
        bancos.add(new Banco("Banco do Brasil", 6.50));
        bancos.add(new Banco("Bradesco", 8.77));
        bancos.add(new Banco("Itaú", 9.49));
        bancos.add(new Banco("Santander", 9.99));
        bancos.add(new Banco("C6 Bank", 7.00));
        bancos.add(new Banco("PicPay", 8.00));

        // Variável para guardar o empréstimo atual do usuário (se houver)
        Emprestimo emprestimoAtivo = null;

        int opcao = 0;
        while (opcao != 4 && opcao != 5) {
            // Exibe o menu para o usuário escolher o que deseja fazer
            System.out.println("\n=== Sistema de Empréstimo Bancário ===");
            System.out.println("1 - Pedir empréstimo");
            System.out.println("2 - Analisar juros");
            System.out.println("3 - Verificar empréstimos");
            System.out.println("5 - Pagar empréstimo");
            System.out.println("4 - Fechar programa");

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    // Opção para pedir um empréstimo
                    System.out.println("Você escolheu: Pedir Empréstimo");
                    System.out.println("Escolha o banco:");

                    // Mostrar a lista de bancos numerada para o usuário escolher
                    for (int i = 0; i < bancos.size(); i++) {
                        Banco b = bancos.get(i);
                        System.out.printf("%d - %s (%.2f%% ao mês)\n", i + 1, b.getNome(), b.getJuros());
                    }

                    // Ler a escolha do banco
                    System.out.print("Digite o número do banco: ");
                    int bancoEscolhido = scanner.nextInt();

                    // Verificar se a escolha é válida
                    if (bancoEscolhido < 1 || bancoEscolhido > bancos.size()) {
                        System.out.println("Banco inválido.");
                        break; // volta para o menu principal
                    }

                    // Pega o banco escolhido pelo usuário
                    Banco banco = bancos.get(bancoEscolhido - 1);

                    // Pergunta o valor que o usuário quer pegar de empréstimo
                    System.out.print("Digite o valor do empréstimo: ");
                    double valor = scanner.nextDouble();

                    // Pergunta o prazo para pagar em meses
                    System.out.print("Digite o prazo em meses: ");
                    int prazo = scanner.nextInt();

                    // Cria o empréstimo com os dados informados
                    emprestimoAtivo = new Emprestimo(usuario, banco, valor, prazo);

                    // Mostra um resumo do empréstimo para o usuário
                    emprestimoAtivo.exibirResumo();
                    break;

                case 2:
                    // Opção para analisar as taxas de juros dos bancos
                    System.out.println("Você escolheu: Analisar Juros");
                    System.out.println("=== Analisar as taxas ===");

                    // Começa assumindo que o primeiro banco tem o menor juros
                    Banco bancoMenorJuro = bancos.get(0);

                    // Percorre a lista para mostrar todas as taxas e encontrar a menor
                    for (Banco b : bancos) {
                        b.exibirInfo(); // mostra nome e juros do banco
                        if (b.getJuros() < bancoMenorJuro.getJuros()) {
                            bancoMenorJuro = b; // atualiza o banco com menor taxa
                        }
                    }

                    // Mostra qual banco tem a menor taxa de juros
                    System.out.printf("\nMenor taxa: %s - %.2f%% ao mês\n", bancoMenorJuro.getNome(),
                            bancoMenorJuro.getJuros());
                    break;

                case 3:
                    System.out.println("Você escolheu: Verificar Empréstimos");
                    if (emprestimoAtivo == null) {
                        System.out.println("Você não possui empréstimos ativos.");
                    } else {
                        emprestimoAtivo.exibirResumo();

                        System.out.print("Está em atraso? (s/n): ");
                        String atraso = scanner.next();

                        if (atraso.equalsIgnoreCase("s")) {
                            System.out.print("Quantos dias de atraso? ");
                            int dias = scanner.nextInt();

                            double valorComAtraso = emprestimoAtivo.calcularValorComAtraso(dias);
                            System.out.printf("Valor total a pagar com atraso (%d dias): R$ %.2f\n", dias,
                                    valorComAtraso);
                        }
                    }
                    break;

                case 4:
                    // Opção para sair do programa
                    System.out.println("Fechando o programa... Obrigado por utilizar nosso sistema!");
                    break;

                case 5:
                    System.out.println("Você escolheu: Pagar Empréstimo");
                    if (emprestimoAtivo == null) {
                        System.out.println("Você não possui empréstimos para pagar.");
                    } else {
                        System.out.print("Está pagando em dia? (s/n): ");
                        String pagandoEmDia = scanner.next();

                        double valorAPagar;
                        if (pagandoEmDia.equalsIgnoreCase("s")) {
                            valorAPagar = emprestimoAtivo.getValorTotal();
                        } else {
                            System.out.print("Quantos dias de atraso? ");
                            int dias = scanner.nextInt();
                            valorAPagar = emprestimoAtivo.calcularValorComAtraso(dias);
                        }

                        System.out.printf("O valor a pagar é R$ %.2f\n", valorAPagar);
                        System.out.print("Confirmar pagamento? (s/n): ");
                        String confirmar = scanner.next();

                        if (confirmar.equalsIgnoreCase("s")) {
                            emprestimoAtivo = null;
                            System.out.println("Pagamento realizado com sucesso! Empréstimo quitado.");
                        } else {
                            System.out.println("Pagamento cancelado.");
                        }
                    }
                    break;

                default:
                    // Caso o usuário digite uma opção inválida
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
