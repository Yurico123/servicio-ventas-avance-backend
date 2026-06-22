package com.agrotierraviva.cliente.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agrotierraviva.cliente.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer>{

}
