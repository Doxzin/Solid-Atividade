package Livraria.service;

import Livraria.model.Livro;

public class EstoqueServiceImpl implements EstoqueService {

    @Override
    public boolean verificarDisponibilidade(Livro livro, int quantidade) {
        return livro.getEstoque() >= quantidade;
    }

    @Override
    public void baixarEstoque(Livro livro, int quantidade) {
        if (verificarDisponibilidade(livro, quantidade)) {
            livro.setEstoque(livro.getEstoque() - quantidade);
            System.out.println("Estoque de " + livro.getTitulo() + " baixado em " + quantidade + " unidades.");
        } else {
            System.out.println("Estoque insuficiente para o livro: " + livro.getTitulo());
        }
    }

    @Override
    public void adicionarEstoque(Livro livro, int quantidade) {
        livro.setEstoque(livro.getEstoque() + quantidade);
        System.out.println("Estoque de " + livro.getTitulo() + " adicionado em " + quantidade + " unidades.");
    }
}
