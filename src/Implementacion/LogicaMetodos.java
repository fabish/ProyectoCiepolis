package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Dominio.Pelicula;
import Interface.Metodos;

public class LogicaMetodos implements Metodos{
	
	private List<Pelicula> lista = new ArrayList<Pelicula>();

	@Override
	public void guardar(Pelicula pelicula) {
		// TODO Auto-generated method stub
		lista.add(pelicula);
	}

	@Override
	public List<Pelicula> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}

	@Override
	public Pelicula buscar(int indice) {
		// TODO Auto-generated method stub
		return lista.get(indice);
	}

	@Override
	public void editar(int indice, Pelicula pelicula) {
		// TODO Auto-generated method stub
		lista.set(indice, pelicula);
	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
		lista.remove(indice);
		
	}

}
