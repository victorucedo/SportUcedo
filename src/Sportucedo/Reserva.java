package Sportucedo;

/**
 * Reserva de un socio para una actividad en un día de la semana.
 *
 * @author Víctor Ucedo
 */
public class Reserva {

	private Socio socio;
	private Actividad actividad;
	private String dia;
	private int plazas;

	public Reserva(Socio socio, Actividad actividad, String dia, int plazas) {
		this.socio = socio;
		this.actividad = actividad;
		this.dia = dia;
		this.plazas = plazas;
	}

	public Socio getSocio() {
		return socio;
	}

	public Actividad getActividad() {
		return actividad;
	}

	public String getDia() {
		return dia;
	}

	public int getPlazas() {
		return plazas;
	}
}
