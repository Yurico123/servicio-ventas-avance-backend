package agro.marcas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "marcas")
public class Marca extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public Marca() {
	}
}