package carpeta;

import java.util.ArrayList;

import accesoDirecto.AccesoDirecto;
import acciones.Acciones;
import archivo.Archivo;

public class Carpeta implements Acciones {
	private ArrayList<Archivo> elementosArchivos;
	private ArrayList<Carpeta> elementosCarpeta;
	private ArrayList<AccesoDirecto> elementosAccesoDirecto;
	
	public Carpeta() {
		elementosArchivos = new ArrayList<Archivo>();
		elementosCarpeta = new ArrayList<Carpeta>();
		elementosAccesoDirecto = new ArrayList<AccesoDirecto>();
	}
	
	public void agregarArchivo(Archivo archivo) {
		elementosArchivos.add(archivo);
	}
	
	public void agregarCarpeta(Carpeta carpeta) {
		elementosCarpeta.add(carpeta);
	}
	
	public void agregarAccesoDirecto(AccesoDirecto acceso) {
		elementosAccesoDirecto.add(acceso);
	}
	
	@Override
	public int darTamanio() {
		int tam = 4;
		
		for(Archivo arch : elementosArchivos) {
			tam += arch.darTamanio();
			arch.toString();
		}
		
		for(AccesoDirecto accesoDirecto : elementosAccesoDirecto) {
			tam += accesoDirecto.darTamanio();
			accesoDirecto.toString();
		}
		
		for(Carpeta carpeta : elementosCarpeta) {
			tam += carpeta.darTamanio();
			carpeta.toString();
		}
		
		return tam;
	}
}
