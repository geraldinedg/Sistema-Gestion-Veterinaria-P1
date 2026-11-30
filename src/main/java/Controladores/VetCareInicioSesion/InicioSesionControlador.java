package Controladores.VetCareInicioSesion;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Arrays;

import javax.swing.JOptionPane;

import Modelos.UsuarioModelo;
import Modelos.UsuarioSistema;
import Vista.VetCareCoordinador.VetCareMenuCoordinador;
import Vista.VetCareIniciarSesion.VetCareVentanaInicio_2;

public class InicioSesionControlador extends BaseController {

    private static final String ROL_COORDINADOR = "Coordinador";
    private static final String MSG_CLAVE_VACIA = "Introduzca su contraseña, por favor.";

    private final VetCareVentanaInicio_2 vista;
    private final UsuarioModelo modelo;

    public InicioSesionControlador(VetCareVentanaInicio_2 vista, UsuarioModelo modelo) {
        validarNoNulo(vista, "La vista");
        validarNoNulo(modelo, "El modelo");
        this.vista = vista;
        this.modelo = modelo;
        registrarEventos();
    }

    private void registrarEventos() {
    vista.getBotonEnter().addActionListener(e -> iniciarSesion());
    vista.getCampoContrasena().addActionListener(e -> iniciarSesion());
    vista.getBotonSalida().addActionListener(e -> System.exit(0));

    vista.getCampoContrasena().addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent e) {
            vista.getMensajeError().setVisible(false);
        }
    });
}

    private void iniciarSesion() {
        String rol = obtenerRolSeleccionado();
        char[] clave = vista.getCampoContrasena().getPassword();

        try {
            if (clave.length == 0) {
                mostrarError(MSG_CLAVE_VACIA);
                return;
            }
            abrirMenu(modelo.autenticar(rol, new String(clave)));
        } catch (IllegalArgumentException ex) {
            manejarError(ex);
            mostrarError(ex.getMessage());
        } finally {
            Arrays.fill(clave, '\0');
        }
    }

    /** El combo trae espacios al inicio (" Coordinador"), se limpian aquí. */
    private String obtenerRolSeleccionado() {
        return String.valueOf(vista.getRolElegido().getSelectedItem()).trim();
    }

    private void abrirMenu(UsuarioSistema usuario) {
        String nombreRol = modelo.buscarRol(usuario.getIdRol()).getNombreRol();

        if (ROL_COORDINADOR.equals(nombreRol)) {
            vista.cerrar();
            VetCareMenuCoordinador.abrir();
        } else {
            JOptionPane.showMessageDialog(vista.getBotonEnter(),
                    "El menú de " + nombreRol + " aún no está disponible.",
                    "VetCare", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void mostrarError(String mensaje) {
        vista.getMensajeError().setText(mensaje);
        vista.getMensajeError().setVisible(true);
        vista.getCampoContrasena().setText("");
        vista.getCampoContrasena().requestFocusInWindow();
    }
}