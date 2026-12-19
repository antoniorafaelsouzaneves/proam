package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Relatorio;


public interface RelatorioRepository extends JpaRepository<Relatorio, Long> {

    List<Relatorio> findByTipo(String tipo);

    List<Relatorio> findByRegiao(String regiao);

    List<Relatorio> findBySupervisorId(Long supervisorId);

    default Relatorio gerar(Relatorio relatorio) {
        if (relatorio.getDataGeracao() == null) {
            relatorio.setDataGeracao(LocalDate.now());
        }
        return save(relatorio);
    }
}
