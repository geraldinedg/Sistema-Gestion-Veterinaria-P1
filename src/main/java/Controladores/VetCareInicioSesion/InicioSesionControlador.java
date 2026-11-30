package Controladores.VetCareInicioSesion;
import java.awt.event.KeyAdapter;


import java.awt.event.KeyEvent;

import javax.swing.JOptionPane;

import Modelos.UsuarioModelo;
import Modelos.UsuarioSistema;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;
import  Vista.VetCareIniciarSesion.VetCareVentanaInicio;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;
import Vista.VetCareIniciarSesion.VetCareVentanaInicio;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;




public class InicioSesionControlador extends BaseController {
	   private static final String ROL_COORDINADOR = "Coordinador";

	    private final Vista.VetCareIniciarSesion.VetCareVentanaInicio vista;
	    private final UsuarioModelo modelo;

	    public InicioSesionControlador(Vista.VetCareIniciarSesion.VetCareVentanaInicio vista, UsuarioModelo modelo) {
	        validarNoNulo(vista, "La vista");
	        validarNoNulo(modelo, "El modelo");

	        this.vista = vista;
	        this.modelo = modelo;
	        registrarEventos();
	    }

	    private void registrarEventos() {
	        vista.getBotonEnter().addActionListener(e -> iniciarSesion());
	        vista.getCampoContrasena().addActionListener(e -> iniciarSesion()); // tecla Enter
	        vista.getBotonSalida().addActionListener(e -> System.exit(0));

	        // Oculta el mensaje de error cuando el usuario vuelve a escribir
	        vista.getCampoContrasena().addKeyListener(new KeyAdapter() {
	            @Override
	            public void keyTyped(KeyEvent e) {
	                vista.getMensajeError().setVisible(false);
	            }
	        });
	    }

	    private void iniciarSesion() {
	        String rol = (String) vista.getRolElegido().getSelectedItem();
	        String clave = new String(vista.getCampoContrasena().getPassword());

	        if (!validarTextos(clave)) {
	            mostrarError("Introduzca su contraseña, por favor.");
	            return;
	        }

	        try {
	            UsuarioSistema usuario = modelo.autenticar(rol, clave);
	            abrirMenu(usuario);
	        } catch (IllegalArgumentException ex) {
	            manejarError(ex);
	            mostrarError(ex.getMessage());
	        }
	    }

	    private void abrirMenu(UsuarioSistema usuario) {
	        String nombreRol = modelo.buscarRol(usuario.getIdRol()).getNombreRol();

	        if (ROL_COORDINADOR.equals(nombreRol)) {
	            vista.cerrar();
	            VetCareMenuCoordinador.abrir();
	        } else {
	            JOptionPane.showMessageDialog(null,
	                    "El menú de " + nombreRol + " aún no está disponible.",
	                    "VetCare", JOptionPane.INFORMATION_MESSAGE);
	        }
	    }

	    private void mostrarError(String mensaje) {
	        vista.getMensajeError().setText(mensaje);
	        vista.getMensajeError().setVisible(true);
	        vista.getCampoContrasena().setText("");
	    }
	}
