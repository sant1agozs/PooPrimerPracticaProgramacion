package cr.ac.ucenfotec.bl;

public class CuentaAhorro extends Cuenta {

    private double porcentajeInteres; // ejemplo: 0.03 = 3%

    public static final double SALDO_MINIMO = 100.0;

    public CuentaAhorro(String numeroCuenta, double saldoInicial, boolean activa, double porcentajeInteres) {
        super(numeroCuenta, saldoInicial, activa);
        this.porcentajeInteres = porcentajeInteres;
        if (this.saldo < SALDO_MINIMO) {
            this.saldo = SALDO_MINIMO;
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
        if (nuevoSaldo < SALDO_MINIMO) {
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
        if (activa && saldo >= SALDO_MINIMO && porcentajeInteres > 0) {
            double interes = saldo * porcentajeInteres;
            saldo += interes;
        }
    }

    @Override
    public String toString() {
        return "CuentaAhorro{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", activa=" + activa +
                ", porcentajeInteres=" + porcentajeInteres +
                '}';
    }

    public boolean equals(CuentaAhorro otra) {
        return super.equals(otra);
    }
}