package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Agente extends Usuario {
    @OneToMany(mappedBy = "agente")
    private List<Ronda> rondas = new ArrayList<>();

    public void realizarRonda() { }
    public void registrarOcorrencia() { }
    public void consultarDadosDaVitima() { }
    public void atualizarDadosDaVitima() { }
}
