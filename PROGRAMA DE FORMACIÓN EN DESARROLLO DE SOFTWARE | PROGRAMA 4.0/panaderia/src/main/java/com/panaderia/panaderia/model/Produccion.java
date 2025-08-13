package com.panaderia.panaderia.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "produccion")
@Getter
@Setter
public class Produccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String producto;
    private Double cantidad;
    private String unidadMedida;
    private String insumo;
    private Double cantidadInsumo;
    private String unidadMedidaInsumo;

    private LocalDateTime fechaProduccion;
}
