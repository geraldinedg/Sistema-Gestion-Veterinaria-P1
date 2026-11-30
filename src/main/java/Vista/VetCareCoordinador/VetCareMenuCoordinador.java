package Vista.VetCareCoordinador;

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
	import javax.swing.JTextField;
	import javax.swing.border.LineBorder;

import Controladores.VetCareCoordinador.CampanaControlador;
import Modelos.CampanaModelo;
import Controladores.VetCareCoordinador.ParticipanteControlador;
import Modelos.ParticipanteModelo;

import javax.swing.JScrollPane;
	import javax.swing.JTable;
	import javax.swing.JButton;
	import javax.swing.JRadioButton;
	import javax.swing.ButtonGroup;
	import javax.swing.JComboBox;
	import javax.swing.DefaultComboBoxModel;

	public class VetCareMenuCoordinador {

		private JFrame VetCareCoordinador;
		private JTextField nombreCampaña;
		private JTextField orgNombre;
		private JTextField buscarCampaña;
		private JTable tablaDeCampañas;
		private JTextField nombreParticipante;
		private JTextField idParticipante;
		private JTextField buscarParticipantes;
		private JTextField nombre;
		private final ButtonGroup grupoBontonesEspecieParticipantes = new ButtonGroup();
		private final ButtonGroup grupoBotonesGeneroParticipantes = new ButtonGroup();
		private JTable tablaDeParticipantes;
		private JButton botonGuardarCampanas;
		private JButton botonEditarCampana;
		private JButton botonGuardarParticipantes;
		private JButton botonCancelarParticipantes;
		private JButton botonEditarParticipantes;
		private JRadioButton esUnGato;
		private JRadioButton esUnPerro;
		private JRadioButton esHembra;
		private JRadioButton esMacho;
		//CAMBIO//
		//private JComboBox<String> comboBoxRazasGatos;
		//private JComboBox<String> comboBoxRazasPerros;//
		private JTextField campoRaza;
		

		/**
		 * Launch the application.
		 */
		public static void abrir() {
		    EventQueue.invokeLater(() -> {
		        try {
		            VetCareMenuCoordinador window = new VetCareMenuCoordinador();
		            CampanaModelo campanaModelo = new CampanaModelo();
		            new CampanaControlador(window, campanaModelo);
		            new ParticipanteControlador(window, new ParticipanteModelo(), campanaModelo);
		            window.VetCareCoordinador.setVisible(true);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    });
		}

		/**
		 * Create the application.
		 */
		public static void main(String[] args) {
		    abrir();
		}
		/**
		 * Initialize the contents of the frame.
		 */
		public VetCareMenuCoordinador() {
		    initialize();
		}
		private void initialize() {
			VetCareCoordinador = new JFrame();
			VetCareCoordinador.setIconImage(Toolkit.getDefaultToolkit().getImage(VetCareMenuCoordinador.class.getResource("/imagenes/logoVetcare.png")));
			VetCareCoordinador.setTitle("VetCare");
			VetCareCoordinador.setBounds(210, 25, 900, 700);
			VetCareCoordinador.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			VetCareCoordinador.getContentPane().setLayout(null);
			
			JLayeredPane capas = new JLayeredPane();
			capas.setBounds(0, 0, 884, 661);
			VetCareCoordinador.getContentPane().add(capas);
			
			JLabel fondo = new JLabel("");
			fondo.setIcon(new ImageIcon(VetCareMenuCoordinador.class.getResource("/imagenes/fonfopatitas4.jpg")));
			fondo.setBounds(0, 0, 600, 704);
			capas.add(fondo);
			
			JPanel panel = new JPanel();
			panel.setForeground(new Color(219, 112, 147));
			panel.setBorder(new LineBorder(new Color(255, 192, 203), 2, true));
			capas.setLayer(panel, 1);
			panel.setBackground(new Color(255, 240, 245));
			panel.setBounds(55, 24, 770, 626);
			capas.add(panel);
			panel.setLayout(null);
			
			JLabel icono1 = new JLabel("");
			icono1.setIcon(new ImageIcon(VetCareMenuCoordinador.class.getResource("/imagenes/Vetcarelogo2.png")));
			icono1.setBounds(25, 0, 214, 206);
			panel.add(icono1);
			
			JPanel panelCampaña = new JPanel();
			panelCampaña.setBackground(new Color(245, 245, 245));
			panelCampaña.setBorder(new LineBorder(new Color(220, 220, 220), 2));
			panelCampaña.setBounds(10, 201, 254, 342);
			panel.add(panelCampaña);
			panelCampaña.setLayout(null);
			
			JLabel titulo = new JLabel("Registro de campañas:");
			titulo.setForeground(new Color(0, 0, 0));
			titulo.setBounds(10, 11, 194, 23);
			panelCampaña.add(titulo);
			titulo.setFont(new Font("Constantia", Font.BOLD, 15));
			
			JLabel texto = new JLabel("Campaña:");
			texto.setForeground(new Color(176, 224, 230));
			texto.setBounds(10, 45, 85, 18);
			panelCampaña.add(texto);
			texto.setFont(new Font("Constantia", Font.BOLD, 13));
			
			nombreCampaña = new JTextField();
			nombreCampaña.setBounds(34, 64, 210, 20);
			panelCampaña.add(nombreCampaña);
			nombreCampaña.setColumns(10);
			nombreCampaña.setBackground(new Color(176, 224, 230));
			
			JLabel texto2 = new JLabel("Organización Auspiciante:");
			texto2.setForeground(new Color(176, 196, 222));
			texto2.setFont(new Font("Constantia", Font.BOLD, 13));
			texto2.setBounds(10, 95, 175, 18);
			panelCampaña.add(texto2);
			
			orgNombre = new JTextField();
			orgNombre.setColumns(10);
			orgNombre.setBackground(new Color(176, 224, 230));
			orgNombre.setBounds(34, 114, 210, 20);
			panelCampaña.add(orgNombre);
			
			JLabel texto3 = new JLabel("Buscar Campañas Disponibles:");
			texto3.setForeground(new Color(119, 136, 153));
			texto3.setFont(new Font("Constantia", Font.BOLD, 13));
			texto3.setBounds(10, 145, 194, 18);
			panelCampaña.add(texto3);
			
			buscarCampaña = new JTextField();
			buscarCampaña.setColumns(10);
			buscarCampaña.setBackground(new Color(176, 224, 230));
			buscarCampaña.setBounds(10, 162, 234, 20);
			panelCampaña.add(buscarCampaña);
			
			JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 191, 234, 121);
			panelCampaña.add(scrollPane);
			
			tablaDeCampañas = new JTable();
			scrollPane.setViewportView(tablaDeCampañas);//Poner el OpcionPane con la informacion que hay en el diaargma de frontend
			
			botonGuardarCampanas = new JButton("Guardar");
			botonGuardarCampanas.setBackground(new Color(173, 216, 230));
			botonGuardarCampanas.setForeground(new Color(32, 178, 170));
			botonGuardarCampanas.setBounds(10, 312, 118, 23);
			panelCampaña.add(botonGuardarCampanas);
			
			botonEditarCampana = new JButton("Editar");
			botonEditarCampana.setBackground(new Color(176, 196, 222));
			botonEditarCampana.setForeground(new Color(70, 130, 180));
			botonEditarCampana.setBounds(126, 312, 118, 23);
			panelCampaña.add(botonEditarCampana);
			
			JPanel panelParticipantes = new JPanel();
			panelParticipantes.setLayout(null);
			panelParticipantes.setBorder(new LineBorder(new Color(220, 220, 220), 2));
			panelParticipantes.setBackground(new Color(245, 245, 245));
			panelParticipantes.setBounds(274, 206, 486, 382);
			panel.add(panelParticipantes);
			
			JLabel titulo2 = new JLabel("Registro de Participantes");
			titulo2.setForeground(Color.BLACK);
			titulo2.setFont(new Font("Constantia", Font.BOLD, 15));
			titulo2.setBounds(10, 11, 194, 23);
			panelParticipantes.add(titulo2);
			
			JLabel texto4 = new JLabel("Dueño:");
			texto4.setForeground(new Color(0, 0, 0));
			texto4.setFont(new Font("Constantia", Font.BOLD, 13));
			texto4.setBounds(10, 45, 85, 18);
			panelParticipantes.add(texto4);
			
			nombreParticipante = new JTextField();
			nombreParticipante.setForeground(new Color(0, 0, 0));
			nombreParticipante.setColumns(10);
			nombreParticipante.setBackground(new Color(255, 182, 193));
			nombreParticipante.setBounds(10, 63, 111, 20);
			panelParticipantes.add(nombreParticipante);
			
			JLabel texto5 = new JLabel("Campaña a la que asistirá:");
			texto5.setForeground(new Color(0, 0, 0));
			texto5.setFont(new Font("Constantia", Font.BOLD, 13));
			texto5.setBounds(10, 94, 167, 18);
			panelParticipantes.add(texto5);
			
			idParticipante = new JTextField();
			idParticipante.setColumns(10);
			idParticipante.setBackground(new Color(255, 182, 193));
			idParticipante.setBounds(10, 114, 232, 20);
			panelParticipantes.add(idParticipante);
			
			JLabel texto9 = new JLabel("Buscar Participantes Registrados:");
			texto9.setForeground(new Color(119, 136, 153));
			texto9.setFont(new Font("Constantia", Font.BOLD, 13));
			texto9.setBounds(10, 145, 217, 18);
			panelParticipantes.add(texto9);
			
			buscarParticipantes = new JTextField();
			buscarParticipantes.setColumns(10);
			buscarParticipantes.setBackground(new Color(255, 192, 203));
			buscarParticipantes.setBounds(10, 162, 466, 20);
			panelParticipantes.add(buscarParticipantes);
			
			JScrollPane scrollPane2 = new JScrollPane();
			scrollPane2.setBounds(10, 191, 466, 146);
			panelParticipantes.add(scrollPane2);
			
			tablaDeParticipantes = new JTable();
			scrollPane2.setViewportView(tablaDeParticipantes);
			
			botonGuardarParticipantes = new JButton("Guardar");
			botonGuardarParticipantes.setForeground(new Color(219, 112, 147));
			botonGuardarParticipantes.setBackground(new Color(255, 192, 203));
			botonGuardarParticipantes.setBounds(10, 348, 118, 23);
			panelParticipantes.add(botonGuardarParticipantes);
			
			botonCancelarParticipantes = new JButton("Cancelar");
			botonCancelarParticipantes.setForeground(new Color(70, 130, 180));
			botonCancelarParticipantes.setBackground(new Color(176, 196, 222));
			botonCancelarParticipantes.setBounds(126, 348, 118, 23);
			panelParticipantes.add(botonCancelarParticipantes);
			
			JLabel texto6 = new JLabel("Animal:");
			texto6.setForeground(new Color(0, 0, 0));
			texto6.setFont(new Font("Constantia", Font.BOLD, 13));
			texto6.setBounds(135, 45, 66, 18);
			panelParticipantes.add(texto6);
			
			esUnGato = new JRadioButton("Gato");
			grupoBontonesEspecieParticipantes.add(esUnGato);
			esUnGato.setForeground(Color.BLACK);
			esUnGato.setBackground(new Color(255, 240, 245));
			esUnGato.setBounds(320, 25, 80, 23);
			panelParticipantes.add(esUnGato);
			
			esMacho = new JRadioButton("Macho");
			grupoBotonesGeneroParticipantes.add(esMacho);
			esMacho.setBackground(new Color(173, 216, 230));
			esMacho.setBounds(402, 60, 66, 23);
			panelParticipantes.add(esMacho);
			
			JLabel texto7 = new JLabel("Especie:");
			texto7.setFont(new Font("Constantia", Font.BOLD, 14));
			texto7.setBounds(258, 29, 66, 18);
			panelParticipantes.add(texto7);
			
			esUnPerro = new JRadioButton("Perro");
			grupoBontonesEspecieParticipantes.add(esUnPerro);
			esUnPerro.setBackground(new Color(173, 216, 230));
			esUnPerro.setBounds(402, 25, 66, 23);
			panelParticipantes.add(esUnPerro);
			
			esHembra = new JRadioButton("Hembra");
			grupoBotonesGeneroParticipantes.add(esHembra);
			esHembra.setForeground(Color.BLACK);
			esHembra.setBackground(new Color(255, 192, 203));
			esHembra.setBounds(320, 60, 80, 23);
			panelParticipantes.add(esHembra);
			
			JLabel texto8 = new JLabel("Genero:");
			texto8.setFont(new Font("Constantia", Font.BOLD, 14));
			texto8.setBounds(258, 66, 66, 18);
			panelParticipantes.add(texto8);
			
			nombre = new JTextField();
			nombre.setForeground(Color.BLACK);
			nombre.setColumns(10);
			nombre.setBackground(new Color(255, 182, 193));
			nombre.setBounds(131, 63, 111, 20);
			panelParticipantes.add(nombre);
			
			JLabel texto10 = new JLabel("Raza:");
			texto10.setForeground(Color.BLACK);
			texto10.setFont(new Font("Constantia", Font.BOLD, 13));
			texto10.setBounds(258, 94, 49, 18);
			panelParticipantes.add(texto10);
			
			//comboBoxRazasGatos = new JComboBox<String>();///
			//comboBoxRazasGatos.setBackground(new Color(255, 240, 245));
			//comboBoxRazasGatos.setForeground(new Color(119, 136, 153));
			//comboBoxRazasGatos.setFont(new Font("Constantia", Font.PLAIN, 12));
			//comboBoxRazasGatos.setModel(new DefaultComboBoxModel(new String[] {"Calico"}));
			//comboBoxRazasGatos.setBounds(258, 115, 210, 22);
			//panelParticipantes.add(comboBoxRazasGatos);
			

			//comboBoxRazasPerros = new JComboBox<String>();
			//comboBoxRazasPerros.setModel(new DefaultComboBoxModel(new String[] {"chihuahua"}));
			//comboBoxRazasPerros.setForeground(new Color(119, 136, 153));
			//comboBoxRazasPerros.setFont(new Font("Constantia", Font.PLAIN, 12));
			//comboBoxRazasPerros.setBounds(258, 115, 210, 22);
			//panelParticipantes.add(comboBoxRazasPerros);
			//comboBoxRazasPerros.setVisible(false);//hacer visible dependiendo de la especie del animal
			
			campoRaza = new JTextField();
			campoRaza.setForeground(Color.BLACK);
			campoRaza.setBackground(new Color(255, 182, 193));
			campoRaza.setColumns(10);
			campoRaza.setBounds(258, 115, 210, 22);
			panelParticipantes.add(campoRaza);
			
			botonEditarParticipantes = new JButton("Editar");//Concetar un OpcionPane al boton, con la informacion del diagrama frontend
			botonEditarParticipantes.setForeground(new Color(47, 79, 79));
			botonEditarParticipantes.setBackground(new Color(95, 158, 160));
			botonEditarParticipantes.setBounds(338, 348, 138, 23);
			panelParticipantes.add(botonEditarParticipantes);
			
			JLabel icono2 = new JLabel("VetCare");
			icono2.setFont(new Font("Constantia", Font.BOLD, 40));
			icono2.setForeground(new Color(219, 112, 147));
			icono2.setBounds(160, 69, 337, 73);
			panel.add(icono2);
			
			JButton botonDeInicio = new JButton("Cerrar sesión");
			botonDeInicio.setBackground(new Color(220, 20, 60));
			botonDeInicio.setForeground(new Color(139, 0, 0));
			botonDeInicio.setBounds(25, 554, 230, 23);
			panel.add(botonDeInicio);
			
			JLabel icono3 = new JLabel("");
			icono3.setIcon(new ImageIcon(VetCareMenuCoordinador.class.getResource("/imagenes/gatitorubio.png")));
			icono3.setBounds(423, -12, 355, 333);
			panel.add(icono3);
			
			JLabel icono4 = new JLabel("");
			icono4.setIcon(new ImageIcon(VetCareMenuCoordinador.class.getResource("/imagenes/estrellita2.png")));
			icono4.setBounds(220, 111, 242, 65);
			panel.add(icono4);
			
			JLabel fondo2 = new JLabel("");
			fondo2.setIcon(new ImageIcon(VetCareMenuCoordinador.class.getResource("/imagenes/fonfopatitas4.jpg")));
			fondo2.setBounds(597, 0, 287, 661);
			capas.add(fondo2);
		}
		
		//GETTERS DEL CONTROLADORS//
		public JTextField getCampoNombreCampana() { return nombreCampaña; }
		public JTextField getCampoOrganizacion() { return orgNombre; }
		public JTextField getCampoBuscarCampana() { return buscarCampaña; }
		public JTable getTablaCampanas() { return tablaDeCampañas; }
		public JButton getBotonGuardarCampana() { return botonGuardarCampanas; }
		public JButton getBotonEditarCampana() { return botonEditarCampana; }
		
		public JTextField getCampoDueno() { return nombreParticipante; }
		public JTextField getCampoAnimal() { return nombre; }
		public JTextField getCampoCampanaParticipante() { return idParticipante; }
		public JTextField getCampoBuscarParticipantes() { return buscarParticipantes; }
		public JTable getTablaParticipantes() { return tablaDeParticipantes; }
		public JButton getBotonGuardarParticipante() { return botonGuardarParticipantes; }
		public JButton getBotonEditarParticipante() { return botonEditarParticipantes; }
		public JButton getBotonCancelarParticipante() { return botonCancelarParticipantes; }
		public JRadioButton getRbGato() { return esUnGato; }
		public JRadioButton getRbPerro() { return esUnPerro; }
		public JRadioButton getRbHembra() { return esHembra; }
		public JRadioButton getRbMacho() { return esMacho; }
		//public JComboBox<String> getComboRazasGatos() { return comboBoxRazasGatos; }//
		//public JComboBox<String> getComboRazasPerros() { return comboBoxRazasPerros; }//
		public JTextField getCampoRaza() { return campoRaza; }

	}


