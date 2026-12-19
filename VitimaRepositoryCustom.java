package com.ifba.mariatech.Repository;

import com.ifba.mariatech.model.Denuncia;


public interface VitimaRepositoryCustom {

    
    Denuncia registrarDenuncia(Long vitimaId, String descricao);
}
