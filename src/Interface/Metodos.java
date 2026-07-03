package Interface;
import java.util.List;

import Dominio.Pelicula;;
//PLantilla para declara metodos vacios (abstractos)

public interface Metodos {
	//Metodos
	//1.-Procedimiento --- no tienen retorno
		//sintaxis: modificadorAcceso void(vacio) nombreProcedimiento(parametro, argumentos, valores de entrada);	
	//2.-Funciones -- siempre tienen valor de retorno
		//sintaxis: modificadorAcceso tipoRetorno nombreFuncion(parametro, argumentos, valores de entrada);	
	
	public void guardar(Pelicula pelicula);
	
	public List<Pelicula> mostrar();
	
	public Pelicula buscar(int indice);
	
	public void editar(int indice, Pelicula pelicula);
	
	public void eliminar(int indice);
	
	

}
