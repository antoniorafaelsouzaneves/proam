package com.ifba.mariatech.Repository;

import com.ifba.mariatech.model.Relatorio;
import com.ifba.mariatech.model.Usuario;


public interface AdministradorRepositoryCustom {

    Usuario gerenciarUsuario(Usuario usuario);

    
    void removerUsuario(Long usuarioId);

   
    Relatorio gerarRelatorio(String tipo, String regiao);
}
