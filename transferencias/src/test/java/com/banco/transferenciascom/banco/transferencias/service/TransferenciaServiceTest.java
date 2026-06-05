package com.banco.transferenciascom.banco.transferencias.service;

import com.banco.transferencias.dto.TransferenciaRequest;
import com.banco.transferencias.model.Cuenta;
import com.banco.transferencias.model.Transferencia;
import com.banco.transferencias.repository.CuentaRepository;
import com.banco.transferencias.repository.TransferenciaRepository;
import com.banco.transferencias.service.TransferenciaService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransferenciaServiceTest {

    @InjectMocks
    private TransferenciaService transferenciaService;

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private TransferenciaRepository transferenciaRepository;

    private Cuenta cuentaOrigen;
    private Cuenta cuentaDestino;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        cuentaOrigen = new Cuenta();
        cuentaOrigen.setNumeroCuenta("123456");
        cuentaOrigen.setSaldo(100000);

        cuentaDestino = new Cuenta();
        cuentaDestino.setNumeroCuenta("654321");
        cuentaDestino.setSaldo(50000);
    }

    @Test
    void testTransferenciaExitosa() {
        TransferenciaRequest request = new TransferenciaRequest();
        request.setCuentaOrigen("123456");
        request.setCuentaDestino("654321");
        request.setMonto(20000);
        request.setConcepto("Pago colegiatura");
        request.setClienteId("C001");

        when(cuentaRepository.findByNumeroCuenta("123456")).thenReturn(Optional.of(cuentaOrigen));
        when(cuentaRepository.findByNumeroCuenta("654321")).thenReturn(Optional.of(cuentaDestino));
        when(transferenciaRepository.save(any(Transferencia.class))).thenAnswer(inv -> {
            Transferencia t = inv.getArgument(0);
            t.setId(UUID.randomUUID().toString());
            return t;
        });

        ResponseEntity<?> response = transferenciaService.procesarTransferencia(request);

        assertEquals(201, response.getStatusCodeValue());
        verify(cuentaRepository, times(2)).save(any(Cuenta.class));
        //verify(transferenciaRepository, times(1)).save(any(Transferencia.class));
    }

    @Test
    void testSaldoInsuficiente() {
        TransferenciaRequest request = new TransferenciaRequest();
        request.setCuentaOrigen("123456");
        request.setCuentaDestino("654321");
        request.setMonto(200000); // mayor al saldo

        when(cuentaRepository.findByNumeroCuenta("123456")).thenReturn(Optional.of(cuentaOrigen));
        when(cuentaRepository.findByNumeroCuenta("654321")).thenReturn(Optional.of(cuentaDestino));

        assertThrows(IllegalArgumentException.class,
            () -> transferenciaService.procesarTransferencia(request));
    }


    @Test
    void testComisionAplicada() {
        TransferenciaRequest request = new TransferenciaRequest();
        request.setCuentaOrigen("123456");
        request.setCuentaDestino("654321");
        request.setMonto(60000); // mayor a 50K → aplica comisión

        when(cuentaRepository.findByNumeroCuenta("123456")).thenReturn(Optional.of(cuentaOrigen));
        when(cuentaRepository.findByNumeroCuenta("654321")).thenReturn(Optional.of(cuentaDestino));
        when(transferenciaRepository.save(any(Transferencia.class))).thenAnswer(inv -> inv.getArgument(0));

        transferenciaService.procesarTransferencia(request);

        double comision = 60000 * 0.005; // 0.5% de comisión
        double saldoEsperado = 100000 - 60000 - comision;

        assertEquals(saldoEsperado, cuentaOrigen.getSaldo(), 0.01); // margen de error
        verify(cuentaRepository, times(2)).save(any(Cuenta.class));
    }
 }
