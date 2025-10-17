package Livraria.service;

import Livraria.model.Livro;

public interface EstoqueService {
    boolean verificarDisponibilidade(Livro livro, int quantidade);
    void baixarEstoque(Livro livro, int quantidade);
    void adicionarEstoque(Livro livro, int quantidade);
}
