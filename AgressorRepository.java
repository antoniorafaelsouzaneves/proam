package com.ifba.mariatech.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Agressor;

public interface AgressorRepository extends JpaRepository<Agressor, Long> {

    Optional<Agressor> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

    List<Agressor> findByNomeContainingIgnoreCase(String nome);
}
