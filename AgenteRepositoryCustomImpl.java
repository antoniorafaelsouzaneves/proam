package com.ifba.mariatech.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.springframework.transaction.annotation.Transactional;

import com.ifba.mariatech.model.Agente;
import com.ifba.mariatech.model.Denuncia;
import com.ifba.mariatech.model.Ocorrencia;
import com.ifba.mariatech.model.Ronda;
import com.ifba.mariatech.model.Vitima;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;

public class AgenteRepositoryCustomImpl implements AgenteRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public Ronda realizarRonda(Long agenteId, Long vitimaId, String local) {
        Ronda ronda = new Ronda();
        ronda.setAgente(obrigatorio(Agente.class, agenteId, "Agente não encontrado"));
        if (vitimaId != null) {
            ronda.setVitima(obrigatorio(Vitima.class, vitimaId, "Vítima não encontrada"));
        }
        ronda.setLocal(local);
        ronda.setData(LocalDate.now());
        ronda.setHora(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        ronda.setStatus(RondaRepository.EM_ANDAMENTO);

        em.persist(ronda);
        return ronda;
    }

    @Override
    @Transactional
    public Ocorrencia registrarOcorrencia(Long rondaId, Long denunciaId, String local, String observacoes) {
        Ocorrencia ocorrencia = new Ocorrencia();
        ocorrencia.setRonda(obrigatorio(Ronda.class, rondaId, "Ronda não encontrada"));
        if (denunciaId != null) {
            ocorrencia.setDenuncia(obrigatorio(Denuncia.class, denunciaId, "Denúncia não encontrada"));
        }
        ocorrencia.setLocal(local);
        ocorrencia.setObservacoes(observacoes);
        ocorrencia.setData(LocalDate.now());
        ocorrencia.setHora(LocalTime.now().withNano(0));
        ocorrencia.setSituacao(OcorrenciaRepository.REGISTRADA);

        em.persist(ocorrencia);
        return ocorrencia;
    }

    @Override
    @Transactional
    public Vitima atualizarDadosDaVitima(Long vitimaId, Vitima dados) {
        Vitima vitima = obrigatorio(Vitima.class, vitimaId, "Vítima não encontrada");
        vitima.setNome(dados.getNome());
        vitima.setCpf(dados.getCpf());
        vitima.setEndereco(dados.getEndereco());
        vitima.setTelefone(dados.getTelefone());
        vitima.setHistorico(dados.getHistorico());
        return vitima; 
    }

    private <T> T obrigatorio(Class<T> tipo, Long id, String mensagem) {
        T entidade = em.find(tipo, id);
        if (entidade == null) {
            throw new EntityNotFoundException(mensagem + ": " + id);
        }
        return entidade;
    }
}
