package cl.duoc.llanquihuetour.model;

public class RutaGastronomica extends ServicioTuristico {

    private String especialidad;
    private int cantidad;

    public RutaGastronomica(String codigo, String servicio, double precioBase, int duracionHoras, String especialidad, int cantidad) {
        super(codigo, servicio, precioBase, duracionHoras);
        this.especialidad = especialidad;
        this.cantidad = cantidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println(" === RUTA GASTRONÓMICA === ");
        super.mostrarInformacion();
        System.out.println(" - Especialidad: " + especialidad + " | Degustaciones Incluidas: " + cantidad);
    }
}
