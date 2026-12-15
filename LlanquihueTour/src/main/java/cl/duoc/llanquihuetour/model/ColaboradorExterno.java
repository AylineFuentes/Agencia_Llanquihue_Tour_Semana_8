package cl.duoc.llanquihuetour.model;

public class ColaboradorExterno extends RecursoAgencia {

    private String empresaAsociada;
    private String rubroServicio;

    public ColaboradorExterno(String id, String nombre, String empresaAsociada, String rubroServicio) {
        super(id, nombre);
        this.empresaAsociada = empresaAsociada;
        this.rubroServicio = rubroServicio;
    }

    public String getEmpresaAsociada() {
        return empresaAsociada;
    }

    public void setEmpresaAsociada(String empresaAsociada) {
        this.empresaAsociada = empresaAsociada;
    }

    public String getRubroServicio() {
        return rubroServicio;
    }

    public void setRubroServicio(String rubroServicio) {
        this.rubroServicio = rubroServicio;
    }

    @Override
    public String mostrarResumen(){
        return "[COLABORADOR] ID: " + getId() + " | Contacto: " + getNombre() + " | Empresa: " + empresaAsociada + " | Rubro: " + rubroServicio;
    }
}
