package com.seidesamuel.livros_api.service;

import com.seidesamuel.livros_api.exceptions.LivroInvalidoException;
import com.seidesamuel.livros_api.exceptions.LivroJaExisteException;
import com.seidesamuel.livros_api.exceptions.LivroNaoEncontradoException;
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
        throw new LivroNaoEncontradoException("Livro não encontrado.");
    }

    public Livro adicionarLivro(Livro livro) {

        if (livro.getTitulo().isBlank()) {
            throw new LivroInvalidoException("Título não pode ser vazio.");
        }

        if (livro.getAutor().isBlank()) {
            throw new LivroInvalidoException("Autor não pode ser vazio");
        }

        if (livro.getAno() < 1450) {
            throw new LivroInvalidoException("Ano menor do que permtido.");
        }

        if(livroRepository.existsByTitulo(livro.getTitulo())) {
            throw new LivroJaExisteException("Livro já cadastrado.");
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

        throw new LivroNaoEncontradoException("Livro não encontrado.");
    }


    public void removerLivro(Long id) {

        if(livroRepository.existsById(id)) {

            livroRepository.deleteById(id);
            return;
        }
        throw new LivroNaoEncontradoException("Livro não encontrado");
    }
}