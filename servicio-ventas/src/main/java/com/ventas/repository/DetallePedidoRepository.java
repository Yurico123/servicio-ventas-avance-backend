package com.ventas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventas.dto.DetallePedidoDTO;
import com.ventas.model.DetallePedidos;

@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedidos, Integer>{

	List<DetallePedidos> findByIdPedido(Integer idPedido);

}
