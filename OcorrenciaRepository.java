package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Ocorrencia;


public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {

    String REGISTRADA = "Registrada";

    List<Ocorrencia> findByRondaId(Long rondaId);

    List<Ocorrencia> findByDenunciaId(Long denunciaId);

    List<Ocorrencia> findBySituacao(String situacao);

    
    default Ocorrencia registrar(Ocorrencia ocorrencia) {
        if (ocorrencia.getData() == null) {
            ocorrencia.setData(LocalDate.now());
        }
        if (ocorrencia.getHora() == null) {
            ocorrencia.setHora(LocalTime.now().withNano(0));
        }
        if (ocorrencia.getSituacao() == null) {
            ocorrencia.setSituacao(REGISTRADA);
        }
        return save(ocorrencia);
    }
}
