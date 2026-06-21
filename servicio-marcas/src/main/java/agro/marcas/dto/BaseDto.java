package agro.marcas.dto;

public abstract class BaseDto {

	protected Integer id;
	protected String descripcion;
	protected Boolean estado;

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

	public Boolean getEstado() { return estado; }
	public void setEstado(Boolean estado) { this.estado = estado; }
}