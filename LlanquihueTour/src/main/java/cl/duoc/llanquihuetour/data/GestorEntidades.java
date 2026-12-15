package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    private final List<Registrable> entidades;

    public GestorEntidades(){
        this.entidades = new ArrayList<>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales(){
        GestorServicios gestorServicios = new GestorServicios();
        entidades.addAll(gestorServicios.obtenerServicios());

        entidades.add(new GuiaTuristico("GT-01", "Rachel Green", "Inglés / Alemán", 6));
        entidades.add(new GuiaTuristico("GT-02", "Joey Tribbiani", "Portugués", 3));
        entidades.add(new Vehiculo("VH-01", "Rossaurio", "DFGH-25", 15));
        entidades.add(new Vehiculo("VH-02", "Chandelier", "RTYJ-45", 18));
        entidades.add(new ColaboradorExterno("CE-01", "Phoebe Buffay", "Lago Azul", "Transporte Lacustre"));
        entidades.add(new ColaboradorExterno("CE-02", "Monica Geller", "Patagonia", "Banquetería"));
    }

    public void agregarEntidad(Registrable entidad){
        if (entidad != null){
            entidades.add(entidad);
        }
    }

    public void eliminarEntidad(Registrable entidad){
        entidades.remove(entidad);
    }

    public List<Registrable> obtenerTodas(){
        return entidades;
    }

    public String generarReporteConInstanceof(){
        StringBuilder sb = new StringBuilder();
        int contGuias = 0, contVehiculos = 0, contColaboradores = 0, contServicios = 0;

        for (Registrable r : entidades){
            sb.append(r.mostrarResumen());

            if (r instanceof GuiaTuristico guia){
                contGuias++;
                if (guia.getExperiencia() >= 5){
                    sb.append(" -> [NIVEL SENIOR]");
                }
            } else if (r instanceof Vehiculo vehiculo){
                contVehiculos++;
                if (vehiculo.getCapacidadPasajeros() >= 15){
                    sb.append(" -> [TRANSPORTE GRUPAL]");
                }
            } else if (r instanceof ColaboradorExterno colab) {
                contColaboradores++;
                sb.append(" -> [CONVENIO ACTIVO: ").append(colab.getRubroServicio().toUpperCase()).append("]");
            } else if (r instanceof ServicioTuristico servicio){
                contServicios ++ ;
                if (servicio.getPrecioBase() > 50000){
                    sb.append(" -> [TOUR PREMIUM]");
                }
            }
            sb.append("\n");
        }
        sb.append("\n---- RESUMEN POR TIPO ----\n").append("Guías Turísticos: ").append(contGuias).append("\n").append("Vehículos: ").append(contVehiculos).append("\n").append("Colaboradores Externos: ").append(contColaboradores).append("\n").append("Servicios Turísticos: ").append(contServicios);
        return sb.toString();
    }

}
