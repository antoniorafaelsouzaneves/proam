package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.MedidaProtetiva;

import jakarta.persistence.EntityNotFoundException;


public interface MedidaProtetivaRepository extends JpaRepository<MedidaProtetiva, Long> {

    String ATIVA = "Ativa";
    String EXPIRADA = "Expirada";

    List<MedidaProtetiva> findByVitimaId(Long vitimaId);

    List<MedidaProtetiva> findByAgressorId(Long agressorId);

    List<MedidaProtetiva> findBySituacao(String situacao);

    List<MedidaProtetiva> findBySituacaoAndDataFimBefore(String situacao, LocalDate data);

   
    default boolean verificarValidade(Long medidaId) {
        MedidaProtetiva medida = findById(medidaId)
                .orElseThrow(() -> new EntityNotFoundException("Medida protetiva não encontrada: " + medidaId));

        boolean vencida = medida.getDataFim() != null && medida.getDataFim().isBefore(LocalDate.now());
        boolean ativa = ATIVA.equals(medida.getSituacao());

        if (vencida && ativa) {
            medida.setSituacao(EXPIRADA);
            save(medida);
        }
        return ativa && !vencida;
    }
}
