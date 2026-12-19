package com.ifba.mariatech.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Pessoa;


public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

    Optional<Pessoa> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

    List<Pessoa> findByNomeContainingIgnoreCase(String nome);
}
