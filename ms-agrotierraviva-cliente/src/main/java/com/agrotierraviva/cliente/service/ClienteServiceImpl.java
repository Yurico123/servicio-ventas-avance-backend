package com.agrotierraviva.cliente.service;

import com.agrotierraviva.cliente.dto.ClienteDTO;
import com.agrotierraviva.cliente.entity.Cliente;
import com.agrotierraviva.cliente.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements IClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    private ClienteDTO convertirADto(Cliente c) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(c.getId());
        dto.setRazonSocial(c.getRazonSocial());
        dto.setNroDocumento(c.getNroDocumento());
        dto.setEmail(c.getEmail());
        dto.setEstado(c.getEstado());
        return dto;
    }

    private Cliente convertirAEntidad(ClienteDTO dto) {
        Cliente c = new Cliente();
        c.setRazonSocial(dto.getRazonSocial());
        c.setNroDocumento(dto.getNroDocumento());
        c.setEmail(dto.getEmail());
        c.setEstado(dto.isEstado());
        return c;
    }

    @Override
    public List<ClienteDTO> listarClientes() {
        return clienteRepository.findAll().stream().map(this::convertirADto).collect(Collectors.toList());
    }

    @Override
    public Optional<ClienteDTO> buscarPorId(Integer id) {
        return clienteRepository.findById(id).map(this::convertirADto);
    }

    @Override
    public ClienteDTO guardarCliente(ClienteDTO dto) {
        return convertirADto(clienteRepository.save(convertirAEntidad(dto)));
    }

    @Override
    public ClienteDTO actualizarCliente(Integer id, ClienteDTO dto) {
        return clienteRepository.findById(id).map(c -> {
            c.setRazonSocial(dto.getRazonSocial());
            c.setNroDocumento(dto.getNroDocumento());
            c.setEmail(dto.getEmail());
            c.setEstado(dto.isEstado());
            return convertirADto(clienteRepository.save(c));
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Override
    public void eliminarLogico(Integer id) {
        clienteRepository.findById(id).ifPresent(c -> {
            c.setEstado(false);
            clienteRepository.save(c);
        });
    }
}