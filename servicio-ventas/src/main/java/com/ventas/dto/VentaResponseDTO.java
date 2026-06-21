package com.ventas.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VentaResponseDTO {

	private Integer idPedido;
	private LocalDate fechaPedido;
	private String estado;
	private String mensaje;
}
