package cr.ac.ucenfotec.dao;

import cr.ac.ucenfotec.bl.Cliente;
import cr.ac.ucenfotec.db.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void insertarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (cedula, nombre_completo, sexo, correo, profesion, direccion, contrasenia) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getCedula());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getSexo());
            ps.setString(4, cliente.getCorreoElectronico());
            ps.setString(5, cliente.getProfesion());
            ps.setString(6, cliente.getDireccion());
            ps.setString(7, cliente.getContrasenia());
            ps.executeUpdate();
        }
    }

    public Cliente buscarPorCorreoYContrasenia(String correo, String contrasenia) throws SQLException {
        String sql = "SELECT cedula, nombre_completo, sexo, correo, profesion, direccion, contrasenia " +
                "FROM cliente WHERE correo = ? AND contrasenia = ?";

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasenia);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCliente(rs);
                }
            }
        }
        return null;
    }

    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT cedula, nombre_completo, sexo, correo, profesion, direccion, contrasenia FROM cliente";

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(mapearCliente(rs));
            }
        }
        return clientes;
    }

    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        String cedula = rs.getString("cedula");
        String nombre = rs.getString("nombre_completo");
        String sexo = rs.getString("sexo");
        String correo = rs.getString("correo");
        String profesion = rs.getString("profesion");
        String direccion = rs.getString("direccion");
        String contrasenia = rs.getString("contrasenia");

        return new Cliente(nombre, cedula, sexo, correo, profesion, direccion, contrasenia);
    }
}