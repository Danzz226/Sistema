public class Usuario {
    //  Atributos protegidos pois estão em metodo privado
    private String nome;
    private int idade;
    private String cpf;

    // construtor para inicializar os atributos
    public Usuario(String nome, int idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }

    // metodo para exibir informações
    public void exibirInformacoes() {
        System.out.println("\n=== Sistema de cadastro ===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("CPF: " + cpf);
    }

    // (pegar valores)
    public String getNome() {
        return nome;
    }
    public int getIdade() {
        return idade;
    }
    public String getCpf() {
        return cpf;
    }

    // (alterar valores)
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setIdade(int idade) {
        if (idade >= 0) { //  evitar idade negativa
            this.idade = idade;
        }
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
