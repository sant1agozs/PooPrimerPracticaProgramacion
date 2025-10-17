package cr.ac.ucenfotec.bl;

public class CuentaAhorro extends Cuenta {
    private double porcentajeInteres;

    public CuentaAhorro(String numeroCuenta, double saldo, boolean activa, double porcentajeInteres) {
        super(numeroCuenta, saldo, activa);
        this.porcentajeInteres = porcentajeInteres;
    }

    public double getPorcentajeInteres() {
        return porcentajeInteres;
    }

    public void setPorcentajeInteres(double porcentajeInteres) {
        this.porcentajeInteres = porcentajeInteres;
    }

    public void retirar(double monto) {
    }

    public void depositar(double monto) {
    }

    public boolean equals(CuentaAhorro cuentaComparar) {
        return numeroCuenta.equals(cuentaComparar.numeroCuenta);
    }

    public String toString() {
        return "Cuenta Ahorro N°: " + numeroCuenta +
                " | Saldo: $" + saldo +
                " | Interés: " + porcentajeInteres + "%" +
                " | Activa: " + (activa ? "Sí" : "No");
    }
}