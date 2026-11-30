/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Principal;
import javax.swing.SwingUtilities;
import Vista.VetCareIniciarSesion.VetCareVentanaInicio_2;
import javax.swing.SwingUtilities;

import Controladores.VetCareInicioSesion.InicioSesionControlador;
import Modelos.UsuarioModelo;
import Vista.VetCareIniciarSesion.VetCareVentanaInicio_2;
/**
 *
 * @author User
 */
public class VistaPrincipal {

       public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VetCareVentanaInicio_2 vista = new VetCareVentanaInicio_2();
            new InicioSesionControlador(vista, new UsuarioModelo());
            vista.mostrar();
        });
    }
}
    
    

