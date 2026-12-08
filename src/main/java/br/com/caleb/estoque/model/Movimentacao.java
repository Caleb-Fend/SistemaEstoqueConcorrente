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
