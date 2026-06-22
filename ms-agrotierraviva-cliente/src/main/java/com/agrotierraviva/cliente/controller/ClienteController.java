package com.agrotierraviva.cliente.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.agrotierraviva.cliente.dto.ClienteDTO;
import com.agrotierraviva.cliente.service.IClienteService;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    @GetMapping
    public List<ClienteDTO> listarClientes() {
        return clienteService.listarClientes();
    }

    @GetMapping("/{id}")
    public ClienteDTO buscarPorId(@PathVariable Integer id) {
        return clienteService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    @PostMapping
    public ClienteDTO guardarCliente(@Valid @RequestBody ClienteDTO clienteDto) {
        return clienteService.guardarCliente(clienteDto);
    }

    @PutMapping("/{id}")
    public ClienteDTO actualizar(@PathVariable Integer id, @Valid @RequestBody ClienteDTO clienteDto) {
        return clienteService.actualizarCliente(id, clienteDto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        clienteService.eliminarLogico(id);
    }
}