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
		private static final String BY_ID = Colecciones.servicio.ID + " = ? ";
		
		private static final String BY_IDCLIENTEREMITE = Colecciones.servicio.IDCLIENTEREMITE + " = ? ";
		private static final String BY_NROSERVICIO = Colecciones.servicio.NROSERVICIO + " = ? ";		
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
				+ Colecciones.servicio.NROSERVICIO + ", "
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
				
				//poner un signo de pregunta x cada coleccion. no contar insert into
				" ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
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
			ps.setString(2, servicio.getNroservicio());
			ps.setString(3, servicio.getOrigen().getIdCliente());
			ps.setString(4, servicio.getOrigen().getApellido()); 
			ps.setString(5, servicio.getOrigen().getCalle() + " " + servicio.getOrigen().getNumero() + " " + servicio.getOrigen().getDto() + " " + servicio.getOrigen().getPiso() + " " + servicio.getOrigen().getCodPost() + " " + servicio.getOrigen().getLocalidad() + " " + servicio.getOrigen().getProvincia() );
			ps.setString(6, servicio.getOrigen().getEmail()); 
			ps.setString(7, servicio.getOrigen().getTelefono());
			ps.setString(8, servicio.getOrigen().getusuario().getUbicacion().getIdUbicacion());
			ps.setString(9, servicio.getDestino().getIdCliente());
			ps.setString(10, servicio.getDestino().getNombre());
			ps.setString(11, servicio.getDestino().getApellido());
			ps.setString(12, servicio.getDestino().getCalle() + " " + servicio.getDestino().getNumero() + " " + servicio.getDestino().getDto() + " " + servicio.getDestino().getPiso() + " " + servicio.getDestino().getCodPost() + " " + servicio.getDestino().getLocalidad() + " " + servicio.getDestino().getProvincia()); 
			ps.setString(13, servicio.getDestino().getEmail());
			ps.setString(14, servicio.getDestino().getTelefono());
			ps.setString(15, servicio.getDestino().getusuario().getUbicacion().getIdUbicacion());
			ps.setBoolean(16, servicio.getSeFracciona());
			ps.setString(17, servicio.getEstadoDespacho());
			ps.setString(18, servicio.getEstadoCobro());
			ps.setString(19, servicio.getNota());
			ps.setString(20, servicio.getOrigen().getNombre()); 			
			ps.setString(21, usuario.getEmpresa().getIdEmpresa());
			ps.setString(22, usuario.getUserName());
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				servicio.setIdServicio(auxId);
				servicio.setUser(usuario);
				servicio.setEmpresa(usuario.getEmpresa()); 
				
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
//			Connection cnn = null;
//			PreparedStatement ps = null;		
//			Integer registrosAfectados = 0;
//			
//			//Defino un objeto cliente 
//			Chofer chofer = new Chofer();
//			//le casteo el objeto o de los parametros
//			chofer = (Chofer) o;
			Boolean retorno = false;
//			
//			//si existe una conexxion transaccional 
//			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
//			
//			ps = cnn.prepareStatement(SQL_UPDATE);
////			ps.setString(1, auxId);
//			ps.setString(1, chofer.getNombre());
//			ps.setString(2, chofer.getApellido());
//			ps.setString(3, chofer.getNroRegistro());
//			ps.setString(4, chofer.getCategoria());
//			ps.setDate(5, chofer.getVencimiento());
//			
//			ps.setString(6, chofer.getTelefono());
//			ps.setString(7, chofer.getEmail());
//			ps.setString(8, chofer.getCalle());
//			ps.setString(9, chofer.getNumero());
//			ps.setString(10, chofer.getPiso());
//			ps.setString(11, chofer.getDto());
//			ps.setString(12, chofer.getCodPost());
//			ps.setString(13, chofer.getLocalidad());
//			ps.setString(14,chofer.getProvincia());
//			ps.setString(15, chofer.getPais());
//			ps.setString(16, usuario.getEmpresa().getIdEmpresa());
//			ps.setString(17, usuario.getUbicacion().getIdUbicacion());
//			ps.setString(18, usuario.getUserName());
//			ps.setString(19,chofer.getIdChoferes());
//			
//			registrosAfectados = ps.executeUpdate();
//			
//			retorno=registrosAfectados>0?true:false;
//			
//			Conex.close(ps);
//			
//			if(connTrans==null) {
//				Conex.close(cnn);
//			}
//			
//			log.info("Se realizo la modificacion del chofer " + chofer.toString());
//			
			return retorno;
		}

		@Override
		public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
//			Connection cnn = null;
//			PreparedStatement ps = null;		
//			Integer registrosAfectados = 0;
//			
//			//Defino un objeto cliente 
//			Chofer chofer = new Chofer();
//			//le casteo el objeto o de los parametros
//			chofer = (Chofer) o;
			Boolean retorno = false;
//			
//			//si existe una conexxion transaccional 
//			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
//			
//			ps = cnn.prepareStatement(SQL_DELETE);
//			ps.setString(1, chofer.getIdChoferes());
////			revisarlineacodigoarriba
//			registrosAfectados = ps.executeUpdate();
//			
//			retorno=registrosAfectados>0?true:false;
//			
//			Conex.close(ps);
//			
//			if(connTrans==null) {
//				Conex.close(cnn);
//			}
//			
//			log.info("Se realizo la baja del cliente " + chofer.toString());
			
			
			
			
			return retorno;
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
		
		public Servicio CargarClase(String nombre, String nombreCli, Usuario usuario) throws SQLException {
			Servicio retorno = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			//le puse by nota xq no hay un campo muy unico como en lista precio, chofer u otras.
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRECLIENTEREMITE + " AND " + BY_IDEMPRESA );
			ps.setString(1, nombre);
			ps.setString(2, nombreCli);
			ps.setString(3, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				retorno=new Servicio();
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
//			List<Chofer> listaChoferes = new ArrayList<Chofer>();
//			Connection cnn = null;
//			PreparedStatement ps = null;
//			ResultSet rs = null;
//			Chofer chofer = null;
//			
//			try {
//				
//				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//				
//				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDEMPRESA);
//				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
//				rs=ps.executeQuery();
//				while(rs.next()) {
//					chofer=new Chofer();
//					CargarDatos(chofer,rs,usuario);
//					listaChoferes.add(chofer);
//				}
//			} catch(Exception e) {
//				log.error("Error al generar la lista de choferes - " + e.getMessage() 
//				+ e.getCause());
//				listaChoferes = null ;
//				
//			}finally{
//				Conex.close(rs);
//				Conex.close(ps);
//				if(connTrans == null) {
//					Conex.close(cnn);
//				}
//			}
//		
//			
//			log.debug("Se genero la lista de choferes " + listaChoferes);
			
			//return listaChoferes;
			return null;
			
		}

		private void CargarDatos(Servicio servicio, ResultSet rs, Usuario usuario) throws SQLException {
			
			servicio.setIdServicio(rs.getString(Colecciones.servicio.ID));
			
			
			Cliente origen = new Cliente();
			Cliente destino = new Cliente();
			
			ClienteDAO cD = new ClienteDAO();
			
			origen.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEREMITE));
			origen.setNombre(rs.getString(Colecciones.servicio.NOMBRECLIENTEREMITE));
			origen.setApellido(rs.getString(Colecciones.servicio.APELLIDOCLIENTEREMITE));
			origen.setDomicilio(rs.getString(Colecciones.servicio.NOMBRECLIENTEREMITE));//aca tendre q concatenar todo como arriba
			origen.setEmail(rs.getString(Colecciones.servicio.EMAILCLIENTEREMITE));
			origen.setTelefono(rs.getString(Colecciones.servicio.TELEFONOCLIENTEREMITE));
			origen.setUbicacion(rs.getString(Colecciones.servicio.NOMBRECLIENTEREMITE));//va?

			origen=(Cliente) cD.CargarClase(origen, usuario);
			
			destino.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
			destino.setNombre(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
			destino.setApellido(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
			destino.setDomicilio(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));//aca tendre q concatenar todo como arriba
			destino.setEmail(rs.getString(Colecciones.servicio.EMAILCLIENTEDESTINO));
			destino.setTelefono(rs.getString(Colecciones.servicio.TELEFONOCLIENTEDESTINO));
			destino.setUbicacion(rs.getString(Colecciones.servicio.NOMBRECLIENTEREMITE));//va??

			destino= (Cliente) cD.CargarClase(destino, usuario);
			
			servicio.setNroservicio(rs.getString(Colecciones.servicio.NROSERVICIO));
			servicio.setEstadoDespacho(rs.getString(Colecciones.servicio.ESTADODESPACHO));
			servicio.setEstadoCobro(rs.getString(Colecciones.servicio.ESTADOCOBRO));
			servicio.setNota(rs.getString(Colecciones.servicio.NOTA));
			
			servicio.setOrigen(origen);
			servicio.setDestino(destino);
			
			
		}

		

		



}
