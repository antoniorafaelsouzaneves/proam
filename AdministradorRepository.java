package com.ifba.mariatech.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ifba.mariatech.model.Administrador;
import com.ifba.mariatech.model.Ronda;


public interface AdministradorRepository extends JpaRepository<Administrador, Long>, AdministradorRepositoryCustom {

    
    @Query("select r from Ronda r order by r.data desc, r.hora desc")
    List<Ronda> acompanharRondas();
}
