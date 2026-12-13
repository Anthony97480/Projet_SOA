package soa.insa.td7.inventory.handler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import soa.insa.td7.inventory.bdd.Database;
import soa.insa.td7.inventory.model.ReStock;

public class RestockHandler{
    public RestockHandler() {}

    public List<ReStock> getAllStock() {
        List<ReStock> liste = new ArrayList<>();
        String sql = "SELECT * FROM restock";

        try (Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet result = stmt.executeQuery();

            while(result.next()) {
                ReStock rs = new ReStock(
                    result.getInt("id"),
                    result.getInt("product_id"),
                    result.getInt("amount")
                );
                liste.add(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    public List<ReStock> getAllStockById(int product_id) {
        List<ReStock> liste = new ArrayList<>();
        String sql = "SELECT * FROM restock WHERE product_id = ?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet result = stmt.executeQuery();

            while(result.next()) {
                ReStock rs = new ReStock(
                    result.getInt("id"),
                    result.getInt("product_id"),
                    result.getInt("amount")
                );
                liste.add(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    public String addRequest(int product_id, int amount) {
        String sql = "INSERT INTO restock(product_id, amount) VALUES(?, ?)";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, product_id);
            stmt.setInt(2, amount);
            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return "New request for stock for product No" + product_id;
    }

    public void DeleteAllStock(int product_id) {
        String sql = "DELETE FROM restock WHERE product_id = ?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, product_id);
            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    public void DeleteStockById(int id) {
        String sql = "DELETE FROM restock WHERE id = ?";

        try(Connection conn = Database.connect(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}