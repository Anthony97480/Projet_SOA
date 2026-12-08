package soa.insa.td7.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

import soa.insa.td7.order.handler.*;
import soa.insa.td7.order.model.*;

@RestController
@RequestMapping("/api/client")
public class OrderServiceRessource {
	String db_URL = "jdbc:sqlite:client.db";
	clientHandler clt_handler = new clientHandler(db_URL);
	commandeHandler order_handler = new commandeHandler(db_URL);
	
	//RestClient rest_clt_inventory = RestClient.builder().baseUrl("http://localhost:8081").build();
	
	@Autowired 
	private RestClient rest_clt_inventory;

	//Get
	@GetMapping("/{clt_id}")
	public Client infosClient(@PathVariable int clt_id) {
		Client client = clt_handler.getClientByID(clt_id);
		return client;
	}
	@GetMapping("/{clt_id}/order")
	public List<commandes> ClientOrder(@PathVariable int clt_id) {
		List<commandes> OrderList = order_handler.GetClientOrder(clt_id);
		return OrderList;
	}
	@GetMapping("/{clt_id}/order/{order_id}")
	public commandes infosOrder(@PathVariable int clt_id, @PathVariable int order_id) {
		commandes order = order_handler.getOrderByID(order_id);
		if(order.getClientId() == clt_id) {
			return order;
		}

		return null;
	}


	//Post
	@PostMapping
	public String addClient(@RequestParam String lastname, @RequestParam String firstname) {
		Client client = new Client(lastname, firstname);
		clt_handler.AddClient(client);
		return "Client: " + lastname + " " + firstname + " added !";
	}
	@PostMapping("/{clt_id}/order")
	public String addOrder(@PathVariable int clt_id, @RequestParam int product_id, @RequestParam int amount) {
		commandes order = new commandes(product_id, amount, clt_id);

		StockResponse product = rest_clt_inventory.get().uri("/api/stock/{product_id}", product_id).retrieve().body(StockResponse.class);

		if(product.checkStock(amount)){
			order.setStatus("Valide");
			order_handler.AddOrder(order);
			return "New order added !";
		} else {
			
			order.setStatus("En_attente");
			order_handler.AddOrder(order);
			int request_amount = amount - product.getAmount();

			return rest_clt_inventory.post().uri("/api/stock/{product_id}/amount/{request_amount}", product_id, request_amount).retrieve().body(String.class);
		}
	}


	//Put
	@PutMapping("/{clt_id}/rename")
	public String updateClient(@PathVariable int clt_id, @RequestParam String lastname, @RequestParam String firstname) {
		clt_handler.RenameClient(clt_id, lastname, firstname);
		return "Client id:" + clt_id + " renamed into: " + lastname + " " + firstname;
	}
	@PutMapping("/{clt_id}/order/{order_id}")
	public String updateOrder(@PathVariable int clt_id, @PathVariable int order_id, @RequestParam int amount) {
		commandes order = order_handler.getOrderByID(order_id);
		if(clt_id == order.getClientId()) {
			order_handler.UpdateOrder(order_id, amount);
			return "Order updated !";
		}
		return "error while updating the order";
	}


	//Delete
	@DeleteMapping("/{clt_id}")
	public String delClient(@PathVariable int clt_id) {
		Client client = clt_handler.getClientByID(clt_id);
		clt_handler.DeleteClientByID(clt_id);
		return "Client: " + client.getFirstName() + " " + client.getLastName() + " deleted !";
	}
	@DeleteMapping("/{clt_id}/order/{order_id}")
	public String delOrder(@PathVariable int clt_id, @PathVariable int order_id) {
		commandes order = order_handler.getOrderByID(order_id);
		if(clt_id == order.getClientId()) {
			order_handler.DeleteOrderByID(order_id);
			return "Order deleted !";
		}
		return "error while deleting the order";
	}
}
