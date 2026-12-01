package Vista.menuVeterinario1_2; //le añadí el Vista. al package, fijense en eso, 

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JLayeredPane;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.SystemColor;

public class VetCareVentanaVeterinario1_2 {

	private JFrame VetCareVeterinario;
	private JTextField nombreAnimal;
	private JTextField nombreDueño;
	private final ButtonGroup grupoBotonesEspecie = new ButtonGroup();
	private final ButtonGroup grupoBotonesGenero = new ButtonGroup();
	private final ButtonGroup gruposBotonesSaludAnimal = new ButtonGroup();
	private final ButtonGroup grupoBotonesEsterilizado = new ButtonGroup();
	private JTextField busquedaAnimales;
	private JTable tablaDeAnimales;
	private JTextField nombreDueñoRegistro;
	private JTextField idDueño;
	private JTextField buscarDueños;
	private JTable tablaDeDueños;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VetCareVentanaVeterinario1_2 window = new VetCareVentanaVeterinario1_2();
					window.VetCareVeterinario.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VetCareVentanaVeterinario1_2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		VetCareVeterinario = new JFrame();
		VetCareVeterinario.setTitle("VetCare");
		VetCareVeterinario.setIconImage(Toolkit.getDefaultToolkit().getImage(VetCareVentanaVeterinario1_2.class.getResource("/Imagenes/Vetcarelogo2.png")));
		VetCareVeterinario.setBounds(85, 25, 1200, 700);
		VetCareVeterinario.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		VetCareVeterinario.getContentPane().setLayout(null);
		VetCareVeterinario.setResizable(false);//Esto es para desactivar el botón de pantalla completa
		
		JLayeredPane capas = new JLayeredPane();
		capas.setBounds(0, 0, 1219, 693);
		VetCareVeterinario.getContentPane().add(capas);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(119, 136, 153), 2, true));
		capas.setLayer(panel, 1);
		panel.setBackground(new Color(255, 240, 245));
		panel.setBounds(107, 28, 944, 603);
		capas.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(VetCareVentanaVeterinario1_2.class.getResource("/Imagenes/Vetcarelogo2.png")));
		lblNewLabel.setBounds(72, 23, 221, 201);
		panel.add(lblNewLabel);
		
		JLabel titulo = new JLabel("Veterinario");
		titulo.setBackground(new Color(112, 128, 144));
		titulo.setForeground(SystemColor.inactiveCaptionText);
		titulo.setFont(new Font("Dialog", Font.BOLD, 22));
		titulo.setBounds(29, 176, 124, 48);
		panel.add(titulo);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new LineBorder(new Color(211, 211, 211), 2));
		panel_1.setBackground(new Color(245, 245, 245));
		panel_1.setBounds(343, 23, 578, 551);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel texto1 = new JLabel("Nombre:");
		texto1.setBounds(16, 54, 59, 18);
		panel_1.add(texto1);
		texto1.setFont(new Font("Dialog", Font.BOLD, 12));
		
		nombreAnimal = new JTextField();
		nombreAnimal.setBackground(new Color(255, 182, 193));
		nombreAnimal.setBounds(16, 71, 148, 20);
		panel_1.add(nombreAnimal);
		nombreAnimal.setColumns(10);
		
		JLabel texto2 = new JLabel("Dueño:");
		texto2.setFont(new Font("Dialog", Font.BOLD, 12));
		texto2.setBounds(16, 102, 106, 18);
		panel_1.add(texto2);
		
		nombreDueño = new JTextField();
		nombreDueño.setBackground(new Color(255, 192, 203));
		nombreDueño.setColumns(10);
		nombreDueño.setBounds(16, 119, 148, 20);
		panel_1.add(nombreDueño);
		
		JRadioButton noTieneDueño = new JRadioButton("N/A");
		noTieneDueño.setBackground(SystemColor.inactiveCaption);
		noTieneDueño.setFont(new Font("Dialog", Font.BOLD, 12));
		noTieneDueño.setBounds(16, 153, 148, 23);
		panel_1.add(noTieneDueño);
		
		JLabel texto3 = new JLabel("Especie:");
		texto3.setFont(new Font("Dialog", Font.BOLD, 12));
		texto3.setBounds(30, 193, 106, 18);
		panel_1.add(texto3);
		
		JRadioButton esUnPerro = new JRadioButton("Perro");
		esUnPerro.setBackground(new Color(173, 216, 230));
		grupoBotonesEspecie.add(esUnPerro);
		esUnPerro.setBounds(98, 218, 66, 23);
		panel_1.add(esUnPerro);
		
		JRadioButton esUnGato = new JRadioButton("Gato");
		esUnGato.setBackground(SystemColor.inactiveCaption);
		esUnGato.setForeground(new Color(0, 0, 0));
		grupoBotonesEspecie.add(esUnGato);
		esUnGato.setBounds(16, 218, 80, 23);
		panel_1.add(esUnGato);
		
		JRadioButton esMacho = new JRadioButton("Macho");
		grupoBotonesGenero.add(esMacho);
		esMacho.setBackground(new Color(173, 216, 230));
		esMacho.setBounds(98, 335, 66, 23);
		panel_1.add(esMacho);
		
		JRadioButton esHembra = new JRadioButton("Hembra");
		grupoBotonesGenero.add(esHembra);
		esHembra.setBackground(new Color(255, 192, 203));
		esHembra.setForeground(Color.BLACK);
		esHembra.setBounds(16, 335, 80, 23);
		panel_1.add(esHembra);
		
		JLabel texto4 = new JLabel("Género:");
		texto4.setFont(new Font("Dialog", Font.BOLD, 12));
		texto4.setBounds(30, 310, 106, 18);
		panel_1.add(texto4);
		
		JLabel icono1 = new JLabel("");
		icono1.setIcon(new ImageIcon(new ImageIcon(VetCareVentanaVeterinario1_2.class.getResource("/Imagenes/cat.png")).getImage().getScaledInstance(60, 60, java.awt.Image.SCALE_SMOOTH)));
		icono1.setBounds(30, 246, 66, 60);
		panel_1.add(icono1);
		
		JLabel icono1_1 = new JLabel("");
		icono1_1.setIcon(new ImageIcon(new ImageIcon(VetCareVentanaVeterinario1_2.class.getResource("/Imagenes/perritohueso.png")).getImage().getScaledInstance(80, 80, java.awt.Image.SCALE_SMOOTH)));
		icono1_1.setBounds(86, 248, 66, 60);
		panel_1.add(icono1_1);
		
		JLabel texto5 = new JLabel("Raza:");
		texto5.setFont(new Font("Dialog", Font.BOLD, 12));
		texto5.setBounds(235, 54, 39, 18);
		panel_1.add(texto5);
		
		JComboBox comboBoxRazasPerro = new JComboBox();
		comboBoxRazasPerro.setBackground(new Color(255, 240, 245));
		comboBoxRazasPerro.setFont(new Font("Dialog", Font.PLAIN, 14));
		comboBoxRazasPerro.setModel(new DefaultComboBoxModel(new String[] {"chihuahua"}));
		comboBoxRazasPerro.setForeground(new Color(119, 136, 153));
		comboBoxRazasPerro.setBounds(212, 72, 148, 22);
		panel_1.add(comboBoxRazasPerro);
		
		JComboBox comboBoxRazasGato = new JComboBox();
		comboBoxRazasGato.setModel(new DefaultComboBoxModel(new String[] {"Calico"}));
		comboBoxRazasGato.setForeground(new Color(119, 136, 153));
		comboBoxRazasGato.setFont(new Font("Dialog", Font.PLAIN, 14));
		comboBoxRazasGato.setBackground(new Color(255, 240, 245));
		comboBoxRazasGato.setBounds(235, 72, 125, 22);
		panel_1.add(comboBoxRazasGato);
		comboBoxRazasGato.setVisible(false);//Este solo será visible si el usuario selecciona la especie Gato,
		
		JLabel texto6 = new JLabel("¿Esta esterilizado?");
		texto6.setFont(new Font("Dialog", Font.BOLD, 12));
		texto6.setBounds(388, 54, 134, 18);
		panel_1.add(texto6);
		
		JRadioButton noEstaEsterilizado = new JRadioButton("No");
		grupoBotonesEsterilizado.add(noEstaEsterilizado);
		noEstaEsterilizado.setBackground(new Color(216, 191, 216));
		noEstaEsterilizado.setBounds(456, 71, 80, 23);
		panel_1.add(noEstaEsterilizado);
		
		JRadioButton estaEsterilizado = new JRadioButton("Sí");
		grupoBotonesEsterilizado.add(estaEsterilizado);
		estaEsterilizado.setForeground(Color.BLACK);
		estaEsterilizado.setBackground(SystemColor.inactiveCaption);
		estaEsterilizado.setBounds(375, 71, 93, 23);
		panel_1.add(estaEsterilizado);
		
		JLabel subTitulo = new JLabel("Estado de Salud");
		subTitulo.setHorizontalTextPosition(SwingConstants.LEFT);
		subTitulo.setForeground(SystemColor.menuText);
		subTitulo.setFont(new Font("Dialog", Font.BOLD, 13));
		subTitulo.setBounds(191, 110, 134, 23);
		panel_1.add(subTitulo);
		
		JCheckBox siEstaSano = new JCheckBox("<html>Sano: No posee heridas visibles ni infecciones, tiene un peso adecuado y todas sus vacunas en regla.<html>");
		gruposBotonesSaludAnimal.add(siEstaSano);
		siEstaSano.setBackground(SystemColor.inactiveCaption);
		siEstaSano.setFont(new Font("Dialog", Font.PLAIN, 12));
		siEstaSano.setVerticalAlignment(SwingConstants.TOP);
		siEstaSano.setBounds(191, 136, 369, 50);
		panel_1.add(siEstaSano);
		
		JCheckBox siRequiereTratamiento = new JCheckBox("<html>Requiere tratamieto: el animal presenta\r\ndeshidratación, desnutrición o heridas visibles.<html>");
		gruposBotonesSaludAnimal.add(siRequiereTratamiento);
		siRequiereTratamiento.setBackground(SystemColor.inactiveCaption);
		siRequiereTratamiento.setFont(new Font("Dialog", Font.PLAIN, 12));
		siRequiereTratamiento.setVerticalAlignment(SwingConstants.TOP);
		siRequiereTratamiento.setBounds(191, 202, 369, 50);
		panel_1.add(siRequiereTratamiento);
		
		JCheckBox requiereAtencionUrgente = new JCheckBox("<html>Requiere Atención medica urgente: derivar\r\na un especialista.<html>");
		gruposBotonesSaludAnimal.add(requiereAtencionUrgente);
		requiereAtencionUrgente.setBackground(SystemColor.inactiveCaption);
		requiereAtencionUrgente.setFont(new Font("Dialog", Font.PLAIN, 12));
		requiereAtencionUrgente.setVerticalAlignment(SwingConstants.TOP);
		requiereAtencionUrgente.setBounds(191, 266, 369, 50);
		panel_1.add(requiereAtencionUrgente);
		
		JButton GuardarEstadoSalud = new JButton("Guardar");
		GuardarEstadoSalud.setForeground(new Color(0, 0, 0));
		GuardarEstadoSalud.setBackground(new Color(112, 128, 144));
		GuardarEstadoSalud.setBounds(191, 323, 172, 35);
		panel_1.add(GuardarEstadoSalud);
		
		JButton CancelarEstadoSalud = new JButton("Cancelar");
		CancelarEstadoSalud.setForeground(new Color(255, 255, 255));
		CancelarEstadoSalud.setBackground(new Color(220, 20, 60));
		CancelarEstadoSalud.setBounds(375, 323, 185, 35);
		panel_1.add(CancelarEstadoSalud);
		
		JLabel texto7 = new JLabel("Buscar Animales");
		texto7.setForeground(new Color(0, 0, 0));
		texto7.setFont(new Font("Dialog", Font.BOLD, 14));
		texto7.setBounds(16, 368, 120, 18);
		panel_1.add(texto7);
		
		busquedaAnimales = new JTextField();
		busquedaAnimales.setBounds(145, 369, 415, 20);
		panel_1.add(busquedaAnimales);
		busquedaAnimales.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(16, 395, 544, 142);
		panel_1.add(scrollPane);
		
		tablaDeAnimales = new JTable();
		tablaDeAnimales.setBackground(new Color(216, 191, 216));
		tablaDeAnimales.setForeground(new Color(119, 136, 153));
		scrollPane.setRowHeaderView(tablaDeAnimales);
		
		JLabel titulo_1 = new JLabel("Consulta General ");
		titulo_1.setForeground(new Color(219, 112, 147));
		titulo_1.setFont(new Font("Dialog", Font.BOLD, 16));
		titulo_1.setBounds(16, 0, 148, 35);
		panel_1.add(titulo_1);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBorder(new LineBorder(new Color(220, 220, 220), 2));
		lblNewLabel_1.setBounds(191, 46, 366, 60);
		panel_1.add(lblNewLabel_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new LineBorder(new Color(220, 220, 220), 2));
		panel_2.setBackground(new Color(255, 250, 250));
		panel_2.setBounds(29, 223, 291, 323);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel texto8 = new JLabel("Nombre del dueño:");
		texto8.setBounds(10, 11, 130, 18);
		texto8.setFont(new Font("Dialog", Font.BOLD, 13));
		panel_2.add(texto8);
		
		nombreDueñoRegistro = new JTextField();
		nombreDueñoRegistro.setColumns(10);
		nombreDueñoRegistro.setBackground(new Color(255, 240, 245));
		nombreDueñoRegistro.setBounds(10, 29, 271, 20);
		panel_2.add(nombreDueñoRegistro);
		
		idDueño = new JTextField();
		idDueño.setColumns(10);
		idDueño.setBackground(new Color(255, 240, 245));
		idDueño.setBounds(10, 73, 271, 20);
		panel_2.add(idDueño);
		
		JLabel texto9 = new JLabel("ID del dueño:");
		texto9.setFont(new Font("Dialog", Font.BOLD, 12));
		texto9.setBounds(10, 52, 84, 18);
		panel_2.add(texto9);
		
		JLabel texto10 = new JLabel("Buscar Dueños:");
		texto10.setForeground(new Color(0, 0, 0));
		texto10.setFont(new Font("Dialog", Font.BOLD, 12));
		texto10.setBounds(10, 96, 111, 18);
		panel_2.add(texto10);
		
		buscarDueños = new JTextField();
		buscarDueños.setColumns(10);
		buscarDueños.setBackground(new Color(255, 240, 245));
		buscarDueños.setBounds(10, 112, 271, 20);
		panel_2.add(buscarDueños);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 143, 271, 142);
		panel_2.add(scrollPane_1);
		
		tablaDeDueños = new JTable();
		scrollPane_1.setViewportView(tablaDeDueños);
		
		JButton guardarInfoDueño = new JButton("Guardar");
		guardarInfoDueño.setForeground(new Color(25, 25, 112));
		guardarInfoDueño.setBackground(new Color(176, 196, 222));
		guardarInfoDueño.setBounds(10, 288, 130, 24);
		panel_2.add(guardarInfoDueño);
		
		JButton editarInfoDueño = new JButton("Editar");
		editarInfoDueño.setForeground(SystemColor.textText);
		editarInfoDueño.setBackground(new Color(112, 128, 144));
		editarInfoDueño.setBounds(151, 288, 130, 24);
		panel_2.add(editarInfoDueño);
		
		JButton botonVolverFrameInicial = new JButton("Cerrar sesión");
		botonVolverFrameInicial.setBackground(new Color(220, 20, 60));
		botonVolverFrameInicial.setForeground(new Color(255, 255, 255));
		botonVolverFrameInicial.setFont(new Font("Tahoma", Font.PLAIN, 11));
		botonVolverFrameInicial.setBounds(29, 551, 291, 23);
		panel.add(botonVolverFrameInicial);
		
		JLabel fondo1 = new JLabel("");
		fondo1.setIcon(new ImageIcon(VetCareVentanaVeterinario1_2.class.getResource("/Imagenes/fondopatitas.jpg")));
		fondo1.setBounds(0, -12, 654, 716);
		capas.add(fondo1);
		
		JLabel fondo2 = new JLabel("");
		capas.setLayer(fondo2, 1);
		fondo2.setBounds(468, -12, 839, 716);
		capas.add(fondo2);
		fondo2.setIcon(new ImageIcon(VetCareVentanaVeterinario1_2.class.getResource("/Imagenes/fondopatitas.jpg")));
	}
}
