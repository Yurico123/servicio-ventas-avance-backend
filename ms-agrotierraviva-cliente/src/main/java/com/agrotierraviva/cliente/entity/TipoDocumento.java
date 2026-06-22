package com.agrotierraviva.cliente.entity;


import java.io.Serializable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tiposdocumento")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TipoDocumento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nId")
    private Integer id;

    @Column(name = "sDescripcion")
    private String descripcion;

    @Column(name = "bEstado")
    private Boolean estado;
}
