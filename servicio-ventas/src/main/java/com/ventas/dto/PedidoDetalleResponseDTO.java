package com.ventas.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PedidoDetalleResponseDTO {
	
	private Integer idPedido;
	private Integer idCliente;
	private Integer idSucursal;
	private Integer idEmpleado;
	private LocalDate fechaPedido;
	private String estado;
	
	private List<DetallePedidoDTO> detallePedido;
}
