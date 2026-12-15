package cl.duoc.llanquihuetour.model;

public class PaseoLacustre extends ServicioTuristico {

    private String tipo;
    private int capacidad;

    public PaseoLacustre(String codigo, String servicio, double precioBase, int duracionHoras, String tipo, int capacidad) {
        super(codigo, servicio, precioBase, duracionHoras);
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println(" === PASEO LACUSTRE === ");
        super.mostrarInformacion();
        System.out.println(" - Embarcación: " + tipo + " | Capacidad Máxima: " + capacidad + " personas");
    }
}
