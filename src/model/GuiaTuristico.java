package model;

// GuiaTuristico ES una PersonaAgencia (herencia) y ADEMAS es Registrable (interfaz).
public class GuiaTuristico extends PersonaAgencia implements Registrable {
    private String idioma;

    public GuiaTuristico(String nombre, String rut, String idioma) {
        super(nombre, rut);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    @Override
    public String mostrarResumen() {
        return "Guía Turístico: " + nombre + " | RUT: " + rut + " | Idioma: " + idioma;
    }
}