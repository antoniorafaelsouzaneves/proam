package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Vitima extends Pessoa {
    private String historico;

    @OneToMany(mappedBy = "vitima")
    private List<MedidaProtetiva> medidasProtetivas = new ArrayList<>();

    @OneToMany(mappedBy = "vitima")
    private List<Denuncia> denuncias = new ArrayList<>();

    @OneToMany(mappedBy = "vitima")
    private List<Ronda> rondas = new ArrayList<>();

    public void consultarMedidas() { }
    public void registrarDenuncia() { }
    public void cadastrarVitima() { }
}
