package com.ifba.mariatech.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ifba.mariatech.model.Alerta;
import com.ifba.mariatech.model.MedidaProtetiva;
import com.ifba.mariatech.model.Ronda;
import com.ifba.mariatech.model.Supervisor;


public interface SupervisorRepository extends JpaRepository<Supervisor, Long> {

    
    @Query("select r from Ronda r order by r.data desc, r.hora desc")
    List<Ronda> acompanharRondas();

    
    @Query("select m from MedidaProtetiva m where m.situacao = '" + MedidaProtetivaRepository.ATIVA
            + "' order by m.dataFim asc")
    List<MedidaProtetiva> monitorarMedidas();

    
    @Query("select a from Alerta a where a.status = '" + AlertaRepository.ATIVO + "' order by a.data desc")
    List<Alerta> receberAlertas();
}
