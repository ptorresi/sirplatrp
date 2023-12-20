package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import entities.Bulto;
import entities.Cliente;
import entities.Movil;
import entities.OrdenCarga;
import entities.OrdenCargaDet;
import entities.Usuario;
import tools.Tools;

public class OrdenCargaDetDAO extends FuncionesConex implements Serializable {

private static final Logger log = Logger.getLogger(OrdenCargaDetDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public OrdenCargaDetDAO() {
		
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public OrdenCargaDetDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.OrdenCargaDet.NOMBRE_TABLA ;
	
	private static final String SQL_SE_DESPACHO = "UPDATE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + " SET " +
			Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA + " = ? ," +
			Colecciones.OrdenCargaDet.FECHA_DESPACHO + " = ? ," +
			Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO + " = ? ," + 
			Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO + " = ? " ;
			
	
	private static final String SQL_SE_RECEPCIONO = "UPDATE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + " SET " +
			Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE + " = ? ," +
			Colecciones.OrdenCargaDet.FECHA_RECEPCION + " = ? ," +
			Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION + " = ? ," + 
			Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION + " = ? " ;
			
	
	private static final String SQL_SE_ENTREGO = "UPDATE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + " SET " +
			Colecciones.OrdenCargaDet.SE_ENTREGO + " = 1 ," +
			Colecciones.OrdenCargaDet.FECHA_ENTREGA + " = ? ," +
			Colecciones.OrdenCargaDet.PERSONA_RECIBO + " = ? ," + 
			Colecciones.OrdenCargaDet.DOCUMENTO_RECIBO + " = ? ," +
			Colecciones.OrdenCargaDet.TIPO_DOCUMENTO_RECIBO + " = ? ," +
			Colecciones.OrdenCargaDet.OBSERVACIONES + " = ? " ;
			
	
	private static final String SQL_COUNT_SIN_RECEPCION = "SELECT count(" + Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " ) as Cantidad FROM " + Colecciones.OrdenCargaDet.NOMBRE_TABLA;  
			
	
	private static final String BY_IDBULTO = Colecciones.OrdenCargaDet.ID_BULTO + " = ? "; 
	private static final String BY_IDCARGA = Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " = ? ";
	private static final String BY_ID = Colecciones.OrdenCargaDet.ID + " = ? ";
	private static final String BY_IDUSUARIO_NULL = Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE + " = ''";
	private static final String BY_IDSERV = Colecciones.OrdenCargaDet.ID_SERVICIO + " = ? ";
	
	
	private static final String SQL_INSERT = "INSERT INTO " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + " ( " +
			Colecciones.OrdenCargaDet.ID + ", " +
			Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + ", " +
			Colecciones.OrdenCargaDet.ID_SERVICIO + ", " +
			Colecciones.OrdenCargaDet.ID_SERVICIO_DET + ", " +
			Colecciones.OrdenCargaDet.ID_BULTO + ", " +
			Colecciones.OrdenCargaDet.CANTIDAD + ", " +
			Colecciones.OrdenCargaDet.SE_ENTREGO + ", " +
			Colecciones.OrdenCargaDet.FECHA_ENTREGA + ", " +
			Colecciones.OrdenCargaDet.OBSERVACIONES + ", " +
			Colecciones.OrdenCargaDet.PERSONA_RECIBO + ", " +
			Colecciones.OrdenCargaDet.DOCUMENTO_RECIBO + ", " +
			Colecciones.OrdenCargaDet.TIPO_DOCUMENTO_RECIBO + ", " +
			Colecciones.OrdenCargaDet.VALOR_DECLARADO + ", " +
			Colecciones.OrdenCargaDet.ID_CIENTE + ", " +
			Colecciones.OrdenCargaDet.PESO + ", " +
			Colecciones.OrdenCargaDet.VOLUMEN + ", " +
			Colecciones.OrdenCargaDet.MONTO_SERVICIO + ", " +
			Colecciones.OrdenCargaDet.MONTO_SEGURO + ", " +
			Colecciones.OrdenCargaDet.FECHA_DESPACHO +
			") VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
			 "?, ?, ?, ?, ?, ?, ?, ?, ? )";
	
	
	private static final String SQL_UPDATE = "UPDATE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + " SET " +
			Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " = ?, " +
			Colecciones.OrdenCargaDet.ID_SERVICIO + " = ?, " +
			Colecciones.OrdenCargaDet.ID_SERVICIO_DET + " = ?, " +
			Colecciones.OrdenCargaDet.ID_BULTO + " = ?, " +
			Colecciones.OrdenCargaDet.CANTIDAD + " = ?, " +
			Colecciones.OrdenCargaDet.SE_ENTREGO + " = ?, " +
			Colecciones.OrdenCargaDet.FECHA_ENTREGA + " = ?, " +
			Colecciones.OrdenCargaDet.OBSERVACIONES + " = ?, " +
			Colecciones.OrdenCargaDet.PERSONA_RECIBO + " = ?, " +
			Colecciones.OrdenCargaDet.DOCUMENTO_RECIBO + " = ?, " +
			Colecciones.OrdenCargaDet.TIPO_DOCUMENTO_RECIBO + " = ?, " +
			Colecciones.OrdenCargaDet.VALOR_DECLARADO + " = ?, " +
			Colecciones.OrdenCargaDet.ID_CIENTE+ " = ?, " +
			Colecciones.OrdenCargaDet.PESO+ " = ?, " +
			Colecciones.OrdenCargaDet.VOLUMEN + " = ?, " +
			Colecciones.OrdenCargaDet.MONTO_SERVICIO + " = ?, " +
			Colecciones.OrdenCargaDet.MONTO_SEGURO + " = ?, " +
			Colecciones.OrdenCargaDet.FECHA_DESPACHO + " = ? " +
			" WHERE " + Colecciones.OrdenCargaDet.ID + " = ?";
	
	private static final String SQL_DELETE = 
			"DELETE FROM " + Colecciones.OrdenCargaDet.NOMBRE_TABLA
			+ " WHERE " + Colecciones.OrdenCargaDet.ID + " = ? ";
	
	private static final String SQL_DELETE_BASE = "DELETE FROM " + Colecciones.OrdenCargaDet.NOMBRE_TABLA;
	
	
//	private String idOrdenCargaDet;
//	private String idOrdenCarga;
//	private String idServicioDet;
//	private String cantidad;
//	private String idServicio;
//	private Integer seEntrego;
//	private Date fechaEntrega;
//	private String observaciones;
//	private String recibio;
//	private String documento;
//	private String tipoDni;
//	private String idBulto;
//	private Double valorDeclarado;
//	private String idCliente;
//	private Double peso;
//	private Double volumen;
//	private Double montoServicio;
//	private Double montoSeguro;
//	private Date fechaDespacho;

	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
        PreparedStatement ps = null;
       
		OrdenCargaDet ordenCargaDet = (OrdenCargaDet) o;
        
        String auxId = Tools.newId();
        Integer registrosAfectados = 0;

        try {
    		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
    		
    		ps=cnn.prepareStatement(SQL_INSERT);
    		
    		ps.setString(1, auxId);
    		ps.setString(2, ordenCargaDet.getIdOrdenCarga());
			ps.setString(3, ordenCargaDet.getIdServicio());
			ps.setString(4, ordenCargaDet.getIdServicioDet());
			ps.setString(5, ordenCargaDet.getIdBulto());
			ps.setString(6, ordenCargaDet.getCantidad());
			ps.setInt(7, ordenCargaDet.getSeEntrego());
			ps.setDate(8, ordenCargaDet.getFechaEntrega());
			ps.setString(9, ordenCargaDet.getObservaciones());
			ps.setString(10,ordenCargaDet.getRecibio());
			ps.setString(11,ordenCargaDet.getDocumento());
			ps.setString(12, ordenCargaDet.getTipoDni());
			ps.setDouble(13, ordenCargaDet.getValorDeclarado());
			ps.setString(14,ordenCargaDet.getIdCliente());
			ps.setDouble(15, ordenCargaDet.getPeso());
			ps.setDouble(16, ordenCargaDet.getVolumen());
			ps.setDouble(17, ordenCargaDet.getMontoServicio());
			ps.setDouble(18, ordenCargaDet.getMontoSeguro());
			ps.setDate(19, ordenCargaDet.getFechaDespacho());
			
			registrosAfectados=ps.executeUpdate();
			
			if(registrosAfectados>0) {
				ordenCargaDet.setIdOrdenCargaDet(auxId);
			}
        }catch(SQLException e) {
        	log.error("Error al intentar guardar el detalle del despacho: " + e.getMessage() + "-" + e.getCause());
        }finally {
        	Conex.close(ps);
            if(connTrans==null) {
				Conex.close(cnn);
			}
        }
        
        return ordenCargaDet;
        
	}

	@Override
	public boolean ModificarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;
		
		OrdenCargaDet ordenCargaDet = (OrdenCargaDet)o;
		int registrosAfectados = 0;
		
		
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
				
				ps=cnn.prepareStatement(SQL_DELETE);
				
				ps.setString(1, ordenCargaDet.getIdOrdenCargaDet());
				
				registrosAfectados=ps.executeUpdate();
			
				if(registrosAfectados>0) {
					retorno=true;
				}
			
			} catch (SQLException e) {
				log.error("Error al borrar registro de detalle de despacho " + e.getMessage() + " " + e.getCause());
				throw new SQLException("Error al borrar el bulto del detalle del despacho");
			} finally {
				Conex.close(ps);
				
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
			
			return retorno;
	}

	public boolean BorrarDetalles(String id, Usuario usuario) throws SQLException {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps=null;
		int registrosAfectados = 0;
		
		try {
			cnn = this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_DELETE_BASE + " WHERE " + BY_IDCARGA);
			ps.setString(1, id);
			
			registrosAfectados=ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno=true;
			}
		
		
		} catch (SQLException e) {
			log.error("No pudo borrarse el detalle del despacho " + e.getMessage() + " " + e.getCause());
			throw new SQLException("Error al borrar todo el detalle de un despacho.");
		} finally {
			Conex.close(ps);
			
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		return retorno;
		
	}
	
	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<OrdenCargaDet> ListarPorOrdenCarga(String idOrden, Usuario usuario) throws SQLException{
		List<OrdenCargaDet> ordenes = new ArrayList<OrdenCargaDet>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		OrdenCargaDet ordenCargaDet = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDCARGA);
			ps.setString(1, idOrden);
			rs=ps.executeQuery();
			while(rs.next()) {
				ordenCargaDet = new OrdenCargaDet();
				CargarDatos(ordenCargaDet, rs, usuario);
				ordenes.add(ordenCargaDet);
			}	
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al generar la lista de detalles de envios " + e.getMessage() + " " + e.getCause());
			ordenes = null;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		log.info("Se genero la lista de detalles de envio " + ordenes.toString());
		return ordenes;
		
	}



	
	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		
		return null;
	}
	
	
	public boolean SeEntrego(String id, String persona, String tipoDoc, String DNI, String obs, String tipoEntrega) {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		OrdenCargaDet ordenCargaDet = null;
		int registrosAfectados = 0;
		try {
		
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			String Cadena = SQL_SE_ENTREGO;
			
			switch(tipoEntrega) {
			case Colecciones.TIPO_ENTREGA_INDIVIDUAL:
				Cadena += " WHERE " + BY_ID;
				break;
			case Colecciones.TIPO_ENTREGA_TOTAL:
				Cadena += " WHERE " + BY_IDCARGA;
				break;
			}
			
			ps=cnn.prepareStatement(Cadena);
			try {
				ps.setDate(1, Tools.FormatearFecha(Tools.FechaDeHoy()));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ps.setString(2, persona);
			ps.setString(3, DNI);
			ps.setString(4, tipoDoc);
			ps.setString(5, obs);
			
			ps.setString(6, id);
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno=true;
			}
				
		} catch (SQLException e) {
			log.error("Error al intentar entregar el Servicio" + e.getMessage() + " " + e.getCause());
				
		} finally {
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
			
		}
		return retorno;	
			
	}
	
	
	/**
	 * Funcion que actualiza el detalle del despacho para indicar que se despacho dicho detalle
	 * @param id Id del detalle del despacho
	 * @param usuarioLogin Usuario que realiza la carga en el sistema
	 * @param tipoEntrega El tipo de entrega indica si es individual se hace por id del detalle
	 * o general se hace por idOrdenCarga (depende de esto el tipo de Id que se pase)
	 * @return Verdadero si se logeo el despacho.
	 */
	public boolean SeDespacho(String id, Usuario usuarioLogin, String tipoEntrega) {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		OrdenCargaDet ordenCargaDet = null;
		int registrosAfectados = 0;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		
			String Cadena = SQL_SE_DESPACHO;
			switch(tipoEntrega) {
			case Colecciones.TIPO_ENTREGA_INDIVIDUAL:
				Cadena += " WHERE " + BY_ID;
				break;
			case Colecciones.TIPO_ENTREGA_TOTAL:
				Cadena += " WHERE " + BY_IDCARGA;
				break;
			}
			
			ps=cnn.prepareStatement(Cadena);
			
			ps.setString(1, usuarioLogin.getUserName());
			ps.setDate(2, Tools.FechaHoy());
			ps.setString(3, usuarioLogin.getUbicacion().getIdUbicacion());
			ps.setString(4,  usuarioLogin.getUbicacion().getCodUbicacion());
			
			ps.setString(5, id);
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno=true;
			}
			
		} catch (SQLException e) {
			log.error("Error al intentar despachar el Servicio" + e.getMessage() + " " + e.getCause());
		}finally {
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
			
		}
		
		return retorno;
	}
	
	public boolean SeRecepciono(String id, Usuario usuarioLogin, String tipoRecepcion) {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		OrdenCargaDet ordenCargaDet = null;
		int registrosAfectados = 0;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		
			String Cadena = SQL_SE_RECEPCIONO;
			switch(tipoRecepcion) {
			case Colecciones.TIPO_ENTREGA_INDIVIDUAL:
				Cadena += " WHERE " + BY_ID;
				break;
			case Colecciones.TIPO_ENTREGA_TOTAL:
				Cadena += " WHERE " + BY_IDCARGA;
				break;
			}
			
			ps=cnn.prepareStatement(Cadena);
			
			ps.setString(1, usuarioLogin.getUserName());
			ps.setDate(2, Tools.FormatearFecha(Tools.FechaDeHoy()));
			ps.setString(3, usuarioLogin.getUbicacion().getIdUbicacion());
			ps.setString(4,  usuarioLogin.getUbicacion().getCodUbicacion());
			
			ps.setString(5, id);
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno=true;
			}
			
		} catch (SQLException e) {
			log.error("Error al intentar recepcionar el servicio" + e.getMessage() + " " + e.getCause());
		} catch (ParseException e) {
			log.error("Error al intentar agregar la fecha " + e.getMessage() + " " + e.getCause());
			
		}finally {
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
			
		}
		
		return retorno;
	}
	
	/**
	 * Funcion que retorna la cantidad de bultos que quedan por ser recibidos para un Despacho 
	 * @param id Es el id del Servicio
	 * @return la cantidad de itemas que no fueron recepcionados
	 */
	public int contarSinRecepcionPorEnvio(String id) {
		
		int cantRegistros = 0;
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_COUNT_SIN_RECEPCION + " WHERE " + BY_IDCARGA + " AND " + BY_IDUSUARIO_NULL );
			ps.setString(1, id);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				cantRegistros = rs.getInt("cantidad");
			}
		} catch (SQLException e) {
			log.error("Error al contar la cantidad de bultos sin recibir de un despacho");
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		return cantRegistros;
	}
	
	/**
	 * Funcion que retorna la cantidad de bultos sin recepcion de un servicio
	 * @param id Id del servicio
	 * @return un entero que es la cantidad de bultos. Si el retorno es 0 quiere decir
	 * que todos los bultos fueron entregados.
	 */
	public int contarSinRecepcionPorServicio(String id) {
		
		int cantRegistros = 0;
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_COUNT_SIN_RECEPCION + " WHERE " + BY_IDSERV + " AND " + BY_IDUSUARIO_NULL );
			ps.setString(1, id);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				cantRegistros = rs.getInt("cantidad");
			}
		} catch (SQLException e) {
			log.error("Error al contar la cantidad de bultos sin recibir de un despacho");
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		return cantRegistros;
	}
	
	private void CargarDatos(OrdenCargaDet o, ResultSet rs, Usuario usuario) throws SQLException {
		o.setIdOrdenCargaDet(rs.getString(Colecciones.OrdenCargaDet.ID));
		o.setIdOrdenCarga(rs.getString(Colecciones.OrdenCargaDet.ID_ORDEN_CARGA));
		o.setIdServicioDet(rs.getString(Colecciones.OrdenCargaDet.ID_SERVICIO_DET));
		o.setCantidad(rs.getString(Colecciones.OrdenCargaDet.CANTIDAD));
		o.setIdServicio(rs.getString(Colecciones.OrdenCargaDet.ID_SERVICIO));
		o.setSeEntrego(rs.getInt(Colecciones.OrdenCargaDet.SE_ENTREGO));
		o.setFechaEntrega(rs.getDate(Colecciones.OrdenCargaDet.FECHA_ENTREGA));
		o.setObservaciones(rs.getString(Colecciones.OrdenCargaDet.OBSERVACIONES));
		o.setRecibio(rs.getString(Colecciones.OrdenCargaDet.PERSONA_RECIBO));
		o.setDocumento(rs.getString(Colecciones.OrdenCargaDet.DOCUMENTO_RECIBO));
		o.setTipoDni(rs.getString(Colecciones.OrdenCargaDet.TIPO_DOCUMENTO_RECIBO));
		o.setIdBulto(rs.getString(Colecciones.OrdenCargaDet.ID_BULTO));
		o.setValorDeclarado(rs.getDouble(Colecciones.OrdenCargaDet.VALOR_DECLARADO));
		o.setIdCliente(rs.getString(Colecciones.OrdenCargaDet.ID_CIENTE));
		o.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
		o.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
		o.setMontoServicio(rs.getDouble(Colecciones.OrdenCargaDet.MONTO_SERVICIO));
		o.setMontoSeguro(rs.getDouble(Colecciones.OrdenCargaDet.MONTO_SEGURO));
		o.setFechaDespacho(rs.getDate(Colecciones.OrdenCargaDet.FECHA_DESPACHO));
		o.setUsuarioRecepcion(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE));
		o.setFechaRecepcion(rs.getDate(Colecciones.OrdenCargaDet.FECHA_RECEPCION));
		o.setIdUbicacionRecepcion(rs.getString(Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION));
		o.setCodUbicacionRecepcion(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION));
		o.setUsuarioDespacho(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA));
		o.setIdUbicacionDespacho(rs.getString(Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO));
		o.setCodUbicacionDespacho(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO));
		
	}

	

	
}
