/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores.VetCareCoordinador;

import Modelos.Campana;
import Modelos.CampanaModelo;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

 import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import Modelos.Campana;
import Modelos.CampanaModelo;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;

/**
 *
 * @author User
 */
public class CampanaControlador extends BaseController {


	
	   private final VetCareMenuCoordinador vista;
	    private final CampanaModelo modelo;
	    private final DefaultTableModel tablaModelo;

	    public CampanaControlador(VetCareMenuCoordinador vista, CampanaModelo modelo) {
	        validarNoNulo(vista, "La vista");
	        validarNoNulo(modelo, "El modelo");

	        this.vista = vista;
	        this.modelo = modelo;
	        this.tablaModelo = crearTablaModelo();
	        this.vista.getTablaCampanas().setModel(tablaModelo);
	        registrarEventos();
	        mostrarCampanas(modelo.listar());
	    }

	    private DefaultTableModel crearTablaModelo() {
	        return new DefaultTableModel(new String[] {"ID", "Campaña", "Organización"}, 0) {
	            @Override
	            public boolean isCellEditable(int fila, int columna) {
	                return false;
	            }
	        };
	    }

	    private void registrarEventos() {
	        vista.getBotonGuardarCampana().addActionListener(e -> guardar());
	        vista.getBotonEditarCampana().addActionListener(e -> editar());

	        vista.getTablaCampanas().getSelectionModel().addListSelectionListener(e -> {
	            if (!e.getValueIsAdjusting()) {
	                cargarSeleccionEnFormulario();
	            }
	        });

	        vista.getCampoBuscarCampana().getDocument().addDocumentListener(new DocumentListener() {
	            @Override public void insertUpdate(DocumentEvent e) { buscar(); }
	            @Override public void removeUpdate(DocumentEvent e) { buscar(); }
	            @Override public void changedUpdate(DocumentEvent e) { buscar(); }
	        });
	    }

	    private void guardar() {
	        String nombre = vista.getCampoNombreCampana().getText();
	        String organizacion = vista.getCampoOrganizacion().getText();

	        if (!validarTextos(nombre)) {
	            mostrarError("El nombre de la campaña es obligatorio.");
	            return;
	        }
	        if (!validarTextos(organizacion)) {
	            mostrarError("La organización auspiciante es obligatoria.");
	            return;
	        }

	        try {
	            modelo.agregar(nombre, organizacion);
	            limpiarFormulario();
	            mostrarCampanas(modelo.listar());
	            mostrarMensaje("Campaña guardada correctamente.");
	        } catch (IllegalArgumentException ex) {
	            manejarError(ex);
	            mostrarError(ex.getMessage());
	        }
	    }

	    private void editar() {
	        int fila = vista.getTablaCampanas().getSelectedRow();
	        if (fila < 0) {
	            mostrarError("Seleccione una campaña de la tabla para editarla.");
	            return;
	        }

	        int id = (int) tablaModelo.getValueAt(fila, 0);
	        String nombre = vista.getCampoNombreCampana().getText();
	        String organizacion = vista.getCampoOrganizacion().getText();

	        if (!validarId(id)) {
	            mostrarError("El id de la campaña no es válido.");
	            return;
	        }
	        if (!validarTextos(nombre) || !validarTextos(organizacion)) {
	            mostrarError("Complete el nombre y la organización de la campaña.");
	            return;
	        }

	        try {
	            modelo.editar(id, nombre, organizacion);
	            limpiarFormulario();
	            mostrarCampanas(modelo.listar());
	            mostrarMensaje("Campaña actualizada correctamente.");
	        } catch (IllegalArgumentException ex) {
	            manejarError(ex);
	            mostrarError(ex.getMessage());
	        }
	    }

	    private void buscar() {
	        mostrarCampanas(modelo.buscar(vista.getCampoBuscarCampana().getText()));
	    }

	    private void cargarSeleccionEnFormulario() {
	        int fila = vista.getTablaCampanas().getSelectedRow();
	        if (fila >= 0) {
	            vista.getCampoNombreCampana().setText((String) tablaModelo.getValueAt(fila, 1));
	            vista.getCampoOrganizacion().setText((String) tablaModelo.getValueAt(fila, 2));
	        }
	    }

	    private void mostrarCampanas(List<Campana> campanas) {
	        tablaModelo.setRowCount(0);
	        for (Campana c : campanas) {
	            tablaModelo.addRow(new Object[] {c.getId(), c.getNombre(), c.getOrganizacion()});
	        }
	    }

	    private void limpiarFormulario() {
	        vista.getCampoNombreCampana().setText("");
	        vista.getCampoOrganizacion().setText("");
	        vista.getTablaCampanas().clearSelection();
	    }

	    private void mostrarMensaje(String mensaje) {
	        JOptionPane.showMessageDialog(null, mensaje, "VetCare", JOptionPane.INFORMATION_MESSAGE);
	    }

	    private void mostrarError(String mensaje) {
	        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
	    }
	}


