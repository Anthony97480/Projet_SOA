package soa.insa.td7.inventory;

import soa.insa.td7.inventory.bdd.*;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryApplication.class, args);
	}

	@Bean
	public ApplicationRunner initDataBase(){
		return RunDatabase -> {DatabaseInit.init();};
	}

}