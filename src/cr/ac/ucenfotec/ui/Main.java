package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.bl.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final BancoGestor gestor = new BancoGestor();

    public static void main(String[] args) {

        boolean salir = false;

        while (!salir) {
            try {
                System.out.println("\n=== SISTEMA BANCARIO ===");
                System.out.println("1. Registrar administrador (solo si no existe)");
                System.out.println("2. Iniciar sesión como administrador");
                System.out.println("3. Registrar cliente");
                System.out.println("4. Iniciar sesión como cliente");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");
                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        registrarAdministradorUI();
                        break;
                    case 2:
                        menuAdministradorUI();
                        break;
                    case 3:
                        registrarClienteUI();
                        break;
                    case 4:
                        menuClienteUI();
                        break;
                    case 5:
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Gracias por utilizar el sistema.");
    }

    // ===================== ADMINISTRADOR =====================

    private static void registrarAdministradorUI() throws SQLException {
        if (gestor.existeAdministrador()) {
            System.out.println("Ya existe un administrador registrado.");
            return;
        }

        System.out.println("\n-- Registro de administrador --");
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        System.out.print("Correo electrónico: ");
        String correo = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasenia = scanner.nextLine();

        gestor.registrarAdministrador(nombre, cedula, correo, contrasenia);
        System.out.println("Administrador registrado correctamente.");
    }

    private static void menuAdministradorUI() throws SQLException {
        System.out.println("\n-- Inicio de sesión Administrador --");
        System.out.print("Correo: ");
        String correo = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasenia = scanner.nextLine();

        Administrador admin = gestor.autenticarAdministrador(correo, contrasenia);
        if (admin == null) {
            System.out.println("Credenciales incorrectas.");
            return;
        }

        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== Menú Administrador ===");
            System.out.println("1. Listar clientes");
            System.out.println("2. Listar cuentas de ahorro");
            System.out.println("3. Listar cuentas de débito");
            System.out.println("4. Listar cuentas de crédito");
            System.out.println("5. Salir al menú principal");
            System.out.print("Seleccione una opción: ");
            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1: listarClientesUI(); break;
                case 2: listarCuentasPorTipoUI("AHORRO"); break;
                case 3: listarCuentasPorTipoUI("DEBITO"); break;
                case 4: listarCuentasPorTipoUI("CREDITO"); break;
                case 5: salir = true; break;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private static void listarClientesUI() throws SQLException {
        List<Cliente> clientes = gestor.listarClientes();
        System.out.println("\n-- Lista de clientes --");
        for (Cliente c : clientes) System.out.println(c);
    }

    private static void listarCuentasPorTipoUI(String tipo) throws SQLException {
        List<Cuenta> cuentas = gestor.listarCuentasPorTipo(tipo);
        System.out.println("\n-- Cuentas tipo " + tipo + " --");
        for (Cuenta c : cuentas) System.out.println(c);
    }

    // ===================== CLIENTE =====================

    private static void registrarClienteUI() throws SQLException {
        System.out.println("\n-- Registro de cliente --");
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        System.out.print("Sexo: ");
        String sexo = scanner.nextLine();
        System.out.print("Correo electrónico: ");
        String correo = scanner.nextLine();
        System.out.print("Profesión: ");
        String profesion = scanner.nextLine();
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasenia = scanner.nextLine();

        gestor.registrarCliente(nombre, cedula, sexo, correo, profesion, direccion, contrasenia);
        System.out.println("Cliente registrado correctamente.");
    }

    private static void menuClienteUI() throws SQLException {
        System.out.println("\n-- Inicio de sesión Cliente --");
        System.out.print("Correo: ");
        String correo = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasenia = scanner.nextLine();

        Cliente cliente = gestor.autenticarCliente(correo, contrasenia);
        if (cliente == null) {
            System.out.println("Credenciales incorrectas.");
            return;
        }

        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== Menú Cliente ===");
            System.out.println("1. Crear cuenta de ahorro");
            System.out.println("2. Crear cuenta de débito");
            System.out.println("3. Crear cuenta de crédito");
            System.out.println("4. Ver mis cuentas");
            System.out.println("5. Realizar depósito");
            System.out.println("6. Realizar retiro / compra");
            System.out.println("7. Generar intereses (ahorro y débito)");
            System.out.println("8. Salir al menú principal");
            System.out.print("Seleccione una opción: ");
            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1: crearCuentaAhorroUI(cliente); break;
                case 2: crearCuentaDebitoUI(cliente); break;
                case 3: crearCuentaCreditoUI(cliente); break;
                case 4: verCuentasClienteUI(cliente); break;
                case 5: depositoUI(cliente); break;
                case 6: retiroUI(cliente); break;
                case 7: generarInteresesUI(cliente); break;
                case 8: salir = true; break;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    // ===================== CUENTAS =====================

    private static void crearCuentaAhorroUI(Cliente cliente) throws SQLException {
        System.out.println("\n-- Crear cuenta de ahorro --");
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();

        // Validación saldo mínimo
        double saldo;
        do {
            System.out.print("Saldo inicial (mínimo 100): ");
            saldo = Double.parseDouble(scanner.nextLine());
            if (saldo < 100) System.out.println("Error: el saldo inicial mínimo es 100.");
        } while (saldo < 100);

        System.out.print("Porcentaje de interés (ejemplo 0.03 para 3%): ");
        double interes = Double.parseDouble(scanner.nextLine());

        gestor.registrarCuentaAhorro(cliente, numero, saldo, true, interes);
        System.out.println("Cuenta de ahorro creada.");
    }

    private static void crearCuentaDebitoUI(Cliente cliente) throws SQLException {
        System.out.println("\n-- Crear cuenta de débito --");
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();

        // Validación saldo mínimo
        double saldo;
        do {
            System.out.print("Saldo inicial (mínimo 100): ");
            saldo = Double.parseDouble(scanner.nextLine());
            if (saldo < 100) System.out.println("Error: el saldo inicial mínimo es 100.");
        } while (saldo < 100);

        System.out.print("Porcentaje de interés (ejemplo 0.01 para 1%): ");
        double interes = Double.parseDouble(scanner.nextLine());

        gestor.registrarCuentaDebito(cliente, numero, saldo, true, interes);
        System.out.println("Cuenta de débito creada.");
    }

    private static void crearCuentaCreditoUI(Cliente cliente) throws SQLException {
        System.out.println("\n-- Crear cuenta de crédito --");
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("Límite de crédito (monto positivo): ");
        double limite = Double.parseDouble(scanner.nextLine());
        System.out.print("Tipo de crédito: ");
        String tipo = scanner.nextLine();

        gestor.registrarCuentaCredito(cliente, numero, limite, true, tipo);
        System.out.println("Cuenta de crédito creada.");
    }

    private static void verCuentasClienteUI(Cliente cliente) throws SQLException {
        List<Cuenta> cuentas = gestor.listarCuentasDeCliente(cliente);
        double total = 0;

        System.out.println("\n-- Mis cuentas --");
        for (Cuenta c : cuentas) {
            System.out.println(c);
            total += c.getSaldo();
        }
        System.out.println("Saldo consolidado total: " + total);
    }

    private static Cuenta seleccionarCuentaCliente(Cliente cliente) throws SQLException {
        List<Cuenta> cuentas = gestor.listarCuentasDeCliente(cliente);
        if (cuentas.isEmpty()) {
            System.out.println("No tiene cuentas registradas.");
            return null;
        }

        System.out.println("\nSeleccione una cuenta:");
        for (int i = 0; i < cuentas.size(); i++) {
            System.out.println((i + 1) + ") " + cuentas.get(i));
        }

        System.out.print("Opción: ");
        int opcion = Integer.parseInt(scanner.nextLine());
        if (opcion < 1 || opcion > cuentas.size()) {
            System.out.println("Selección inválida.");
            return null;
        }
        return cuentas.get(opcion - 1);
    }

    private static void depositoUI(Cliente cliente) throws SQLException {
        Cuenta cuenta = seleccionarCuentaCliente(cliente);
        if (cuenta == null) return;

        System.out.print("Monto a depositar: ");
        double monto = Double.parseDouble(scanner.nextLine());
        boolean ok = gestor.realizarDeposito(cuenta, monto);

        System.out.println(ok ? "Depósito realizado." : "No se pudo realizar el depósito.");
    }

    private static void retiroUI(Cliente cliente) throws SQLException {
        Cuenta cuenta = seleccionarCuentaCliente(cliente);
        if (cuenta == null) return;

        System.out.print("Monto a retirar/pagar: ");
        double monto = Double.parseDouble(scanner.nextLine());
        boolean ok = gestor.realizarRetiro(cuenta, monto);

        System.out.println(ok ? "Operación realizada." : "No se pudo realizar la operación.");
    }

    private static void generarInteresesUI(Cliente cliente) throws SQLException {
        List<Cuenta> cuentas = gestor.listarCuentasDeCliente(cliente);
        gestor.generarInteresesAhorroYDebito(cuentas);
        System.out.println("Intereses generados para cuentas de ahorro y débito.");
    }
}