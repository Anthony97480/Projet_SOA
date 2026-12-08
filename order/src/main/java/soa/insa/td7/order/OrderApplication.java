package soa.insa.td7.order;

import soa.insa.td7.order.bdd.*;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;

@SpringBootApplication
public class OrderApplication {

	@Bean
	@LoadBalanced
	public RestClient rest_clt_inventory() {
		return RestClient.builder().baseUrl("http://inventory:8081").build();
	}


	public static void main(String[] args) {
		String db_URL = "jdbc:sqlite:client.db";

		DatabaseInit.init(db_URL);

		SpringApplication.run(OrderApplication.class, args);
	}

}
