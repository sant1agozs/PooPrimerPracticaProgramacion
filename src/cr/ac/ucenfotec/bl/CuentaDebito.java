package cr.ac.ucenfotec.bl;

public class CuentaDebito extends Cuenta {

    private double porcentajeInteres;

    public CuentaDebito(String numeroCuenta, double saldoInicial, boolean activa, double porcentajeInteres) {
        super(numeroCuenta, saldoInicial, activa);
        this.porcentajeInteres = porcentajeInteres;
        if (this.saldo < 0) {
            this.saldo = 0;
        }
    }

    public double getPorcentajeInteres() {
        return porcentajeInteres;
    }

    public void setPorcentajeInteres(double porcentajeInteres) {
        this.porcentajeInteres = porcentajeInteres;
    }

    @Override
    public boolean retirar(double monto) {
        if (!activa || monto <= 0) {
            return false;
        }
        double nuevoSaldo = saldo - monto;
        if (nuevoSaldo < 0) {
            return false;
        }
        saldo = nuevoSaldo;
        return true;
    }

    @Override
    public boolean depositar(double monto) {
        if (!activa || monto <= 0) {
            return false;
        }
        saldo += monto;
        return true;
    }

    public void generarIntereses() {
        if (activa && saldo > 0 && porcentajeInteres > 0) {
            double interes = saldo * porcentajeInteres;
            saldo += interes;
        }
    }

    @Override
    public String toString() {
        return "CuentaDebito{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", activa=" + activa +
                ", porcentajeInteres=" + porcentajeInteres +
                '}';
    }

    public boolean equals(CuentaDebito otra) {
        return super.equals(otra);
    }
}