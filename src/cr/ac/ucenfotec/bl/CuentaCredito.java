package cr.ac.ucenfotec.bl;

public class CuentaCredito extends Cuenta {

    private double limiteCredito; // valor positivo, pero representa hasta dónde puede bajar el saldo (en negativo)
    private String tipo;          // Cashback, Millas, etc.

    public CuentaCredito(String numeroCuenta, double limiteCredito, boolean activa, String tipo) {
        super(numeroCuenta, 0.0, activa); // siempre inicia en 0
        this.limiteCredito = limiteCredito;
        this.tipo = tipo;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

     // En creedito, "retirar" puede modelar una compra/pago con la tarjeta.

    @Override
    public boolean retirar(double monto) {
        if (!activa || monto <= 0) {
            return false;
        }
        double nuevoSaldo = saldo - monto; // saldo es 0 o negativo
        if (Math.abs(nuevoSaldo) > limiteCredito) {
            return false;
        }
        saldo = nuevoSaldo;
        return true;
    }

     // En crédito, "depositar" representa un abono.

    @Override
    public boolean depositar(double monto) {
        if (!activa || monto <= 0) {
            return false;
        }
        double nuevoSaldo = saldo + monto;
        if (nuevoSaldo > 0) {
            return false;
        }
        saldo = nuevoSaldo;
        return true;
    }

    @Override
    public String toString() {
        return "CuentaCredito{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", activa=" + activa +
                ", limiteCredito=" + limiteCredito +
                ", tipo='" + tipo + '\'' +
                '}';
    }

    public boolean equals(CuentaCredito otra) {
        return super.equals(otra);
    }
}