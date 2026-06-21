package agro.productos.repository;

import org.springframework.stereotype.Repository;

import agro.productos.model.Producto;

@Repository
public interface ProductoRepository extends BaseRepository<Producto, Integer> {

}