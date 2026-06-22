package agro.productos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import agro.productos.dto.ProductoDto;
import agro.productos.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductoDto> listar() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ProductoDto buscarPorId(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    public ProductoDto guardar(@RequestBody ProductoDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ProductoDto actualizar(@PathVariable Integer id,
                                  @RequestBody ProductoDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.softDelete(id);
    }
    @GetMapping("/page")
    public Page<ProductoDto> listarPage(Pageable pageable) {
        return service.getAllActives(pageable);
    }
    
    @GetMapping("/{id}/stock")
    public Integer consultarStock(@PathVariable Integer id) {
        return service.consultarStock(id);
    }
    
    @PostMapping("/{id}/stock")
    public void descontarStock(
            @PathVariable Integer id,
            @RequestParam Integer cantidad) {

        service.descontarStock(id, cantidad);
    }
}