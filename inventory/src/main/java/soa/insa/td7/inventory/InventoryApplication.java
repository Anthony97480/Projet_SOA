package soa.insa.td7.inventory;

import soa.insa.td7.inventory.bdd.*;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventoryApplication {

	public static void main(String[] args) {
		String db_URL = "jdbc:sqlite:stock.db";

		DatabaseInit.init(db_URL);

		SpringApplication.run(InventoryApplication.class, args);
	}

}