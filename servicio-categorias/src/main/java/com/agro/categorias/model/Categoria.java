package com.agro.categorias.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "categorias")
public class Categoria extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public Categoria() {
	}

}