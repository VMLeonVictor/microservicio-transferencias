package com.banco.transferencias.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banco.transferencias.dto.TransferenciaRequest;
import com.banco.transferencias.model.Transferencia;
import com.banco.transferencias.repository.TransferenciaRepository;
import com.banco.transferencias.service.TransferenciaService;

@RestController
@RequestMapping("/api/v1/transferencias")
public class TransferenciaController {

    @Autowired
    private TransferenciaService transferenciaService;

    @Autowired
    private TransferenciaRepository transferenciaRepository;

    // Crear una nueva transferencia
    @PostMapping
    public ResponseEntity<?> realizarTransferencia(@RequestBody TransferenciaRequest request) {
        return transferenciaService.procesarTransferencia(request);
    }

    // Listar todas las transferencias
    @GetMapping
    public List<Transferencia> listarTransferencias() {
        return transferenciaRepository.findAll();
    }

    // Consultar una transferencia por ID
    @GetMapping("/{id}")
    public Transferencia obtenerTransferencia(@PathVariable String id) {
        return transferenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transferencia no encontrada"));
    }
}
