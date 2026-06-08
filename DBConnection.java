package Config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            // الاتصال بقاعدة البيانات
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/university",
                    "root",
                    ""
            );

            System.out.println("Database Connected Successfully ✔");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}