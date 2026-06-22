package agro.productos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto extends BaseEntity {

	private static final long serialVersionUID = 1L;
	
	@Column(name = "nPrecioUnit")
	private Double precioUnitario;

	@Column(name = "nStock")
	private Integer stock;

	@Column(name = "nIdMarca")
	private Integer idMarca;

	@Column(name = "nIdCategoria")
	private Integer idCategoria;

	public Producto() {
	}

	public Double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(Double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public Integer getIdMarca() {
		return idMarca;
	}

	public void setIdMarca(Integer idMarca) {
		this.idMarca = idMarca;
	}

	public Integer getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(Integer idCategoria) {
		this.idCategoria = idCategoria;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}