package com.ifba.mariatech.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ifba.mariatech.model.MedidaProtetiva;
import com.ifba.mariatech.model.Vitima;


public interface VitimaRepository extends JpaRepository<Vitima, Long>, VitimaRepositoryCustom {

    Optional<Vitima> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

    List<Vitima> findByNomeContainingIgnoreCase(String nome);

    default Vitima cadastrarVitima(Vitima vitima) {
        return save(vitima);
    }

    @Query("select m from MedidaProtetiva m where m.vitima.id = :vitimaId order by m.dataInicio desc")
    List<MedidaProtetiva> consultarMedidas(@Param("vitimaId") Long vitimaId);
}
