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
import colecciones.Colecciones.servicio;
import entities.Chofer;
import entities.Cliente;
import entities.Movil;
import entities.Servicio;
import entities.Usuario;
import tools.Tools;

public class ServicioDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(ChoferDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public ServicioDAO() {
		
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public ServicioDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	/**
	 * Sentencias SQL
	 */
		private static final String SQL_BASE = "SELECT * FROM " + Colecciones.servicio.NOMBRE_TABLA ;
		
		private static final String BY_IDCLIENTEREMITE = Colecciones.servicio.IDCLIENTEREMITE + " = ? ";
		private static final String BY_APELLIDOCLIENTEREMITE = Colecciones.servicio.APELLIDOCLIENTEREMITE + " = ? ";
		private static final String BY_DOMICILIOCLIENTEREMITE = Colecciones.servicio.DOMICILIOCLIENTEREMITE + " = ? ";
		private static final String BY_EMAILCLIENTEREMITE = Colecciones.servicio.EMAILCLIENTEREMITE + " = ? ";
		private static final String BY_TELEFONOCLIENTEREMITE = Colecciones.servicio.TELEFONOCLIENTEREMITE + " = ? ";
		private static final String BY_IDUBICACIONCLIENTEREMITE = Colecciones.servicio.IDUBICACIONCLIENTEREMITE + " = ? ";
		private static final String BY_IDCLIENTEDESTINO = Colecciones.servicio.IDCLIENTEDESTINO + " = ? ";
		private static final String BY_NOMBRECLIENTEDESTINO = Colecciones.servicio.NOMBRECLIENTEDESTINO + " = ? ";
		private static final String BY_APELLIDOCLIENTEDESTINO = Colecciones.servicio.APELLIDOCLIENTEDESTINO + " = ? ";
		private static final String BY_DOMICILIOCLIENTEDESTINO = Colecciones.servicio.DOMICILIOCLIENTEDESTINO + " = ? ";
		private static final String BY_EMAILCLIENTEDESTINO = Colecciones.servicio.EMAILCLIENTEDESTINO + " = ? ";
		private static final String BY_TELEFONOCLIENTEDESTINO = Colecciones.servicio.TELEFONOCLIENTEDESTINO + " = ? ";
		private static final String BY_IDUBICACIONDESTINO = Colecciones.servicio.IDUBICACIONDESTINO + " = ? ";
		private static final String BY_SEFRACCIONA= Colecciones.servicio.SEFRACCIONA + " = ? ";
		private static final String BY_ESTADODESPACHO = Colecciones.servicio.ESTADODESPACHO + " = ? ";
		private static final String BY_ESTADOCOBRO = Colecciones.servicio.ESTADOCOBRO + " = ? ";
		private static final String BY_NOTA = Colecciones.servicio.NOTA + " = ? ";

		private static final String BY_NOMBRECLIENTEREMITE = Colecciones.servicio.NOMBRECLIENTEREMITE + " = ? ";
		
		private static final String BY_USUARIO = Colecciones.servicio.USERNAME + " = ? ";
		
		private static final String BY_IDEMPRESA = Colecciones.servicio.IDEMPRESA + " = ? ";
		
		
		

		private static final String SQL_INSERT =
				"INSERT INTO " + Colecciones.servicio.NOMBRE_TABLA + " ( "
				+ Colecciones.servicio.ID + ", "
				+ Colecciones.servicio.IDCLIENTEREMITE + ", "
				+ Colecciones.servicio.APELLIDOCLIENTEREMITE + ", "
				+ Colecciones.servicio.DOMICILIOCLIENTEREMITE + ", "
				+ Colecciones.servicio.EMAILCLIENTEREMITE + ", "
				+ Colecciones.servicio.TELEFONOCLIENTEREMITE + ", "
				+ Colecciones.servicio.IDUBICACIONCLIENTEREMITE + ", "
				+ Colecciones.servicio.IDCLIENTEDESTINO + ", "
				+ Colecciones.servicio.NOMBRECLIENTEDESTINO+ " , "
				+ Colecciones.servicio.APELLIDOCLIENTEDESTINO+ " , "
				+ Colecciones.servicio.DOMICILIOCLIENTEDESTINO+ " , "
				+ Colecciones.servicio.EMAILCLIENTEDESTINO+ " , "
				+ Colecciones.servicio.TELEFONOCLIENTEDESTINO+ " , "
				+ Colecciones.servicio.IDUBICACIONDESTINO+ " , "
				+ Colecciones.servicio.SEFRACCIONA+ " , "
				+ Colecciones.servicio.ESTADODESPACHO+ " , "
				+ Colecciones.servicio.ESTADOCOBRO+ " , "
				+ Colecciones.servicio.NOTA + " , "
				+ Colecciones.servicio.NOMBRECLIENTEREMITE + " , "
				+ Colecciones.servicio.IDEMPRESA + " , "
				+ Colecciones.servicio.USERNAME +  
				" ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
//EL UPDATE Y DELETE TODAVIA NO LO TOQUE, ME ESTOY CENTRANDO AHORA EN EL ALTA.
		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.choferes.NOMBRE_TABLA +
				" SET " + Colecciones.choferes.NOMBRE + " = ? , "
				+ Colecciones.choferes.APELLIDO + " = ? , "
				+ Colecciones.choferes.NUMERO_REGISTRO + " = ? , "
				+ Colecciones.choferes.CATEGORIA_REGISTRO + " = ? , "
				+ Colecciones.choferes.VENCIMIENTO_REGISTRO + " = ? , "
				+ Colecciones.choferes.TELEFONO+ " = ? , "
				+ Colecciones.choferes.EMAIL+ " = ? , "
				+ Colecciones.choferes.CALLE+" = ? , "
				+ Colecciones.choferes.NUMERO+ " = ? , "
				+ Colecciones.choferes.PISO+ " = ? , "
				+ Colecciones.choferes.DTO+ " = ? , "
				+ Colecciones.choferes.CODIGO_POSTAL+" = ? , "
				+ Colecciones.choferes.LOCALIDAD+ " = ? , "
				+ Colecciones.choferes.PROVINCIA+ " = ? , "
				+ Colecciones.choferes.PAIS + " = ? , "
				+ Colecciones.choferes.EMPRESA +" = ? , "
				+ Colecciones.choferes.UBICACION +" = ? , "
				+ Colecciones.choferes.USERNAME + " = ?  "
				+ " WHERE " + Colecciones.choferes.ID + " = ?";
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.choferes.NOMBRE_TABLA
				+ " WHERE " + Colecciones.choferes.ID + " = ?" ;

		
		@Override
		public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;
			Integer registrosAfectados = 0;
			Servicio servicio = new Servicio();
			Servicio retorno = null;
			servicio = (Servicio) o;
			String auxId="";
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_INSERT);
			auxId = Tools.newId();
			
			ps.setString(1, auxId);
			ps.setString(2, servicio.getOrigen.Apellido()); //get origen
			ps.setString(3, servicio.getApellido()); //get destino
			ps.setBoolean(4, servicio.getSeFracciona());
			ps.setString(5, servicio.getEstadoDespacho());
			ps.setString(6, servicio.getEstadoCobro());
			
			ps.setString(7, servicio.getNota());
			ps.setString(8, servicio.getEmail());//aca iria get user
			ps.setString(9, servicio.getCalle());//aca empresa
			ps.setString(10, servicio.getNumero());
			ps.setString(11, servicio.getPiso());
			ps.setString(12, servicio.getDto());
			ps.setString(13, servicio.getCodPost());
			ps.setString(14, servicio.getLocalidad());
			ps.setString(15,servicio.getProvincia());
			ps.setString(16, servicio.getPais());
			ps.setString(17, usuario.getEmpresa().getIdEmpresa());
			ps.setString(18, usuario.getUbicacion().getIdUbicacion());
			ps.setString(19, usuario.getUserName());
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				servicio.setIdChoferes(auxId);
				servicio.setUserName(usuario.getUserName());
				servicio.setIdEmpresa(usuario.getEmpresa().getIdEmpresa());
				servicio.setIdUbicacion(usuario.getUbicacion().getIdUbicacion());
				
				retorno = servicio;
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
			
			//Defino un objeto cliente 
			Chofer chofer = new Chofer();
			//le casteo el objeto o de los parametros
			chofer = (Chofer) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_UPDATE);
//			ps.setString(1, auxId);
			ps.setString(1, chofer.getNombre());
			ps.setString(2, chofer.getApellido());
			ps.setString(3, chofer.getNroRegistro());
			ps.setString(4, chofer.getCategoria());
			ps.setDate(5, chofer.getVencimiento());
			
			ps.setString(6, chofer.getTelefono());
			ps.setString(7, chofer.getEmail());
			ps.setString(8, chofer.getCalle());
			ps.setString(9, chofer.getNumero());
			ps.setString(10, chofer.getPiso());
			ps.setString(11, chofer.getDto());
			ps.setString(12, chofer.getCodPost());
			ps.setString(13, chofer.getLocalidad());
			ps.setString(14,chofer.getProvincia());
			ps.setString(15, chofer.getPais());
			ps.setString(16, usuario.getEmpresa().getIdEmpresa());
			ps.setString(17, usuario.getUbicacion().getIdUbicacion());
			ps.setString(18, usuario.getUserName());
			ps.setString(19,chofer.getIdChoferes());
			
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la modificacion del chofer " + chofer.toString());
			
			return retorno;
		}

		@Override
		public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
			//Defino un objeto cliente 
			Chofer chofer = new Chofer();
			//le casteo el objeto o de los parametros
			chofer = (Chofer) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
			
			ps = cnn.prepareStatement(SQL_DELETE);
			ps.setString(1, chofer.getIdChoferes());
//			revisarlineacodigoarriba
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la baja del cliente " + chofer.toString());
			
			
			
			
			return retorno;
		}
		public List<Chofer> ListarPorUbicacion(String idUbicacion, Usuario usuario) throws SQLException{
			List<Chofer> choferes = new ArrayList<Chofer>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Chofer chofer = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_UBICACION);
				ps.setString(1, idUbicacion);
				rs=ps.executeQuery();
				while(rs.next()) {
					chofer = new Chofer();
					CargarDatos(chofer, rs, usuario);
					choferes.add(chofer);
				}	
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error("Error al generar la lista de Equipos por Ubicacion " + e.getMessage() + " " + e.getCause());
				choferes = null;
			} finally {
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
			
			log.info("Se genero la lista de moviles por ubicacion " + choferes.toString());
			return choferes;
			
		}


		@Override
		public Object CargarClase(Object o, Usuario usuario) throws SQLException {
			Servicio servicio = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			servicio=(Servicio)o;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
			ps.setString(1, servicio.getIdServicio());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				CargarDatos(servicio, rs, usuario);
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			return (Object) servicio;
		}
		
		public Chofer CargarClase(String nombre, String apellido, String nroRegistro, Usuario usuario) throws SQLException {
			Chofer retorno = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRE + " AND " + BY_NROREGISTRO + " AND " + BY_EMPRESA );
			ps.setString(1, nombre);
			ps.setString(2, apellido);
			ps.setString(3, nroRegistro);
			ps.setString(4, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				retorno=new Chofer();
				CargarDatos(retorno, rs, usuario);
				
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			if (retorno!=null) {
				log.info("Retorno el objeto de Chofer cargado: " + retorno.toString());
			} else {
				log.info("No se encontro el Chofer buscado");
			}
			
			
			return retorno;
			
			
		}

		@Override
		public List<?> Listar(Usuario usuario) throws SQLException {
			List<Chofer> listaChoferes = new ArrayList<Chofer>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Chofer chofer = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					chofer=new Chofer();
					CargarDatos(chofer,rs,usuario);
					listaChoferes.add(chofer);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de choferes - " + e.getMessage() 
				+ e.getCause());
				listaChoferes = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			log.debug("Se genero la lista de choferes " + listaChoferes);
			
			return listaChoferes;
			
			
		}

		private void CargarDatos(Chofer chofer, ResultSet rs, Usuario usuario) throws SQLException {
			chofer.setIdChoferes(rs.getString(Colecciones.choferes.ID));
			chofer.setNombre(rs.getString(Colecciones.choferes.NOMBRE));
			chofer.setApellido(rs.getString(Colecciones.choferes.APELLIDO));
			chofer.setNroRegistro(rs.getString(Colecciones.choferes.NUMERO_REGISTRO));
			chofer.setCategoria(rs.getString(Colecciones.choferes.CATEGORIA_REGISTRO));
			chofer.setVencimiento(rs.getDate(Colecciones.choferes.VENCIMIENTO_REGISTRO));
			chofer.setEmail(rs.getString(Colecciones.choferes.EMAIL));
			chofer.setCalle(rs.getString(Colecciones.choferes.CALLE));
			chofer.setNumero(rs.getString(Colecciones.choferes.NUMERO));
			chofer.setPiso(rs.getString(Colecciones.choferes.PISO));
			chofer.setDto(rs.getString(Colecciones.choferes.DTO));
			chofer.setCodPost(rs.getString(Colecciones.choferes.CODIGO_POSTAL));
			chofer.setLocalidad(rs.getString(Colecciones.choferes.LOCALIDAD));
			chofer.setProvincia(rs.getString(Colecciones.choferes.PROVINCIA));
			chofer.setPais(rs.getString(Colecciones.choferes.PAIS));
			chofer.setIdUbicacion(rs.getString(Colecciones.choferes.UBICACION));
			chofer.setUserName(rs.getString(Colecciones.choferes.USERNAME));
			chofer.setIdEmpresa(rs.getString(Colecciones.choferes.EMPRESA));
			chofer.setTelefono(rs.getString(Colecciones.choferes.TELEFONO));
			
			
			log.debug("Se genero registro de la lista de choferes: " + chofer.toString());
			
		}

		

		

	
	/**
	 * 
	 */

}
