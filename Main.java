public class Main {
    public static void main(String[] args) {
        CartaoCredito cartaoDoCliente = new CartaoCredito("8765-4321", "Eu da Silva", 5000.00, "333");
        ProcessadorPagamento processador = new ProcessadorPagamento(cartaoDoCliente);

        processador.executarVenda(2000.00);
        System.out.println("Limite atual de: R$ " + cartaoDoCliente.getLimiteDisponivel());

        processador.executarVenda(4000.00);
        System.out.println("Limite após tentativa negada: R$ " + cartaoDoCliente.getLimiteDisponivel());

        processador.estornarVenda(2000.00);
        System.out.println("Limite após o estorno: R$ " +  cartaoDoCliente.getLimiteDisponivel());

    }
}