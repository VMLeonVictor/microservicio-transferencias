package com.banco.transferencias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banco.transferencias.model.Transferencia;

@Repository
public interface TransferenciaRepository  extends JpaRepository<Transferencia, String>{

}
