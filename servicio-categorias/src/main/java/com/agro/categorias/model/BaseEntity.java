package com.agro.categorias.model;

import java.io.Serializable;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class BaseEntity implements Serializable{
	
	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nId")
    protected Integer id;

    @Column(name = "sDescripcion")
    protected String descripcion;

    @Column(name = "bEstado")
    protected Boolean estado;

    public Integer getId() { return id; }
    
    public void setId(Integer id) { 
    	this.id = id; }

    public String getDescripcion() { 
    	return descripcion; 
    	}
    
    public void setDescripcion(String descripcion) { 
    	this.descripcion = descripcion; 
    	}

    public Boolean getEstado() { 
    	return estado; }
    
    public void setEstado(Boolean estado) { 
    	this.estado = estado; }
    
}
