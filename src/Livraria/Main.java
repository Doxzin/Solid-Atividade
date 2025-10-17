package Livraria;

import Livraria.model.*;
import Livraria.service.*;

public class Main {
    public static void main(String[] args) {
        EstoqueService e = new EstoqueServiceImpl();
        PedidoService p = new PedidoServiceImpl(e);

        Livro l1 = new Livro("1", "O Senhor dos Anéis", "J.R.R. Tolkien", 50, 10);
        Livro l2 = new Livro("2", "Harry Potter e a Pedra Filosofal", "J.K. Rowling", 35, 5);
        Cliente c1 = new Cliente("C1", "Ana Silva", "ana.silva@email.com");
        Cliente c2 = new Cliente("C2", "Bruno Costa", "bruno.costa@email.com");

        System.out.println("--- Simulação de Pedidos ---");

        simularPedido(p, c1, l1, 2);
        simularPedido(p, c2, l2, 6);
        simularPedido(p, c1, l1, 9);
        simularPedido(p, c1, l1, 1);

        System.out.println("\nAdicionando 5 unidades ao estoque de " + l1.getTitulo());
        e.adicionarEstoque(l1, 5);
        System.out.println("Estoque atual: " + l1.getEstoque());

        simularPedido(p, c1, l1, 1);
    }

    static void simularPedido(PedidoService p, Cliente c, Livro l, int qtd) {
        System.out.println("\nTentando criar pedido para " + c.getNome() + " (Livro: " + l.getTitulo() + ", Qtd: " + qtd + ")");
        Pedido ped = p.criarPedido(c, l, qtd);
        if (ped != null) {
            System.out.println("Pedido criado. Total: R$" + ped.getValorTotal());
            System.out.println("Estoque atual: " + l.getEstoque());
        }
    }
}
