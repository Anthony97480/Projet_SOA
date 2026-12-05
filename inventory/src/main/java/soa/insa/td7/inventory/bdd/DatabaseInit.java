package soa.insa.td7.inventory.bdd;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;


public class DatabaseInit {

    public static void init(String URL) {
        create_stock(URL);
    }

    private static void create_stock(String URL) {
        String sql = "CREATE TABLE IF NOT EXISTS stock (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "amount INTEGER" +
                    ");";
        
        try(Connection conn = Database.connect(URL);
            Statement stmt = conn.createStatement()){

            stmt.execute(sql);

        } catch(SQLException e){
            e.printStackTrace();
        }
    }

}