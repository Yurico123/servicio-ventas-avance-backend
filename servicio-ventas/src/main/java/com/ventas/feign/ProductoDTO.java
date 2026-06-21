package com.ventas.feign;

import lombok.Data;

@Data
public class ProductoDTO {

	private Double precioUnitario;
    private Integer stock;
    private Integer idMarca;
    private Integer idCategoria;
    private String marcaDescripcion;
    private String categoriaDescripcion;
}
