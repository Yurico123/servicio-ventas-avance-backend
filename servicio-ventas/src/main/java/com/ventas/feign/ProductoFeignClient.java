package com.ventas.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "servicio-productos")
public interface ProductoFeignClient {

	@GetMapping("/api/productos/{id}")
	ProductoDTO getProducto(@PathVariable Integer id);
	
	@PostMapping("/{id}/stock")
	void restaStock(@PathVariable Integer id, @RequestParam Integer cantidad);
}
