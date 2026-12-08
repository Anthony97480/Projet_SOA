package soa.insa.td7.order.model;

public class commandes {
	private enum OrderStatus { En_attente, Erreur, Valide }

	private int id;
	private int product_id;
	private int amount;
	private int client_id;
	private OrderStatus status; 
	
	public commandes(int id, int product_id, int amount, int client_id, String status) {
		this.id = id;
		this.product_id = product_id;
		this.amount = amount;
		this.client_id = client_id;
		this.status = OrderStatus.valueOf(status);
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
	public void setStatus(String status) {this.status =  OrderStatus.valueOf(status);}

	//getter
	public int getId() {return this.id;}
	public int getProductId() {return this.product_id;}
	public int getAmount() {return this.amount;}
	public int getClientId() {return this.client_id;}
	public String getStatus() {return this.status.toString();}
	
}
