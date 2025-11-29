package cr.ac.ucenfotec.bl;

import cr.ac.ucenfotec.dao.AdministradorDAO;
import cr.ac.ucenfotec.dao.ClienteDAO;
import cr.ac.ucenfotec.dao.CuentaDAO;

import java.sql.SQLException;
import java.util.List;

public class BancoGestor {

    private AdministradorDAO administradorDAO;
    private ClienteDAO clienteDAO;
    private CuentaDAO cuentaDAO;

    public BancoGestor() {
        this.administradorDAO = new AdministradorDAO();
        this.clienteDAO = new ClienteDAO();
        this.cuentaDAO = new CuentaDAO();
    }

    // ----- ADMINISTRADOR -----

    public boolean existeAdministrador() throws SQLException {
        return administradorDAO.existeAdministrador();
    }

    public void registrarAdministrador(String nombre, String cedula, String correo, String contrasenia) throws SQLException {
        Administrador actual = administradorDAO.obtenerAdministradorUnico();
        if (actual != null) {
            throw new IllegalStateException("Ya existe un administrador registrado.");
        }
        Administrador admin = new Administrador(nombre, cedula, correo, contrasenia);
        administradorDAO.insertarAdministrador(admin);
    }

    public Administrador autenticarAdministrador(String correo, String contrasenia) throws SQLException {
        return administradorDAO.buscarPorCorreoYContrasenia(correo, contrasenia);
    }

    // ----- CLIENTE -----

    public void registrarCliente(String nombre, String cedula, String sexo, String correo,
                                 String profesion, String direccion, String contrasenia) throws SQLException {
        Cliente cliente = new Cliente(nombre, cedula, sexo, correo, profesion, direccion, contrasenia);
        clienteDAO.insertarCliente(cliente);
    }

    public Cliente autenticarCliente(String correo, String contrasenia) throws SQLException {
        return clienteDAO.buscarPorCorreoYContrasenia(correo, contrasenia);
    }

    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarClientes();
    }

    // ----- CUENTAS -----

    public void registrarCuentaAhorro(Cliente cliente, String numeroCuenta, double saldoInicial,
                                      boolean activa, double porcentajeInteres) throws SQLException {
        CuentaAhorro cuenta = new CuentaAhorro(numeroCuenta, saldoInicial, activa, porcentajeInteres);
        cuentaDAO.insertarCuentaParaCliente(cuenta, cliente.getCedula());
    }

    public void registrarCuentaDebito(Cliente cliente, String numeroCuenta, double saldoInicial,
                                      boolean activa, double porcentajeInteres) throws SQLException {
        CuentaDebito cuenta = new CuentaDebito(numeroCuenta, saldoInicial, activa, porcentajeInteres);
        cuentaDAO.insertarCuentaParaCliente(cuenta, cliente.getCedula());
    }

    public void registrarCuentaCredito(Cliente cliente, String numeroCuenta, double limiteCredito,
                                       boolean activa, String tipoCredito) throws SQLException {
        CuentaCredito cuenta = new CuentaCredito(numeroCuenta, limiteCredito, activa, tipoCredito);
        cuentaDAO.insertarCuentaParaCliente(cuenta, cliente.getCedula());
    }

    public List<Cuenta> listarCuentasPorTipo(String tipo) throws SQLException {
        return cuentaDAO.listarCuentasPorTipo(tipo);
    }

    public List<Cuenta> listarCuentasDeCliente(Cliente cliente) throws SQLException {
        return cuentaDAO.listarCuentasPorCliente(cliente.getCedula());
    }

    public boolean realizarDeposito(Cuenta cuenta, double monto) throws SQLException {
        boolean ok = cuenta.depositar(monto);
        if (ok) {
            cuentaDAO.actualizarSaldo(cuenta);
        }
        return ok;
    }

    public boolean realizarRetiro(Cuenta cuenta, double monto) throws SQLException {
        boolean ok = cuenta.retirar(monto);
        if (ok) {
            cuentaDAO.actualizarSaldo(cuenta);
        }
        return ok;
    }

    public void generarInteresesAhorroYDebito(List<Cuenta> cuentas) throws SQLException {
        for (Cuenta c : cuentas) {
            if (c instanceof CuentaAhorro) {
                ((CuentaAhorro) c).generarIntereses();
                cuentaDAO.actualizarSaldo(c);
            } else if (c instanceof CuentaDebito) {
                ((CuentaDebito) c).generarIntereses();
                cuentaDAO.actualizarSaldo(c);
            }
        }
    }
}