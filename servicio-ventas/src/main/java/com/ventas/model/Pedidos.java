package com.ventas.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedidos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pedidos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "nId")
	private Integer id;
	
	@Column(name = "nIdCliente")
	private Integer idCliente;
	
	@Column(name = "nIdSucursal")
	private Integer idSucursal;
	
	@Column(name = "nIdEmpleado")
	private Integer idEmpleado;
	
	@Column(name = "dFecha")
	private LocalDate fechaPedido;
	
	@Column(name = "sEstado")
	private String estado;
}
