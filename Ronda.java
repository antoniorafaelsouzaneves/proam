package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Ronda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;
    private String hora;
    private String local;
    private String status;

    @ManyToOne
    @JoinColumn(name = "id_agente_fk")
    private Agente agente;

    @ManyToOne
    @JoinColumn(name = "id_vitima_fk")
    private Vitima vitima;

    @OneToMany(mappedBy = "ronda")
    private List<Ocorrencia> ocorrencias = new ArrayList<>();
}
