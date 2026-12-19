package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Alerta;
import com.ifba.mariatech.model.MedidaProtetiva;


public interface AlertaRepository extends JpaRepository<Alerta, Long> {

    String ATIVO = "Ativo";

    List<Alerta> findByStatus(String status);

    List<Alerta> findByMedidaProtetivaId(Long medidaProtetivaId);

    default Alerta emitirAlerta(MedidaProtetiva medidaProtetiva, String tipo) {
        Alerta alerta = new Alerta();
        alerta.setMedidaProtetiva(medidaProtetiva);
        alerta.setTipo(tipo);
        alerta.setData(LocalDate.now());
        alerta.setStatus(ATIVO);
        return save(alerta);
    }
}
