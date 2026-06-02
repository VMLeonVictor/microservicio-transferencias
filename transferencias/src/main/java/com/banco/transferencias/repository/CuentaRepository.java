package com.banco.transferencias.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banco.transferencias.model.Cuenta;

@Repository
public interface CuentaRepository  extends JpaRepository<Cuenta, Long>{
	Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);
}
