package agro.marcas.service;

import org.springframework.stereotype.Service;

import agro.marcas.dto.MarcaDto;
import agro.marcas.mapper.MarcaMapper;
import agro.marcas.model.Marca;
import agro.marcas.repository.MarcaRepository;

@Service
public class MarcaService extends BaseService<Marca, MarcaDto, Integer> {

	public MarcaService(MarcaRepository repository, MarcaMapper mapper) {
		super(repository, mapper);
	}

	@Override
	protected void updateEntity(Marca entity, MarcaDto dto) {
		entity.setDescripcion(dto.getDescripcion());
		entity.setEstado(dto.getEstado());
	}
}