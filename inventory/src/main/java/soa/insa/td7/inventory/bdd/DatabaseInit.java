package soa.insa.td7.inventory.bdd;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;


public class DatabaseInit {

    public static void init() {
        create_stock();
        create_Restock();
    }

    private static void create_stock() {
        String sql = "CREATE TABLE IF NOT EXISTS stock (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "amount INTEGER" +
                    ");";
        
        try(Connection conn = Database.connect();
            Statement stmt = conn.createStatement()){

            stmt.execute(sql);

        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    private static void create_Restock() {
        String sql = "CREATE TABLE IF NOT EXISTS restock (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "product_id INTEGER," +
                    "amount INTEGER," +
                    "FOREIGN KEY (product_id) REFERENCES stock(id)" +
                    ");";
        
        try(Connection conn = Database.connect();
            Statement stmt = conn.createStatement()){

            stmt.execute(sql);

        } catch(SQLException e){
            e.printStackTrace();
        }
    }

}