package model;

public class Operador extends Persona {
    private String empresa;
    private String tipoServicio;

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    @Override
    public String toString() {
        return "Operador{" + super.toString() +
                "empresa='" + empresa + '\'' +
                ", tipoServicio='" + tipoServicio + '\'' +
                '}';
    }

    public Operador(String nombre, String rut, String correo, Direccion direccion, String empresa, String tipoServicio) {
        super(nombre, rut, correo, direccion);
        this.empresa = empresa;
        this.tipoServicio = tipoServicio;

    }
}