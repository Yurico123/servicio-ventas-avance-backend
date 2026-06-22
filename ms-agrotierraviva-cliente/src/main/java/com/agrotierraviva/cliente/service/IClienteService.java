package com.agrotierraviva.cliente.service;

import java.util.List;
import java.util.Optional;

import com.agrotierraviva.cliente.dto.ClienteDTO;


public interface IClienteService {
	List<ClienteDTO> listarClientes();
    Optional<ClienteDTO> buscarPorId(Integer id);
    ClienteDTO guardarCliente(ClienteDTO clienteDto);
    ClienteDTO actualizarCliente(Integer id, ClienteDTO clienteDto);
    void eliminarLogico(Integer id);

}
