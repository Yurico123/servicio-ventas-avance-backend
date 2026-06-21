package agro.marcas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import agro.marcas.dto.MarcaDto;
import agro.marcas.service.MarcaService;

@RestController
@RequestMapping("/api/marcas")
@CrossOrigin(origins = "*")
public class MarcaController {

	private final MarcaService service;

	public MarcaController(MarcaService service) {
		this.service = service;
	}

	@GetMapping
	public List<MarcaDto> listar() {
		return service.getAll();
	}

	@GetMapping("/{id}")
	public MarcaDto buscarPorId(@PathVariable Integer id) {
		return service.get(id);
	}

	@PostMapping
	public MarcaDto guardar(@RequestBody MarcaDto dto) {
		return service.create(dto);
	}

	@PutMapping("/{id}")
	public MarcaDto actualizar(@PathVariable Integer id, @RequestBody MarcaDto dto) {
		return service.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void eliminar(@PathVariable Integer id) {
		service.softDelete(id);
	}
}