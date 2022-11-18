package database;

import java.io.Serializable;
import java.sql.*;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;



import colecciones.Colecciones;
import entities.Empresa;
import entities.Ubicacion;
import entities.Usuario;
import tools.Tools;

public class UbicacionDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(UbicacionDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public UbicacionDAO() {
		
	}
	
	
	

	public UbicacionDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}


	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	/**
	 * CONSLTAS SQL
	 */
	
	private static final String SQL_BASE= "SELECT * FROM " + Colecciones.Ubicaciones.NOMBRE_TABLA;
	
	private static final String BY_ID = Colecciones.Ubicaciones.ID + " = ? ";
	
	private static final String BY_CODIGO = Colecciones.Ubicaciones.CODIGO + " = ? ";
	
	private static final String BY_EMPRESA = Colecciones.Ubicaciones.EMPRESA + " = ? ";
	
	private static final String BY_NOMBRE = Colecciones.Ubicaciones.NOMBRE + " = ? ";
	
	private static final String SQL_INSERT = 
			"INSERT INTO " + Colecciones.Ubicaciones.NOMBRE_TABLA + " ( "
			+ Colecciones.Ubicaciones.ID + " , "
			+ Colecciones.Ubicaciones.CODIGO + " , "
			+ Colecciones.Ubicaciones.EMPRESA + " , "
			+ Colecciones.Ubicaciones.NOMBRE + 
			" ) VALUES (?, ?, ?, ?)";
	
	private static final String SQL_UPDATE = 
			"UPDATE " + Colecciones.Ubicaciones.NOMBRE_TABLA + " SET ( "
			+ Colecciones.Ubicaciones.CODIGO + " = ? ,"
			+ Colecciones.Ubicaciones.NOMBRE + " = ? ,"
			+ Colecciones.Ubicaciones.EMPRESA + " = ? ) "
			+ "WHERE " + Colecciones.Ubicaciones.ID + " = ? ";
	/**
	 * 
	 */
	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Ubicacion ubiAux = new Ubicacion();
		Ubicacion ubicacion = new Ubicacion();
		Connection conn = null;
		PreparedStatement ps = null;
		String idUbicacion = Tools.newId();
		Integer registrosAfectados = 0;
		
		conn = (connTrans!=null?connTrans:Conex.getConnection(false));
				
		ubicacion = (Ubicacion) o;
		
			
		ps=conn.prepareStatement(SQL_INSERT);
		ps.setString(1, idUbicacion);
		ps.setString(2, ubicacion.getCodUbicacion());
		ps.setString(3, usuario.getEmpresa().getIdEmpresa());
		ps.setString(4, ubicacion.getNombreUbicacion());
		
		registrosAfectados=ps.executeUpdate();
		
		
		Conex.close(ps);
		if(connTrans == null) {
			Conex.close(conn);
		}
		
		if (registrosAfectados>0) {
			ubiAux = CargarClase(idUbicacion, usuario.getEmpresa().getIdEmpresa());
		}
		
		return ubiAux;
	}

	@Override
	public boolean ModificarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	public Ubicacion CargarClase(String idUbicacion, String idEmpresa) throws SQLException {
		Ubicacion ubicacion = new Ubicacion();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		cnn=this.connTrans!=null? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID + " AND " + BY_EMPRESA);
		ps.setString(1, idUbicacion);
		ps.setString(2, idEmpresa);
		rs=ps.executeQuery();
		while(rs.next()){
			ubicacion = new Ubicacion();
			CargarDatos(ubicacion,rs);
			
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans == null) {
			Conex.close(cnn);
		}
		
		return ubicacion ;
	}
	
	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		List<Ubicacion> listaUbicaciones = new ArrayList<Ubicacion>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Ubicacion ubicacion = null;
		
		try {

			cnn=this.connTrans!=null? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			while(rs.next()){
				ubicacion = new Ubicacion();
				CargarDatos(ubicacion,rs);
				listaUbicaciones.add(ubicacion);
			}
			
		} catch(Exception e) {
			log.error("Error al generar la lista de ubicaciones " + e.getMessage() + " " + e.getCause());
			listaUbicaciones = null;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		
		log.info("Se genero la lista de Ubicaciones " + listaUbicaciones.toString());
		return listaUbicaciones;
		
	}




	private void CargarDatos(Ubicacion ubicacion, ResultSet rs) throws SQLException  {
		
		Empresa empresa = new Empresa();
		EmpresaDAO eD = new EmpresaDAO();
		
		empresa.setIdEmpresa(rs.getString(Colecciones.Ubicaciones.EMPRESA));
	
		ubicacion.setIdUbicacion(rs.getString(Colecciones.Ubicaciones.ID));
		ubicacion.setCodUbicacion(rs.getString(Colecciones.Ubicaciones.CODIGO));
		ubicacion.setNombreUbicacion(rs.getString(Colecciones.Ubicaciones.NOMBRE));
		ubicacion.setEmpresa(eD.cargarClase(empresa.getIdEmpresa(), Colecciones.Empresas.ID));
	
		log.info("Se levanto registro de ubicacion; " + ubicacion.toString());
	}

}
