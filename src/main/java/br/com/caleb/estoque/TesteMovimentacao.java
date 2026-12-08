package br.com.caleb.estoque;

import br.com.caleb.estoque.service.MovimentacaoService;

public class TesteMovimentacao {

    public static void main(String[] args) {

        MovimentacaoService service = new MovimentacaoService();

        try {

            boolean entrada = service.registrarEntrada(1, 10);

            if (entrada) {
                System.out.println("Entrada registrada com sucesso!");
            } else {
                System.out.println("Produto não encontrado.");
            }

            boolean venda = service.registrarVenda(1, 3);

            if (venda) {
                System.out.println("Venda registrada com sucesso!");
            } else {
                System.out.println("Estoque insuficiente ou produto não encontrado.");
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
