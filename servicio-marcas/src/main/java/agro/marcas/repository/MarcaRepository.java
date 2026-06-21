package agro.marcas.repository;

import org.springframework.stereotype.Repository;
import agro.marcas.model.Marca;

@Repository
public interface MarcaRepository extends BaseRepository<Marca, Integer> {
}