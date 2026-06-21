package agro.productos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import agro.productos.dto.MarcaDto;

@FeignClient(name = "servicio-marcas")
public interface MarcaClient {

    @GetMapping("/api/marcas/{id}")
    MarcaDto buscarPorId(@PathVariable("id") Integer id);
}