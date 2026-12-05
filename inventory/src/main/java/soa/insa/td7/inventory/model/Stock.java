package soa.insa.td7.inventory.model;

public class Stock {
    private int product_id;
    private String name;
    private int amount;
    
    public Stock(int product_id, String name, int amount) {
        this.product_id = product_id;
        this.name = name;
        this.amount = amount;
    }

    public Stock(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    public Stock() {}

    //getter
    public int getId() {return this.product_id;}
    public int getAmount() {return this.amount;}
    public String getName() {return this.name;}

    //setter
    public void setId(int id) {this.product_id = id;}
    public void setAmount(int amount) {this.amount = amount;}
    public void setName(String name) {this.name = name;}
}