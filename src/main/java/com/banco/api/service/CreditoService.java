package com.banco.api.service;

import com.banco.api.entity.Credito;
import com.banco.api.repository.CreditoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditoService {

    private final CreditoRepository creditoRepository;

    public CreditoService(CreditoRepository creditoRepository) {
        this.creditoRepository = creditoRepository;
    }

    public List<Credito> listarCreditos() {
        return creditoRepository.findAll();
    }

    public Credito guardarCredito(Credito credito) {
        return creditoRepository.save(credito);
    }

    public Credito obtenerCreditoPorId(Long id) {

        return creditoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crédito no encontrado"));
    }

    public Credito actualizarCredito(Long id, Credito creditoActualizado) {

        Credito credito = creditoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crédito no encontrado"));

        credito.setMonto(creditoActualizado.getMonto());
        credito.setIntereses(creditoActualizado.getIntereses());
        credito.setEstado(creditoActualizado.getEstado());
        credito.setCliente(creditoActualizado.getCliente());

        return creditoRepository.save(credito);
    }

    public void eliminarCredito(Long id) {

        Credito credito = creditoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crédito no encontrado"));

        creditoRepository.delete(credito);
    }
}