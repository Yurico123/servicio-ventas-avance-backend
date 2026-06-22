package com.agrotierraviva.cliente.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;



@Entity
@Table(name = "clientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nId") // Con el cambio en properties, esto se respetará tal cual
    private Integer id;

    @NotBlank(message = "La razón social no puede estar vacía")
    @Size(min = 3, message = "La razón social debe tener al menos 3 caracteres")
    @Column(name = "sRazonSocial")
    private String razonSocial;

    @ManyToOne
    @JoinColumn(name = "nIdTipoDcto", referencedColumnName = "nId")
    private TipoDocumento tipoDocumento;

    @NotBlank(message = "El número de documento es obligatorio")
    @Size(min = 8, max = 12, message = "El documento debe tener entre 8 y 12 caracteres")
    @Column(name = "sNroDcto")
    private String nroDocumento;

    @Column(name = "sTipoPersona")
    private String tipoPersona;

    @Email(message = "El formato del email no es válido")
    @Column(name = "sEmail")
    private String email;

    @Column(name = "bEstado")
    private Boolean estado;
}