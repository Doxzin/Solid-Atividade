package Livraria.model;

import java.time.LocalDate;

public class Pedido {
    private String id;
    private Cliente cliente;
    private Livro livro;
    private int quantidade;
    private LocalDate dataPedido;
    private double valorTotal;

    public Pedido(String id, Cliente cliente, Livro livro, int quantidade) {
        this.id = id;
        this.cliente = cliente;
        this.livro = livro;
        this.quantidade = quantidade;
        this.dataPedido = LocalDate.now();
        this.valorTotal = livro.getPreco() * quantidade;
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Livro getLivro() {
        return livro;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
