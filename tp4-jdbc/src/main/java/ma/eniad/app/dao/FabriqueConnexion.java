package ma.eniad.app.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class FabriqueConnexion {
    private static final String PROPERTIES_FILE = "/db.properties";
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = FabriqueConnexion.class.getResourceAsStream(PROPERTIES_FILE)) {
            if (in == null) {
                throw new DonneesException("Config file not found: " + PROPERTIES_FILE);
            }
            PROPS.load(in);
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (IOException | ClassNotFoundException e) {
            throw new DonneesException("Error init db connection", e);
        }
    }

    private FabriqueConnexion() {
    }

    public static Connection obtenirConnexion() {
        String url = PROPS.getProperty("db.url");
        String user = PROPS.getProperty("db.username");
        String password = PROPS.getProperty("db.password");
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new DonneesException("Cant connect to database", e);
        }
    }
}
