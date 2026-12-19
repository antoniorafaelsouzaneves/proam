package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.mariatech.model.Ronda;

import jakarta.persistence.EntityNotFoundException;


public interface RondaRepository extends JpaRepository<Ronda, Long> {

    String EM_ANDAMENTO = "Em andamento";
    String CONCLUIDA = "Concluída";

    List<Ronda> findByAgenteId(Long agenteId);

    List<Ronda> findByVitimaId(Long vitimaId);

    List<Ronda> findByStatus(String status);

    default Ronda iniciar(Ronda ronda) {
        if (ronda.getData() == null) {
            ronda.setData(LocalDate.now());
        }
        if (ronda.getHora() == null) {
            ronda.setHora(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        }
        ronda.setStatus(EM_ANDAMENTO);
        return save(ronda);
    }

    default Ronda finalizar(Long rondaId) {
        Ronda ronda = findById(rondaId)
                .orElseThrow(() -> new EntityNotFoundException("Ronda não encontrada: " + rondaId));
        ronda.setStatus(CONCLUIDA);
        return save(ronda);
    }
}
