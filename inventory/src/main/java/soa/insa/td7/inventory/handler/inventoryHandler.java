package soa.insa.td7.inventory.handler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import soa.insa.td7.inventory.bdd.Database;
import soa.insa.td7.inventory.model.Stock;

public class inventoryHandler {
    public inventoryHandler() {}

    public Stock getProductById(int id) {
        String sql = "SELECT * FROM stock WHERE id = ?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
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

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, product.getName());
            stmt.setInt(2, product.getAmount());

            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return "product added !";
    }

    public String updateAmount(int id, int amount) {
        String sql = "UPDATE stock SET amount=? WHERE id=?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, amount);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            return "product amount updated";
        } catch(SQLException e) {
            e.printStackTrace();
            return "Error while adding product";
        }
    }

    public String delProductById(int id) {
        String sql = "DELETE FROM stock WHERE id=?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            RestockHandler restock_handler = new RestockHandler();
            restock_handler.DeleteAllStock(id);
            return "product deleted !";
        } catch(SQLException e) {
            e.printStackTrace();
            return "Error while deleting product";
        }
    }
}