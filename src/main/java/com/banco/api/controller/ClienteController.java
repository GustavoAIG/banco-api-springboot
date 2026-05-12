package com.banco.api.controller;

import com.banco.api.entity.Cliente;
import com.banco.api.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.listarClientes();
    }

    @PostMapping
    public Cliente guardarCliente(@RequestBody Cliente cliente) {
        return clienteService.guardarCliente(cliente);
    }

    @GetMapping("/{id}")
    public Cliente obtenerCliente(@PathVariable Long id) {
        return clienteService.obtenerClientePorId(id);
    }

    @PutMapping("/{id}")
    public Cliente actualizarCliente(
            @PathVariable Long id,
            @Valid @RequestBody Cliente cliente) {

        return clienteService.actualizarCliente(id, cliente);
    }

    @DeleteMapping("/{id}")
    public String eliminarCliente(@PathVariable Long id) {

        clienteService.eliminarCliente(id);

        return "Cliente eliminado correctamente";
    }
}
