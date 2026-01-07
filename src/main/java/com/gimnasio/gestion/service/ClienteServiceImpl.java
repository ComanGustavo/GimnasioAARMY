package com.gimnasio.gestion.service;

import com.gimnasio.gestion.model.Cliente;
import com.gimnasio.gestion.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteServiceImpl implements IClienteService {

    @Autowired
    private IClienteRepository clienteRepository;

    @Override
    public List<Cliente> listarClientes() {
        // Usa el método estándar de JPA para traer todos
        return clienteRepository.findAll();
    }

    @Override
    public Cliente guardarCliente(Cliente cliente) {
        // Usa el método estándar de JPA para guardar o actualizar
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        // Busca por ID y si no existe devuelve null
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminarCliente(Long id) {
        // Elimina el registro por su ID
        clienteRepository.deleteById(id);
    }
}