package Livraria.service;

import Livraria.model.Cliente;
import Livraria.model.Livro;
import Livraria.model.Pedido;

public interface PedidoService {
    Pedido criarPedido(Cliente cliente, Livro livro, int quantidade);
}