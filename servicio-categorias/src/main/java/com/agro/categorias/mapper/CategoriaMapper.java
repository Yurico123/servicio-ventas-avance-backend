package com.agro.categorias.mapper;

import org.springframework.stereotype.Component;

import com.agro.categorias.dto.CategoriaDto;
import com.agro.categorias.model.Categoria;

@Component
public class CategoriaMapper implements BaseMapper<Categoria, CategoriaDto> {

	@Override
	public CategoriaDto toDto(Categoria entity) {

		CategoriaDto dto = new CategoriaDto();

		dto.setId(entity.getId());
		dto.setDescripcion(entity.getDescripcion());
		dto.setEstado(entity.getEstado());

		return dto;
	}

	@Override
	public Categoria toEntity(CategoriaDto dto) {

		Categoria entity = new Categoria();

		entity.setId(dto.getId());
		entity.setDescripcion(dto.getDescripcion());
		entity.setEstado(dto.getEstado());

		return entity;
	}
}