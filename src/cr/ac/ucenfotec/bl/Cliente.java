package cr.ac.ucenfotec.bl;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nombreCompleto;
    private String cedula;
    private String sexo;
    private String correoElectronico;
    private String profesion;
    private String direccion;
    private String contrasenia;

    private List<Cuenta> cuentas;

    public Cliente(String nombreCompleto, String cedula, String sexo, String correoElectronico,
                   String profesion, String direccion, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.sexo = sexo;
        this.correoElectronico = correoElectronico;
        this.profesion = profesion;
        this.direccion = direccion;
        this.contrasenia = contrasenia;
        this.cuentas = new ArrayList<>();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    public void agregarCuenta(Cuenta cuenta) {
        if (cuenta != null) {
            cuentas.add(cuenta);
        }
    }

    public double calcularSaldoTotal() {
        double total = 0.0;
        for (Cuenta c : cuentas) {
            total += c.getSaldo();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombreCompleto='" + nombreCompleto + '\'' +
                ", cedula='" + cedula + '\'' +
                ", sexo='" + sexo + '\'' +
                ", correoElectronico='" + correoElectronico + '\'' +
                ", profesion='" + profesion + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }

    public boolean equals(Cliente otro) {
        if (otro == null) return false;
        return this.cedula != null && this.cedula.equals(otro.cedula);
    }
}