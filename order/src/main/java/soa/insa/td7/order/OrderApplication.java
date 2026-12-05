package soa.insa.td7.order;

import soa.insa.td7.order.bdd.*;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderApplication {

	public static void main(String[] args) {
		String db_URL = "jdbc:sqlite:client.db";

		DatabaseInit.init(db_URL);

		SpringApplication.run(OrderApplication.class, args);
	}

}
