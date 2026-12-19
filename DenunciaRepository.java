package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Denuncia;

import jakarta.persistence.EntityNotFoundException;


public interface DenunciaRepository extends JpaRepository<Denuncia, Long> {

    String REGISTRADA = "Registrada";

    List<Denuncia> findByVitimaId(Long vitimaId);

    List<Denuncia> findByStatus(String status);

   
    default Denuncia registrar(Denuncia denuncia) {
        if (denuncia.getData() == null) {
            denuncia.setData(LocalDate.now());
        }
        if (denuncia.getStatus() == null) {
            denuncia.setStatus(REGISTRADA);
        }
        return save(denuncia);
    }

    default Denuncia atualizarStatus(Long denunciaId, String novoStatus) {
        Denuncia denuncia = findById(denunciaId)
                .orElseThrow(() -> new EntityNotFoundException("Denúncia não encontrada: " + denunciaId));
        denuncia.setStatus(novoStatus);
        return save(denuncia);
    }
}
