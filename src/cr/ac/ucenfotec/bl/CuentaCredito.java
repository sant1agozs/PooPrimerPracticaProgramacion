package cr.ac.ucenfotec.bl;

public class CuentaCredito extends Cuenta {
    private double limiteCredito;
    private String tipo;

    public CuentaCredito(String numeroCuenta, double saldo, boolean activa, double limiteCredito, String tipo) {
        super(numeroCuenta, saldo, activa);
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

    public void retirar(double monto) {
    }

    public void depositar(double monto) {
    }

    public void abonar(double monto) {
    }

    public boolean equals(CuentaCredito cuentaComparar) {
        return numeroCuenta.equals(cuentaComparar.numeroCuenta);
    }

    public String toString() {
        return "Cuenta Crédito N°: " + numeroCuenta +
                " | Saldo: $" + saldo +
                " | Límite: $" + limiteCredito +
                " | Tipo: " + tipo +
                " | Activa: " + (activa ? "Sí" : "No");
    }
}