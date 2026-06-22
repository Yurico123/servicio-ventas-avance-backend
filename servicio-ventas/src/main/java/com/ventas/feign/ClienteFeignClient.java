package com.ventas.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-agrotierraviva-cliente")
public interface ClienteFeignClient {

	@GetMapping("/api/clientes/{id}")
	ClienteDTO getCliente(@PathVariable Integer id);
}
