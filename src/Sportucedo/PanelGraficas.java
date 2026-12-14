package Sportucedo;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;

import javax.swing.JPanel;

/**
 * Pestaña 3: gráfico de barras horizontales (opción B) con el ranking de
 * plazas reservadas por actividad. Se dibuja con Graphics2D.
 *
 * @author Víctor Ucedo
 */
public class PanelGraficas extends JPanel {

	private VentanaPrincipal ventana;

	public PanelGraficas(VentanaPrincipal ventana) {
		this.ventana = ventana;
		setBackground(Color.WHITE);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Título
		g2.setColor(VentanaPrincipal.COLOR_PRINCIPAL);
		g2.setFont(new Font("SansSerif", Font.BOLD, 18));
		g2.drawString("Ranking de reservas por actividad", 30, 40);

		// Copio las actividades en otra lista para ordenarla sin tocar el catálogo
		ArrayList<Actividad> lista = new ArrayList<Actividad>(ventana.getActividades());
		ordenarDeMayorAMenor(lista);

		// Después de ordenar, la primera es la que más reservas tiene
		int maximo = ventana.getPlazasOcupadas(lista.get(0));
		if (maximo == 0) {
			g2.setColor(Color.GRAY);
			g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
			g2.drawString("Todavía no hay reservas. Haz alguna en la pestaña anterior.", 30, 80);
			return;
		}

		int margenIzq = 140; // espacio para los nombres
		int margenDer = 70; // espacio para el número del final
		int arriba = 70;
		int altoBarra = 30;
		int separacion = 18;
		int anchoMaximo = getWidth() - margenIzq - margenDer;

		// Eje vertical
		int finEje = arriba + lista.size() * (altoBarra + separacion);
		g2.setColor(Color.DARK_GRAY);
		g2.setStroke(new BasicStroke(2));
		g2.drawLine(margenIzq, arriba - 10, margenIzq, finEje);

		g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
		for (int i = 0; i < lista.size(); i++) {
			int y = arriba + i * (altoBarra + separacion);
			int total = ventana.getPlazasOcupadas(lista.get(i));
			// Regla de tres: el máximo ocupa todo el ancho disponible
			int ancho = total * anchoMaximo / maximo;

			// Nombre de la actividad
			g2.setColor(Color.BLACK);
			g2.drawString(lista.get(i).getNombre(), 20, y + 20);

			// Barra
			g2.setColor(new Color(70, 130, 180));
			g2.fillRect(margenIzq + 1, y, ancho, altoBarra);
			g2.setColor(new Color(40, 90, 150));
			g2.drawRect(margenIzq + 1, y, ancho, altoBarra);

			// Total al final de la barra
			g2.setColor(Color.BLACK);
			g2.drawString(String.valueOf(total), margenIzq + ancho + 10, y + 20);
		}

		g2.setColor(Color.GRAY);
		g2.setFont(new Font("SansSerif", Font.ITALIC, 12));
		g2.drawString("Total de plazas reservadas en la semana", margenIzq, finEje + 25);
	}

	// Ordenación por burbuja: si una actividad tiene menos reservas que la
	// siguiente, se intercambian
	private void ordenarDeMayorAMenor(ArrayList<Actividad> lista) {
		for (int i = 0; i < lista.size() - 1; i++) {
			for (int j = 0; j < lista.size() - 1 - i; j++) {
				int totalActual = ventana.getPlazasOcupadas(lista.get(j));
				int totalSiguiente = ventana.getPlazasOcupadas(lista.get(j + 1));
				if (totalActual < totalSiguiente) {
					Actividad aux = lista.get(j);
					lista.set(j, lista.get(j + 1));
					lista.set(j + 1, aux);
				}
			}
		}
	}
}
