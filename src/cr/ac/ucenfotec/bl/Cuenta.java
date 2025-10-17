package cr.ac.ucenfotec.bl;

public abstract class Cuenta {
    protected String numeroCuenta;
    protected double saldo;
    protected boolean activa;

    public Cuenta(String numeroCuenta, double saldo, boolean activa) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.activa = activa;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public abstract void retirar(double monto);

    public abstract void depositar(double monto);

    public boolean equals(Cuenta cuentaComparar) {
        return numeroCuenta.equals(cuentaComparar.numeroCuenta);
    }

    public String toString() {
        return "Cuenta N°: " + numeroCuenta +
                " | Saldo: $" + saldo +
                " | Activa: " + (activa ? "Sí" : "No");
    }
}