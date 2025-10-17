package Livraria.service;

import Livraria.model.Cliente;
import Livraria.model.Livro;
import Livraria.model.Pedido;

public class PedidoServiceImpl implements PedidoService {

    private final EstoqueService estoqueService;

    public PedidoServiceImpl(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @Override
    public Pedido criarPedido(Cliente cliente, Livro livro, int quantidade) {
        if (estoqueService.verificarDisponibilidade(livro, quantidade)) {
            estoqueService.baixarEstoque(livro, quantidade);
            System.out.println("Pedido criado para o cliente " + cliente.getNome() +
                    " do livro " + livro.getTitulo() +
                    " (Quantidade: " + quantidade + ")");
            return new Pedido("PED-" + System.nanoTime(), cliente, livro, quantidade);
        } else {
            System.out.println("Não foi possível criar o pedido. Estoque insuficiente para o livro: " + livro.getTitulo());
            return null;
        }
    }
}
