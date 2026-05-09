package co.edu.sena.evidenciaweb.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/evidencia_java?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USER = "java_user";
    private static final String DEFAULT_PASSWORD = "1234";

    private DatabaseConnection() {
    }

    public static Connection obtenerConexion() throws SQLException {
        String url = obtenerVariableEntorno("DB_URL", DEFAULT_URL);
        String usuario = obtenerVariableEntorno("DB_USER", DEFAULT_USER);
        String clave = obtenerVariableEntorno("DB_PASSWORD", DEFAULT_PASSWORD);

        return DriverManager.getConnection(url, usuario, clave);
    }

    private static String obtenerVariableEntorno(String nombreVariable, String valorDefecto) {
        String valor = System.getenv(nombreVariable);
        return valor == null || valor.isBlank() ? valorDefecto : valor;
    }
}
