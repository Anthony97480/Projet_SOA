package soa.insa.td7.inventory.model;

public class ReStock {
    private int id;
    private int product_id;
    private int amount;

    public ReStock(int id, int product_id, int amount) {
        this.id = id;
        this.product_id = product_id;
        this.amount = amount;
    }

    public ReStock(int product_id, int amount) {
        this.product_id = product_id;
        this.amount = amount;
    }

    public ReStock() {}

    //getter
    public int getId() {return this.id;}
    public int getProductId() {return this.product_id;}
    public int getAmount() {return this.amount;}

    //setter
    public void setId(int id) {this.id = id;}
    public void setProductId(int product_id) {this.product_id = product_id;}
    public void setAmount(int amount) {this.amount = amount;}
}