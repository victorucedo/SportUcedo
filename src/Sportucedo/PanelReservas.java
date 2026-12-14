package Sportucedo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/**
 * Pestaña 2: catálogo de actividades y reservas de los socios.
 *
 * @author Víctor Ucedo
 */
public class PanelReservas extends JPanel {

	public static final String[] DIAS = { "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado",
			"Domingo" };

	private VentanaPrincipal ventana;

	private JComboBox<Socio> comboSocio;
	private JComboBox<Actividad> comboActividad;
	private JComboBox<String> comboDia;
	private JSpinner spinnerPlazas;

	private DefaultTableModel modeloActividades;
	private DefaultTableModel modeloReservas;
	private JTable tablaReservas;

	public PanelReservas(VentanaPrincipal ventana) {
		this.ventana = ventana;
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		setBackground(VentanaPrincipal.COLOR_FONDO);

		add(crearFormulario(), BorderLayout.WEST);

		JPanel tablas = new JPanel(new GridLayout(2, 1, 0, 10));
		tablas.setBackground(VentanaPrincipal.COLOR_FONDO);
		tablas.add(crearTablaActividades());
		tablas.add(crearTablaReservas());
		add(tablas, BorderLayout.CENTER);

		actualizarTablas();
	}

	private JPanel crearFormulario() {
		JPanel panel = new JPanel(new BorderLayout(5, 10));
		panel.setBackground(VentanaPrincipal.COLOR_FONDO);
		panel.setBorder(BorderFactory.createTitledBorder("Nueva reserva"));

		JPanel campos = new JPanel(new GridLayout(4, 2, 5, 10));
		campos.setBackground(VentanaPrincipal.COLOR_FONDO);

		comboSocio = new JComboBox<Socio>();
		comboActividad = new JComboBox<Actividad>();
		for (Actividad a : ventana.getActividades()) {
			comboActividad.addItem(a);
		}
		comboDia = new JComboBox<String>(DIAS);
		// valor inicial 1, mínimo 1, máximo 10, de uno en uno
		spinnerPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

		campos.add(new JLabel("Socio:"));
		campos.add(comboSocio);
		campos.add(new JLabel("Actividad:"));
		campos.add(comboActividad);
		campos.add(new JLabel("Día:"));
		campos.add(comboDia);
		campos.add(new JLabel("Plazas:"));
		campos.add(spinnerPlazas);

		JPanel botones = new JPanel(new GridLayout(2, 1, 5, 5));
		botones.setBackground(VentanaPrincipal.COLOR_FONDO);
		JButton btnReservar = new JButton("Reservar");
		JButton btnEliminar = new JButton("Eliminar reserva");
		btnReservar.addActionListener(e -> reservar());
		btnEliminar.addActionListener(e -> eliminarReserva());
		botones.add(btnReservar);
		botones.add(btnEliminar);

		panel.add(campos, BorderLayout.NORTH);
		panel.add(botones, BorderLayout.SOUTH);

		JPanel contenedor = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		contenedor.setBackground(VentanaPrincipal.COLOR_FONDO);
		contenedor.add(panel);
		return contenedor;
	}

	private JScrollPane crearTablaActividades() {
		String[] columnas = { "Actividad", "Aforo máximo", "Plazas reservadas", "Plazas libres" };
		modeloActividades = new DefaultTableModel(columnas, 0);
		JTable tabla = new JTable(modeloActividades);
		tabla.setDefaultEditor(Object.class, null); // no se puede escribir en la tabla
		tabla.setRowHeight(22);
		tabla.getTableHeader().setReorderingAllowed(false);
		JScrollPane scroll = new JScrollPane(tabla);
		scroll.setBorder(BorderFactory.createTitledBorder("Catálogo de actividades"));
		return scroll;
	}

	private JScrollPane crearTablaReservas() {
		String[] columnas = { "Socio", "Actividad", "Día", "Plazas" };
		modeloReservas = new DefaultTableModel(columnas, 0);
		tablaReservas = new JTable(modeloReservas);
		tablaReservas.setDefaultEditor(Object.class, null);
		tablaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tablaReservas.setRowHeight(22);
		tablaReservas.getTableHeader().setReorderingAllowed(false);
		JScrollPane scroll = new JScrollPane(tablaReservas);
		scroll.setBorder(BorderFactory.createTitledBorder("Reservas realizadas"));
		return scroll;
	}

	private void reservar() {
		Socio socio = (Socio) comboSocio.getSelectedItem();
		Actividad actividad = (Actividad) comboActividad.getSelectedItem();
		String dia = (String) comboDia.getSelectedItem();
		int plazas = (Integer) spinnerPlazas.getValue();

		if (socio == null) {
			JOptionPane.showMessageDialog(this, "Primero tienes que dar de alta algún socio.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Control de aforo
		int libres = actividad.getAforo() - ventana.getPlazasOcupadas(actividad);
		if (plazas > libres) {
			JOptionPane.showMessageDialog(this,
					"No hay plazas suficientes en " + actividad.getNombre() + ".\nPlazas libres: " + libres,
					"Aforo completo", JOptionPane.ERROR_MESSAGE);
			return;
		}

		ventana.getReservas().add(new Reserva(socio, actividad, dia, plazas));
		ventana.reservasModificadas();
		spinnerPlazas.setValue(1);
		JOptionPane.showMessageDialog(this, "Reserva realizada correctamente.");
	}

	private void eliminarReserva() {
		int fila = tablaReservas.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona una reserva de la tabla.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar la reserva seleccionada?", "Confirmar",
				JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			ventana.getReservas().remove(fila);
			ventana.reservasModificadas();
		}
	}

	// Vuelve a rellenar el combo de socios (se llama al dar de alta, modificar o borrar)
	public void actualizarSocios() {
		comboSocio.removeAllItems();
		for (Socio s : ventana.getSocios()) {
			comboSocio.addItem(s);
		}
	}

	// Vuelve a rellenar las dos tablas con los datos actuales
	public void actualizarTablas() {
		modeloActividades.setRowCount(0);
		for (Actividad a : ventana.getActividades()) {
			int ocupadas = ventana.getPlazasOcupadas(a);
			Object[] fila = { a.getNombre(), a.getAforo(), ocupadas, a.getAforo() - ocupadas };
			modeloActividades.addRow(fila);
		}

		modeloReservas.setRowCount(0);
		for (Reserva r : ventana.getReservas()) {
			Object[] fila = { r.getSocio().getNombreCompleto(), r.getActividad().getNombre(), r.getDia(),
					r.getPlazas() };
			modeloReservas.addRow(fila);
		}
	}
}
