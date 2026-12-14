package Sportucedo;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

/**
 * Ventana principal de SportUcedo. Contiene la barra de menú y las cuatro
 * pestañas.
 *
 * @author Víctor Ucedo
 */
public class VentanaPrincipal extends JFrame {

	private JTabbedPane pestanas;

	public VentanaPrincipal() {
		setTitle("SportUcedo - Gestión del gimnasio");
		setSize(950, 620);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		crearMenu();

		// De momento las pestañas están vacías, se irán rellenando
		pestanas = new JTabbedPane();
		pestanas.addTab("Socios", new JPanel());
		pestanas.addTab("Actividades y reservas", new JPanel());
		pestanas.addTab("Gráficas", new JPanel());
		pestanas.addTab("Ocupación", new JPanel());
		add(pestanas);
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
}