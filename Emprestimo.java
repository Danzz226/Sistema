public class Emprestimo {
    private Usuario usuario;
    private Banco banco;
    private double valor;
    private int prazoMeses;
    private double valorTotal;

    public Emprestimo(Usuario usuario, Banco banco, double valor, int prazoMeses) {
        this.usuario = usuario;
        this.banco = banco;
        this.valor = valor;
        this.prazoMeses = prazoMeses;
        this.valorTotal = calcularValorTotal();
    }

    // Calcula o valor total sem atraso (juros simples)
    private double calcularValorTotal() {
        return valor + (valor * banco.getJuros() / 100 * prazoMeses);
    }

    public void exibirResumo() {
        System.out.println("\n=== Resumo do Empréstimo ===");
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Banco: " + banco.getNome());
        System.out.printf("Valor solicitado: R$ %.2f\n", valor);
        System.out.println("Prazo (meses): " + prazoMeses);
        System.out.printf("Valor total a pagar: R$ %.2f\n", valorTotal);
    }

    // Multa fixa de 2% sobre o valor total (em atraso)
    public double calcularMulta() {
        return valorTotal * 0.02;
    }

    // Juros de mora: 0,1% ao dia sobre o valor total
    public double calcularJurosMora(int diasAtraso) {
        return valorTotal * 0.001 * diasAtraso;
    }

    // Valor total com multa e juros de mora
    public double calcularValorComAtraso(int diasAtraso) {
        return valorTotal + calcularMulta() + calcularJurosMora(diasAtraso);
    }

    // Getters (se precisar)
    public Usuario getUsuario() {
        return usuario;
    }

    public Banco getBanco() {
        return banco;
    }

    public double getValor() {
        return valor;
    }

    public int getPrazoMeses() {
        return prazoMeses;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
