public class ProcessadorPagamento {
    private CartaoCredito cartao;

    public ProcessadorPagamento(CartaoCredito cartao) {
        this.cartao = cartao;
    }

    public void executarVenda(double valor) {
        if (valor <= cartao.getLimiteDisponivel()) {
            double novoLimite = cartao.getLimiteDisponivel() - valor;
            cartao.alterarLimite(novoLimite);
            System.out.println("Venda de R$ " + valor + " realizada com sucesso para: " + cartao.getTitular());
        } else {
            System.out.println("Transação negada: Limite insuficiente. ");
        }
    }

    public void estornarVenda(double valor) {
        double novoLimite = cartao.getLimiteDisponivel() + valor;
        cartao.alterarLimite(novoLimite);
        System.out.println("Estorno de R$ " + valor + " realizado.");
    }
}

