package Main;

import Dominio.Pelicula;
import Implementacion.LogicaMetodos;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print("Hola");
		
		//Coleccion de objetos
		Pelicula pelicula = new Pelicula("La era de hielo", "Aventura", 450, true);
		Pelicula pelicula2 = new Pelicula("Rapidos y furiosos", "Accion", 570, true);
		
		LogicaMetodos imp = new LogicaMetodos();
		
		//Mtodos
		//Guardar
		imp.guardar(pelicula);
		imp.guardar(pelicula2);
		
		//mostrar
		System.out.println(imp.mostrar());
		
		// BUSCAR
		Pelicula peliculaEnc = null;
		System.out.println("\nBUSCAR PELICULA");
		peliculaEnc = imp.buscar(0);
		System.out.println("Se encontro " + peliculaEnc);
		
		// EDITAR
		peliculaEnc.setPrecio(500);
		peliculaEnc.setDisponible(false);
		imp.editar(0, peliculaEnc);
		System.out.println("\nDESPUES DE EDITAR");
		System.out.println(imp.mostrar());

		// ELIMINAR

		imp.eliminar(1);
		System.out.println("\nDESPUES DE ELIMINAR");
		System.out.println(imp.mostrar());
	}

}
