package com.ifba.mariatech.Repository;

import java.time.LocalDate;

import org.springframework.transaction.annotation.Transactional;

import com.ifba.mariatech.model.Denuncia;
import com.ifba.mariatech.model.Vitima;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;

public class VitimaRepositoryCustomImpl implements VitimaRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public Denuncia registrarDenuncia(Long vitimaId, String descricao) {
        Vitima vitima = em.find(Vitima.class, vitimaId);
        if (vitima == null) {
            throw new EntityNotFoundException("Vítima não encontrada: " + vitimaId);
        }

        Denuncia denuncia = new Denuncia();
        denuncia.setVitima(vitima);
        denuncia.setDescricao(descricao);
        denuncia.setData(LocalDate.now());
        denuncia.setStatus(DenunciaRepository.REGISTRADA);

        em.persist(denuncia);
        return denuncia;
    }
}
