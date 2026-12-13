package soa.insa.td7.inventory.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import soa.insa.td7.inventory.handler.*;
import soa.insa.td7.inventory.model.*;

@RestController
@RequestMapping("/api/stock")
public class InventoryServiceRessource {
    inventoryHandler stock_handler = new inventoryHandler();
    RestockHandler restock_handler = new RestockHandler();

    //GET
    @GetMapping("/{product_id}")
    public Stock getProduct(@PathVariable int product_id) {
        Stock product = stock_handler.getProductById(product_id);
        return product;
    }
    @GetMapping("/Request")
    public List<ReStock> getAllRequest() {
        return restock_handler.getAllStock();
    }
    @GetMapping("/Request/{product_id}")
    public List<ReStock> getProductRequest(@PathVariable int product_id) {
        return restock_handler.getAllStockById(product_id);
    }

    //POST
    @PostMapping
    public String addProduct(@RequestBody Stock product) {
        return stock_handler.createProduct(product);
    }
    //faire une bdd de demande de restock
    @PostMapping("/{product_id}/amount/{request_amount}")
    public String ReStockRequest(@PathVariable int product_id, @PathVariable int request_amount) {
        String result = restock_handler.addRequest(product_id, request_amount);
        return "Not enought product. " + result;
    }

    //PUT
    @PutMapping("/{product_id}")
    public String updateProductAmount(@PathVariable int product_id, @RequestParam int amount) {
        return stock_handler.updateAmount(product_id, amount);
    }

    //DELETE
    @DeleteMapping("/{product_id}")
    public String delProduct(@PathVariable int product_id) {
        return stock_handler.delProductById(product_id);
    }
    @DeleteMapping("/Request/{request_id}")
    public String delRequest(@PathVariable int request_id) {
        restock_handler.DeleteStockById(request_id);
        return "Request id" + request_id + " deleted!";
    }
}