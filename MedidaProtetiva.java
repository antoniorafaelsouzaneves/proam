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
public class MedidaProtetiva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String situacao;

    @ManyToOne
    @JoinColumn(name = "id_vitima_fk")
    private Vitima vitima;

    @ManyToOne
    @JoinColumn(name = "id_agressor_fk")
    private Agressor agressor;

    @OneToMany(mappedBy = "medidaProtetiva")
    private List<Alerta> alertas = new ArrayList<>();

    public void verificarValidade() { }
}
