package accesoDirecto;

import archivo.Archivo;

public class AccesoDirecto extends Archivo {
	private Archivo acceso;
	private final static int TAMANIO = 2;
	
	public AccesoDirecto(Archivo arch) {
		this.acceso = arch;
	}
	
	@Override
	public int darTamanio() {
		return TAMANIO;
	}
}
