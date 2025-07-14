package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import colecciones.Colecciones.servicio;
import entities.Bulto;
import entities.Chofer;
import entities.Cliente;
import entities.Movil;
import entities.Servicio;
import entities.Usuario;
import entities.beans.BeanServicio;
import entities.beans.BeanServicioListaPendiente;
import tools.Tools;

public class ServicioDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(ServicioDAO.class);
	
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
		private static final String SQL_LISTASERVICIOPENDIENTE = "SELECT " + Colecciones.servicio.ID + " , " + Colecciones.servicio.NROSERVICIO + " , "
				+ Colecciones.servicio.IDCLIENTEREMITE + " , " + Colecciones.servicio.IDCLIENTEDESTINO + " , " + Colecciones.servicio.FECHA_SERVICIO + " , "
				+ " concat( " + Colecciones.servicio.NOMBRECLIENTEREMITE + " , ' ', " + Colecciones.servicio.APELLIDOCLIENTEREMITE + " ) as origen , "
				+ " concat( " + Colecciones.servicio.NOMBRECLIENTEDESTINO + " , ' ', " + Colecciones.servicio.APELLIDOCLIENTEDESTINO + " ) as destino , "
				+ Colecciones.servicio.MONTO_SERVICIO + " , " + Colecciones.servicio.MONTO_SEGURO + " , " + Colecciones.servicio.MONTO_TOTAL 
				+ " FROM " + Colecciones.servicio.NOMBRE_TABLA;
		
		
		private static final String SQL_SE_DESPACHO = "UPDATE " + Colecciones.servicio.NOMBRE_TABLA 
				+ " SET " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ESTADODESPACHO + " = ? "
				+ " WHERE " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID + " = ?";
		
		private static final String BY_FECHASERVICIO = Colecciones.servicio.FECHA_SERVICIO + " = ? " ;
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
		
		private static final String ORDER_BY_FECHA_DESC = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.FECHA_SERVICIO + " DESC ";
		
		private static final String ORDER_BY_COD_SERV_DESC = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + " DESC ";
		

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
				+ Colecciones.servicio.MONTO_TOTAL + " , "
				+ Colecciones.servicio.FECHA_SERVICIO + " , "
				+ Colecciones.servicio.CODIGO_RECORRIDO + " , "
				+ Colecciones.servicio.ES_MUDANZA 
				+ " ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
				+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
				+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )";
		
//En el UDATE solo se actualizan datos propios del servicio, ya que el origen y el destino vienen bloqueados para Modificar
		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.servicio.NOMBRE_TABLA +
				" SET " //+ Colecciones.servicio.NROSERVICIO + " = ? , "
//				+ Colecciones.servicio.IDCLIENTEREMITE + " = ? , "
//				+ Colecciones.servicio.APELLIDOCLIENTEREMITE + " = ? , "
//				+ Colecciones.servicio.DOMICILIOCLIENTEREMITE + " = ? , "
//				+ Colecciones.servicio.EMAILCLIENTEREMITE + " = ? , "
//				+ Colecciones.servicio.TELEFONOCLIENTEREMITE + " = ? , "
//				+ Colecciones.servicio.IDUBICACIONCLIENTEREMITE+ " = ? , "//no estoy seguro q se pueda cambiar, es un id
//				+ Colecciones.servicio.IDCLIENTEDESTINO+ " = ? , " //no estoy seguro q se pueda cambiar, es un id
//				+ Colecciones.servicio.NOMBRECLIENTEDESTINO+" = ? , "
//				+ Colecciones.servicio.APELLIDOCLIENTEDESTINO+ " = ? , "
//				+ Colecciones.servicio.DOMICILIOCLIENTEDESTINO+ " = ? , "
//				+ Colecciones.servicio.EMAILCLIENTEDESTINO+ " = ? , "
//				+ Colecciones.servicio.TELEFONOCLIENTEDESTINO+" = ? , "
//				+ Colecciones.servicio.IDUBICACIONDESTINO+ " = ? , " //no estoy seguro q se pueda cambiar, es un id
				+ Colecciones.servicio.SEFRACCIONA+ " = ? , "
				+ Colecciones.servicio.ESTADODESPACHO + " = ? , "
				+ Colecciones.servicio.ESTADOCOBRO +" = ? , "
				+ Colecciones.servicio.NOTA +" = ? , "
//				+ Colecciones.servicio.NOMBRECLIENTEREMITE +" = ? , "
//				+ Colecciones.servicio.IDEMPRESA +" = ? , " //no estoy seguro q se pueda cambiar, es un id
				+ Colecciones.servicio.USERNAME + " = ? , "
				+ Colecciones.servicio.PORCENTAJE_DESCUENTO + " = ? , "
				+ Colecciones.servicio.MONTO_DESCUENTO + " = ? , "
				+ Colecciones.servicio.PORCENTAJE_IVA + " = ? , "
				+ Colecciones.servicio.MONTO_IVA + " = ? , "
				+ Colecciones.servicio.PORCENTAJE_SEGURO + " = ? , "
				+ Colecciones.servicio.MONTO_SEGURO + " = ? , "
				+ Colecciones.servicio.MONTO_SERVICIO + " = ? , "
				+ Colecciones.servicio.CANTIDAD_BULTOS + " = ? , "
				+ Colecciones.servicio.MONTO_TOTAL + " = ? , "
			    + Colecciones.servicio.CODIGO_RECORRIDO + " = ? , "
			    + Colecciones.servicio.ES_MUDANZA + " = ? "
			    + " WHERE " + Colecciones.servicio.ID + " = ?";
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.servicio.NOMBRE_TABLA
				+ " WHERE " + Colecciones.servicio.ID + " = ?" ;

		
// Consulta que retorna los servicios con la cantidad de bultos Despachandose y En camino		
		
		private static final String SQL_CANTESTADOS_DE_BULTOS =
				"SELECT * FROM ( "
				+ "SELECT s.* , bultos_despacho.D , bultos_transito.F , bultos_pendientes.P , bultos_entregados.R " 
				+ "FROM " + Colecciones.servicio.NOMBRE_TABLA + " as s " 
				+ " LEFT JOIN ( "
				+ "SELECT " + Colecciones.bultos.ID_SERVICIO + " , " + "COUNT( " + Colecciones.bultos.ID_SERVICIO + " ) AS D "
				+ "FROM " + Colecciones.bultos.NOMBRE_TABLA 
				+ " WHERE " + Colecciones.bultos.ESTADO + " = 'D' "
				+ "GROUP BY " + Colecciones.bultos.ID_SERVICIO
				+ " ) AS bultos_despacho ON s." + Colecciones.bultos.ID_SERVICIO + " = bultos_despacho." + Colecciones.bultos.ID_SERVICIO 
				+ " LEFT JOIN ("
				+ " SELECT " + Colecciones.bultos.ID_SERVICIO + " , " + "COUNT( " + Colecciones.bultos.ID_SERVICIO + " ) AS F "
				+ "FROM " + Colecciones.bultos.NOMBRE_TABLA 
				+ " WHERE " + Colecciones.bultos.ESTADO + " = 'C' "+ "GROUP BY " + Colecciones.bultos.ID_SERVICIO
				+ " ) AS bultos_transito ON s." + Colecciones.bultos.ID_SERVICIO + " = bultos_transito." + Colecciones.bultos.ID_SERVICIO
				+ " LEFT JOIN ("
				+ " SELECT " + Colecciones.bultos.ID_SERVICIO + " , " + "COUNT( " + Colecciones.bultos.ID_SERVICIO + " ) AS P "
				+ "FROM " + Colecciones.bultos.NOMBRE_TABLA 
				+ " WHERE " + Colecciones.bultos.ESTADO + " = 'P' "+ "GROUP BY " + Colecciones.bultos.ID_SERVICIO
				+ " ) AS bultos_pendientes ON s." + Colecciones.bultos.ID_SERVICIO + " = bultos_pendientes." + Colecciones.bultos.ID_SERVICIO
				+ " LEFT JOIN ("
				+ " SELECT " + Colecciones.bultos.ID_SERVICIO + " , " + "COUNT( " + Colecciones.bultos.ID_SERVICIO + " ) AS R "
				+ "FROM " + Colecciones.bultos.NOMBRE_TABLA 
				+ " WHERE " + Colecciones.bultos.ESTADO + " = 'R' "+ "GROUP BY " + Colecciones.bultos.ID_SERVICIO
				+ " ) AS bultos_entregados ON s." + Colecciones.bultos.ID_SERVICIO + " = bultos_entregados." + Colecciones.bultos.ID_SERVICIO			
				+ " ) AS EstadoBultos "
				+ " WHERE ";
		
		private static final String SQL_VERIFICAR_BULTOS_ANTES_BORRAR = 
			    "SELECT b.* " +
			    "FROM " + Colecciones.bultos.NOMBRE_TABLA + " b " +
			    "INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA + " s ON b." + Colecciones.bultos.ID_SERVICIO + " = s." + Colecciones.servicio.ID + " " +
			    "WHERE b." + Colecciones.bultos.ID_SERVICIO + " = ? ";
	
		

		public List<?> ListarBultosAntesBorrar(Usuario usuario, String id) throws SQLException {
			List<Bulto> listaServicio = new ArrayList<Bulto>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Bulto bulto = null;
//			
			try {
//				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//				
				ps=cnn.prepareStatement(SQL_VERIFICAR_BULTOS_ANTES_BORRAR);
				ps.setString(1, id);
				rs=ps.executeQuery();
				while(rs.next()) {
					bulto=new Bulto();
					CargarDatosBultosAntesBorrarServicio(bulto,rs,usuario);
					listaServicio.add(bulto);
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
			ps.setString(5, servicio.getOrigen().getCalle() + " " + servicio.getOrigen().getNumero() + " "  + servicio.getOrigen().getPiso() + " " + servicio.getOrigen().getDto() + " - " + servicio.getOrigen().getCodPost() + " - " + servicio.getOrigen().getBarrio() + " - " +  servicio.getOrigen().getLocalidad() + " - " + servicio.getOrigen().getProvincia() + " - " + servicio.getOrigen().getPais() );
			ps.setString(6, servicio.getOrigen().getEmail());
			ps.setString(7, servicio.getOrigen().getTelefono());
			ps.setString(8, servicio.getOrigen().getUsuario().getUbicacion().getIdUbicacion());
			ps.setString(9, servicio.getDestino().getIdCliente());
			ps.setString(10, servicio.getDestino().getNombre());
			ps.setString(11, servicio.getDestino().getApellido());
			ps.setString(12, servicio.getDestino().getCalle() + " " + servicio.getDestino().getNumero() + " " + servicio.getDestino().getPiso() + " " + servicio.getDestino().getDto() + " - " + servicio.getDestino().getCodPost() + " - " + servicio.getDestino().getBarrio() + " - " + servicio.getDestino().getLocalidad() + " - " + servicio.getDestino().getProvincia() + " - " + servicio.getDestino().getPais());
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
			ps.setDate(32,(Date) Tools.FechaHoy());
			ps.setString(33, servicio.getCodigoRecorrido());
			ps.setBoolean(34, servicio.getEsMudanza());

//			
//			+ Colecciones.servicio.FECHA_SERVICIO + " = CURSAT() "
			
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
			

			ps = cnn.prepareStatement(SQL_UPDATE);
			
//			ps.setString(1, servicio.getNroservicio());
//			ps.setString(2, servicio.getOrigen().getIdCliente());
//			ps.setString(3, servicio.getOrigen().getApellido()); 
//			ps.setString(4, servicio.getOrigen().getCalle() + " " + servicio.getOrigen().getNumero() + " "  + servicio.getOrigen().getPiso() + " " + servicio.getOrigen().getDto() + " - " + servicio.getOrigen().getCodPost() + " - " + servicio.getOrigen().getBarrio() + " - " +  servicio.getOrigen().getLocalidad() + " - " + servicio.getOrigen().getProvincia() + " - " + servicio.getOrigen().getPais() );
//			ps.setString(5, servicio.getOrigen().getEmail()); 
//			ps.setString(6, servicio.getOrigen().getTelefono());
//			ps.setString(7, servicio.getOrigen().getUsuario().getUbicacion().getIdUbicacion());
//			ps.setString(2, servicio.getDestino().getIdCliente());
//			ps.setString(3, servicio.getDestino().getNombre());
//			ps.setString(4, servicio.getDestino().getApellido());
//			ps.setString(5, servicio.getDestino().getCalle() + " " + servicio.getDestino().getNumero() + " " + servicio.getDestino().getPiso() + " " + servicio.getDestino().getDto() + " - " + servicio.getDestino().getCodPost() + " - " + servicio.getDestino().getBarrio() + " - " + servicio.getDestino().getLocalidad() + " - " + servicio.getDestino().getProvincia() + " - " + servicio.getDestino().getPais());
//			ps.setString(6, servicio.getDestino().getEmail());
//			ps.setString(7, servicio.getDestino().getTelefono());
//			ps.setString(8, servicio.getDestino().getUsuario().getUbicacion().getIdUbicacion());
			ps.setBoolean(1, servicio.getSeFracciona());
			ps.setString(2, servicio.getEstadoDespacho());
			ps.setString(3, servicio.getEstadoCobro());
			ps.setString(4, servicio.getNota());
//			ps.setString(19, servicio.getOrigen().getNombre()); 			
//			ps.setString(13, usuario.getEmpresa().getIdEmpresa());
			ps.setString(5, usuario.getUserName());
			ps.setDouble(6, servicio.getAlicDescuento());
			ps.setDouble(7, servicio.getMontoDescuento());
			ps.setDouble(8, servicio.getAlicIva());
			ps.setDouble(9, servicio.getMontoIva());
			ps.setDouble(10, servicio.getAlicSeguro());
			ps.setDouble(11, servicio.getMontoSeguro());
			ps.setDouble(12, servicio.getMontoServicio());
			ps.setInt(13, servicio.getCantidadBultos());
			ps.setDouble(14, servicio.getMontoTotal());
			ps.setString(15, servicio.getCodigoRecorrido());
			ps.setBoolean(16, servicio.getEsMudanza());
			ps.setString(17, servicio.getIdServicio());



			
			
			
			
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
				CargarDatos(servicio, rs, usuario, cnn);
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			return (Object) servicio;
		}
		
		public boolean cambiarEstado(String id, String estado) throws SQLException {
			boolean retorno = false;
			Connection cnn = null;
			PreparedStatement ps = null;
			int registrosAfectados = 0;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps = cnn.prepareStatement(SQL_SE_DESPACHO);
				ps.setString(1, estado);
				ps.setString(2, id);
				
				registrosAfectados = ps.executeUpdate();
				
				if(registrosAfectados>0) {
					retorno=true;
				}
			} catch (SQLException e) {
				log.error("Error al actualizar el estado del servicio " + e.getMessage() + " " + e.getCause());
				throw(e);
			} finally {
				Conex.close(ps);
				if(connTrans==null) {
					Conex.close(cnn);
				}
			}
			return retorno;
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
				CargarDatos(retorno, rs, usuario, cnn);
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

		public BeanServicio cargarClase(String idServicio, Usuario usuario) throws SQLException {
			BeanServicio retorno = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			//le puse by nota xq no hay un campo muy unico como en lista precio, chofer u otras.
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID );
			ps.setString(1, idServicio);
			rs=ps.executeQuery();
			
			while(rs.next()) {
				retorno=new BeanServicio();
				CargarDatosBeanServicio(retorno, rs, usuario);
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
					CargarDatos(servicio,rs,usuario, cnn);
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

		
		public List<BeanServicio> Listar(Usuario usuario, String estadoDespacho) throws SQLException {
			List<BeanServicio> listaServicios = new ArrayList<BeanServicio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			BeanServicio servicio = null;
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
					servicio=new BeanServicio();
					CargarDatosBeanServicio(servicio,rs,usuario);
					listaServicios.add(servicio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de servicio - " + e.getMessage() 
				+ e.getCause());
				listaServicios = null ;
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
			
			return listaServicios;
			
		}
		
		
		/**
		 * Funcion que arma la lista de servicios dependiendo de la cantidad de bultos
		 * que haya en los estados Despachandose o En Camino (D o C).
		 * @param usuario Usuario que esta conectado
		 * @param campoAValidar Es el campo en la consulta que contiene la cantidad de bultos en estado D o C
		 * los campos pueden ser "bultos_despacho" o "bultos_transito"
		 * @return Lista con los servicios que tengan bultos en dicho estado > 0
		 */
		public List<BeanBultosConEstado> ListarDespachandoseEnCamino (Usuario usuario, String campoAValidar){
			List<BeanBultosConEstado> retorno = new ArrayList<BeanBultosConEstado>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			BeanBultosConEstado bBultosConEstado = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps = cnn.prepareStatement(SQL_CANTESTADOS_DE_BULTOS + " EstadoBultos.idempresa like '" + usuario.getEmpresa().getIdEmpresa() + "' AND " + campoAValidar + " > 0 " + " ORDER BY EstadoBultos." + Colecciones.servicio.FECHA_SERVICIO + " DESC, EstadoBultos." + Colecciones.servicio.NROSERVICIO + " DESC" );
				rs=ps.executeQuery();
				while(rs.next()) {
					bBultosConEstado = new BeanBultosConEstado();
					CargarBultosConEstado(rs, bBultosConEstado, usuario);
					retorno.add(bBultosConEstado);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de bultos - " + e.getMessage() 
				+ e.getCause());
				retorno = null ;
//				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			
			return retorno;
		}
		
		
	

		/**
		 * Funcion que carga la lista de servicio pendientes
		 * @param usuario
		 * @param estadoDespacho
		 * @return
		 * @throws SQLException
		 */
		public List<BeanServicioListaPendiente> ListarPendientes(Usuario usuario, String estadoDespacho) throws SQLException {
			List<BeanServicioListaPendiente> listaServicios = new ArrayList<BeanServicioListaPendiente>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			BeanServicioListaPendiente servicio = null;
//			
			try {
//				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//				
				ps=cnn.prepareStatement(SQL_LISTASERVICIOPENDIENTE + " WHERE " + BY_IDEMPRESA + " AND " + BY_ESTADODESPACHO 
										+ " ORDER BY " + ORDER_BY_FECHA_DESC + " , " + ORDER_BY_COD_SERV_DESC);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				ps.setString(2, estadoDespacho);
				rs=ps.executeQuery();
				while(rs.next()) {
					servicio=new BeanServicioListaPendiente();
					CargarDatosBeanServicio(servicio,rs,usuario);
					listaServicios.add(servicio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de servicio - " + e.getMessage() 
				+ e.getCause());
				listaServicios = null ;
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
			
			return listaServicios;
			
		}
		

		private void CargarDatosBeanServicio(BeanServicioListaPendiente srv, ResultSet rs, Usuario usuario) throws SQLException {
			srv.setIdServicio(rs.getString(Colecciones.servicio.ID));
			srv.setNroservicio(rs.getString(Colecciones.servicio.NROSERVICIO));
			srv.setIdclientedestino(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
			srv.setDestino(rs.getString("destino"));
			srv.setIdclienteremite(rs.getString(Colecciones.servicio.IDCLIENTEREMITE));
			srv.setOrigen(rs.getString("origen"));
			srv.setMontoServicio(rs.getDouble(Colecciones.servicio.MONTO_SERVICIO));
			srv.setMontoSeguro(rs.getDouble(Colecciones.servicio.MONTO_SEGURO));
			srv.setMontoTotal(rs.getDouble(Colecciones.servicio.MONTO_TOTAL));
			srv.setFechaServicio(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
		}
		
		private void CargarDatosBultosAntesBorrarServicio(Bulto b, ResultSet rs, Usuario usuario) throws SQLException {
			b.setIdbultos(rs.getString(Colecciones.bultos.ID)); 
			b.setIdservicio(rs.getString(Colecciones.bultos.ID_SERVICIO)); 
			b.setIdservdet(rs.getString(Colecciones.bultos.ID_SERVDET)); 
			b.setIdordencarga(rs.getString(Colecciones.bultos.ID_ORDEN_CARGA));
			b.setIdordencargadet(rs.getString(Colecciones.bultos.ID_ORDEN_CARGA_DET));
			b.setIdempresa(rs.getString(Colecciones.bultos.ID_EMPRESA));
			b.setIdubicacion(rs.getString(Colecciones.bultos.ID_UBICACION));
			b.setNrocomprobante(rs.getString(Colecciones.bultos.NRO_COMPROBANTE));
			b.setEstadodespacho(rs.getString(Colecciones.bultos.ESTADO));		
		}

		private void CargarDatosBeanServicio(BeanServicio serv, ResultSet rs, Usuario usuario) throws SQLException {
			
			serv.setIdServicio(rs.getString(Colecciones.servicio.ID));
			serv.setNroservicio(rs.getString(Colecciones.servicio.NROSERVICIO));
			serv.setIdclienteremite(rs.getString(Colecciones.servicio.IDCLIENTEREMITE)==null?"":rs.getString(Colecciones.servicio.IDCLIENTEREMITE));
			serv.setNombreclienteremite(rs.getString(Colecciones.servicio.NOMBRECLIENTEREMITE));
			serv.setApellidoclienteremite(rs.getString(Colecciones.servicio.APELLIDOCLIENTEREMITE));
			serv.setDomicilioclienteremite(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEREMITE)==null?"":rs.getString(Colecciones.servicio.DOMICILIOCLIENTEREMITE));
			serv.setEmailclienteremite(rs.getString(Colecciones.servicio.EMAILCLIENTEREMITE)==null?"":rs.getString(Colecciones.servicio.EMAILCLIENTEREMITE));
			serv.setTelefonoclienteremite(rs.getString(Colecciones.servicio.TELEFONOCLIENTEREMITE)==null?"":rs.getString(Colecciones.servicio.TELEFONOCLIENTEREMITE));
			serv.setIdubicacionclienteremite(rs.getString(Colecciones.servicio.IDUBICACIONCLIENTEREMITE));
			serv.setIdclientedestino(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
			serv.setNombreclientedestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
			serv.setApellidoclientedestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
			serv.setDomicilioclientedestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
			serv.setEmailclientedestino(rs.getString(Colecciones.servicio.EMAILCLIENTEDESTINO));
			serv.setTelefonoclientedestino(rs.getString(Colecciones.servicio.TELEFONOCLIENTEDESTINO));
			serv.setIdubicaciondestino(rs.getString(Colecciones.servicio.IDUBICACIONDESTINO));
			serv.setEstadoDespacho(rs.getString(Colecciones.servicio.ESTADODESPACHO));
			serv.setEstadoCobro(rs.getString(Colecciones.servicio.ESTADOCOBRO));
			serv.setNota(rs.getString(Colecciones.servicio.NOTA));
			serv.setSeFracciona(rs.getBoolean(Colecciones.servicio.SEFRACCIONA));
			serv.setEsMudanza(rs.getBoolean(Colecciones.servicio.ES_MUDANZA));
			serv.setAlicDescuento(rs.getDouble(Colecciones.servicio.PORCENTAJE_DESCUENTO));
			serv.setMontoDescuento(rs.getDouble(Colecciones.servicio.MONTO_DESCUENTO));
			serv.setAlicIva(rs.getDouble(Colecciones.servicio.PORCENTAJE_IVA));
			serv.setMontoIva(rs.getDouble(Colecciones.servicio.MONTO_IVA));
			serv.setAlicSeguro(rs.getDouble(Colecciones.servicio.PORCENTAJE_SEGURO));
			serv.setMontoSeguro(rs.getDouble(Colecciones.servicio.MONTO_SEGURO));
			serv.setMontoServicio(rs.getDouble(Colecciones.servicio.MONTO_SERVICIO));
			serv.setCantidadBultos(rs.getInt(Colecciones.servicio.CANTIDAD_BULTOS));
			serv.setMontoTotal(rs.getDouble(Colecciones.servicio.MONTO_TOTAL));
			serv.setFecha(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
			serv.setCodigoRecorrido(rs.getString(Colecciones.servicio.CODIGO_RECORRIDO));
			serv.setDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO) + " " + 
					rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO) + " " +
					rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
			
		}
	


		private void CargarDatos(Servicio servicio, ResultSet rs, Usuario usuario, Connection cnn) throws SQLException {
			
			
			
			
			Cliente origen = new Cliente();
			
			
			ClienteDAO cD = new ClienteDAO(cnn);
			origen.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEREMITE));
			origen=(Cliente) cD.CargarClase(origen, usuario);
			
			
			Cliente destino = new Cliente();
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
			servicio.setEsMudanza(rs.getBoolean(Colecciones.servicio.ES_MUDANZA));
			servicio.setAlicDescuento(rs.getDouble(Colecciones.servicio.PORCENTAJE_DESCUENTO));
			servicio.setMontoDescuento(rs.getDouble(Colecciones.servicio.MONTO_DESCUENTO));
			servicio.setAlicIva(rs.getDouble(Colecciones.servicio.PORCENTAJE_IVA));
			servicio.setMontoIva(rs.getDouble(Colecciones.servicio.MONTO_IVA));
			servicio.setAlicSeguro(rs.getDouble(Colecciones.servicio.PORCENTAJE_SEGURO));
			servicio.setMontoSeguro(rs.getDouble(Colecciones.servicio.MONTO_SEGURO));
			servicio.setMontoServicio(rs.getDouble(Colecciones.servicio.MONTO_SERVICIO));
			servicio.setCantidadBultos(rs.getInt(Colecciones.servicio.CANTIDAD_BULTOS));
			servicio.setMontoTotal(rs.getDouble(Colecciones.servicio.MONTO_TOTAL));
			servicio.setCodigoRecorrido(rs.getString(Colecciones.servicio.CODIGO_RECORRIDO));
			
		}

		
		private void CargarBultosConEstado(ResultSet rs, BeanBultosConEstado bbce, Usuario usuario) throws SQLException {
			
			CargarDatosBeanServicio(bbce,rs,usuario);
			
			bbce.setCantidadEnDespacho(rs.getInt("D"));
			bbce.setCantidadEnViaje(rs.getInt("F"));
			
			
		
		}
		

		

public static class BeanBultosConEstado extends BeanServicio {
	private int cantidadEnDespacho;
	private int cantidadEnViaje;
	private int cantidadPendientes;
	private int cantidadRealizados;
	
	public BeanBultosConEstado() {
		super();
	}

	public BeanBultosConEstado(int cantidadEnDespacho, int cantidadEnViaje) {
		super();
		this.cantidadEnDespacho = cantidadEnDespacho;
		this.cantidadEnViaje = cantidadEnViaje;
	}

	public int getCantidadEnDespacho() {
		return cantidadEnDespacho;
	}

	public void setCantidadEnDespacho(int cantidadEnDespacho) {
		this.cantidadEnDespacho = cantidadEnDespacho;
	}

	public int getCantidadEnViaje() {
		return cantidadEnViaje;
	}

	public void setCantidadEnViaje(int cantidadEnViaje) {
		this.cantidadEnViaje = cantidadEnViaje;
	}

	public int getCantidadPendientes() {
		return cantidadPendientes;
	}

	public void setCantidadPendientes(int cantidadPendientes) {
		this.cantidadPendientes = cantidadPendientes;
	}

	public int getCantidadRealizados() {
		return cantidadRealizados;
	}

	public void setCantidadRealizados(int cantidadRealizados) {
		this.cantidadRealizados = cantidadRealizados;
	}

	@Override
	public String toString() {
		return "BeanBultosConEstado [cantidadEnDespacho=" + cantidadEnDespacho + ", cantidadEnViaje=" + cantidadEnViaje
				+ ", cantidadPendientes=" + cantidadPendientes + ", cantidadRealizados=" + cantidadRealizados + "]";
	}

	
	}
	
	
	
	
}




