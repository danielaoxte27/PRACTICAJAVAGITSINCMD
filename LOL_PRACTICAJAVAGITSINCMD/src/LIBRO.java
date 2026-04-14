
public class LIBRO {
	private String nombre;
	
  LIBRO siguiente;
   LIBRO anterior;
	
	
	public LIBRO() {
		
	}


	
	public LIBRO(String nombre, LIBRO siguiente, LIBRO anterior) {
		
		this.nombre = nombre;
		this.siguiente = siguiente;
		this.anterior = anterior;
	}



	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	


	public LIBRO getSiguiente() {
		return siguiente;
	}


	public void setSiguiente(LIBRO siguiente) {
		this.siguiente = siguiente;
	}


	public LIBRO getAnterior() {
		return anterior;
	}


	public void setAnterior(LIBRO anterior) {
		this.anterior = anterior;
	}


	@Override
	public String toString() {
		return "LIBRO [nombre=" + nombre + "]";
	}
	
	
}
	
	