package soa.insa.td7.order;

import soa.insa.td7.order.bdd.*;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.boot.ApplicationRunner;

@SpringBootApplication
public class OrderApplication {

	@Bean
	@LoadBalanced
	public RestClient.Builder rest_clt_inventory() {
		return RestClient.builder();
	}

	@Bean
	public RestClient restClientInventory(@LoadBalanced RestClient.Builder builder) {
		return builder.baseUrl("http://INVENTORY").build();
	}


	public static void main(String[] args) {
		//String bd_URL = "jdbc:sqlite:client.db";

		//DatabaseInit.init();

		SpringApplication.run(OrderApplication.class, args);
	}

	@Bean
	public ApplicationRunner initDataBase(){
		return RunDatabase -> {DatabaseInit.init();};
	}

}
