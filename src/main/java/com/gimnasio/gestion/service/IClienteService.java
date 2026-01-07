package com.gimnasio.gestion.service;

import com.gimnasio.gestion.model.Cliente;
import java.util.List;

public interface IClienteService {
    List<Cliente> listarClientes(); // [cite: 2025-11-23]
    Cliente guardarCliente(Cliente cliente); // [cite: 2025-11-23]
    Cliente buscarPorId(Long id);
    void eliminarCliente(Long id);
}