package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Relatorio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataGeracao;
    private String tipo;
    private String regiao;

    @ManyToOne
    @JoinColumn(name = "id_supervisor_fk")
    private Supervisor supervisor;

    public void gerar() { }
}
