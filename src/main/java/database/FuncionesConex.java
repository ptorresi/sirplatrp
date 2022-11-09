package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import entities.Usuario;

public abstract class FuncionesConex {

	
	
	public abstract Object AgregarDatos(Object o, Usuario usuario) throws SQLException ;
    
	public abstract boolean ModificarDatos(Object o, Usuario usuario) throws SQLException ;
    
	public abstract boolean BorrarDatos(Object o, Usuario usuario) throws SQLException ;
    
	public abstract Object CargarClase (Object o, Usuario usuario) throws SQLException ;
    
	public abstract List<?> Listar (Usuario usuario) throws SQLException;
}
