package com.ifba.mariatech.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Alerta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private LocalDate data;
    private String status;

    @ManyToOne
    @JoinColumn(name = "id_medida_protetiva_fk")
    private MedidaProtetiva medidaProtetiva;

    public void emitirAlerta() { }
}
