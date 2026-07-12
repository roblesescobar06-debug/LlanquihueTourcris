package model;

// ColaboradorExterno tambien ES una PersonaAgencia y es Registrable.
public class ColaboradorExterno extends PersonaAgencia implements Registrable {
    private String empresa;

    public ColaboradorExterno(String nombre, String rut, String empresa) {
        super(nombre, rut);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    @Override
    public String mostrarResumen() {
        return "Colaborador Externo: " + nombre + " | RUT: " + rut + " | Empresa: " + empresa;
    }
}