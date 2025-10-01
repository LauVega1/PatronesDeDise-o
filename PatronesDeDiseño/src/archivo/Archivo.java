package archivo;

import acciones.Acciones;

public class Archivo implements Acciones {
	private int tamanio;
	
	public Archivo( ) {
		
	}

	public Archivo(int tamanio) {
		this.tamanio = tamanio;
	}

	@Override
	public int darTamanio() {
		return tamanio;
	}
}
