package com.ventas.feign;

import lombok.Data;

@Data
public class ClienteDTO {

    private Integer id;
    private String razonSocial;
    private String nroDocumento;
    private String email;
    private Boolean estado;
}
