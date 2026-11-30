package Controladores.VetCareCoordinador;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import Modelos.CampanaModelo;
import Modelos.ParticipanteModelo;
import Modelos.Participantes;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;

public class ParticipanteControlador extends BaseController{

    private final VetCareMenuCoordinador vista;
    private final ParticipanteModelo modelo;
    private final CampanaModelo campanaModelo;
    private final DefaultTableModel tablaModelo;

    public ParticipanteControlador(VetCareMenuCoordinador vista, ParticipanteModelo modelo,
                                   CampanaModelo campanaModelo) {
        validarNoNulo(vista, "La vista");
        validarNoNulo(modelo, "El modelo");
        validarNoNulo(campanaModelo, "El modelo de campañas");

        this.vista = vista;
        this.modelo = modelo;
        this.campanaModelo = campanaModelo;
        this.tablaModelo = crearTablaModelo();
        this.vista.getTablaParticipantes().setModel(tablaModelo);
        this.vista.getTablaParticipantes().getColumnModel().getColumn(0).setMaxWidth(40);
        vista.getRbGato().setSelected(true);
        registrarEventos();
        mostrarParticipantes(modelo.listar());
    }

    private DefaultTableModel crearTablaModelo() {
        return new DefaultTableModel(
                new String[] {"ID", "Dueño", "Animal", "Especie", "Género", "Raza", "Campaña"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private void registrarEventos() {
        vista.getBotonGuardarParticipante().addActionListener(e -> guardar());
        vista.getBotonEditarParticipante().addActionListener(e -> editar());
        vista.getBotonCancelarParticipante().addActionListener(e -> limpiarFormulario());

        vista.getTablaParticipantes().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccionEnFormulario();
            }
        });

        vista.getCampoBuscarParticipantes().getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { buscar(); }
            @Override public void removeUpdate(DocumentEvent e) { buscar(); }
            @Override public void changedUpdate(DocumentEvent e) { buscar(); }
        });
    }

    private void guardar() {
        String dueno = vista.getCampoDueno().getText();
        String animal = vista.getCampoAnimal().getText();
        String campana = vista.getCampoCampanaParticipante().getText();

        if (!validarCampana(campana)) {
            return;
        }
        try {
            modelo.agregar(dueno, animal, obtenerEspecie(), obtenerGenero(), obtenerRaza(), campana);
            limpiarFormulario();
            buscar();
            mostrarMensaje("Participante guardado correctamente.");
        } catch (IllegalArgumentException ex) {
            manejarError(ex);
            mostrarError(ex.getMessage());
        }
    }

    private void editar() {
        int fila = vista.getTablaParticipantes().getSelectedRow();
        if (fila < 0) {
            mostrarError("Seleccione un participante de la tabla para editarlo.");
            return;
        }
        int id = (int) tablaModelo.getValueAt(fila, 0);
        String campana = vista.getCampoCampanaParticipante().getText();

        if (!validarId(id) || !validarCampana(campana)) {
            return;
        }
        try {
            modelo.editar(id, vista.getCampoDueno().getText(), vista.getCampoAnimal().getText(),
                    obtenerEspecie(), obtenerGenero(), obtenerRaza(), campana);
            limpiarFormulario();
            buscar();
            mostrarMensaje("Participante actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            manejarError(ex);
            mostrarError(ex.getMessage());
        }
    }

    private boolean validarCampana(String campana) {
        if (!validarTextos(campana)) {
            mostrarError("La campaña es obligatoria.");
            return false;
        }
        if (!campanaModelo.existePorNombre(campana)) {
            mostrarError("La campaña \"" + campana.trim() + "\" no está registrada.");
            return false;
        }
        return true;
    }

    private void buscar() {
        mostrarParticipantes(modelo.buscar(vista.getCampoBuscarParticipantes().getText()));
    }

    private String obtenerEspecie() {
        if (vista.getRbGato().isSelected()) return "Gato";
        if (vista.getRbPerro().isSelected()) return "Perro";
        return null;
    }

    private String obtenerGenero() {
        if (vista.getRbHembra().isSelected()) return "Hembra";
        if (vista.getRbMacho().isSelected()) return "Macho";
        return null;
    }

    private String obtenerRaza() {
        return vista.getCampoRaza().getText();
    }

    private void cargarSeleccionEnFormulario() {
        int fila = vista.getTablaParticipantes().getSelectedRow();
        if (fila < 0) {
            return;
        }
        vista.getCampoDueno().setText((String) tablaModelo.getValueAt(fila, 1));
        vista.getCampoAnimal().setText((String) tablaModelo.getValueAt(fila, 2));

        boolean esGato = "Gato".equals(tablaModelo.getValueAt(fila, 3));
        vista.getRbGato().setSelected(esGato);
        vista.getRbPerro().setSelected(!esGato);

        boolean esHembra = "Hembra".equals(tablaModelo.getValueAt(fila, 4));
        vista.getRbHembra().setSelected(esHembra);
        vista.getRbMacho().setSelected(!esHembra);

        vista.getCampoRaza().setText((String) tablaModelo.getValueAt(fila, 5));
        vista.getCampoCampanaParticipante().setText((String) tablaModelo.getValueAt(fila, 6));
    }

    private void mostrarParticipantes(List<Participantes> lista) {
        tablaModelo.setRowCount(0);
        for (Participantes p : lista) {
            tablaModelo.addRow(new Object[] {p.getId(), p.getDueno(), p.getAnimal(),
                    p.getEspecie(), p.getGenero(), p.getRaza(), p.getCampana()});
        }
    }

    private void limpiarFormulario() {
        vista.getCampoDueno().setText("");
        vista.getCampoAnimal().setText("");
        vista.getCampoCampanaParticipante().setText("");
        vista.getCampoRaza().setText("");
        vista.getCampoBuscarParticipantes().setText("");
        vista.getRbGato().setSelected(true);
        vista.getRbHembra().setSelected(false);
        vista.getRbMacho().setSelected(false);
        vista.getTablaParticipantes().clearSelection();
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "VetCare", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
    
    
    