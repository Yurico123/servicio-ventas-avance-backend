package com.agro.categorias.mapper;

public interface BaseMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dto);

}