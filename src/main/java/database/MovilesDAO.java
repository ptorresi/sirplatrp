package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import entities.Chofer;
import entities.Cliente;
import entities.Movil;
import entities.Usuario;
import tools.Tools;

public class MovilesDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(MovilesDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	

	public MovilesDAO() {
		
	}
	
	public MovilesDAO(Connection connTrans) {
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
	 * 
	 */
	
	private static final String SQL_BASE= "SELECT * FROM " + Colecciones.moviles.NOMBRE_TABLA;
	
	private static final String BY_EMPRESA = Colecciones.moviles.EMPRESA + " = ? ";
	
	private static final String BY_UBICACION = Colecciones.moviles.UBICACION + " = ? ";
	
	private static final String BY_USUARIO = Colecciones.moviles.USUARIO + " = ? ";
	
	private static final String BY_ID = Colecciones.moviles.ID + " = ? ";
	
	private static final String BY_NROBIEN = Colecciones.moviles.NRO_BIEN + " = ? ";
	
	private static final String BY_MARCA = Colecciones.moviles.MARCA + " = ? ";
	
	private static final String BY_PATENTE = Colecciones.moviles.PATENTE + " = ? ";
	
	private static final String SQL_INSERT =
			"INSERT INTO " + Colecciones.moviles.NOMBRE_TABLA + " ( " 
			+ Colecciones.moviles.ID  + ", "
			+ Colecciones.moviles.MARCA + ", "
			+ Colecciones.moviles.MODELO  + ", "
			+ Colecciones.moviles.DESCRIPCION  + ", "
			+ Colecciones.moviles.PATENTE + ", "
			+ Colecciones.moviles.TARA + ", "
			+ Colecciones.moviles. CARGA_MAX + ", "
			+ Colecciones.moviles.NRO_BIEN + ", "
			+ Colecciones.moviles.UBICACION + ", "
			+ Colecciones.moviles.USUARIO  + ", "
			+ Colecciones.moviles.EMPRESA  + 
			" ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	
	/**
//	 * UPDATE ubicaciones
//		SET cod_ubicacion = 'TRW'
//		WHERE id_ubicacion = '0008';*/
//		
		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.moviles.NOMBRE_TABLA +
				" SET " + Colecciones.moviles.MARCA + " = ? , "
				+ Colecciones.moviles.MODELO + " = ? , "
				+ Colecciones.moviles.DESCRIPCION+ " = ?, "
				+  Colecciones.moviles.PATENTE+ " = ?, "
				+ Colecciones.moviles.TARA+ " = ?, "
				+ Colecciones.moviles. CARGA_MAX+ " = ?, "
				+ Colecciones.moviles.NRO_BIEN+ " = ?, "
				+ Colecciones.moviles.UBICACION + " = ?, "
				+ Colecciones.moviles.USUARIO+ " = ?, "
				+ Colecciones.moviles.EMPRESA+ " = ? "
				+ " WHERE " + Colecciones.moviles.ID + " = ?";
//		
//		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.moviles.NOMBRE_TABLA
				+ " WHERE " +  Colecciones.moviles.ID + " = ?" ;

	 

	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		Movil movil = new Movil();
		movil = (Movil) o;
		Movil retorno = null;
		String auxId ="";
		
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_INSERT);
		auxId = Tools.newId();
		ps.setString(1, auxId);
		ps.setString(2, movil.getMarca());
		ps.setString(3, movil.getModelo());
		ps.setString(4, movil.getDescripcion());
		ps.setString(5, movil.getPatente());
		ps.setInt(6, movil.getTara());
		ps.setInt(7, movil.getCargaMax());
		ps.setString(8, movil.getNroBien());
		ps.setString(9, movil.getIdUbicacion());
		ps.setString(10, usuario.getUserName());
		ps.setString(11, movil.getIdEmpresa());

		registrosAfectados=ps.executeUpdate();
		
		if(registrosAfectados>0) {
			movil.setIdMovil(auxId);
		
			retorno = movil;
		}
		
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		log.info("Retorno todo el objeto a darse de alta con los datos agregados " + retorno.toString());
		return retorno;
	}

	@Override
	public boolean ModificarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		Movil movil = new Movil();
		movil = (Movil) o;
        Boolean retorno = false;
		
		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
		
		ps = cnn.prepareStatement(SQL_UPDATE);
		ps.setString(1, movil.getMarca());
		ps.setString(2, movil.getModelo());
		ps.setString(3, movil.getDescripcion());
		ps.setString(4, movil.getPatente());
		ps.setInt(5, movil.getTara());
		ps.setInt(6, movil.getCargaMax());
		ps.setString(7, movil.getNroBien());
		ps.setString(8, movil.getIdUbicacion());
		ps.setString(9, usuario.getUserName());
		ps.setString(10, movil.getIdEmpresa());
		ps.setString(11, movil.getIdMovil());
		
registrosAfectados = ps.executeUpdate();
		
		retorno=registrosAfectados>0?true:false;
		
		Conex.close(ps);
		
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		log.info("Se realizo la modificacion del camion " + movil.toString());
		
		return retorno;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		//Defino un objeto cliente 
		Movil movil = new Movil();
		movil = (Movil) o;
		Boolean retorno = false;
		
		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
		
		ps = cnn.prepareStatement(SQL_DELETE);
		ps.setString(1, movil.getIdEmpresa());
		
		registrosAfectados = ps.executeUpdate();
		
		retorno=registrosAfectados>0?true:false;
		
		Conex.close(ps);
		
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		log.info("Se realizo la baja del movil " + movil.toString());
		
		
		
		
		return retorno;
	}

	
	public List<Movil> ListarPorUbicacion(String idUbicacion, Usuario usuario) throws SQLException{
		List<Movil> moviles = new ArrayList<Movil>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Movil movil = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_UBICACION);
			ps.setString(1, idUbicacion);
			rs=ps.executeQuery();
			while(rs.next()) {
				movil = new Movil();
				CargarDatos(movil, rs, usuario);
				moviles.add(movil);
			}	
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al generar la lista de Equipos por Ubicacion " + e.getMessage() + " " + e.getCause());
			moviles = null;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		log.info("Se genero la lista de moviles por ubicacion " + moviles.toString());
		return moviles;
		
	}

	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		List<Movil> listaMoviles = new ArrayList<Movil>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Movil movil = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			while(rs.next()) {
				movil = new Movil();
				CargarDatos(movil, rs, usuario);
				listaMoviles.add(movil);
			}	
		}catch (Exception e) {
			log.error("Error al generar la lista de Equipos " + e.getMessage() + " " + e.getCause());
			listaMoviles=null;
		}finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		
		log.info("Se genero la lista de moviles " + listaMoviles.toString());
		return listaMoviles;
	}

	private void CargarDatos(Movil movil, ResultSet rs, Usuario usuario) throws SQLException {
		movil.setIdMovil(rs.getString(Colecciones.moviles.ID));
		movil.setMarca(rs.getString(Colecciones.moviles.MARCA));
		movil.setModelo(rs.getString(Colecciones.moviles.MODELO));
		movil.setDescripcion(rs.getString(Colecciones.moviles.DESCRIPCION));
		movil.setPatente(rs.getString(Colecciones.moviles.PATENTE));
		movil.setTara(rs.getInt(Colecciones.moviles.TARA));
		movil.setCargaMax(rs.getInt(Colecciones.moviles.CARGA_MAX));
		movil.setNroBien(rs.getString(Colecciones.moviles.NRO_BIEN));
		movil.setIdUbicacion(rs.getString(Colecciones.moviles.UBICACION));
		movil.setUserName(rs.getString(Colecciones.moviles.USUARIO));
		movil.setIdEmpresa(rs.getString(Colecciones.moviles.EMPRESA));
		
		log.info("Se genero registro de un movil " + movil.toString() );
		
		
	}
	
	

	public Movil CargarClase (String nroBien, Usuario usuarioLogin) throws SQLException {
		Movil retorno = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		String idEmpresa = usuarioLogin.getEmpresa().getIdEmpresa();
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA + " AND " + BY_NROBIEN );
		ps.setObject(1, idEmpresa);
		ps.setObject(2, nroBien);
		
		rs=ps.executeQuery();
		
		while(rs.next()) {
			retorno=new Movil();
			CargarDatos(retorno, rs, usuarioLogin);
			
		}
		return retorno;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		Movil movil = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		movil=(Movil)o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
		ps.setString(1, movil.getIdMovil());
		rs=ps.executeQuery();
		
		while(rs.next()) {
			CargarDatos(movil, rs, usuario);
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		return (Object) movil;
	}
}
	

	

	
	

