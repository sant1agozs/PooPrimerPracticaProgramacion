package cr.ac.ucenfotec.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/bd_banco";
    private static final String USER = "DB_USER"; // Escriba aqui su usuario
    private static final String PASSWORD = "DB_PASS"; // Escriba aqui su contrasenia

    private static Connection conexionUnica;

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        if (conexionUnica == null || conexionUnica.isClosed()) {
            conexionUnica = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return conexionUnica;
    }
}