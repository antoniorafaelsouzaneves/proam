package com.ifba.mariatech.Repository;

import java.time.LocalDate;

import org.springframework.transaction.annotation.Transactional;

import com.ifba.mariatech.model.Relatorio;
import com.ifba.mariatech.model.Usuario;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;

public class AdministradorRepositoryCustomImpl implements AdministradorRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public Usuario gerenciarUsuario(Usuario usuario) {
        if (usuario.getId() == null) {
            em.persist(usuario);
            return usuario;
        }
        return em.merge(usuario);
    }

    @Override
    @Transactional
    public void removerUsuario(Long usuarioId) {
        Usuario usuario = em.find(Usuario.class, usuarioId);
        if (usuario == null) {
            throw new EntityNotFoundException("Usuário não encontrado: " + usuarioId);
        }
        em.remove(usuario);
    }

    @Override
    @Transactional
    public Relatorio gerarRelatorio(String tipo, String regiao) {
        Relatorio relatorio = new Relatorio();
        relatorio.setTipo(tipo);
        relatorio.setRegiao(regiao);
        relatorio.setDataGeracao(LocalDate.now());

        em.persist(relatorio);
        return relatorio;
    }
}
