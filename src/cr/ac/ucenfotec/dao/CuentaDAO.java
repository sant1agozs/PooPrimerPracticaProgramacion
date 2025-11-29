package cr.ac.ucenfotec.dao;

import cr.ac.ucenfotec.bl.*;
import cr.ac.ucenfotec.db.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CuentaDAO {

    public void insertarCuentaParaCliente(Cuenta cuenta, String cedulaCliente) throws SQLException {
        String sql = "INSERT INTO cuenta (numero_cuenta, saldo, activa, tipo, porcentaje_interes, " +
                "limite_credito, tipo_credito, cedula_cliente) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cuenta.getNumeroCuenta());
            ps.setDouble(2, cuenta.getSaldo());
            ps.setBoolean(3, cuenta.isActiva());

            if (cuenta instanceof CuentaAhorro) {
                CuentaAhorro ca = (CuentaAhorro) cuenta;
                ps.setString(4, "AHORRO");
                ps.setDouble(5, ca.getPorcentajeInteres());
                ps.setNull(6, Types.DOUBLE);
                ps.setNull(7, Types.VARCHAR);
            } else if (cuenta instanceof CuentaDebito) {
                CuentaDebito cd = (CuentaDebito) cuenta;
                ps.setString(4, "DEBITO");
                ps.setDouble(5, cd.getPorcentajeInteres());
                ps.setNull(6, Types.DOUBLE);
                ps.setNull(7, Types.VARCHAR);
            } else if (cuenta instanceof CuentaCredito) {
                CuentaCredito cc = (CuentaCredito) cuenta;
                ps.setString(4, "CREDITO");
                ps.setNull(5, Types.DOUBLE);
                ps.setDouble(6, cc.getLimiteCredito());
                ps.setString(7, cc.getTipo());
            } else {
                throw new IllegalArgumentException("Tipo de cuenta no soportado");
            }

            ps.setString(8, cedulaCliente);
            ps.executeUpdate();
        }
    }

    public void actualizarSaldo(Cuenta cuenta) throws SQLException {
        String sql = "UPDATE cuenta SET saldo = ?, activa = ? WHERE numero_cuenta = ?";
        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, cuenta.getSaldo());
            ps.setBoolean(2, cuenta.isActiva());
            ps.setString(3, cuenta.getNumeroCuenta());
            ps.executeUpdate();
        }
    }

    public List<Cuenta> listarCuentasPorTipo(String tipo) throws SQLException {
        String sql = "SELECT numero_cuenta, saldo, activa, tipo, porcentaje_interes, limite_credito, tipo_credito " +
                "FROM cuenta WHERE tipo = ?";
        List<Cuenta> cuentas = new ArrayList<>();

        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cuentas.add(mapearCuenta(rs));
                }
            }
        }
        return cuentas;
    }

    public List<Cuenta> listarCuentasPorCliente(String cedulaCliente) throws SQLException {
        String sql = "SELECT numero_cuenta, saldo, activa, tipo, porcentaje_interes, limite_credito, tipo_credito " +
                "FROM cuenta WHERE cedula_cliente = ?";

        List<Cuenta> cuentas = new ArrayList<>();
        Connection conn = ConexionBD.obtenerConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cedulaCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cuentas.add(mapearCuenta(rs));
                }
            }
        }
        return cuentas;
    }

    private Cuenta mapearCuenta(ResultSet rs) throws SQLException {
        String numeroCuenta = rs.getString("numero_cuenta");
        double saldo = rs.getDouble("saldo");
        boolean activa = rs.getBoolean("activa");
        String tipo = rs.getString("tipo");
        double porcentajeInteres = rs.getDouble("porcentaje_interes");
        boolean porcentajeEsNulo = rs.wasNull();
        double limiteCredito = rs.getDouble("limite_credito");
        boolean limiteEsNulo = rs.wasNull();
        String tipoCredito = rs.getString("tipo_credito");

        Cuenta cuenta;
        switch (tipo) {
            case "AHORRO":
                double interesA = porcentajeEsNulo ? 0 : porcentajeInteres;
                cuenta = new CuentaAhorro(numeroCuenta, saldo, activa, interesA);
                break;
            case "DEBITO":
                double interesD = porcentajeEsNulo ? 0 : porcentajeInteres;
                cuenta = new CuentaDebito(numeroCuenta, saldo, activa, interesD);
                break;
            case "CREDITO":
                double limite = limiteEsNulo ? 0 : limiteCredito;
                cuenta = new CuentaCredito(numeroCuenta, limite, activa, tipoCredito);
                cuenta.setSaldo(saldo); // forzamos el saldo leido (incluyendo negativo)
                break;
            default:
                throw new IllegalArgumentException("Tipo de cuenta no reconocido: " + tipo);
        }
        return cuenta;
    }
}