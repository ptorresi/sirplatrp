package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public abstract class FuncionesConex {

	
	
	public abstract Object AgregarDatos(Object o) throws SQLException ;
    
	public abstract boolean ModificarDatos(Object o) throws SQLException ;
    
	public abstract boolean BorrarDatos(Object o) throws SQLException ;
    
	public abstract Object CargarClase (Object o) throws SQLException ;
    
	public abstract List<?> Listar () throws SQLException;
}
