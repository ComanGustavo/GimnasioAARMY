package com.gimnasio.gestion.controller;

import com.gimnasio.gestion.model.Cliente;
import com.gimnasio.gestion.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    // Pantalla de Bienvenida (AARMY)
    @GetMapping("/")
    public String bienvenida() {
        return "clientes/index"; 
    }

    // Panel de Socios
    @GetMapping("/clientes")
    public String listar(Model model) {
        List<Cliente> clientes = clienteService.listarClientes();
        LocalDate hoy = LocalDate.now();

        for (Cliente cliente : clientes) {
            // Lógica de cuotas
            if (cliente.getFechaIngreso() != null && cliente.getFechaIngreso().plusMonths(1).isBefore(hoy)) {
                cliente.setCuotaAlDia(false);
            } else {
                cliente.setCuotaAlDia(true);
            }
        }

        model.addAttribute("clientes", clientes);
        // IMPORTANTE: Aquí debe decir el nombre del archivo de la tabla
        return "clientes/socios"; 
    }

    @GetMapping("/clientes/nuevo")
    public String formulario(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formulario";
    }

    @GetMapping("/clientes/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Cliente cliente = clienteService.buscarPorId(id);
        model.addAttribute("cliente", cliente);
        return "clientes/formulario";
    }

    @PostMapping("/clientes/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        clienteService.guardarCliente(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/clientes/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
        return "redirect:/clientes";
    }
}