package com.agro.categorias.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.agro.categorias.mapper.BaseMapper;
import com.agro.categorias.model.BaseEntity;
import com.agro.categorias.repository.BaseRepository;

public abstract class BaseService<E extends BaseEntity, D, ID> {

    protected final BaseRepository<E, ID> repository;
    protected final BaseMapper<E, D> mapper;
    
    protected BaseService(BaseRepository<E, ID> repository, BaseMapper<E, D> mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public D create(D dto) {
        E entity = mapper.toEntity(dto);
        createEntity(entity, dto); 
        return mapper.toDto(repository.save(entity));
    }

    public D update(ID id, D dto) {
        Optional<E> opt = repository.findById(id);
        if (opt.isEmpty()) {
            return null;
        }

        E entity = opt.get();
        updateEntity(entity, dto);
        return mapper.toDto(repository.save(entity));
    }

    protected void createEntity(E entity, D dto) {
    }

    protected abstract void updateEntity(E entity, D dto);

    public void delete(ID id) {
        repository.deleteById(id);
    }
    
    public void softDelete(ID id) {
        repository.softDelete(id);
    }

    public D get(ID id) {
        return mapper.toDto(repository.findById(id).orElse(null));
    }

    public List<D> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public Page<D> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toDto);
    }
    
    public Page<D> getAllActives(Pageable pageable) {
        return repository.findByEstadoTrue(pageable)
                .map(mapper::toDto);
    }
}