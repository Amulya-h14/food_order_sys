package food_order_system;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static String url="jdbc:mysql://localhost:3306/foodDB";
    static String user="root";
    static String password="Amulll@123";

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println(" database connected");
            return con;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
