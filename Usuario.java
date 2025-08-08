package Sistema_em_Java;

public class Usuario {
    String nome;
    int idade;
    long cpf;

    public Usuario(String nome, int idade, long cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }

    public void exibirInformacoes() {
        System.out.println("\n=== Sistema de cadastro ===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("CPF: " + cpf);
    }
}
