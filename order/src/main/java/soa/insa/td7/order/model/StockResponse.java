package soa.insa.td7.order.model;

public class StockResponse {
    private String name;
    private int amount;
    
    public StockResponse(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    public StockResponse() {}

    //getter
    public int getAmount() {return this.amount;}
    public String getName() {return this.name;}

    //setter
    public void setAmount(int amount) {this.amount = amount;}
    public void setName(String name) {this.name = name;}


    /**
     * check if there is enought stock for the order
     */
    public boolean checkStock(int order_amount) {
        return (order_amount <= this.amount);
    }
}