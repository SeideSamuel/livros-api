package com.seidesamuel.livros_api.service;

import com.seidesamuel.livros_api.model.Livro;
import com.seidesamuel.livros_api.repository.LivroRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro buscarPorId(Long id) {

        Optional<Livro> resultado = livroRepository.findById(id);

        if(resultado.isPresent()) {
            return resultado.get();
        }
        return null;
    }

    public Livro adicionarLivro(Livro livro) {

        if (livro.getTitulo().isBlank()) {
            return null;
        }

        if (livro.getAutor().isBlank()) {
            return null;
        }

        if (livro.getAno() < 1450) {
            return null;
        }

        if(livroRepository.existsByTitulo(livro.getTitulo())) {
            return null;
        }

        return livroRepository.save(livro);
    }

    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    public Livro atualizarLivro (Long id, Livro livro) {

        Optional<Livro> resultado = livroRepository.findById(id);

        if(resultado.isPresent()) {

            Livro livroExistente =  resultado.get();

            livroExistente.setTitulo(livro.getTitulo());
            livroExistente.setAutor(livro.getAutor());
            livroExistente.setAno(livro.getAno());

            return livroRepository.save(livroExistente);
        }

        return null;
    }


    public boolean removerLivro(Long id) {

        if(livroRepository.existsById(id)) {
            livroRepository.deleteById(id);

            return true;
        }
        return false;
    }
}