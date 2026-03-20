package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String HOST = "localhost";
    private static final int PORT = 3306;
    private static final String DB = "opportunityfinder"; // change DB name
    private static final String USER = "root";
    private static final String PASS = "DIPENDRA@dipen";

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB;

    public static Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName(DRIVER); // load driver
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Database Connected Successfully");
        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }

        return conn;
    }
}