package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Agressor extends Pessoa {
    private String historicoOcorrencias;

    @OneToMany(mappedBy = "agressor")
    private List<MedidaProtetiva> medidasProtetivas = new ArrayList<>();
}
