package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.*;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private static final String TODOS = "(Todos)";
    private static final String TIPO_GUIA = "Guía Turístico";
    private static final String TIPO_VEHICULO = "Vehículo";
    private static final String TIPO_COLABORADOR = "Colaborador Externo";
    private static final String TIPO_SERVICIO = "Servicio Turístico";

    private final GestorEntidades gestor = new GestorEntidades();
    private final ModeloTabla modelo = new ModeloTabla();
    private final JTable tabla = new JTable(modelo);
    private final JTextField txtBuscar = new JTextField(16);
    private final JComboBox<String> cmbTipo = new JComboBox<>(new String[]{
            TODOS, TIPO_GUIA, TIPO_VEHICULO, TIPO_COLABORADOR, TIPO_SERVICIO
    });

    private final JLabel lblEstado = new JLabel("Sistema listo.");
    private final JLabel lblResumen = new JLabel(" ");

    public VentanaPrincipal(){
        super("Llanquihue Tour — Gestión de Entidades y Recursos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(crearPanelFiltros(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
        add(crearPanelInferior(), BorderLayout.SOUTH);

        refrescar();
        setMinimumSize(new Dimension(780, 440));
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelFiltros(){
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.add(new JLabel("Buscar resumen:"));
        p.add(txtBuscar);
        p.add(new JLabel("Tipo Entidad:"));
        p.add(cmbTipo);

        JButton limpiar = new JButton("Limpiar filtros");
        limpiar.addActionListener(e -> {
            txtBuscar.setText("");
            cmbTipo.setSelectedItem(TODOS);
        });

        p.add(limpiar);

        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { refrescar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { refrescar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { refrescar(); }
        });
        cmbTipo.addActionListener(e -> refrescar());
        return p;

    }

    private JScrollPane crearTabla() {
        tabla.setRowHeight(26);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        tabla.setFillsViewportHeight(true);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(150);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(550);
        return new JScrollPane(tabla);
    }

    private JPanel crearPanelInferior() {
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        botones.add(boton("+ Nuevo Guía", e -> agregarGuia()));
        botones.add(boton("+ Nuevo Vehículo", e -> agregarVehiculo()));
        botones.add(boton("+ Nuevo Colaborador", e -> agregarColaborador()));
        botones.add(boton("Eliminar", e -> eliminar()));
        botones.add(boton("Ver Reporte", e -> mostrarReportePolimorfico()));

        JPanel resumen = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        resumen.add(lblResumen);

        JPanel fila = new JPanel(new BorderLayout());
        fila.add(botones, BorderLayout.WEST);
        fila.add(resumen, BorderLayout.EAST);

        JPanel p = new JPanel(new BorderLayout(0, 6));
        p.add(fila, BorderLayout.NORTH);
        p.add(lblEstado, BorderLayout.SOUTH);
        return p;
    }

    private String generarSiguienteId(String prefijo, Class<?> tipoClase) {
        int contador = 0;
        for (Registrable r : gestor.obtenerTodas()) {
            if (tipoClase.isInstance(r)) {
                contador++;
            }
        }
        return String.format("%s-%02d", prefijo, contador + 1);
    }

    private JButton boton(String texto, java.awt.event.ActionListener accion) {
        JButton b = new JButton(texto);
        b.addActionListener(accion);
        return b;
    }

    private void agregarGuia() {
        JTextField txtId = new JTextField("GT-");
        JTextField txtNombre = new JTextField();
        JTextField txtIdioma = new JTextField();
        JTextField txtExp = new JTextField();

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("ID Guía:")); form.add(txtId);
        form.add(new JLabel("Nombre Completo:")); form.add(txtNombre);
        form.add(new JLabel("Idioma Principal:")); form.add(txtIdioma);
        form.add(new JLabel("Años de Experiencia:")); form.add(txtExp);

        int r = JOptionPane.showConfirmDialog(this, form, "Registrar Guía Turístico", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r == JOptionPane.OK_OPTION) {
            try {
                String id = txtId.getText().trim();
                String nombre = txtNombre.getText().trim();
                String idioma = txtIdioma.getText().trim();
                int exp = Integer.parseInt(txtExp.getText().trim());

                if (id.isEmpty() || nombre.isEmpty() || idioma.isEmpty() || exp < 0) {
                    throw new IllegalArgumentException();
                }
                GuiaTuristico nuevo = new GuiaTuristico(id, nombre, idioma, exp);
                gestor.agregarEntidad(nuevo);
                refrescar();
                lblEstado.setText("Registrado: " + nuevo.mostrarResumen());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Verifica que todos los campos sean válidos y experiencia sea un número positivo.", "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void agregarVehiculo() {
        JTextField txtId = new JTextField("VH-");
        JTextField txtModelo = new JTextField();
        JTextField txtPatente = new JTextField();
        JTextField txtCapacidad = new JTextField();

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("ID Vehículo:")); form.add(txtId);
        form.add(new JLabel("Marca / Modelo:")); form.add(txtModelo);
        form.add(new JLabel("Patente:")); form.add(txtPatente);
        form.add(new JLabel("Capacidad Pasajeros:")); form.add(txtCapacidad);

        int r = JOptionPane.showConfirmDialog(this, form, "Registrar Vehículo", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r == JOptionPane.OK_OPTION) {
            try {
                String id = txtId.getText().trim();
                String modeloVeh = txtModelo.getText().trim();
                String patente = txtPatente.getText().trim().toUpperCase();
                int cap = Integer.parseInt(txtCapacidad.getText().trim());

                if (id.isEmpty() || modeloVeh.isEmpty() || patente.isEmpty() || cap <= 0) {
                    throw new IllegalArgumentException();
                }
                Vehiculo nuevo = new Vehiculo(id, modeloVeh, patente, cap);
                gestor.agregarEntidad(nuevo);
                refrescar();
                lblEstado.setText("Registrado: " + nuevo.mostrarResumen());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Verifica los datos ingresados y que la capacidad sea mayor a 0.", "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void agregarColaborador() {
        JTextField txtId = new JTextField("CE-");
        JTextField txtContacto = new JTextField();
        JTextField txtEmpresa = new JTextField();
        JTextField txtRubro = new JTextField();

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("ID Colaborador:")); form.add(txtId);
        form.add(new JLabel("Nombre Contacto:")); form.add(txtContacto);
        form.add(new JLabel("Empresa Asociada:")); form.add(txtEmpresa);
        form.add(new JLabel("Rubro / Servicio:")); form.add(txtRubro);

        int r = JOptionPane.showConfirmDialog(this, form, "Registrar Colaborador Externo", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r == JOptionPane.OK_OPTION) {
            String id = txtId.getText().trim();
            String contacto = txtContacto.getText().trim();
            String empresa = txtEmpresa.getText().trim();
            String rubro = txtRubro.getText().trim();

            if (id.isEmpty() || contacto.isEmpty() || empresa.isEmpty() || rubro.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Dato inválido", JOptionPane.WARNING_MESSAGE);
                return;
            }
            ColaboradorExterno nuevo = new ColaboradorExterno(id, contacto, empresa, rubro);
            gestor.agregarEntidad(nuevo);
            refrescar();
            lblEstado.setText("Registrado: " + nuevo.mostrarResumen());
        }
    }

    private void eliminar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un registro de la tabla.", "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Registrable seleccionado = modelo.get(tabla.convertRowIndexToModel(fila));
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar registro seleccionado?\n" + seleccionado.mostrarResumen(),
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (r == JOptionPane.YES_OPTION) {
            gestor.eliminarEntidad(seleccionado);
            refrescar();
            lblEstado.setText("Registro eliminado.");
        }
    }

    private void mostrarReportePolimorfico() {
        String reporte = gestor.generarReporteConInstanceof();
        System.out.println("===== REPORTE POLIMÓRFICO LLANQUIHUE TOUR =====\n" + reporte);

        JTextArea area = new JTextArea(reporte, 18, 65);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Reporte Polimórfico", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refrescar() {
        String tipoFiltro = (String) cmbTipo.getSelectedItem();
        String texto = txtBuscar.getText().trim().toLowerCase();
        List<Registrable> filtrados = new ArrayList<>();

        for (Registrable r : gestor.obtenerTodas()) {
            boolean coincideTipo = TODOS.equals(tipoFiltro)
                    || (TIPO_GUIA.equals(tipoFiltro) && r instanceof GuiaTuristico)
                    || (TIPO_VEHICULO.equals(tipoFiltro) && r instanceof Vehiculo)
                    || (TIPO_COLABORADOR.equals(tipoFiltro) && r instanceof ColaboradorExterno)
                    || (TIPO_SERVICIO.equals(tipoFiltro) && r instanceof ServicioTuristico);

            boolean coincideTexto = texto.isEmpty() || r.mostrarResumen().toLowerCase().contains(texto);

            if (coincideTipo && coincideTexto) {
                filtrados.add(r);
            }
        }

        modelo.setDatos(filtrados);
        lblResumen.setText("Mostrando " + filtrados.size() + " de " + gestor.obtenerTodas().size() + " registros");
    }

    private static class ModeloTabla extends AbstractTableModel {
        private final String[] columnas = {"Tipo de Entidad", "Resumen (mostrarResumen)"};
        private List<Registrable> datos = new ArrayList<>();

        void setDatos(List<Registrable> d) { datos = d; fireTableDataChanged(); }
        Registrable get(int i) { return datos.get(i); }

        @Override public int getRowCount() { return datos.size(); }
        @Override public int getColumnCount() { return columnas.length; }
        @Override public String getColumnName(int c) { return columnas[c]; }

        @Override public Object getValueAt(int r, int c) {
            Registrable item = datos.get(r);
            if (c == 0) {
                if (item instanceof GuiaTuristico) return TIPO_GUIA;
                if (item instanceof Vehiculo) return TIPO_VEHICULO;
                if (item instanceof ColaboradorExterno) return TIPO_COLABORADOR;
                if (item instanceof ServicioTuristico) return TIPO_SERVICIO;
                return "Otro";
            }
            return item.mostrarResumen();
        }
    }

}
