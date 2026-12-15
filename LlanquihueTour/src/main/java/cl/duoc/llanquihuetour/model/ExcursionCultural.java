package cl.duoc.llanquihuetour.model;

public class ExcursionCultural extends ServicioTuristico {

    private String sitioHistorico;
    private boolean inlcuyeGuiaBilingue;

    public ExcursionCultural(String codigo, String servicio, double precioBase, int duracionHoras, String sitioHistorico, boolean inlcuyeGuia) {
        super(codigo, servicio, precioBase, duracionHoras);
        this.sitioHistorico = sitioHistorico;
        this.inlcuyeGuiaBilingue = inlcuyeGuia;
    }

    public String getSitioHistorico() {
        return sitioHistorico;
    }

    public void setSitioHistorico(String sitioHistorico) {
        this.sitioHistorico = sitioHistorico;
    }

    public boolean isInlcuyeGuia() {
        return inlcuyeGuiaBilingue;
    }

    public void setInlcuyeGuia(boolean inlcuyeGuia) {
        this.inlcuyeGuiaBilingue = inlcuyeGuia;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println(" === EXCURSIÓN CULTURAL === ");
        super.mostrarInformacion();
        System.out.println(" - Sitio Histórico: " + sitioHistorico + " | Guía Bilingüe: " + (inlcuyeGuiaBilingue ? "Si" : "No"));
    }
}
