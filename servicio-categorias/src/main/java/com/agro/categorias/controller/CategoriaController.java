package com.agro.categorias.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.agro.categorias.dto.CategoriaDto;
import com.agro.categorias.service.CategoriaService;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    @GetMapping
    public List<CategoriaDto> listar() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public CategoriaDto buscarPorId(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    public CategoriaDto guardar(@RequestBody CategoriaDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CategoriaDto actualizar(@PathVariable Integer id, @RequestBody CategoriaDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.softDelete(id);
    }

    @GetMapping("/page")
    public Page<CategoriaDto> listarPage(Pageable pageable) {
        return service.getAllActives(pageable);
    }

    @GetMapping("/inactivos")
    public Page<CategoriaDto> listarInactivos(Pageable pageable) {
        return service.getAllInactives(pageable);
    }

    @PutMapping("/activar/{id}")
    public void activar(@PathVariable Integer id) {
        service.activar(id);
    }
}