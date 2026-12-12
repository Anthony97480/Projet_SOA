package soa.insa.td7.order.bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;

public class Database {

    @Value("${db.connect}")
	private static String bdd;

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(bdd);
    }
}
