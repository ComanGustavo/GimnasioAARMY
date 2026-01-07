package com.gimnasio.gestion.repository;

import com.gimnasio.gestion.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IClienteRepository extends JpaRepository<Cliente, Long> {
    // Esto ya tiene todo lo necesario para guardar, editar y borrar clientes
}