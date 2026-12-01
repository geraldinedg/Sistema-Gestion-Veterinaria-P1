package Vista.VetCareAdministrador;//cambiar el nombre de package si les causa problemas

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class VetCareMenuAdministrador {

	private JFrame menuAdministrador;
	private JButton botonVeterinario;
	private JButton botonCoordinador;
	private JButton botonAsistente;
	private JButton botonVolver;

	/**
	 * Launch the application.
	 */
	public static void abrir() {
		EventQueue.invokeLater(() -> {
			try {
				VetCareMenuAdministrador window = new VetCareMenuAdministrador();
				window.menuAdministrador.setVisible(true);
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
	public VetCareMenuAdministrador() {
		initialize();
	}

	private void initialize() {
		menuAdministrador = new JFrame();
		menuAdministrador.setBackground(new Color(255, 255, 255));
		menuAdministrador.setIconImage(Toolkit.getDefaultToolkit().getImage(VetCareMenuAdministrador.class.getResource("/ImagenesMenuAdministrador/Vetcarelogo2.png")));
		menuAdministrador.setTitle("VetCare");
		menuAdministrador.setBounds(85, 25, 1200, 700);
		menuAdministrador.setLocationRelativeTo(null);
		menuAdministrador.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		menuAdministrador.getContentPane().setLayout(null);
		menuAdministrador.setResizable(false); 

		JLayeredPane capasMenuAdministrador = new JLayeredPane();
		capasMenuAdministrador.setBounds(0, 0, 1184, 661);
		menuAdministrador.getContentPane().add(capasMenuAdministrador);

		JPanel menuUniversal = new JPanel();
		capasMenuAdministrador.setLayer(menuUniversal, 1);
		menuUniversal.setBackground(new Color(255, 240, 245));
		menuUniversal.setBorder(new LineBorder(new Color(255, 192, 203), 2, true));
		menuUniversal.setBounds(86, 56, 363, 545);
		capasMenuAdministrador.add(menuUniversal);
		menuUniversal.setLayout(null);

		JLabel logoVetCare = new JLabel("");
		logoVetCare.setBorder(new LineBorder(new Color(255, 255, 255), 15));
		logoVetCare.setHorizontalAlignment(SwingConstants.CENTER);
		logoVetCare.setIcon(new ImageIcon(new ImageIcon(VetCareMenuAdministrador.class.getResource("/ImagenesMenuAdministrador/foto de perfil.png")).getImage().getScaledInstance(150, 154, java.awt.Image.SCALE_SMOOTH)));
		logoVetCare.setBounds(82, 46, 200, 200);
		menuUniversal.add(logoVetCare);

		JLabel tituloBienvenida = new JLabel("Bienvenido administrador");
		tituloBienvenida.setHorizontalAlignment(SwingConstants.CENTER);
		tituloBienvenida.setForeground(Color.BLACK);
		tituloBienvenida.setFont(new Font("Dialog", Font.BOLD, 21));
		tituloBienvenida.setBounds(0, 257, 360, 28);
		menuUniversal.add(tituloBienvenida);

		JLabel subtitulo = new JLabel("Seleccione el área a consultar:");
		subtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		subtitulo.setForeground(new Color(119, 136, 153));
		subtitulo.setFont(new Font("Dialog", Font.BOLD, 15));
		subtitulo.setBounds(49, 292, 263, 20);
		menuUniversal.add(subtitulo);

		botonVeterinario = new JButton("Veterinario");
		botonVeterinario.setBorder(new LineBorder(new Color(119, 136, 153), 1, true));
		botonVeterinario.setFont(new Font("Dialog", Font.BOLD, 15));
		botonVeterinario.setBackground(new Color(255, 255, 255));
		botonVeterinario.setForeground(new Color(119, 136, 153));
		botonVeterinario.setBounds(53, 323, 255, 28);
		menuUniversal.add(botonVeterinario);

		botonCoordinador = new JButton("Coordinador");
		botonCoordinador.setBorder(new LineBorder(new Color(119, 136, 153), 1, true));
		botonCoordinador.setFont(new Font("Dialog", Font.BOLD, 15));
		botonCoordinador.setBackground(new Color(255, 255, 255));
		botonCoordinador.setForeground(new Color(119, 136, 153));
		botonCoordinador.setBounds(53, 362, 255, 28);
		menuUniversal.add(botonCoordinador);

		botonAsistente = new JButton("Asistente");
		botonAsistente.setBorder(new LineBorder(new Color(119, 136, 153), 1, true));
		botonAsistente.setFont(new Font("Dialog", Font.BOLD, 15));
		botonAsistente.setBackground(new Color(255, 255, 255));
		botonAsistente.setForeground(new Color(119, 136, 153));
		botonAsistente.setBounds(53, 401, 255, 28);
		menuUniversal.add(botonAsistente);

		botonVolver = new JButton("Cerrar Sesión");
		botonVolver.setFont(new Font("Dialog", Font.BOLD, 12));
		botonVolver.setBackground(new Color(220, 20, 60));
		botonVolver.setForeground(Color.WHITE);
		botonVolver.setBounds(82, 449, 200, 28);
		menuUniversal.add(botonVolver);

		JLabel fondo = new JLabel("");
		fondo.setFont(new Font("Dialog", Font.BOLD, 15));
		fondo.setIcon(new ImageIcon(VetCareMenuAdministrador.class.getResource("/ImagenesMenuAdministrador/fondopatitas.jpg")));
		fondo.setBounds(0, 0, 781, 661);
		capasMenuAdministrador.add(fondo);

		JLabel fondo2 = new JLabel("");
		fondo2.setForeground(new Color(119, 136, 153));
		capasMenuAdministrador.setLayer(fondo2, 0);
		fondo2.setIcon(new ImageIcon(VetCareMenuAdministrador.class.getResource("/ImagenesMenuAdministrador/fondopatitas.jpg")));
		fondo2.setBounds(736, 0, 615, 661);
		capasMenuAdministrador.add(fondo2);

		JPanel panelResumenAdmin = new JPanel();
		capasMenuAdministrador.setLayer(panelResumenAdmin, 1);
		panelResumenAdmin.setBackground(new Color(245, 245, 245));
		panelResumenAdmin.setBorder(new LineBorder(new Color(255, 192, 203), 2, true));
		panelResumenAdmin.setBounds(480, 35, 665, 585);
		capasMenuAdministrador.add(panelResumenAdmin);
		panelResumenAdmin.setLayout(null);

		JLabel lblTituloResumen = new JLabel("Resumen General del Sistema");
		lblTituloResumen.setForeground(Color.BLACK);
		lblTituloResumen.setFont(new Font("Dialog", Font.BOLD, 16));
		lblTituloResumen.setBounds(20, 15, 300, 25);
		panelResumenAdmin.add(lblTituloResumen);

		JPanel panelContador = new JPanel();
		panelContador.setBackground(new Color(176, 196, 222));
		panelContador.setBorder(new LineBorder(new Color(119, 136, 153), 2, true));
		panelContador.setBounds(273, 12, 372, 36);
		panelResumenAdmin.add(panelContador);
		panelContador.setLayout(null);

		JLabel lblContadorAnimales = new JLabel("Animales registrados: 0");
		lblContadorAnimales.setHorizontalAlignment(SwingConstants.CENTER);
		lblContadorAnimales.setForeground(Color.BLACK);
		lblContadorAnimales.setFont(new Font("Dialog", Font.BOLD, 13));
		lblContadorAnimales.setBounds(10, 6, 200, 24);
		panelContador.add(lblContadorAnimales);

		JLabel lblCampanas = new JLabel("Campañas Disponibles:");
		lblCampanas.setForeground(Color.BLACK);
		lblCampanas.setFont(new Font("Dialog", Font.BOLD, 13));
		lblCampanas.setBounds(20, 58, 250, 20);
		panelResumenAdmin.add(lblCampanas);

		JScrollPane scrollCampanas = new JScrollPane();
		scrollCampanas.setBounds(20, 82, 625, 195);
		panelResumenAdmin.add(scrollCampanas);

		JTable tablaCampanasAdmin = new JTable();
		tablaCampanasAdmin.setModel(new javax.swing.table.DefaultTableModel(
			new Object[][] {},
			new String[] { "Campaña", "Organización Auspiciante" }
		));
		scrollCampanas.setViewportView(tablaCampanasAdmin);

		
		JLabel lblAnimales = new JLabel("Animales Registrados en el Sistema:");
		lblAnimales.setBackground(new Color(176, 196, 222));
		lblAnimales.setForeground(Color.BLACK);
		lblAnimales.setFont(new Font("Dialog", Font.BOLD, 13));
		lblAnimales.setBounds(20, 295, 300, 20);
		panelResumenAdmin.add(lblAnimales);

		JScrollPane scrollAnimales = new JScrollPane();
		scrollAnimales.setBounds(20, 320, 625, 240);
		panelResumenAdmin.add(scrollAnimales);

		JTable tablaAnimalesAdmin = new JTable();
		tablaAnimalesAdmin.setForeground(new Color(219, 112, 147));
		tablaAnimalesAdmin.setModel(new javax.swing.table.DefaultTableModel(
			new Object[][] {},
			new String[] { "Nombre", "Género", "Raza" }
		));
		scrollAnimales.setViewportView(tablaAnimalesAdmin);

	}
}

	}
}
