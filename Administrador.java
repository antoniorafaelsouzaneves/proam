package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
public class Administrador extends Usuario {
    public void gerenciarUsuario() { }
    public void consultarLogs() { }
    public void gerarRelatorio() { }
    public void acompanharRondas() { }
}
