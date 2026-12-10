package com.lucasmelo.api_estoque.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lucasmelo.api_estoque.model.Produto;
import com.lucasmelo.api_estoque.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto darEntrada(Long id, int quantidade) {
        validarQuantidade(quantidade);
        Produto produto = buscarOuFalhar(id);
        produto.setQuantidade(produto.getQuantidade() + quantidade);
        return repository.save(produto);
    }

    public Produto darSaida(Long id, int quantidade) {
        validarQuantidade(quantidade);
        Produto produto = buscarOuFalhar(id);
        if (quantidade > produto.getQuantidade()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estoque insuficiente");
        }
        produto.setQuantidade(produto.getQuantidade() - quantidade);
        return repository.save(produto);
    }

    private void validarQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A quantidade deve ser maior que zero");
        }
    }

    private Produto buscarOuFalhar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }
}