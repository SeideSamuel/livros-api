package com.seidesamuel.livros_api.controller;


import com.seidesamuel.livros_api.model.Livro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping ("/livros")
public class LivroController {

    private ArrayList<Livro> livros = new ArrayList<>();
    private Long proximoId = 1L;

    private Livro buscarLivroPorId(Long id) {

        for(Livro l : livros) {

            if (l.getId().equals(id)) {
                return l;
            }
        }
        return null;
    }

    @GetMapping
    public ArrayList<Livro> listarLivros() {
        return livros;
    }

    @PostMapping
    public Livro adicionarLivro(@RequestBody Livro livro) {

        livro.setId(proximoId);
        proximoId++;

        livros.add(livro);

        return livro;
    }
    @GetMapping ("/{id}")
    public ResponseEntity<Livro> buscarLivro(@PathVariable Long id) {

        Livro livro = buscarLivroPorId(id);

        if (livro != null) {

            return ResponseEntity.ok(livro);

        } else {

            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping ("/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable Long id, @RequestBody Livro livro) {

        Livro livroExistente = buscarLivroPorId(id);

        if (livroExistente != null) {

            livroExistente.setTitulo(livro.getTitulo());
            livroExistente.setAutor(livro.getAutor());
            livroExistente.setAno(livro.getAno());

            return ResponseEntity.ok(livroExistente);

        } else {

            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Livro> removerLivro(@PathVariable Long id) {

        Livro livroRemov = buscarLivroPorId(id);

        if(livroRemov != null) {

            livros.remove(livroRemov);
            return ResponseEntity.ok(livroRemov);

        } else {

            return ResponseEntity.noContent().build();
        }
    }
}
