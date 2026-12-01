/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista.VetCareIniciarSesion;// voy a dejar le mismo nombre de tu package para que no se rompa el programa
import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JLayeredPane;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.border.LineBorder;

import Controladores.VetCareInicioSesion.InicioSesionControlador;
import Modelos.UsuarioModelo;

import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.JPasswordField;
import java.awt.Button;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.CompoundBorder;
import javax.swing.SwingConstants;
/**
 *
 * @author User
 */


public class VetCareVentanaInicio_2 {

	private JFrame VetCare;
	private JPasswordField contraseñaInicio;
	private JComboBox<String> rolElegido;
	private JButton botonEnter;
	private Button botonSalida;
	private JLabel CaptionContraseñaErronea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VetCareVentanaInicio_2 window = new VetCareVentanaInicio_2();
					//new InicioSesionControlador(window, new UsuarioModelo()); //CONTROLADOR (Samantha:Está línea estaba comentada, eso quizas causaba el error(Efectivamente, falta esa clase, la dejare comentada otra vez)
					window.VetCare.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VetCareVentanaInicio_2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		VetCare = new JFrame();
		VetCare.setIconImage(Toolkit.getDefaultToolkit().getImage(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/Vetcarelogo2.png")));
		VetCare.setTitle("VetCare");
		VetCare.getContentPane().setBackground(new Color(255, 250, 240));
		VetCare.getContentPane().setLayout(null);
		VetCare.setResizable(false);//Esto es para desactivar el botón de pantalla completa 
		
		JLayeredPane capas = new JLayeredPane();
		capas.setBounds(-17, 0, 1221, 673);
		VetCare.getContentPane().add(capas);
		
		JLabel fondo1 = new JLabel("");
		fondo1.setIcon(new ImageIcon(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/fondopatitas2.jpg"))); 
		fondo1.setBounds(0, -11, 622, 673);
		capas.add(fondo1);
		
		JPanel panel_2 = new JPanel();
		capas.setLayer(panel_2, 3);
		panel_2.setLayout(null);
		panel_2.setBorder(new CompoundBorder(new LineBorder(new Color(119, 136, 153), 2), new LineBorder(new Color(192, 192, 192), 2)));
		panel_2.setBackground(new Color(255, 250, 250));
		panel_2.setBounds(386, 28, 437, 617);
		capas.add(panel_2);
		
		JLabel logo = new JLabel("");
		logo.setIcon(new ImageIcon(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/Vet-.png")));
		logo.setBackground(new Color(211, 211, 211));
		logo.setBounds(-15, 11, 424, 383);
		panel_2.add(logo);
		
		contraseñaInicio = new JPasswordField();
		contraseñaInicio.setEchoChar('*');
		contraseñaInicio.setBounds(109, 481, 137, 20);
		panel_2.add(contraseñaInicio);
		
		botonEnter = new JButton("Enter");
		botonEnter.setBackground(new Color(192, 192, 192));
		botonEnter.setForeground(new Color(119, 136, 153));
		botonEnter.setBounds(244, 480, 89, 23);
		panel_2.add(botonEnter);
		
		JLabel textoinicio = new JLabel("Inicio de sesión");
		textoinicio.setForeground(new Color(0, 0, 0));
		textoinicio.setFont(new Font("Dialog", Font.BOLD, 12));
		textoinicio.setBounds(109, 387, 130, 14);
		panel_2.add(textoinicio);
		
		
		rolElegido = new JComboBox<String>();
		rolElegido.setModel(new DefaultComboBoxModel<String>(
		        new String[] {" Administrador", " Veterinario", " Asistente", " Coordinador"}));
	
		
		rolElegido.setBackground(new Color(255, 240, 245));
		rolElegido.setFont(new Font("Dialog", Font.PLAIN, 12));
		rolElegido.setForeground(new Color(119, 136, 153));
		rolElegido.setBounds(109, 412, 224, 22);
		panel_2.add(rolElegido);
		
		JLabel icono3 = new JLabel("");
		icono3.setIcon(new ImageIcon(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/gatitochiquito.png")));
		icono3.setBounds(185, 450, 171, 60);
		panel_2.add(icono3);
		
		JLabel texto = new JLabel("Ingrese su contraseña");
		texto.setForeground(Color.BLACK);
		texto.setFont(new Font("Dialog", Font.BOLD, 12));
		texto.setBounds(109, 456, 158, 14);
		panel_2.add(texto);
		
		JLabel icono4 = new JLabel("");
		icono4.setIcon(new ImageIcon(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/gatitochiquito.png")));
		icono4.setBounds(129, 356, 171, 78);
		panel_2.add(icono4);
		
		JLabel texto2 = new JLabel("");
		texto2.setIcon(new ImageIcon(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/patitas.png")));
		texto2.setBounds(-33, 11, 205, 111);
		panel_2.add(texto2);
		
		botonSalida = new Button("Salir");
		botonSalida.setFont(new Font("Dialog", Font.PLAIN, 12));
		botonSalida.setForeground(new Color(220, 20, 60));
		botonSalida.setBackground(new Color(240, 128, 128));
		botonSalida.setBounds(109, 516, 224, 22);
		panel_2.add(botonSalida);
		
		CaptionContraseñaErronea = new JLabel("Introduzca la contraseña correcta, por favor."); //
		CaptionContraseñaErronea.setVerticalTextPosition(SwingConstants.BOTTOM);
		CaptionContraseñaErronea.setIconTextGap(8);
		CaptionContraseñaErronea.setHorizontalAlignment(SwingConstants.CENTER);
		CaptionContraseñaErronea.setHorizontalTextPosition(SwingConstants.RIGHT);
		CaptionContraseñaErronea.setFont(new Font("Dialog", Font.BOLD, 10));
		CaptionContraseñaErronea.setForeground(new Color(220, 20, 60));
		CaptionContraseñaErronea.setBounds(93, 498, 252, 20);
		panel_2.add(CaptionContraseñaErronea);
		
		JLabel fondo1_1 = new JLabel("");
		fondo1_1.setIcon(new ImageIcon(VetCareVentanaInicio_2.class.getResource("/imagenesVentanaInicioSesion/fondopatitas2.jpg")));
		fondo1_1.setBounds(610, 0, 622, 673);
		capas.add(fondo1_1);
		
		CaptionContraseñaErronea.setVisible(false);
		VetCare.setBounds(85, 25, 1200, 700);
		VetCare.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	//GETTERS PARA EL CONTROLADOR
	
	public JPasswordField getCampoContrasena() { return contraseñaInicio; }
	public JComboBox<String> getRolElegido() { return rolElegido; }
	public JButton getBotonEnter() { return botonEnter; }
	public Button getBotonSalida() { return botonSalida; }
	public JLabel getMensajeError() { return CaptionContraseñaErronea; }
        
        public void mostrar() { VetCare.setVisible(true); }

        public void cerrar()  { VetCare.dispose(); }
}

        public void cerrar()  { VetCare.dispose(); }
}

