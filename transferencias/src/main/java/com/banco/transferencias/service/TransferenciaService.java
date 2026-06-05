package com.banco.transferencias.service;

import com.banco.transferencias.dto.TransferenciaRequest;
import com.banco.transferencias.model.Cuenta;
import com.banco.transferencias.model.Transferencia;
import com.banco.transferencias.repository.TransferenciaRepository;
import com.banco.transferencias.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class TransferenciaService {

    @Autowired
    private TransferenciaRepository transferenciaRepository;
    
    @Autowired
    private CuentaRepository cuentaRepository;

    @Transactional
    public ResponseEntity<?> procesarTransferencia(TransferenciaRequest request) {
    	
    	Cuenta origen = cuentaRepository.findByNumeroCuenta(request.getCuentaOrigen()).orElseThrow(() ->new RuntimeException("Cuenta Origen no encontrada"));
    	Cuenta destino = cuentaRepository.findByNumeroCuenta(request.getCuentaDestino()).orElseThrow(() ->new RuntimeException("Cuenta Destino no encontrada"));
    	
    	if (origen.getSaldo() < request.getMonto()) {
    	    throw new IllegalArgumentException("Saldo insuficiente en cuenta origen");
    	}
    	
        //Validad limite diario
    	if (request.getMonto() > 100000) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Límite diario excedido");
        }

        //Calcular comision
    	double comision = request.getMonto() > 50000 ? request.getMonto() * 0.005 : 0;
    	origen.setSaldo(origen.getSaldo() - request.getMonto() - comision);
    	destino.setSaldo(destino.getSaldo() + request.getMonto());
    	
        Transferencia transferencia = new Transferencia(
                request.getCuentaOrigen(),
                request.getCuentaDestino(),
                request.getMonto(),
                comision,
                request.getConcepto(),
                request.getClienteId()
        );

        cuentaRepository.save(origen);
        cuentaRepository.save(destino);

        Map<String, Object> response = new HashMap<>();
        response.put("transfer_id", transferencia.getId());
        response.put("mensaje", "Transferencia realizada con éxito");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}