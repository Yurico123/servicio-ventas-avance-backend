package com.ventas.feign;

import lombok.Data;

@Data
public class ClienteDTO {

	private Integer id;
	private String razonSocial;
	private Integer tipoDocumento;
	private String nroDocumento;
	private String tipoPersona;
	private String email;
	private Boolean estado;
}
