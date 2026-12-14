package Sportucedo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Pestaña 4: porcentaje de ocupación de la actividad elegida.
 *
 * @author Víctor Ucedo
 */
public class PanelOcupacion extends JPanel {

	private VentanaPrincipal ventana;

	private JComboBox<Actividad> comboActividad;
	private BarraOcupacion barra;
	private JLabel lblPlazas;
	private JLabel lblEstado;

	public PanelOcupacion(VentanaPrincipal ventana) {
		this.ventana = ventana;
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		setBackground(VentanaPrincipal.COLOR_FONDO);

		// Parte de arriba: elegir la actividad
		JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
		arriba.setBackground(VentanaPrincipal.COLOR_FONDO);
		comboActividad = new JComboBox<Actividad>();
		for (Actividad a : ventana.getActividades()) {
			comboActividad.addItem(a);
		}
		comboActividad.addActionListener(e -> actualizar());
		arriba.add(new JLabel("Actividad:"));
		arriba.add(comboActividad);
		add(arriba, BorderLayout.NORTH);

		// Centro: la barra
		barra = new BarraOcupacion();
		JPanel centro = new JPanel(new FlowLayout(FlowLayout.CENTER));
		centro.setBackground(VentanaPrincipal.COLOR_FONDO);
		centro.add(barra);
		add(centro, BorderLayout.CENTER);

		// Derecha: datos y leyenda de colores (arriba del todo para que no se estire)
		JPanel derecha = new JPanel(new BorderLayout());
		derecha.setBackground(VentanaPrincipal.COLOR_FONDO);
		derecha.add(crearPanelInfo(), BorderLayout.NORTH);
		add(derecha, BorderLayout.EAST);

		actualizar();
	}

	private JPanel crearPanelInfo() {
		JPanel info = new JPanel(new GridLayout(6, 1, 5, 8));
		info.setBackground(VentanaPrincipal.COLOR_FONDO);
		info.setBorder(BorderFactory.createTitledBorder("Información"));

		lblPlazas = new JLabel();
		lblEstado = new JLabel();
		lblEstado.setFont(new Font("SansSerif", Font.BOLD, 14));

		JLabel verde = new JLabel("  Verde: menos del 50 %");
		JLabel naranja = new JLabel("  Naranja: del 50 % al 79 %");
		JLabel rojo = new JLabel("  Rojo: 80 % o más");
		verde.setForeground(new Color(60, 170, 80));
		naranja.setForeground(new Color(240, 160, 30));
		rojo.setForeground(new Color(210, 50, 50));

		info.add(lblPlazas);
		info.add(lblEstado);
		info.add(new JLabel("  Leyenda:"));
		info.add(verde);
		info.add(naranja);
		info.add(rojo);
		return info;
	}

	// Calcula el porcentaje de la actividad elegida y se lo pasa a la barra
	public void actualizar() {
		Actividad a = (Actividad) comboActividad.getSelectedItem();
		if (a == null) {
			return;
		}
		int ocupadas = ventana.getPlazasOcupadas(a);
		int porcentaje = ocupadas * 100 / a.getAforo();

		lblPlazas.setText("  Plazas: " + ocupadas + " de " + a.getAforo());
		if (porcentaje < 50) {
			lblEstado.setText("  Ocupación baja");
		} else if (porcentaje < 80) {
			lblEstado.setText("  Ocupación media");
		} else if (porcentaje < 100) {
			lblEstado.setText("  Ocupación alta");
		} else {
			lblEstado.setText("  Actividad completa");
		}
		barra.setPorcentaje(porcentaje);
	}
}
