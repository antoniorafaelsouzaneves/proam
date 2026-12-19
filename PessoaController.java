
package com.ifba.mariatech.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ifba.mariatech.model.Pessoa;
import com.ifba.mariatech.Repository.PessoaRepository;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    private final PessoaRepository pessoaRepository;

    public PessoaController(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    // CADASTRAR PESSOA
    @PostMapping
    public ResponseEntity<Pessoa> cadastrar(@RequestBody Pessoa pessoa) {
        Pessoa novaPessoa = pessoaRepository.save(pessoa);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaPessoa);
    }

    // LISTAR TODAS AS PESSOAS
    @GetMapping
    public List<Pessoa> listar() {
        return pessoaRepository.findAll();
    }

    // BUSCAR PESSOA POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscarPorId(@PathVariable Long id) {
        return pessoaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ATUALIZAR PESSOA
    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> atualizar(
            @PathVariable Long id,
            @RequestBody Pessoa dados) {

        return pessoaRepository.findById(id).map(pessoa -> {
            pessoa.setNome(dados.getNome());
            pessoa.setCpf(dados.getCpf());
            pessoa.setEndereco(dados.getEndereco());
            pessoa.setTelefone(dados.getTelefone());

            Pessoa atualizada = pessoaRepository.save(pessoa);

            return ResponseEntity.ok(atualizada);

        }).orElse(ResponseEntity.notFound().build());
    }

    // EXCLUIR PESSOA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (!pessoaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        pessoaRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
