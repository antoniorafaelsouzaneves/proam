package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Supervisor extends Usuario {
    @OneToMany(mappedBy = "supervisor")
    private List<Relatorio> relatorios = new ArrayList<>();

    public void acompanharRondas() { }
    public void monitorarMedidas() { }
    public void receberAlertas() { }
}
