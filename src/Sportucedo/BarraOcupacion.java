package Sportucedo;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Barra de progreso vertical dibujada a mano. Con un Timer va subiendo o
 * bajando poco a poco hasta el porcentaje que se le indica.
 *
 * @author Víctor Ucedo
 */
public class BarraOcupacion extends JPanel {

	private int porcentajeActual = 0; // lo que se está dibujando ahora
	private int porcentajeObjetivo = 0; // a donde tiene que llegar
	private Timer timer;

	public BarraOcupacion() {
		setPreferredSize(new Dimension(220, 400));
		setBackground(Color.WHITE);

		// Cada 15 ms se mueve un 1 % hacia el objetivo
		timer = new Timer(15, e -> avanzar());
	}

	public void setPorcentaje(int porcentaje) {
		porcentajeObjetivo = porcentaje;
		timer.start();
	}

	private void avanzar() {
		if (porcentajeActual < porcentajeObjetivo) {
			porcentajeActual++;
		} else if (porcentajeActual > porcentajeObjetivo) {
			porcentajeActual--;
		} else {
			timer.stop(); // ya ha llegado
		}
		repaint();
	}

	// Verde: menos del 50 %, naranja: del 50 al 79 %, rojo: 80 % o más
	private Color getColorBarra() {
		if (porcentajeActual < 50) {
			return new Color(60, 170, 80);
		} else if (porcentajeActual < 80) {
			return new Color(240, 160, 30);
		} else {
			return new Color(210, 50, 50);
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		int anchoBarra = 80;
		int altoBarra = getHeight() - 80;
		int x = (getWidth() - anchoBarra) / 2;
		int y = 30;

		// Fondo de la barra (parte vacía)
		g2.setColor(new Color(230, 230, 230));
		g2.fillRect(x, y, anchoBarra, altoBarra);

		// Parte llena: se dibuja desde abajo hacia arriba
		int altoLleno = altoBarra * porcentajeActual / 100;
		g2.setColor(getColorBarra());
		g2.fillRect(x, y + altoBarra - altoLleno, anchoBarra, altoLleno);

		// Marcas del 25, 50 y 75 %
		g2.setColor(Color.GRAY);
		g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
		for (int marca = 25; marca <= 75; marca = marca + 25) {
			int yMarca = y + altoBarra - altoBarra * marca / 100;
			g2.drawLine(x - 8, yMarca, x, yMarca);
			g2.drawString(marca + "%", x - 40, yMarca + 4);
		}

		// Borde
		g2.setColor(Color.DARK_GRAY);
		g2.setStroke(new BasicStroke(2));
		g2.drawRect(x, y, anchoBarra, altoBarra);

		// Porcentaje debajo de la barra
		g2.setColor(Color.BLACK);
		g2.setFont(new Font("SansSerif", Font.BOLD, 20));
		String texto = porcentajeActual + " %";
		int anchoTexto = g2.getFontMetrics().stringWidth(texto);
		g2.drawString(texto, (getWidth() - anchoTexto) / 2, y + altoBarra + 30);
	}
}
