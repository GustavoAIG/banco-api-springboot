package com.banco.api.controller;

import com.banco.api.entity.Credito;
import com.banco.api.service.CreditoService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/creditos")
public class CreditoController {

    private final CreditoService creditoService;

    public CreditoController(CreditoService creditoService) {
        this.creditoService = creditoService;
    }

    @GetMapping
    public List<Credito> listarCreditos() {
        return creditoService.listarCreditos();
    }

    @PostMapping
    public Credito guardarCredito(@Valid @RequestBody Credito credito) {
        return creditoService.guardarCredito(credito);
    }

    @GetMapping("/{id}")
    public Credito obtenerCredito(@PathVariable Long id) {

        return creditoService.obtenerCreditoPorId(id);
    }

    @PutMapping("/{id}")
    public Credito actualizarCredito(
            @PathVariable Long id,
            @RequestBody Credito credito) {

        return creditoService.actualizarCredito(id, credito);
    }

    @DeleteMapping("/{id}")
    public String eliminarCredito(@PathVariable Long id) {

        creditoService.eliminarCredito(id);

        return "Crédito eliminado correctamente";
    }
}