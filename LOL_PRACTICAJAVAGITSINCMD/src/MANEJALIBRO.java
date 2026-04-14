import javax.swing.DefaultListModel;

public class MANEJALIBRO {
	private LIBRO primero=null;
	private LIBRO ultimo=null;
	
	
	public void insertarInicio (String nombre) {
		LIBRO nuevo = new LIBRO(nombre, null, null);
	 
	    if (primero == null) {
	        primero = ultimo = nuevo;
	    } else {
	        nuevo.setSiguiente(primero);
	        primero.setAnterior(nuevo);
	        primero = nuevo;
	    }
	}
	 
	public void insertarFinal (String nombre) {
		LIBRO nuevo = new LIBRO(nombre, null, null);
	 
	    if (primero == null) {
	        primero = ultimo = nuevo;
	    } else {
	        ultimo.setSiguiente(nuevo);
	        nuevo.setAnterior(ultimo);
	        ultimo = nuevo;
	    }
	}
	 
	public void insertarMedio (String nombre) {
		LIBRO nuevo = new LIBRO(nombre, null, null);
	    LIBRO actual = primero;
	 
	    while (actual != null && nombre.compareToIgnoreCase(actual.getNombre()) > 0) {
	        actual = actual.getSiguiente();
	    }
	 
	    LIBRO anterior = actual.getAnterior();
	 
	    anterior.setSiguiente(nuevo);
	    nuevo.setAnterior(anterior);
	 
	    nuevo.setSiguiente(actual);
	    actual.setAnterior(nuevo);
	}
	 
	public boolean buscar(String nombre) {
	 
	    LIBRO aux = primero;
	 
	    while (aux != null) {
	        if (aux.getNombre().equalsIgnoreCase(nombre)) {
	            return true;
	        }
	        aux = aux.getSiguiente();
	    }
	 
	    return false;
	}
	        
	public boolean insertarOrdenado (String nombre) {
		if (buscar(nombre)) {
	        return false;
	    }
		if (primero == null) {
	        insertarInicio(nombre);
	        return true;
	    }
		if (nombre.compareToIgnoreCase(primero.getNombre()) < 0) {
	        insertarInicio(nombre);
	        return true;
	    }
		if (nombre.compareToIgnoreCase(ultimo.getNombre()) > 0) {
	        insertarFinal(nombre);
	        return true;
	    }
		insertarMedio(nombre);
	    return true;
	}
	 
	
	public void recorreLista(DefaultListModel modelo) {

	    modelo.clear(); 

	    LIBRO aux = primero;

	    int i = 0;

	    while (aux != null) {

	        modelo.add(i, aux.getNombre()); 

	        aux = aux.getSiguiente();

	        i++;

	    }

	}

	 
	 
	}