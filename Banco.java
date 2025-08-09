public class Banco {
    private String nome;
    private double juros;

    public Banco(String nome, double juros) {
        this.nome = nome;
        this.juros = juros;
    }

    public String getNome() {
        return nome;
    }

    public double getJuros() {
        return juros;
    }

    public void exibirInfo() {
        System.out.printf("%s - %.2f%% ao mês\n", nome, juros);
    }
}
