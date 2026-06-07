import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DBConnection {

    // Singleton Pattern — one private static instance
    private static DBConnection instance = null;
    private Connection connection = null;

    // Private constructor — no one outside can call new DBConnection()
    private DBConnection() {
        try {
            Properties props = new Properties();
            InputStream in = DBConnection.class.getResourceAsStream("/db.properties");
            props.load(in);
            connection = DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.username"),
                    props.getProperty("db.password")
            );
            System.out.println("DB connected!");
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }

    // Singleton: only one instance ever created
    public static synchronized DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}