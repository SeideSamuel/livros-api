package com.seidesamuel.livros_api.controller;


import com.seidesamuel.livros_api.LivroRepository;
import com.seidesamuel.livros_api.model.Livro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository livroRepository;

    public LivroController (LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    @GetMapping
    public List<Livro> listarLivros() {
       return livroRepository.findAll();
    }

    @PostMapping
    public Livro adicionarLivro(@RequestBody Livro livro) {
        return livroRepository.save(livro);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Livro> buscarLivro(@PathVariable Long id) {

        Optional<Livro> resultado = livroRepository.findById(id);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());
        }
        return  ResponseEntity.notFound().build();
    }

    @PutMapping ("/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable Long id, @RequestBody Livro livro) {

        Optional<Livro> resultado = livroRepository.findById(id);

        if(resultado.isPresent()) {

            Livro livroExistente =  resultado.get();

            livroExistente.setTitulo(livro.getTitulo());
            livroExistente.setAutor(livro.getAutor());
            livroExistente.setAno(livro.getAno());

            livroRepository.save(livroExistente);

            return ResponseEntity.ok(livroExistente);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> removerLivro(@PathVariable Long id) {

        if(livroRepository.existsById(id)) {
            livroRepository.deleteById(id);

            return ResponseEntity.noContent().build();
        }
            return ResponseEntity.notFound().build();
    }
}
