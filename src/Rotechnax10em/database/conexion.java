package rotechnax10em.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3309/rotechnax10";
    private static final String USER = "root";
    private static final String PASSWORD = "12345";

    public static Connection getConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a MySQL");
        } catch (Exception e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
        return conexion;
    }
}