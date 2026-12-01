package Vista.VetCareAsistente; //Le añadi el Vista. delante, de nuevo, cambianelo si les genera problemas el nombre del package

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JPanel;
import javax.swing.JLayeredPane;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JTable;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import java.awt.SystemColor;
//EL JMenu que hay más abajo se supone que contiene las tres tabla principales, animales, dueños y participantes de campañas,
// dependiedo de la que elija el usuario le permitira visualizar lso datos,
//hasta el momento no hemos pensando en qué otra cosa puede realizar el asistente, sin que se repita(Más de lo que ya hemos hecho)
//Si el usuario no ha seleccionado una tabla se mostrara el Jtable vacio

public class VetCareMenuAsistente {

	private JFrame VetCareMenuAsistente;
	private JTextField textoBusqueda;
	private JTable tableDeAnimales;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VetCareMenuAsistente window = new VetCareMenuAsistente();
					window.VetCareMenuAsistente.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VetCareMenuAsistente() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		VetCareMenuAsistente = new JFrame();
		VetCareMenuAsistente.setTitle("VetCare");
		VetCareMenuAsistente.setIconImage(Toolkit.getDefaultToolkit().getImage(VetCareMenuAsistente.class.getResource("/ImagenesMenuAsistente/Vetcarelogo2.png")));
		VetCareMenuAsistente.setBounds(85, 25, 1200, 700);
		VetCareMenuAsistente.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		VetCareMenuAsistente.getContentPane().setLayout(null);
		VetCareMenuAsistente.setResizable(false);
		
		JLayeredPane layeredPane = new JLayeredPane();
		layeredPane.setBounds(0, 0, 1284, 661);
		VetCareMenuAsistente.getContentPane().add(layeredPane);
		
		JPanel panel = new JPanel();
		layeredPane.setLayer(panel, 2);
		panel.setBorder(new LineBorder(new Color(220, 220, 220), 2));
		panel.setBackground(new Color(255, 250, 250));
		panel.setBounds(70, 90, 1049, 476);
		layeredPane.add(panel);
		panel.setLayout(null);
		
		JScrollPane Busqueda = new JScrollPane();
		Busqueda.setBounds(27, 51, 992, 373);
		panel.add(Busqueda);
		
		tableDeAnimales = new JTable();
		tableDeAnimales.setFont(new Font("Dialog", Font.PLAIN, 14));
		tableDeAnimales.setBackground(new Color(255, 182, 193));
		Busqueda.setViewportView(tableDeAnimales);
		
		JMenuBar menuBarBusquedaAsistente = new JMenuBar();
		menuBarBusquedaAsistente.setBounds(27, 22, 891, 30);
		menuBarBusquedaAsistente.setBackground(new Color(245, 245, 245));
		menuBarBusquedaAsistente.setFont(new Font("Dialog", Font.PLAIN, 12));
		panel.add(menuBarBusquedaAsistente);
		
		JMenu tituloJMenu = new JMenu("Menú acciones");
		tituloJMenu.setForeground(new Color(219, 112, 147));
		tituloJMenu.setBackground(new Color(255, 240, 245));
		tituloJMenu.setFont(new Font("Dialog", Font.BOLD, 15));
		menuBarBusquedaAsistente.add(tituloJMenu);
		
		JMenuItem tablaDeAnimales = new JMenuItem("Animales");
		tablaDeAnimales.setForeground(new Color(0, 0, 0));
		tablaDeAnimales.setFont(new Font("Dialog", Font.PLAIN, 12));
		tablaDeAnimales.setBackground(new Color(245, 245, 245));
		tituloJMenu.add(tablaDeAnimales);
		
		JMenuItem tablaDeDueños = new JMenuItem("Dueños\r\n");
		tablaDeDueños.setForeground(new Color(0, 0, 0));
		tablaDeDueños.setFont(new Font("Dialog", Font.PLAIN, 12));
		tablaDeDueños.setBackground(new Color(245, 245, 245));
		tituloJMenu.add(tablaDeDueños);
		
		JMenuItem tablaDeParticipantesCampaña = new JMenuItem("Participantes");
		tablaDeParticipantesCampaña.setForeground(new Color(0, 0, 0));
		tablaDeParticipantesCampaña.setFont(new Font("Dialog", Font.PLAIN, 12));
		tablaDeParticipantesCampaña.setBackground(new Color(245, 245, 245));
		tituloJMenu.add(tablaDeParticipantesCampaña);
		
		textoBusqueda = new JTextField();
		menuBarBusquedaAsistente.add(textoBusqueda);
		textoBusqueda.setColumns(10);
		textoBusqueda.setBackground(new Color(255, 240, 245));
		
		JButton botonBuscarEnTabla = new JButton("Buscar");
		botonBuscarEnTabla.setBounds(909, 22, 110, 30);
		botonBuscarEnTabla.setBackground(new Color(220, 220, 220));
		botonBuscarEnTabla.setForeground(new Color(119, 136, 153));
		panel.add(botonBuscarEnTabla);
		botonBuscarEnTabla.setFont(new Font("Dialog", Font.BOLD, 15));
		
		JLabel fondo = new JLabel("");
		fondo.setIcon(new ImageIcon(VetCareMenuAsistente.class.getResource("/ImagenesMenuAsistente/fondopatitas6.jpg")));
		fondo.setBounds(0, 0, 600, 663);
		layeredPane.add(fondo);
		
		JLabel fondo_1 = new JLabel("");
		fondo_1.setIcon(new ImageIcon(VetCareMenuAsistente.class.getResource("/ImagenesMenuAsistente/fondopatitas6.jpg")));
		fondo_1.setBounds(453, 0, 777, 663);
		layeredPane.add(fondo_1);
		
		JLabel Texto = new JLabel("Asistente ");
		layeredPane.setLayer(Texto, 4);
		Texto.setFont(new Font("Dialog", Font.BOLD, 30));
		Texto.setBounds(121, 44, 169, 54);
		layeredPane.add(Texto);
		
		JButton botonVolver = new JButton("Volver");
		botonVolver.setBackground(new Color(220, 20, 60));
		botonVolver.setForeground(new Color(255, 255, 255));
		layeredPane.setLayer(botonVolver, 4);
		botonVolver.setBounds(70, 571, 238, 23);
		layeredPane.add(botonVolver);
		
		JButton botonEditarTabla = new JButton("Editar tabla\r\n");
		layeredPane.setLayer(botonEditarTabla, 4);
		botonEditarTabla.setForeground(Color.WHITE);
		botonEditarTabla.setBackground(new Color(128, 0, 128));
		botonEditarTabla.setBounds(950, 571, 169, 23);
		layeredPane.add(botonEditarTabla);
		
		JButton botonActualizarTabla_1 = new JButton("Actualizar tabla\r\n");
		layeredPane.setLayer(botonActualizarTabla_1, 3);
		botonActualizarTabla_1.setForeground(Color.WHITE);
		botonActualizarTabla_1.setBackground(SystemColor.controlDkShadow);
		botonActualizarTabla_1.setBounds(702, 571, 238, 23);
		layeredPane.add(botonActualizarTabla_1);
	}
}

