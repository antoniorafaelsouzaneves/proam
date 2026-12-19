package com.ifba.mariatech.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ifba.mariatech.model.Agente;
import com.ifba.mariatech.model.Vitima;


public interface AgenteRepository extends JpaRepository<Agente, Long>, AgenteRepositoryCustom {

    @Query("select v from Vitima v where v.id = :vitimaId")
    Optional<Vitima> consultarDadosDaVitima(@Param("vitimaId") Long vitimaId);
}
