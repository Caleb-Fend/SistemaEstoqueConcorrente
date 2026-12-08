/**
 * Representa uma tarefa de venda que pode ser executada
 * por uma Thread independente.
 *
 * Implementa a interface Runnable e recebe o identificador
 * do produto, a quantidade solicitada e a identificação
 * do usuário responsável pela operação.
 *
 * No método run(), executa a tentativa de venda por meio
 * da classe MovimentacaoService e apresenta o resultado
 * da operação no console.
 *
 * Permite simular vendas simultâneas para demonstrar
 * o funcionamento da concorrência no sistema.
 */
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
            System.out.println("[Thread " + usuario + "] Iniciando operação de venda.");

            System.out.println("[Thread " + usuario + "] Tentando vender "
                    + quantidade + " unidades do produto " + produtoId + ".");

            boolean sucesso = service.registrarVenda(
                    produtoId, quantidade
            );

            if (sucesso) {
                System.out.println("[Thread " + usuario + "] Venda realizada com sucesso!");
            } else {
                System.out.println("[Thread " + usuario
                        + "] Venda recusada: estoque insuficiente ou produto inexistente.");
            }

        } catch (Exception e) {
            System.out.println("[Thread " + usuario
                    + "] Erro na operação: " + e.getMessage());
        }
    }
}
