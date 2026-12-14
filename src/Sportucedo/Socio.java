package Sportucedo;

/**
 * Guarda los datos de un socio del gimnasio.
 *
 * @author Víctor Ucedo
 */
public class Socio {

	private String nombre;
	private String apellidos;
	private String telefono;
	private int edad;
	private String cuota;

	public Socio(String nombre, String apellidos, String telefono, int edad, String cuota) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
		this.edad = edad;
		this.cuota = cuota;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getCuota() {
		return cuota;
	}

	public void setCuota(String cuota) {
		this.cuota = cuota;
	}

	public String getNombreCompleto() {
		return nombre + " " + apellidos;
	}

	// Es lo que se ve en el JComboBox de la pestaña de reservas
	@Override
	public String toString() {
		return getNombreCompleto();
	}
}
