package com.ifba.mariatech.Repository;

import com.ifba.mariatech.model.Ocorrencia;
import com.ifba.mariatech.model.Ronda;
import com.ifba.mariatech.model.Vitima;


public interface AgenteRepositoryCustom {

   
    Ronda realizarRonda(Long agenteId, Long vitimaId, String local);

    Ocorrencia registrarOcorrencia(Long rondaId, Long denunciaId, String local, String observacoes);

    Vitima atualizarDadosDaVitima(Long vitimaId, Vitima dados);
}
