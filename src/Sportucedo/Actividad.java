package Sportucedo;

/**
 * Una actividad dirigida del gimnasio con su aforo máximo.
 *
 * @author Víctor Ucedo
 */
public class Actividad {

	private String nombre;
	private int aforo;

	public Actividad(String nombre, int aforo) {
		this.nombre = nombre;
		this.aforo = aforo;
	}

	public String getNombre() {
		return nombre;
	}

	public int getAforo() {
		return aforo;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
