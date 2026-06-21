package agro.productos.dto;

public class ProductoDto extends BaseDto {
	
    private Double precioUnitario;
    private Integer stock;
    private Integer idMarca;
    private Integer idCategoria;
    private String marcaDescripcion;
    private String categoriaDescripcion;

    public ProductoDto() {
    }

    public Double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Double precioUnitario) { this.precioUnitario = precioUnitario; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Integer getIdMarca() { return idMarca; }
    public void setIdMarca(Integer idMarca) { this.idMarca = idMarca; }

    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public String getMarcaDescripcion() { return marcaDescripcion; }
    public void setMarcaDescripcion(String marcaDescripcion) { this.marcaDescripcion = marcaDescripcion; }

    public String getCategoriaDescripcion() { return categoriaDescripcion; }
    public void setCategoriaDescripcion(String categoriaDescripcion) { this.categoriaDescripcion = categoriaDescripcion; }
}