package main;

import accesoDirecto.AccesoDirecto;
import archivo.Archivo;
import carpeta.Carpeta;

public class Main {

	public static void main(String[] args) {
		Carpeta carpeta1 = new Carpeta();
		Carpeta carpeta2 = new Carpeta();
		
		Archivo archivo1 = new Archivo(4);
		Archivo archivo2 = new Archivo(8);
		Archivo archivo3 = new Archivo(10);
		
		AccesoDirecto acceso1 = new AccesoDirecto(archivo1);
		
		
		carpeta1.agregarArchivo(archivo1);
		carpeta1.agregarArchivo(archivo2);
		carpeta2.agregarArchivo(archivo3);
		carpeta1.agregarCarpeta(carpeta2);
		carpeta2.agregarAccesoDirecto(acceso1);
		
		System.out.println(carpeta1.darTamanio());
		System.out.println(carpeta2.darTamanio());
		System.out.println(archivo1.darTamanio());
	}

}
