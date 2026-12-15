package cl.duoc.llanquihuetour.model;

public class GuiaTuristico extends RecursoAgencia {

    private String idiomaPrincipal;
    private int experiencia;

    public GuiaTuristico(String id, String nombre, String idiomaPrincipal, int experiencia) {
        super(id, nombre);
        this.idiomaPrincipal = idiomaPrincipal;
        this.experiencia = experiencia;
    }

    public String getIdiomaPrincipal() {
        return idiomaPrincipal;
    }

    public void setIdiomaPrincipal(String idiomaPrincipal) {
        this.idiomaPrincipal = idiomaPrincipal;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] ID: " + getId() + " | Nombre: " + getNombre() + " | Idioma: " + idiomaPrincipal + " | Experiencia: " + experiencia + " años";
    }
}
