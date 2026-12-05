package soa.insa.td7.inventory.handler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import soa.insa.td7.inventory.bdd.*;
import soa.insa.td7.inventory.model.*;

public class inventoryHandler {
    private String URL;

    public inventoryHandler(String URL) {
        this.URL = URL;
    }

    public Stock getProductById(int id) {
        String sql = "SELECT * FROM stock WHERE id = ?";

        try(Connection conn = Database.connect(URL); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet result = stmt.executeQuery();

            if(result.next()) {
                return new Stock(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getInt("amount")
                );
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String createProduct(Stock product) {
        String sql = "INSERT INTO stock(name, amount) VALUES(?, ?)";

        try(Connection conn = Database.connect(URL); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, product.getName());
            stmt.setInt(2, product.getAmount());

            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return "product added !";
    }

    public String updateAmount(int id, int amount) {
        return "product amount updated";
    }

    public String delProductById(int id) {
        return "product deleted !";
    }
}