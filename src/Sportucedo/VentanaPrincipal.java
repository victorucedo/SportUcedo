package Sportucedo;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

/**
 * Ventana principal de SportUcedo. Guarda las listas de datos y contiene
 * la barra de menú y las cuatro pestañas.
 *
 * @author Víctor Ucedo
 */
public class VentanaPrincipal extends JFrame {

	// Colores que usan todas las pantallas
	public static final Color COLOR_FONDO = new Color(245, 245, 245);
	public static final Color COLOR_PRINCIPAL = new Color(40, 90, 150);

	// Los datos de la aplicación (se pierden al cerrar, no hay base de datos)
	private ArrayList<Socio> socios = new ArrayList<Socio>();
	private ArrayList<Actividad> actividades = new ArrayList<Actividad>();
	private ArrayList<Reserva> reservas = new ArrayList<Reserva>();

	private JTabbedPane pestanas;
	private PanelSocios panelSocios;
	private PanelReservas panelReservas;
	private PanelGraficas panelGraficas;
	private PanelOcupacion panelOcupacion;

	public VentanaPrincipal() {
		setTitle("SportUcedo - Gestión del gimnasio");
		setSize(950, 620);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		cargarActividades();
		crearMenu();

		panelSocios = new PanelSocios(this);
		panelReservas = new PanelReservas(this);
		panelGraficas = new PanelGraficas(this);
		panelOcupacion = new PanelOcupacion(this);

		pestanas = new JTabbedPane();
		pestanas.addTab("Socios", panelSocios);
		pestanas.addTab("Actividades y reservas", panelReservas);
		pestanas.addTab("Gráficas", panelGraficas);
		pestanas.addTab("Ocupación", panelOcupacion);
		add(pestanas);
	}

	// Catálogo precargado de actividades con su aforo máximo
	private void cargarActividades() {
		actividades.add(new Actividad("Yoga", 15));
		actividades.add(new Actividad("Spinning", 20));
		actividades.add(new Actividad("Pilates", 12));
		actividades.add(new Actividad("CrossFit", 10));
		actividades.add(new Actividad("Zumba", 25));
		actividades.add(new Actividad("Body Pump", 18));
	}

	private void crearMenu() {
		JMenuBar barraMenu = new JMenuBar();

		JMenu menuArchivo = new JMenu("Archivo");
		JMenuItem itemSalir = new JMenuItem("Salir");
		itemSalir.addActionListener(e -> salir());
		menuArchivo.add(itemSalir);

		JMenu menuIr = new JMenu("Ir a");
		JMenuItem itemSocios = new JMenuItem("Socios");
		JMenuItem itemReservas = new JMenuItem("Actividades y reservas");
		JMenuItem itemGraficas = new JMenuItem("Gráficas");
		JMenuItem itemOcupacion = new JMenuItem("Ocupación");
		itemSocios.addActionListener(e -> pestanas.setSelectedIndex(0));
		itemReservas.addActionListener(e -> pestanas.setSelectedIndex(1));
		itemGraficas.addActionListener(e -> pestanas.setSelectedIndex(2));
		itemOcupacion.addActionListener(e -> pestanas.setSelectedIndex(3));
		menuIr.add(itemSocios);
		menuIr.add(itemReservas);
		menuIr.add(itemGraficas);
		menuIr.add(itemOcupacion);

		JMenu menuAyuda = new JMenu("Ayuda");
		JMenuItem itemAcerca = new JMenuItem("Acerca de");
		itemAcerca.addActionListener(e -> JOptionPane.showMessageDialog(this,
				"SportUcedo\nGestión de un centro deportivo\nVíctor Ucedo - 2º DAM",
				"Acerca de", JOptionPane.INFORMATION_MESSAGE));
		menuAyuda.add(itemAcerca);

		barraMenu.add(menuArchivo);
		barraMenu.add(menuIr);
		barraMenu.add(menuAyuda);
		setJMenuBar(barraMenu);
	}

	private void salir() {
		int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres salir?",
				"Salir", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			System.exit(0);
		}
	}

	// Suma las plazas reservadas de una actividad (todos los días)
	public int getPlazasOcupadas(Actividad actividad) {
		int total = 0;
		for (Reserva r : reservas) {
			if (r.getActividad() == actividad) {
				total = total + r.getPlazas();
			}
		}
		return total;
	}

	// Comprueba si un socio tiene alguna reserva hecha
	public boolean tieneReservas(Socio socio) {
		for (Reserva r : reservas) {
			if (r.getSocio() == socio) {
				return true;
			}
		}
		return false;
	}

	// Se llama cuando cambian los socios: refresca el combo de la pestaña de reservas
	public void sociosModificados() {
		panelReservas.actualizarSocios();
	}

	// Se llama cuando se añade o se borra una reserva: refresca las demás pestañas
	public void reservasModificadas() {
		panelReservas.actualizarTablas();
		panelGraficas.repaint();
		panelOcupacion.actualizar();
	}

	public ArrayList<Socio> getSocios() {
		return socios;
	}

	public ArrayList<Actividad> getActividades() {
		return actividades;
	}

	public ArrayList<Reserva> getReservas() {
		return reservas;
	}
}
