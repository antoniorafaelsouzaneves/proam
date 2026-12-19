package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
public class Ocorrencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;
    private LocalTime hora;
    private String local;
    private String situacao;
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "id_denuncia_fk")
    private Denuncia denuncia;

    @ManyToOne
    @JoinColumn(name = "id_ronda_fk")
    private Ronda ronda;
}
