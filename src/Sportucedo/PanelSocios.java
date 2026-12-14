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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Pestaña 1: alta, modificación y borrado de socios.
 *
 * @author Víctor Ucedo
 */
public class PanelSocios extends JPanel {

	private VentanaPrincipal ventana;

	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtTelefono;
	private JTextField txtEdad;
	private JComboBox<String> comboCuota;

	private JTable tabla;
	private DefaultTableModel modelo;

	public PanelSocios(VentanaPrincipal ventana) {
		this.ventana = ventana;
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		setBackground(VentanaPrincipal.COLOR_FONDO);

		add(crearFormulario(), BorderLayout.WEST);
		add(crearTabla(), BorderLayout.CENTER);
	}

	private JPanel crearFormulario() {
		JPanel panel = new JPanel(new BorderLayout(5, 10));
		panel.setBackground(VentanaPrincipal.COLOR_FONDO);
		panel.setBorder(BorderFactory.createTitledBorder("Datos del socio"));

		JPanel campos = new JPanel(new GridLayout(5, 2, 5, 10));
		campos.setBackground(VentanaPrincipal.COLOR_FONDO);
		txtNombre = new JTextField(14);
		txtApellidos = new JTextField(14);
		txtTelefono = new JTextField(14);
		txtEdad = new JTextField(14);
		String[] cuotas = { "Básica", "Completa", "Estudiante" };
		comboCuota = new JComboBox<String>(cuotas);

		campos.add(new JLabel("Nombre:"));
		campos.add(txtNombre);
		campos.add(new JLabel("Apellidos:"));
		campos.add(txtApellidos);
		campos.add(new JLabel("Teléfono:"));
		campos.add(txtTelefono);
		campos.add(new JLabel("Edad:"));
		campos.add(txtEdad);
		campos.add(new JLabel("Tipo de cuota:"));
		campos.add(comboCuota);

		JPanel botones = new JPanel(new GridLayout(2, 2, 5, 5));
		botones.setBackground(VentanaPrincipal.COLOR_FONDO);
		JButton btnAlta = new JButton("Dar de alta");
		JButton btnModificar = new JButton("Modificar");
		JButton btnEliminar = new JButton("Eliminar");
		JButton btnLimpiar = new JButton("Limpiar");
		btnAlta.addActionListener(e -> darDeAlta());
		btnModificar.addActionListener(e -> modificar());
		btnEliminar.addActionListener(e -> eliminar());
		btnLimpiar.addActionListener(e -> limpiar());
		botones.add(btnAlta);
		botones.add(btnModificar);
		botones.add(btnEliminar);
		botones.add(btnLimpiar);

		panel.add(campos, BorderLayout.NORTH);
		panel.add(botones, BorderLayout.SOUTH);

		// Lo meto en otro panel para que no se estire a lo alto
		JPanel contenedor = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		contenedor.setBackground(VentanaPrincipal.COLOR_FONDO);
		contenedor.add(panel);
		return contenedor;
	}

	private JScrollPane crearTabla() {
		String[] columnas = { "Nombre", "Apellidos", "Teléfono", "Edad", "Cuota" };
		modelo = new DefaultTableModel(columnas, 0);
		tabla = new JTable(modelo);
		tabla.setDefaultEditor(Object.class, null); // para que no se pueda escribir en la tabla
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.setRowHeight(22);
		tabla.getTableHeader().setReorderingAllowed(false);

		// Al pinchar una fila se cargan los datos en el formulario
		tabla.getSelectionModel().addListSelectionListener(e -> cargarSocioSeleccionado());

		JScrollPane scroll = new JScrollPane(tabla);
		scroll.setBorder(BorderFactory.createTitledBorder("Socios registrados"));
		return scroll;
	}

	private void cargarSocioSeleccionado() {
		int fila = tabla.getSelectedRow();
		if (fila == -1) {
			return;
		}
		Socio s = ventana.getSocios().get(fila);
		txtNombre.setText(s.getNombre());
		txtApellidos.setText(s.getApellidos());
		txtTelefono.setText(s.getTelefono());
		txtEdad.setText(String.valueOf(s.getEdad()));
		comboCuota.setSelectedItem(s.getCuota());
	}

	private void darDeAlta() {
		String nombre = txtNombre.getText().trim();
		String apellidos = txtApellidos.getText().trim();
		String telefono = txtTelefono.getText().trim();
		int edad = Integer.parseInt(txtEdad.getText().trim());
		String cuota = (String) comboCuota.getSelectedItem();

		ventana.getSocios().add(new Socio(nombre, apellidos, telefono, edad, cuota));
		actualizarTabla();
		limpiar();
		JOptionPane.showMessageDialog(this, "Socio dado de alta correctamente.");
	}

	private void modificar() {
		int fila = tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un socio de la tabla.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		Socio s = ventana.getSocios().get(fila);
		String nombre = txtNombre.getText().trim();
		String apellidos = txtApellidos.getText().trim();
		String telefono = txtTelefono.getText().trim();

		s.setNombre(nombre);
		s.setApellidos(apellidos);
		s.setTelefono(telefono);
		s.setEdad(Integer.parseInt(txtEdad.getText().trim()));
		s.setCuota((String) comboCuota.getSelectedItem());

		actualizarTabla();
		limpiar();
		JOptionPane.showMessageDialog(this, "Socio modificado correctamente.");
	}

	private void eliminar() {
		int fila = tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un socio de la tabla.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		Socio s = ventana.getSocios().get(fila);

		int respuesta = JOptionPane.showConfirmDialog(this,
				"¿Eliminar a " + s.getNombreCompleto() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			ventana.getSocios().remove(fila);
			actualizarTabla();
			limpiar();
		}
	}

	private void actualizarTabla() {
		modelo.setRowCount(0);
		for (Socio s : ventana.getSocios()) {
			Object[] fila = { s.getNombre(), s.getApellidos(), s.getTelefono(), s.getEdad(), s.getCuota() };
			modelo.addRow(fila);
		}
	}

	private void limpiar() {
		txtNombre.setText("");
		txtApellidos.setText("");
		txtTelefono.setText("");
		txtEdad.setText("");
		comboCuota.setSelectedIndex(0);
		tabla.clearSelection();
	}
}
