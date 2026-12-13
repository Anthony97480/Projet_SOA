package soa.insa.td7.order.handler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.client.RestClient;

import soa.insa.td7.order.bdd.Database;
import soa.insa.td7.order.model.StockResponse;
import soa.insa.td7.order.model.commandes;

public class commandeHandler {

    public commandeHandler() {}
    
    public void AddOrder(commandes order) {
    	String sql = "INSERT INTO orders(client_id, product_id, amount, status) VALUES(?, ?, ?, ?)";
    	
    	try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)){
    		stmt.setInt(2, order.getProductId());
    		stmt.setInt(3, order.getAmount());
    		stmt.setInt(1, order.getClientId());
            stmt.setString(4, order.getStatus());

    		stmt.executeUpdate();
    	} catch(SQLException e) {
    		e.printStackTrace();
    	}
    }
    
    public commandes getOrderByID(int id) {
        String sql = "SELECT * FROM orders WHERE id = ?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                return new commandes(
                    rs.getInt("id"),
                    rs.getInt("product_id"),
                    rs.getInt("amount"),
                    rs.getInt("client_id"),
                    rs.getString("status")
                );
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }

    public List<commandes> GetClientOrder(int clt_id) {
        List<commandes> liste = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE client_id = ?";

        try (Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, clt_id);
            ResultSet result = stmt.executeQuery();

            while(result.next()) {
                commandes order = new commandes(
                    result.getInt("id"),
                    result.getInt("product_id"),
                    result.getInt("amount"),
                    result.getInt("client_id"),
                    result.getString("status")
                );
                liste.add(order);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    public void DeleteOrderByID(int id){
        String sql = "DELETE FROM orders WHERE id = ?";

        try(Connection conn = Database.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    public void DeleteAllOrder(int clt_id){
        String sql = "DELETE FROM orders where client_id = ?";

        try (Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, clt_id);
            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    public void UpdateOrder(int id, int new_amount) {
    	String sql = "UPDATE orders SET amount=? WHERE id=?";
    	
    	try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql) ) {
            stmt.setInt(1, new_amount);
            stmt.setInt(2, id);

            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    

    public String getProductName(int product_id, RestClient rest_clt_inventory) {
        StockResponse product = rest_clt_inventory.get().uri("/api/stock/{product_id}", product_id).retrieve().body(StockResponse.class);
        return product.getName();
    }
}
