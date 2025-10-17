package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.bl.*;

public class Main {
    public static void main(String[] args) {
        Administrador admin = new Administrador("Romario Salas", "1-234-567", "romario@ucenfotec.ac.cr", "1234");

        Cliente cliente1 = new Cliente("Santiago Hernández", "2-345-678", "M", "santiago@correo.com", "Estudiante", "San José", "abcd");

        CuentaAhorro ahorro = new CuentaAhorro("A-001", 500.0, true, 2.5);
        CuentaDebito debito = new CuentaDebito("D-001", 200.0, true, 1.0);
        CuentaCredito credito = new CuentaCredito("C-001", 0.0, true, 1000.0, "Cashback");

        cliente1.getCuentas().add(ahorro);
        cliente1.getCuentas().add(debito);
        cliente1.getCuentas().add(credito);

        System.out.println(admin.toString());
        System.out.println(cliente1.toString());

        System.out.println("\nCuentas del cliente:");
        for (Cuenta cuenta : cliente1.getCuentas()) {
            System.out.println(cuenta.toString());
        }

        System.out.println("\nComparación de clientes:");
        Cliente cliente2 = new Cliente("Valeria Solís", "0-305-609", "F", "valeria@correo.com", "Nutricionista", "Heredia", "xyz123");

        if (cliente1.equals(cliente2)) {
            System.out.println("Ambos registros pertenecen a la misma persona.");
        } else {
            System.out.println("No se trata de la misma persona.");
        }
    }
}