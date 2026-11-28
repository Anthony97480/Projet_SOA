package soa.insa.td7.MicroService.model;

public class commandes {
	private int id;
	private int product_id;
	private int amount;
	private int client_id;
	
	public commandes(int id, int product_id, int amount, int client_id) {
		this.id = id;
		this.product_id = product_id;
		this.amount = amount;
		this.client_id = client_id;
	}
	
	public commandes(int product_id, int amount, int client_id) {
		this.product_id = product_id;
		this.amount = amount;
		this.client_id = client_id;
	}
	
	public commandes() {}
	
	//setter
	public void setId(int id) {this.id = id;}
	public void setProductId(int product_id) {this.product_id = product_id;}
	public void setAmount(int amount) {this.amount = amount;}
	public void setClientId(int client_id) {this.client_id = client_id;}

	//getter
	public int getId() {return this.id;}
	public int getProductId() {return this.product_id;}
	public int getAmount() {return this.amount;}
	public int getClientId() {return this.client_id;}
	
}
