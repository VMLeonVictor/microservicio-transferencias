package Microservicio.Transferencias;

import org.springframework.boot.SpringApplication;

import com.banco.transferencias.TransferenciasApplication;

public class TestTransferenciasApplication {

	public static void main(String[] args) {
		SpringApplication.from(TransferenciasApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
