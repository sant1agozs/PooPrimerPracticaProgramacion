package cr.ac.ucenfotec.bl;

public abstract class Cuenta {

    protected String numeroCuenta;
    protected double saldo;
    protected boolean activa;

    public Cuenta(String numeroCuenta, double saldoInicial, boolean activa) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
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

    public abstract boolean retirar(double monto);

    public abstract boolean depositar(double monto);

    @Override
    public String toString() {
        return "Cuenta{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", activa=" + activa +
                '}';
    }

    public boolean equals(Cuenta otra) {
        if (otra == null) return false;
        return this.numeroCuenta != null && this.numeroCuenta.equals(otra.numeroCuenta);
    }
}