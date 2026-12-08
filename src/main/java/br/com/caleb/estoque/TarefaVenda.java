package br.com.caleb.estoque;

import br.com.caleb.estoque.service.MovimentacaoService;

public class TarefaVenda implements Runnable {

    private final int produtoId;
    private final int quantidade;
    private final String usuario;

    public TarefaVenda(int produtoId, int quantidade, String usuario) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.usuario = usuario;
    }

    @Override
    public void run() {

        MovimentacaoService service = new MovimentacaoService();

        try {
            System.out.println(usuario + " tentando vender "
                    + quantidade + " unidades.");

            boolean sucesso = service.registrarVenda(
                    produtoId, quantidade
            );

            if (sucesso) {
                System.out.println(usuario + ": venda realizada!");
            } else {
                System.out.println(usuario + ": venda recusada. Estoque insuficiente ou produto inexistente.");
            }

        } catch (Exception e) {
            System.out.println(usuario + ": erro na operação: "
                    + e.getMessage());
        }
    }
}
