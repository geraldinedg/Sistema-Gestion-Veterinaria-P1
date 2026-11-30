package Vista.VetCareIniciarSesion;

import java.awt.EventQueue;
import Controladores.VetCareInicioSesion.InicioSesionControlador;
import Modelos.UsuarioModelo;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JLayeredPane;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.border.LineBorder;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.JPasswordField;
import java.awt.Button;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.CompoundBorder;
import javax.swing.SwingConstants;

public class VetCareVentanaInicio {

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
					VetCareVentanaInicio window = new VetCareVentanaInicio();
					new InicioSesionControlador(window, new UsuarioModelo()); //CONTROLADOR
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
	public VetCareVentanaInicio() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		VetCare = new JFrame();
		VetCare.setTitle("VetCare");
		VetCare.setIconImage(Toolkit.getDefaultToolkit().getImage(VetCareVentanaInicio.class.getResource("/imagenes/Vetcarelogo2.png")));
		VetCare.getContentPane().setBackground(new Color(255, 250, 240));
		VetCare.getContentPane().setLayout(null);
		
		JLayeredPane capas = new JLayeredPane();
		capas.setBounds(0, 0, 923, 673);
		VetCare.getContentPane().add(capas);
		
		JLabel fondo1 = new JLabel("");
		fondo1.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/fondopatitas2.jpg")));
		fondo1.setBounds(0, -11, 226, 673);
		capas.add(fondo1);
		
		JLabel icono1 = new JLabel("");
		capas.setLayer(icono1, 4);
		icono1.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/perrita.png")));
		icono1.setBounds(618, 422, 269, 262);
		capas.add(icono1);
		
		JLabel fondo2 = new JLabel("");
		fondo2.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/fondopatitas2.jpg")));
		fondo2.setBounds(661, -11, 226, 695);
		capas.add(fondo2);
		
		JPanel panel_2 = new JPanel();
		capas.setLayer(panel_2, 3);
		panel_2.setLayout(null);
		panel_2.setBorder(new CompoundBorder(new LineBorder(new Color(119, 136, 153), 2), new LineBorder(new Color(192, 192, 192), 2)));
		panel_2.setBackground(new Color(255, 250, 250));
		panel_2.setBounds(225, 11, 437, 617);
		capas.add(panel_2);
		
		JLabel logo = new JLabel("");
		logo.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/Imagenes/logoVetcare.png")));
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
		textoinicio.setFont(new Font("Constantia", Font.BOLD, 15));
		textoinicio.setBounds(109, 387, 130, 14);
		panel_2.add(textoinicio);
		
		
		rolElegido = new JComboBox<String>();
		rolElegido.setModel(new DefaultComboBoxModel<String>(
		        new String[] {" Administrador", " Veterinario", " Asistente", " Coordinador"}));
	
		
		rolElegido.setBackground(new Color(255, 240, 245));
		rolElegido.setFont(new Font("Constantia", Font.BOLD, 11));
		rolElegido.setForeground(new Color(119, 136, 153));
		rolElegido.setBounds(109, 412, 224, 22);
		panel_2.add(rolElegido);
		
		JLabel icono3 = new JLabel("");
		icono3.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/gatitochiquito.png")));
		icono3.setBounds(185, 450, 171, 60);
		panel_2.add(icono3);
		
		JLabel texto = new JLabel("Ingrese su contraseña");
		texto.setForeground(Color.BLACK);
		texto.setFont(new Font("Constantia", Font.BOLD, 15));
		texto.setBounds(109, 456, 158, 14);
		panel_2.add(texto);
		
		JLabel icono4 = new JLabel("");
		icono4.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/gatitochiquito.png")));
		icono4.setBounds(129, 356, 171, 78);
		panel_2.add(icono4);
		
		JLabel texto2 = new JLabel("");
		texto2.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/patitas.png")));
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
		CaptionContraseñaErronea.setFont(new Font("Constantia", Font.PLAIN, 11));
		CaptionContraseñaErronea.setForeground(new Color(220, 20, 60));
		CaptionContraseñaErronea.setBounds(93, 498, 252, 20);
		panel_2.add(CaptionContraseñaErronea);
		
		CaptionContraseñaErronea.setVisible(false);//setVisible(true) cuando el usuario escriba la contraseña mal o no escriba alguna y precione Enter
		
		JLabel fondo3 = new JLabel("");
		fondo3.setBounds(225, 0, 437, 778);
		capas.add(fondo3);
		fondo3.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/fondopatitas2.jpg")));
		
		JLabel incono7 = new JLabel("");
		capas.setLayer(incono7, 3);
		incono7.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/gatitosestrellitas.png")));
		incono7.setBounds(-255, 312, 539, 350);
		capas.add(incono7);
		
		JLabel icono6 = new JLabel("");
		capas.setLayer(icono6, 3);
		icono6.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/gatitocafe.png")));
		icono6.setBounds(32, 239, 216, 219);
		capas.add(icono6);
		
		JLabel icono5 = new JLabel("");
		capas.setLayer(icono5, 2);
		icono5.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/perrita.png")));
		icono5.setBounds(522, 209, 365, 370);
		capas.add(icono5);
		
		JLabel fresas1 = new JLabel("");
		capas.setLayer(fresas1, 5);
		fresas1.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/fresitas.png")));
		fresas1.setBounds(35, 622, 319, 40);
		capas.add(fresas1);
		
		JLabel fresas2 = new JLabel("");
		capas.setLayer(fresas2, 5);
		fresas2.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/fresitas.png")));
		fresas2.setBounds(449, 622, 354, 40);
		capas.add(fresas2);
		
		JLabel fresas = new JLabel("");
		capas.setLayer(fresas, 4);
		fresas.setIcon(new ImageIcon(VetCareVentanaInicio.class.getResource("/imagenes/fresitas.png")));
		fresas.setBounds(250, 622, 354, 40);
		capas.add(fresas);
		VetCare.setBounds(210, 25, 900, 700);
		VetCare.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	//GETTERS PARA EL CONTROLADOR
	
	public JPasswordField getCampoContrasena() { return contraseñaInicio; }
	public JComboBox<String> getRolElegido() { return rolElegido; }
	public JButton getBotonEnter() { return botonEnter; }
	public Button getBotonSalida() { return botonSalida; }
	public JLabel getMensajeError() { return CaptionContraseñaErronea; }

	public void cerrar() { VetCare.dispose(); }
}