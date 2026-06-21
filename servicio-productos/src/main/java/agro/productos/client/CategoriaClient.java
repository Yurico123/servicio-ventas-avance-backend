package agro.productos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import agro.productos.dto.CategoriaDto;

@FeignClient(name = "servicio-categorias")
public interface CategoriaClient {

    @GetMapping("/api/categorias/{id}")
    CategoriaDto buscarPorId(@PathVariable Integer id);
}