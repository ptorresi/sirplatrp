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
				+ Colecciones.servicio.USERNAME +  " , "
				+ Colecciones.servicio.PORCENTAJE_DESCUENTO + " , "
				+ Colecciones.servicio.MONTO_DESCUENTO + " , "
				+ Colecciones.servicio.PORCENTAJE_IVA + " , "
				+ Colecciones.servicio.MONTO_IVA + " , "
				+ Colecciones.servicio.PORCENTAJE_SEGURO + " , "
				+ Colecciones.servicio.MONTO_SEGURO + " , "
				+ Colecciones.servicio.MONTO_SERVICIO + " , "
				+ Colecciones.servicio.CANTIDAD_BULTOS + " , "
				+ Colecciones.servicio.MONTO_TOTAL +
				" ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
//EL UPDATE Y DELETE TODAVIA NO LO TOQUE, ME ESTOY CENTRANDO AHORA EN EL ALTA.
		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.servicio.NOMBRE_TABLA +
				" SET " + Colecciones.servicio.NROSERVICIO + " = ? , "
				+ Colecciones.servicio.APELLIDOCLIENTEREMITE + " = ? , "
				+ Colecciones.servicio.DOMICILIOCLIENTEREMITE + " = ? , "
				+ Colecciones.servicio.EMAILCLIENTEREMITE + " = ? , "
				+ Colecciones.servicio.TELEFONOCLIENTEREMITE + " = ? , "
				+ Colecciones.servicio.IDUBICACIONCLIENTEREMITE+ " = ? , "//no estoy seguro q se pueda cambiar, es un id
				+ Colecciones.servicio.IDCLIENTEDESTINO+ " = ? , " //no estoy seguro q se pueda cambiar, es un id
				+ Colecciones.servicio.NOMBRECLIENTEDESTINO+" = ? , "
				+ Colecciones.servicio.APELLIDOCLIENTEDESTINO+ " = ? , "
				+ Colecciones.servicio.DOMICILIOCLIENTEDESTINO+ " = ? , "
				+ Colecciones.servicio.EMAILCLIENTEDESTINO+ " = ? , "
				+ Colecciones.servicio.TELEFONOCLIENTEDESTINO+" = ? , "
				+ Colecciones.servicio.IDUBICACIONDESTINO+ " = ? , " //no estoy seguro q se pueda cambiar, es un id
				+ Colecciones.servicio.SEFRACCIONA+ " = ? , "
				+ Colecciones.servicio.ESTADODESPACHO + " = ? , "
				+ Colecciones.servicio.ESTADOCOBRO +" = ? , "
				+ Colecciones.servicio.NOTA +" = ? , "
				+ Colecciones.servicio.NOMBRECLIENTEREMITE +" = ? , "
				+ Colecciones.servicio.IDEMPRESA +" = ? , " //no estoy seguro q se pueda cambiar, es un id
				+ Colecciones.servicio.USERNAME + " = ? , "
				+ Colecciones.servicio.PORCENTAJE_DESCUENTO + " = ? , "
				+ Colecciones.servicio.MONTO_DESCUENTO + " = ? , "
				+ Colecciones.servicio.PORCENTAJE_IVA + " = ? , "
				+ Colecciones.servicio.MONTO_IVA + " = ? , "
				+ Colecciones.servicio.PORCENTAJE_SEGURO + " = ? , "
				+ Colecciones.servicio.MONTO_SEGURO + " = ? , "
				+ Colecciones.servicio.MONTO_SERVICIO + " = ? , "
				+ Colecciones.servicio.CANTIDAD_BULTOS + " = ? , "
				+ Colecciones.servicio.MONTO_TOTAL + " = ? "
				+ " WHERE " + Colecciones.servicio.ID + " = ?";
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.choferes.NOMBRE_TABLA
				+ " WHERE " + Colecciones.servicio.ID + " = ?" ;

		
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
			ps.setString(8, servicio.getOrigen().getUsuario().getUbicacion().getIdUbicacion());
			ps.setString(9, servicio.getDestino().getIdCliente());
			ps.setString(10, servicio.getDestino().getNombre());
			ps.setString(11, servicio.getDestino().getApellido());
			ps.setString(12, servicio.getDestino().getCalle() + " " + servicio.getDestino().getNumero() + " " + servicio.getDestino().getDto() + " " + servicio.getDestino().getPiso() + " " + servicio.getDestino().getCodPost() + " " + servicio.getDestino().getLocalidad() + " " + servicio.getDestino().getProvincia()); 
			ps.setString(13, servicio.getDestino().getEmail());
			ps.setString(14, servicio.getDestino().getTelefono());
			ps.setString(15, servicio.getDestino().getUsuario().getUbicacion().getIdUbicacion());
			ps.setBoolean(16, servicio.getSeFracciona());
			ps.setString(17, servicio.getEstadoDespacho());
			ps.setString(18, servicio.getEstadoCobro());
			ps.setString(19, servicio.getNota());
			ps.setString(20, servicio.getOrigen().getNombre()); 			
			ps.setString(21, usuario.getEmpresa().getIdEmpresa());
			ps.setString(22, usuario.getUserName());
			ps.setDouble(23, servicio.getAlicDescuento());
			ps.setDouble(24, servicio.getMontoDescuento());
			ps.setDouble(25, servicio.getAlicIva());
			ps.setDouble(26, servicio.getMontoIva());
			ps.setDouble(27, servicio.getAlicSeguro());
			ps.setDouble(28, servicio.getMontoSeguro());
			ps.setDouble(29, servicio.getMontoServicio());
			ps.setInt(30, servicio.getCantidadBultos());
			ps.setDouble(31, servicio.getMontoTotal());

			
			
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
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
			//Defino un objeto cliente 
			Servicio servicio = new Servicio();
			//le casteo el objeto o de los parametros
			servicio = (Servicio) o;
			Boolean retorno = false;
//			
//			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
			String auxId="";
			auxId = Tools.newId();

			ps = cnn.prepareStatement(SQL_UPDATE);
			
			ps.setString(1, servicio.getNroservicio());
			ps.setString(2, servicio.getOrigen().getIdCliente());
			ps.setString(3, servicio.getOrigen().getApellido()); 
			ps.setString(4, servicio.getOrigen().getCalle() + " " + servicio.getOrigen().getNumero() + " " + servicio.getOrigen().getDto() + " " + servicio.getOrigen().getPiso() + " " + servicio.getOrigen().getCodPost() + " " + servicio.getOrigen().getLocalidad() + " " + servicio.getOrigen().getProvincia() );
			ps.setString(5, servicio.getOrigen().getEmail()); 
			ps.setString(6, servicio.getOrigen().getTelefono());
			ps.setString(7, servicio.getOrigen().getUsuario().getUbicacion().getIdUbicacion());
			ps.setString(8, servicio.getDestino().getIdCliente());
			ps.setString(9, servicio.getDestino().getNombre());
			ps.setString(10, servicio.getDestino().getApellido());
			ps.setString(11, servicio.getDestino().getCalle() + " " + servicio.getDestino().getNumero() + " " + servicio.getDestino().getDto() + " " + servicio.getDestino().getPiso() + " " + servicio.getDestino().getCodPost() + " " + servicio.getDestino().getLocalidad() + " " + servicio.getDestino().getProvincia()); 
			ps.setString(12, servicio.getDestino().getEmail());
			ps.setString(13, servicio.getDestino().getTelefono());
			ps.setString(14, servicio.getDestino().getUsuario().getUbicacion().getIdUbicacion());
			ps.setBoolean(15, servicio.getSeFracciona());
			ps.setString(16, servicio.getEstadoDespacho());
			ps.setString(17, servicio.getEstadoCobro());
			ps.setString(18, servicio.getNota());
			ps.setString(19, servicio.getOrigen().getNombre()); 			
			ps.setString(20, usuario.getEmpresa().getIdEmpresa());
			ps.setString(21, usuario.getUserName());
			ps.setDouble(22, servicio.getAlicDescuento());
			ps.setDouble(23, servicio.getMontoDescuento());
			ps.setDouble(24, servicio.getAlicIva());
			ps.setDouble(25, servicio.getMontoIva());
			ps.setDouble(26, servicio.getAlicSeguro());
			ps.setDouble(27, servicio.getMontoSeguro());
			ps.setDouble(28, servicio.getMontoServicio());
			ps.setInt(29, servicio.getCantidadBultos());
			ps.setDouble(30, servicio.getMontoTotal());
			ps.setString(31, servicio.getIdServicio());

			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
//			
			log.info("Se realizo la modificacion del service " + servicio.toString());
//			
			return retorno;
		}

		@Override
		public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
//			//Defino un objeto cliente 
			Servicio servicio = new Servicio();
//			Chofer chofer = new Chofer();
//			//le casteo el objeto o de los parametros
			servicio = (Servicio) o;
			Boolean retorno = false;
//			
//			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
//			
			ps = cnn.prepareStatement(SQL_DELETE);
			ps.setString(1, servicio.getIdServicio());
////			revisarlineacodigoarriba
			registrosAfectados = ps.executeUpdate();
//			
			retorno=registrosAfectados>0?true:false;
//			
			Conex.close(ps);
//			
			if(connTrans==null) {
				Conex.close(cnn);
			}
//			
			log.info("Se realizo la baja del service " + servicio.toString());
			
			
			
			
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
				log.info("Retorno el objeto de servicio cargado: " + retorno.toString());
			} else {
				log.info("No se encontro el servicio buscado");
			}
			
			
			return retorno;
			
			
		}

		@Override
		public List<?> Listar(Usuario usuario) throws SQLException {
			List<Servicio> listaServicio = new ArrayList<Servicio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Servicio servicio = null;
//			
			try {
//				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDEMPRESA);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					servicio=new Servicio();
					CargarDatos(servicio,rs,usuario);
					listaServicio.add(servicio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de servicio - " + e.getMessage() 
				+ e.getCause());
				listaServicio = null ;
//				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
//			
//			log.debug("Se genero la lista de choferes " + listaChoferes);
			
			return listaServicio;
			
		}

		
		public List<Servicio> Listar(Usuario usuario, String estadoDespacho) throws SQLException {
			List<Servicio> listaServicio = new ArrayList<Servicio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Servicio servicio = null;
//			
			try {
//				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDEMPRESA + " AND " + BY_ESTADODESPACHO);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				ps.setString(2, estadoDespacho);
				rs=ps.executeQuery();
				while(rs.next()) {
					servicio=new Servicio();
					CargarDatos(servicio,rs,usuario);
					listaServicio.add(servicio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de servicio - " + e.getMessage() 
				+ e.getCause());
				listaServicio = null ;
//				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
//			
//			log.debug("Se genero la lista de choferes " + listaChoferes);
			
			return listaServicio;
			
		}
		
		
		private void CargarDatos(Servicio servicio, ResultSet rs, Usuario usuario) throws SQLException {
			
			
			
			
			Cliente origen = new Cliente();
			Cliente destino = new Cliente();
			
			ClienteDAO cD = new ClienteDAO();			

			origen.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEREMITE));
			origen=(Cliente) cD.CargarClase(origen, usuario);
			
			destino.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
			destino= (Cliente) cD.CargarClase(destino, usuario);
			
			servicio.setIdServicio(rs.getString(Colecciones.servicio.ID));
			servicio.setNroservicio(rs.getString(Colecciones.servicio.NROSERVICIO));
			servicio.setOrigen(origen);
			servicio.setDestino(destino);
			
			servicio.setEstadoDespacho(rs.getString(Colecciones.servicio.ESTADODESPACHO));
			servicio.setEstadoCobro(rs.getString(Colecciones.servicio.ESTADOCOBRO));
			servicio.setNota(rs.getString(Colecciones.servicio.NOTA));
			servicio.setSeFracciona(rs.getBoolean(Colecciones.servicio.SEFRACCIONA));
			servicio.setAlicDescuento(rs.getDouble(Colecciones.servicio.PORCENTAJE_DESCUENTO));
			servicio.setMontoDescuento(rs.getDouble(Colecciones.servicio.MONTO_DESCUENTO));
			servicio.setAlicIva(rs.getDouble(Colecciones.servicio.PORCENTAJE_IVA));
			servicio.setMontoIva(rs.getDouble(Colecciones.servicio.MONTO_IVA));
			servicio.setAlicSeguro(rs.getDouble(Colecciones.servicio.PORCENTAJE_SEGURO));
			servicio.setMontoSeguro(rs.getDouble(Colecciones.servicio.MONTO_SEGURO));
			servicio.setMontoServicio(rs.getDouble(Colecciones.servicio.MONTO_SERVICIO));
			servicio.setCantidadBultos(rs.getInt(Colecciones.servicio.CANTIDAD_BULTOS));
			servicio.setMontoTotal(rs.getDouble(Colecciones.servicio.MONTO_TOTAL));

		}

		

		



}
