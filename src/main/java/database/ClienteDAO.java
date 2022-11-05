package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import colecciones.Colecciones;

public class ClienteDAO extends FuncionesConex implements Serializable {

	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	

	public ClienteDAO() {
		
	}
	
	public ClienteDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	/**
	 * SENTENCIAS SQL
	 */

		private static final String SQL_BASE= "SELECT * FROM " + Colecciones.Clientes.NOMBRE_TABLA;
		
		private static final String BY_EMPRESA = Colecciones.Clientes.EMPRESA + " = ? ";
		
		private static final String BY_UBICACION = Colecciones.Clientes.UBICACION + " = ? ";
		
		private static final String BY_USUARIO = Colecciones.Clientes.USUARIO + " = ? ";
		
		private static final String BY_ID = Colecciones.Clientes.ID + " = ? ";
		
		private static final String SQL_INSERT = 
				"INSERT INTO " + Colecciones.Clientes.NOMBRE_TABLA + " ( "
			            + Colecciones.Clientes.ID + " , "
						+ Colecciones.Clientes.NOMBRE + " , "
						+ Colecciones.Clientes.APELLIDO + " , "
						+ Colecciones.Clientes.TELEFONO+ " , "
						+ Colecciones.Clientes.EMAIL+ " , "
						+ Colecciones.Clientes.CALLE+ " , "
						+ Colecciones.Clientes.NUMERO+ " , "
						+ Colecciones.Clientes.PISO+ " , "
						+ Colecciones.Clientes.DEPARTAMENTO+ " , "
						+ Colecciones.Clientes.CODIGO_POSTAL+ " , "
						+ Colecciones.Clientes.LOCALIDAD+ " , "
						+ Colecciones.Clientes.PROVINCIA+ " , "
						+ Colecciones.Clientes.PAIS+ " , "
						+ Colecciones.Clientes.CONDICION_IVA+ " , "
						+ Colecciones.Clientes.DOCUMENTO+ " , "
						+ Colecciones.Clientes.NOMBRE_COMERCIAL+ " , "
						+ Colecciones.Clientes.TIPO_DOCUMENTO+ " , "
						+ Colecciones.Clientes.EMPRESA+ " , "
						+ Colecciones.Clientes.UBICACION+ " , "
						+ Colecciones.Clientes.USUARIO +
			            " ) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
	
	
	/**
	 * FIN SENTENCIAS SQL
	 */
	
	
	@Override
	public Object AgregarDatos(Object o) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean ModificarDatos(Object o) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean BorrarDatos(Object o) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object CargarClase(Object o) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<?> Listar() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
