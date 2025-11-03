package inventory.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                System.out.println("db.properties not found in resources folder!");
                return null;
            }

            Properties props = new Properties();
            props.load(input);

            String driver = props.getProperty("db.driver");
            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            Class.forName(driver);
            con = DriverManager.getConnection(url, username, password);
            System.out.println(" Database connected successfully!");

        } catch (Exception e) {
            System.out.println(" Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }

        return con;
    }
}
