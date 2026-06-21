package agro.marcas.mapper;

import org.springframework.stereotype.Component;

import agro.marcas.dto.MarcaDto;
import agro.marcas.model.Marca;

@Component
public class MarcaMapper implements BaseMapper<Marca, MarcaDto> {

	@Override
	public MarcaDto toDto(Marca entity) {
		MarcaDto dto = new MarcaDto();
		dto.setId(entity.getId());
		dto.setDescripcion(entity.getDescripcion());
		dto.setEstado(entity.getEstado());
		return dto;
	}

	@Override
	public Marca toEntity(MarcaDto dto) {
		Marca entity = new Marca();
		entity.setId(dto.getId());
		entity.setDescripcion(dto.getDescripcion());
		entity.setEstado(dto.getEstado());
		return entity;
	}
}