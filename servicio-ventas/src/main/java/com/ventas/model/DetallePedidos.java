package com.ventas.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "detallepedidos")
public class DetallePedidos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "nIdDetalle")
	private Integer idDetalle;

	@Column(name = "nIdPedido")
	private Integer idPedido;

	@Column(name = "nItem")
	private Integer idItem;
	
	@Column(name = "nIdProducto")
	private Integer idProducto;
	
	@Column(name = "nCantidad")
	private Integer cantidad;
	
	@Column(name = "nPrecioUnit")
	private BigDecimal precioUnitario;
	
	@Column(name = "bEstado")
	private Boolean estado;
}
