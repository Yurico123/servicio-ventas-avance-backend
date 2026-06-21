package com.ventas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ventas.dto.PedidoDetalleResponseDTO;
import com.ventas.dto.VentaRequestDTO;
import com.ventas.dto.VentaResponseDTO;
import com.ventas.model.Pedidos;
import com.ventas.services.VentaService;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

	@Autowired
	private VentaService ventaService;
	
	@PostMapping
	public ResponseEntity<VentaResponseDTO> registrarVenta(@RequestBody VentaRequestDTO request){
		
		return ResponseEntity
                .status(201)
                .body(ventaService.registrarVenta(request));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PedidoDetalleResponseDTO> obtenerPedido(@PathVariable Integer id){
		return ResponseEntity.ok(ventaService.obtenerPedido(id));
	}
	
	@GetMapping
	public ResponseEntity<List<Pedidos>> listarPedidos(){
		return ResponseEntity.ok(ventaService.listarPedidos());
	}
	
	@PatchMapping("/{id}/anular")
	public ResponseEntity<VentaResponseDTO> anularPedido(@PathVariable Integer id){
		return ResponseEntity.ok(ventaService.anularPedido(id));
	}
}
