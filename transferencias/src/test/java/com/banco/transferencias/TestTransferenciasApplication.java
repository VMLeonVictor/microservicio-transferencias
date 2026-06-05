package com.banco.transferencias;

import org.springframework.boot.SpringApplication;


public class TestTransferenciasApplication {

	public static void main(String[] args) {
		SpringApplication.from(TransferenciasApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
