package com.seidesamuel.livros_api.controller;


import com.seidesamuel.livros_api.model.Livro;
import com.seidesamuel.livros_api.service.LivroService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {

        this.livroService = livroService;
    }


    @GetMapping
    public List<Livro> listarLivros() {

        return livroService.listarLivros();
    }

    @PostMapping
    public ResponseEntity<Livro> adicionarLivro(@RequestBody Livro livro) {

        Livro novoLivro = livroService.adicionarLivro(livro);

        if (novoLivro != null) {
            return ResponseEntity.ok(novoLivro);
        }
            return ResponseEntity.badRequest().build();
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Livro> buscarLivro(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);

        if(livro != null) {
            return ResponseEntity.ok(livro);
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping ("/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable Long id, @RequestBody Livro livro) {

        Livro livroAtualizado = livroService.atualizarLivro(id, livro);

        if(livroAtualizado != null) {
            return ResponseEntity.ok(livroAtualizado);
        }
            return ResponseEntity.notFound().build();
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> removerLivro(@PathVariable Long id) {

        if(livroService.removerLivro(id)) {
            return ResponseEntity.noContent().build();
        }

            return ResponseEntity.notFound().build();
    }
}