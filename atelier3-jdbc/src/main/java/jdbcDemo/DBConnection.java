package jdbcDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Point unique de configuration de la couche 2-tiers.
 * Les valeurs peuvent etre surchargees par variables d'environnement
 * (BOOKWISE_DB_URL / BOOKWISE_DB_USER / BOOKWISE_DB_PASSWORD) pour ne pas
 * coder les identifiants en dur.
 */
public final class DBConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/demo?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = env("BOOKWISE_DB_URL", DEFAULT_URL);
        String user = env("BOOKWISE_DB_USER", DEFAULT_USER);
        String password = env("BOOKWISE_DB_PASSWORD", DEFAULT_PASSWORD);
        return DriverManager.getConnection(url, user, password);
    }

    private static String env(String key, String fallback) {
        String v = System.getenv(key);
        return (v == null || v.isEmpty()) ? fallback : v;
    }
}
