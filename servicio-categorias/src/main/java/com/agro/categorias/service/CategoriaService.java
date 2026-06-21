package com.agro.categorias.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.agro.categorias.dto.CategoriaDto;
import com.agro.categorias.mapper.CategoriaMapper;
import com.agro.categorias.model.Categoria;
import com.agro.categorias.repository.CategoriaRepository;

@Service
public class CategoriaService extends BaseService<Categoria, CategoriaDto, Integer> {

    private final CategoriaRepository repository;
    private final CategoriaMapper mapper;

    public CategoriaService(CategoriaRepository repository, CategoriaMapper mapper) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    protected void updateEntity(Categoria entity, CategoriaDto dto) {
        entity.setDescripcion(dto.getDescripcion());
        entity.setEstado(dto.getEstado());
    }

    public Page<CategoriaDto> getAllInactives(Pageable pageable) {
        return repository.findByEstadoFalse(pageable)
                .map(mapper::toDto);
    }

    public void activar(Integer id) {
        repository.activate(id);
    }
}