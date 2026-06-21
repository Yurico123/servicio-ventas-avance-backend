package com.agro.categorias.repository;

import org.springframework.stereotype.Repository;

import com.agro.categorias.model.Categoria;

@Repository
public interface CategoriaRepository extends BaseRepository<Categoria, Integer> {

}
