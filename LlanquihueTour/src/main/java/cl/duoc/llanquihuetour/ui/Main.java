package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args){
        GestorEntidades gestor = new GestorEntidades();
        System.out.println("===== CATÁLOGO GENERAL - LLANQUIHUE TOUR =====");
        System.out.println(gestor.generarReporteConInstanceof());

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
