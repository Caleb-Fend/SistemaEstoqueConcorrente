/**
 * Representa uma movimentação realizada no estoque.
 *
 * Armazena informações sobre o produto movimentado,
 * tipo de operação (ENTRADA ou VENDA), quantidade,
 * identificador e data da movimentação.
 *
 * É utilizada para representar os registros do histórico de estoque.
 */
package br.com.caleb.estoque.model;

import java.time.LocalDateTime;

public class Movimentacao {

    private int id;
    private int produtoId;
    private String nomeProduto;
    private String tipo;
    private int quantidade;
    private LocalDateTime dataMovimentacao;

    public Movimentacao(int id, int produtoId, String nomeProduto,
                        String tipo, int quantidade,
                        LocalDateTime dataMovimentacao) {

        this.id = id;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.dataMovimentacao = dataMovimentacao;
    }

    public int getId() {
        return id;
    }

    public int getProdutoId() {
        return produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getTipo() {
        return tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Produto: " + nomeProduto +
                " | Tipo: " + tipo +
                " | Quantidade: " + quantidade +
                " | Data: " + dataMovimentacao;
    }
}
