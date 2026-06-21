package com.agro.categorias.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;

import com.agro.categorias.model.BaseEntity;

import jakarta.transaction.Transactional;

@NoRepositoryBean
public interface BaseRepository<T extends BaseEntity, ID> extends JpaRepository<T, ID> {

    @Modifying
    @Transactional
    @Query("UPDATE #{#entityName} e SET e.estado = false WHERE e.id = :id")
    void softDelete(@Param("id") ID id);

    @Modifying
    @Transactional
    @Query("UPDATE #{#entityName} e SET e.estado = true WHERE e.id = :id")
    void activate(@Param("id") ID id);

    List<T> findByEstadoTrue();

    Page<T> findByEstadoTrue(Pageable pageable);

    Page<T> findByEstadoFalse(Pageable pageable);
}