package cr.ac.ucenfotec.bl;

public class CuentaDebito extends Cuenta {
    private double porcentajeInteres;

    public CuentaDebito(String numeroCuenta, double saldo, boolean activa, double porcentajeInteres) {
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

    public boolean equals(CuentaDebito cuentaComparar) {
        return numeroCuenta.equals(cuentaComparar.numeroCuenta);
    }

    public String toString() {
        return "Cuenta Débito N°: " + numeroCuenta +
                " | Saldo: $" + saldo +
                " | Interés: " + porcentajeInteres + "%" +
                " | Activa: " + (activa ? "Sí" : "No");
    }
}