package cl.duoc.llanquihuetour.model;

public class ServicioTuristico implements Registrable {

    private String codigo;
    private String servicio;
    private double precioBase;
    private int duracionHoras;

    public ServicioTuristico(String codigo, String servicio, double precioBase, int duracionHoras) {
        this.codigo = codigo;
        this.servicio = servicio;
        this.precioBase = precioBase;
        this.duracionHoras = duracionHoras;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public void mostrarInformacion(){
        System.out.println("Código: " + codigo + " | Servicio: " + servicio + " | Precio Base: $" + precioBase + " | Duración Horas: " + duracionHoras + " hrs");
    }

    @Override
    public String mostrarResumen(){
        return "[SERVICIO] " + codigo + " - " + servicio + " ($" + (int) precioBase + " | " + duracionHoras + " hrs";
    }

}
