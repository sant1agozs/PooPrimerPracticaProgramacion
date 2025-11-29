package cr.ac.ucenfotec.dao;

import cr.ac.ucenfotec.bl.Administrador;
import cr.ac.ucenfotec.db.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdministradorDAO {

    public void insertarAdministrador(Administrador admin) throws SQLException {
        String sql = "INSERT INTO administrador (cedula, nombre_completo, correo, contrasenia) " +
                "VALUES (?, ?, ?, ?)";

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, admin.getCedula());
            ps.setString(2, admin.getNombreCompleto());
            ps.setString(3, admin.getCorreoElectronico());
            ps.setString(4, admin.getContrasenia());
            ps.executeUpdate();
        }
    }

    public Administrador obtenerAdministradorUnico() throws SQLException {
        String sql = "SELECT cedula, nombre_completo, correo, contrasenia FROM administrador LIMIT 1";
        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String cedula = rs.getString("cedula");
                String nombre = rs.getString("nombre_completo");
                String correo = rs.getString("correo");
                String contrasenia = rs.getString("contrasenia");
                return new Administrador(nombre, cedula, correo, contrasenia);
            }
        }
        return null;
    }

    public Administrador buscarPorCorreoYContrasenia(String correo, String contrasenia) throws SQLException {
        String sql = "SELECT cedula, nombre_completo, correo, contrasenia FROM administrador " +
                "WHERE correo = ? AND contrasenia = ?";

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasenia);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String cedula = rs.getString("cedula");
                    String nombre = rs.getString("nombre_completo");
                    return new Administrador(nombre, cedula, correo, contrasenia);
                }
            }
        }
        return null;
    }

    public boolean existeAdministrador() throws SQLException {
        return obtenerAdministradorUnico() != null;
    }
}