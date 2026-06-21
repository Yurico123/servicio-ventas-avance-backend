package com.ventas.dto;

import java.util.List;

import lombok.Data;

@Data
public class VentaRequestDTO {

	private Integer idCliente; //entidad cliente
	private Integer idSucursal; //entidad sucursal
	private Integer idEmpleado; //entidad empleado
	
	private List<DetallePedidoDTO> detallePedido;
}
