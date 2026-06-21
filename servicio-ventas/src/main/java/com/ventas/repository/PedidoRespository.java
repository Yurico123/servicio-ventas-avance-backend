package com.ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventas.model.Pedidos;

@Repository
public interface PedidoRespository extends JpaRepository<Pedidos, Integer> {

}
