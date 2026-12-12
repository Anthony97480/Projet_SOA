package soa.insa.td7.order.bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Database {

    private static String bdd;

    @Value("${db.connect:jdbc:sqlite:client.db}")
    public void setBDD(String bdd) {
        Database.bdd = bdd;
    }

    //private static String bdd = "jdbc:sqlite:client.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(bdd);
    }
}
