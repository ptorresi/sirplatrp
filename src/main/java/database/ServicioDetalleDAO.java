package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
import org.apache.log4j.Logger;

import colecciones.Colecciones;
import colecciones.Colecciones.bultos;
import entities.Empresa;
import entities.Servicio;
import entities.ServicioDet;
import entities.Usuario;
import entities.beans.BeanServicio;
import servicios.ServicioServicio;
import servicios.ServicioServicio.auxIdServDet;
import tools.Tools;

public class ServicioDetalleDAO extends FuncionesConex implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioDetalleDAO.class);
	private Connection connTrans;
	
	
	public ServicioDetalleDAO() {
	}
	
	public ServicioDetalleDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}
///================================================================
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.servicioDet.NOMBRE_TABLA ;
	private static final String BY_ID = Colecciones.servicioDet.ID + " = ? ";
	private static final String BY_IDSERVICIO = Colecciones.servicioDet.IDSERVICIO + " = ? ";
	private static final String BY_IDEMPRESA = Colecciones.servicioDet.IDEMPRESA + " = ? ";
	private static final String BY_IDGRUPO = Colecciones.servicioDet.ID_GRUPO + " = ? ";
	private static final String BY_ESPRINCIPAL = Colecciones.servicioDet.ES_PRINCIPAL + " = 1 ";
	private static final String BY_IDORIGEN = Colecciones.servicioDet.ID_ORIGEN + " = ? ";
	private static final String BY_NROCOMPROBANTE = Colecciones.servicioDet.NRO_COMPROBANTE + " = ? ";

	private static final String ORDER_BY_IDSERVICIO = "ORDER BY " + Colecciones.servicioDet.NOMBRE_TABLA + "."
			+ Colecciones.servicioDet.IDSERVICIO + " ASC ";
	private static final String ORDER_BY_LINEA_DETALLE = "ORDER BY " + Colecciones.servicioDet.NOMBRE_TABLA + "."
			+ Colecciones.servicioDet.LINEADETALLE + " ASC ";

	
	private static final String SQL_SE_ENTREGO = "UPDATE " + Colecciones.servicioDet.NOMBRE_TABLA 
			+ " SET " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + " = ? "
			+ " WHERE " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + " = ?";


	private static final String SQL_INSERT = 
			"INSERT INTO " + Colecciones.servicioDet.NOMBRE_TABLA + " ( "
					+ Colecciones.servicioDet.ID + " , "					 
					+ Colecciones.servicioDet.IDSERVICIO  + " , " // "idservicio";
					+ Colecciones.servicioDet.LINEADETALLE  + " , " //"lineadetalle";
					+ Colecciones.servicioDet.CANTIDAD  + " , " //"cantidad";
					+ Colecciones.servicioDet.REFERENCIA  + " , " //"referencia";
					+ Colecciones.servicioDet.DESCRIPCIONENVIO  + " , " //"descripcionenvio";
					+ Colecciones.servicioDet.VALORDECLARADO + " , " //"valordeclarado";
					+ Colecciones.servicioDet.PESO + " , " //"peso";
					+ Colecciones.servicioDet.LARGO  + " , " // "largo";
					+ Colecciones.servicioDet.ANCHO  + " , " // "ancho";
					+ Colecciones.servicioDet.ALTO  + " , " // "alto";
					+ Colecciones.servicioDet.VOLUMEN  + " , " // "volumen";
					+ Colecciones.servicioDet.IDLISTAPRECIO  + " , " // "idlistaprecio";
					+ Colecciones.servicioDet.PRECIOENVIO  + " , " // "precioenvio";
					+ Colecciones.servicioDet.PORCENTAJESEGURO  + " , " // "porcentajeseguro";
					+ Colecciones.servicioDet.MONTOSEGURO  + " , " // "montoseguro";
					+ Colecciones.servicioDet.PORCENTAJEDTO  + " , " // "porcentajedto";
					+ Colecciones.servicioDet.MONTODESCUENTO  + " , " // "montodescuento";
					+ Colecciones.servicioDet.MONTOTOTAL  + " , " // "montototal";
					+ Colecciones.servicioDet.SEDESPACHO  + " , " // "sedespacho";
					+ Colecciones.servicioDet.SECOBRO  + " , " // "secobro";
					+ Colecciones.servicioDet.IDEMPRESA  + " , " // "idempresa";
					+ Colecciones.servicioDet.ID_LISTA_POR_PESO  + " , " // "idlistapeso";
					+ Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN  + " , " // "idlistavol";
					+ Colecciones.servicioDet.ID_LISTA_POR_VALOR  + " , " // "idlistavalor";
					+ Colecciones.servicioDet.PRECIO_POR_PESO  + " , " // "preciopeso";
					+ Colecciones.servicioDet.CANTIDAD_BULTOS  + " , " // "cantidadbultos";
					+ Colecciones.servicioDet.PRECIO_POR_VOLUMEN  + " , " // "preciovol";
					+ Colecciones.servicioDet.PRECIO_POR_VALOR  + " , "  // "preciovalor";
					+ Colecciones.servicioDet.MONTOIVA + " , " 
					+ Colecciones.servicioDet.PORCENTAJEIVA + " , " 
					+ Colecciones.servicioDet.MONTOMANUAL + " , "
					+ Colecciones.servicioDet.ES_FRAGIL + " , "
					+ Colecciones.servicioDet.MONTO_CADETERIA + " , "
					+ Colecciones.servicioDet.TIPO_CADETERIA + " , "
					+ Colecciones.servicioDet.PRECIO_POR_FORMULA + " , "
					+ Colecciones.servicioDet.ID_LISTA_POR_FORMULA + " , "
					+ Colecciones.servicioDet.ID_ORIGEN + " , "
					+ Colecciones.servicioDet.ORIGEN + " , "
					+ Colecciones.servicioDet.ID_GRUPO + " , "
					+ Colecciones.servicioDet.ES_PRINCIPAL + " , "
					+ Colecciones.servicioDet.MONTOEMBALAJE + " , "
					+ Colecciones.servicioDet.NRO_COMPROBANTE + " , "
					+ Colecciones.servicioDet.MONTO_POR_BULTO
					+ " ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
					+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
					+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
					+ " ?, ?, ?, ?, ?, ?, ?)";

	private static final String SQL_UPDATE = 
		    "UPDATE " + Colecciones.servicioDet.NOMBRE_TABLA + 
		    " SET " +
		    Colecciones.servicioDet.IDSERVICIO  + " = ?, " +
		    Colecciones.servicioDet.LINEADETALLE  + " = ?, " +
		    Colecciones.servicioDet.CANTIDAD  + " = ?, " +
		    Colecciones.servicioDet.REFERENCIA  + " = ?, " +
		    Colecciones.servicioDet.DESCRIPCIONENVIO  + " = ?, " +
		    Colecciones.servicioDet.VALORDECLARADO + " = ?, " +
		    Colecciones.servicioDet.PESO + " = ?, " +
		    Colecciones.servicioDet.LARGO  + " = ?, " +
		    Colecciones.servicioDet.ANCHO  + " = ?, " +
		    Colecciones.servicioDet.ALTO  + " = ?, " +
		    Colecciones.servicioDet.VOLUMEN  + " = ?, " +
		    Colecciones.servicioDet.IDLISTAPRECIO  + " = ?, " +
		    Colecciones.servicioDet.PRECIOENVIO  + " = ?, " +
		    Colecciones.servicioDet.PORCENTAJESEGURO  + " = ?, " +
		    Colecciones.servicioDet.MONTOSEGURO  + " = ?, " +
		    Colecciones.servicioDet.PORCENTAJEDTO  + " = ?, " +
		    Colecciones.servicioDet.MONTODESCUENTO  + " = ?, " +
		    Colecciones.servicioDet.MONTOTOTAL  + " = ?, " +
		    Colecciones.servicioDet.SEDESPACHO  + " = ?, " +
		    Colecciones.servicioDet.SECOBRO  + " = ?, " +
		    Colecciones.servicioDet.IDEMPRESA  + " = ?, " +
		    Colecciones.servicioDet.ID_LISTA_POR_PESO  + " = ?, " +
		    Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN  + " = ?, " +
		    Colecciones.servicioDet.ID_LISTA_POR_VALOR  + " = ?, " +
		    Colecciones.servicioDet.PRECIO_POR_PESO  + " = ?, " +
		    Colecciones.servicioDet.PRECIO_POR_VOLUMEN  + " = ?, " +
		    Colecciones.servicioDet.CANTIDAD_BULTOS  + " = ?, " +
		    Colecciones.servicioDet.PRECIO_POR_VALOR  + " = ?, " +
		    Colecciones.servicioDet.MONTOMANUAL + " = ?, " +
		    Colecciones.servicioDet.PORCENTAJEIVA + " = ?, " +
		    Colecciones.servicioDet.MONTOIVA + " = ?, " +
		    Colecciones.servicioDet.ES_FRAGIL + " = ?, " + 
		    Colecciones.servicioDet.MONTO_CADETERIA + " = ?, " +
			Colecciones.servicioDet.TIPO_CADETERIA + " = ?, " +
		    Colecciones.servicioDet.PRECIO_POR_FORMULA + " = ?," +
			Colecciones.servicioDet.ID_LISTA_POR_FORMULA + " = ?, " +
			Colecciones.servicioDet.ID_ORIGEN + " = ? , " +
			Colecciones.servicioDet.ORIGEN + " = ? , " + 
			Colecciones.servicioDet.ID_GRUPO + " = ? , " +
			Colecciones.servicioDet.ES_PRINCIPAL + " = ? , " +
			Colecciones.servicioDet.MONTOEMBALAJE + " = ?, " + 
			Colecciones.servicioDet.NRO_COMPROBANTE + " = ?, " +
			Colecciones.servicioDet.MONTO_POR_BULTO + " = ? "	+
		    "WHERE " + Colecciones.servicioDet.ID + " = ?";

	private static final String SQL_DELETE = 
			"DELETE FROM " + Colecciones.servicioDet.NOMBRE_TABLA
			+ " WHERE " + Colecciones.servicioDet.ID + " = ?" ;
	
	private static final String SQL_DELETE_BASE = 
			"DELETE FROM " + Colecciones.servicioDet.NOMBRE_TABLA;
	
	private static final String SQL_SERVDET_ESTADOS = 
		    " SELECT " + Colecciones.servicioDet.NOMBRE_TABLA + ".* , " +
		    "bultos_pendientes.P , bultos_despacho.D , bultos_camino.C , bultos_realizados.R " +
		    "FROM " + Colecciones.servicioDet.NOMBRE_TABLA + 
		    " LEFT JOIN ( SELECT " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " , " +
		    " COUNT( " + Colecciones.bultos.ID_SERVDET + ") AS P FROM " + Colecciones.bultos.NOMBRE_TABLA +
		    " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ESTADO + " = 'P' " + 
		    "GROUP BY " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + 
		    " ) AS bultos_pendientes ON " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + " = " +
		    " bultos_pendientes." + Colecciones.bultos.ID_SERVDET + 
		    " LEFT JOIN ( SELECT " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " , " +
		    " COUNT( " + Colecciones.bultos.ID_SERVDET + ") AS D FROM " + Colecciones.bultos.NOMBRE_TABLA +
		    " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ESTADO + " = 'D' " +
		    "GROUP BY " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + 
		    " ) AS bultos_despacho ON " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + " = " +
		    " bultos_despacho." + Colecciones.bultos.ID_SERVDET + 
		    " LEFT JOIN ( SELECT " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " , " +
		    " COUNT( " + Colecciones.bultos.ID_SERVDET + ") AS C FROM " + Colecciones.bultos.NOMBRE_TABLA +
		    " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ESTADO + " = 'C' " +
		    "GROUP BY " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + 
		    " ) AS bultos_camino ON " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + " = " +
		    " bultos_camino." + Colecciones.bultos.ID_SERVDET +
		    " LEFT JOIN ( SELECT " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " , " +
		    " COUNT( " + Colecciones.bultos.ID_SERVDET + ") AS R FROM " + Colecciones.bultos.NOMBRE_TABLA +
		    " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ESTADO + " = 'R' " +
		    "GROUP BY " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + 
		    " ) AS bultos_realizados ON " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + " = " +
		    " bultos_realizados." + Colecciones.bultos.ID_SERVDET;

		

	/**
	 * Agrega un nuevo registro a la base de datos sin generar una ID para el objeto.
	 * Pobles el registro de la base de datos con los detalles proporcionados del dado
	 * Contexto de objeto y usuario.
	 *
	 * @param o El objeto que contiene los datos que se insertarán en la base de datos.
	 * Debe ser una instancia de servicio e incluir todos los campos requeridos.
	 * @param usuario El usuario realiza la operación, utilizada para el contexto.
	 * @return El objeto actualizado con los datos que se insertaron en la base de datos.
	 * @throws sqlexception si se produce un error al realizar la operación de la base de datos.+
	 */
	public Object AgregarDatosSinId (Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;

		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);

		ps=cnn.prepareStatement(SQL_INSERT);

		ServicioDet servicioDet = (ServicioDet) o;

		ps.setString(1, servicioDet.getIdServDet());
		ps.setString(2, servicioDet.getIdServicio());
		ps.setString(3,servicioDet.getLineaDetalle());
		ps.setDouble(4,servicioDet.getCantidad());
		ps.setString(5, servicioDet.getReferencia());
		ps.setString(6, servicioDet.getDescripcionenvio());
		ps.setDouble(7, servicioDet.getValorDeclarado());
		ps.setDouble(8, servicioDet.getPeso());
		ps.setDouble(9, servicioDet.getLargo());
		ps.setDouble(10, servicioDet.getAncho());
		ps.setDouble(11, servicioDet.getAlto());
		ps.setDouble(12, servicioDet.getVolumen());
		ps.setString(13, servicioDet.getIdListaPrecio());
		ps.setDouble(14, servicioDet.getPrecioEnvio());
		ps.setDouble(15, servicioDet.getPorcentajeSeguro());
		ps.setDouble(16, servicioDet.getMontoSeguro());
		ps.setDouble(17, servicioDet.getPorcentajeDto());
		ps.setDouble(18, servicioDet.getMontoDescuento());
		ps.setDouble(19, servicioDet.getMontoTotal());
		ps.setBoolean(20, servicioDet.getSeDespacho());
		ps.setBoolean(21, servicioDet.getSeCobro());
		ps.setString(22,servicioDet.getEmpresa().getIdEmpresa());
		ps.setString(23, servicioDet.getIdListaPeso());
		ps.setString(24, servicioDet.getIdListaVol());
		ps.setString(25, servicioDet.getIdListaValor());
		ps.setDouble(26,servicioDet.getPrecioPeso());
		ps.setInt(27, servicioDet.getCantbultos());
		ps.setDouble(28, servicioDet.getPrecioVol());
		ps.setDouble(29, servicioDet.getPrecioValor());
		ps.setDouble(30, servicioDet.getMontoiva());
		ps.setDouble(31, servicioDet.getPorcentajeiva());
		ps.setDouble(32, servicioDet.getPreciomanual());
		ps.setInt(33, servicioDet.getEsFragil());
		ps.setDouble(34, servicioDet.getMontoCadete());
		ps.setString(35, servicioDet.getTipocadete());
		ps.setDouble(36, servicioDet.getPrecioFormula());
		ps.setString(37, servicioDet.getIdListaFormula());
		ps.setString(38, servicioDet.getIdClienteRemite());
		ps.setString(39, servicioDet.getNombreClienteRemite());
		ps.setString(40, servicioDet.getIdGrupo());
		ps.setInt(41, servicioDet.getPrincipalengrupo() ?1:0);
		ps.setDouble(42, servicioDet.getMontoembalaje());
		ps.setString(43, servicioDet.getNroComprobante());
		ps.setInt(44,servicioDet.getMontoPorBulto());

		registrosAfectados = ps.executeUpdate();



		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}

		log.debug("Retorno todo el objeto a darse de alta con los datos agregados " + servicioDet.toString());
		return servicioDet;
	}




	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		ServicioDet servicioDet = new ServicioDet();
		ServicioDet retorno = null;
		servicioDet = (ServicioDet) o;
		String auxId="";
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_INSERT);
		auxId = Tools.newId();

		log.debug( "====== SERVICIODET ======== " );
		log.debug(ToStringBuilder.reflectionToString(servicioDet, ToStringStyle.MULTI_LINE_STYLE));

		try {
			ps.setString(1, auxId);
			ps.setString(2, servicioDet.getIdServicio());
			ps.setString(3, servicioDet.getLineaDetalle());
			ps.setDouble(4, servicioDet.getCantidad());
			ps.setString(5, servicioDet.getReferencia());
			ps.setString(6, servicioDet.getDescripcionenvio());
			ps.setDouble(7, servicioDet.getValorDeclarado());
			ps.setDouble(8, servicioDet.getPeso());
			ps.setDouble(9, servicioDet.getLargo());
			ps.setDouble(10, servicioDet.getAncho());
			ps.setDouble(11, servicioDet.getAlto());
			ps.setDouble(12, servicioDet.getVolumen());
			ps.setString(13, servicioDet.getIdListaPrecio());
			ps.setDouble(14, servicioDet.getPrecioEnvio());
			ps.setDouble(15, servicioDet.getPorcentajeSeguro());
			ps.setDouble(16, servicioDet.getMontoSeguro());
			ps.setDouble(17, servicioDet.getPorcentajeDto());
			ps.setDouble(18, servicioDet.getMontoDescuento());
			ps.setDouble(19, servicioDet.getMontoTotal());
			ps.setBoolean(20, servicioDet.getSeDespacho());
			ps.setBoolean(21, servicioDet.getSeCobro());
			ps.setString(22, servicioDet.getEmpresa().getIdEmpresa());
			ps.setString(23, servicioDet.getIdListaPeso());
			ps.setString(24, servicioDet.getIdListaVol());
			ps.setString(25, servicioDet.getIdListaValor());
			ps.setDouble(26, servicioDet.getPrecioPeso());
			ps.setInt(27, servicioDet.getCantbultos());
			ps.setDouble(28, servicioDet.getPrecioVol());
			ps.setDouble(29, servicioDet.getPrecioValor());
			ps.setDouble(30, servicioDet.getMontoiva());
			ps.setDouble(31, servicioDet.getPorcentajeiva());
			ps.setDouble(32, servicioDet.getPreciomanual());
			ps.setInt(33, servicioDet.getEsFragil());
			ps.setDouble(34, servicioDet.getMontoCadete());
			ps.setString(35, servicioDet.getTipocadete());
			ps.setDouble(36, servicioDet.getPrecioFormula());
			ps.setString(37, servicioDet.getIdListaFormula());
			ps.setString(38, servicioDet.getIdClienteRemite());
			ps.setString(39, servicioDet.getNombreClienteRemite());
			ps.setString(40, servicioDet.getIdGrupo());
			ps.setInt(41, servicioDet.getPrincipalengrupo() ? 1 : 0);
			ps.setDouble(42, servicioDet.getMontoembalaje());
			ps.setString(43, servicioDet.getNroComprobante());
			ps.setInt(44, servicioDet.getMontoPorBulto());

			registrosAfectados = ps.executeUpdate();

			if (registrosAfectados > 0) {
				//servicioDet.setIdServicio(auxId);

				servicioDet.setIdServDet(auxId);
				retorno = servicioDet;

			}
			log.info("Retorno todo el objeto a darse de alta con los datos agregados " + retorno.toString());
			return retorno;

		} catch (Exception e) {
			log.error("***ERROR*** Error al intentar grabar un detalle de servicio. " + Tools.stackTraceToString(e));
			throw new SQLException(e);
		} finally {
			Conex.close(ps);
			if (connTrans == null) {
				Conex.close(cnn);
			}
		}

	}

	public boolean SeDespacho(String idServDet) throws SQLException {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		try {
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
		
			ps = cnn.prepareStatement(SQL_SE_ENTREGO);
			ps.setBoolean(1, true);
			ps.setString(2, idServDet);
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno = true;
			}
			
		} catch (SQLException e) {
			log.error("Error al indicar el despacho del registro de servicio detalle " + e.getMessage() + " " + e.getCause());
			throw(e);
		} finally {
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
		}
		
		return retorno;
		
	}
	
	@Override
	public boolean ModificarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		//Defino un objeto cliente 
		ServicioDet servicioDet = new ServicioDet();
		//le casteo el objeto o de los parametros
		servicioDet = (ServicioDet) o;
		Boolean retorno = false;
//		
//		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
		

		ps = cnn.prepareStatement(SQL_UPDATE);
		
		
		ps.setString(1, servicioDet.getIdServicio());
		ps.setString(2,servicioDet.getLineaDetalle());
		ps.setDouble(3,servicioDet.getCantidad());
		ps.setString(4, servicioDet.getReferencia());
		ps.setString(5, servicioDet.getDescripcionenvio());
		ps.setDouble(6, servicioDet.getValorDeclarado());
		ps.setDouble(7, servicioDet.getPeso());
		ps.setDouble(8, servicioDet.getLargo());
		ps.setDouble(9, servicioDet.getAncho());
		ps.setDouble(10, servicioDet.getAlto());
		ps.setDouble(11, servicioDet.getVolumen());
		ps.setString(12, servicioDet.getIdListaPrecio());
		ps.setDouble(13, servicioDet.getPrecioEnvio());		
		ps.setDouble(14, servicioDet.getPorcentajeSeguro());
		ps.setDouble(15, servicioDet.getMontoSeguro());
		ps.setDouble(16, servicioDet.getPorcentajeDto());
		ps.setDouble(17, servicioDet.getMontoDescuento());
		ps.setDouble(18, servicioDet.getMontoTotal());
		ps.setBoolean(19, servicioDet.getSeDespacho());
		ps.setBoolean(20, servicioDet.getSeCobro());
		ps.setString(21,servicioDet.getEmpresa().getIdEmpresa());
		ps.setString(22, servicioDet.getIdListaPeso());
		ps.setString(23, servicioDet.getIdListaVol());
		ps.setString(24, servicioDet.getIdListaValor());
		ps.setDouble(25,servicioDet.getPrecioPeso());
		ps.setDouble(26, servicioDet.getPrecioVol());
		ps.setInt(27,servicioDet.getCantbultos());
		ps.setDouble(28, servicioDet.getPrecioValor());
		ps.setDouble(29, servicioDet.getPreciomanual());
		ps.setDouble(30, servicioDet.getPorcentajeiva());
		ps.setDouble(31, servicioDet.getMontoiva());
		ps.setInt(32, servicioDet.getEsFragil());
		ps.setDouble(33, servicioDet.getMontoCadete());
		ps.setString(34, servicioDet.getTipocadete());
		ps.setDouble(35, servicioDet.getPrecioFormula());
		ps.setString(36, servicioDet.getIdListaFormula());
		ps.setString(37, servicioDet.getIdClienteRemite());
		ps.setString(38, servicioDet.getNombreClienteRemite());
		ps.setString(39, servicioDet.getIdGrupo());
		ps.setInt(40, servicioDet.getPrincipalengrupo()==true?1:0);
		ps.setDouble(41, servicioDet.getMontoembalaje());
		ps.setString(42, servicioDet.getNroComprobante());
		ps.setInt(43,servicioDet.getMontoPorBulto());
		ps.setString(44, servicioDet.getIdServDet());
		
		registrosAfectados = ps.executeUpdate();
		
		retorno=registrosAfectados>0?true:false;
		
		Conex.close(ps);
		
		if(connTrans==null) {
			Conex.close(cnn);
		}
//		
		log.info("Se realizo la modificacion del servicio Detalle " + servicioDet.toString());
//		
		return retorno;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
//		//Defino un objeto cliente 
		ServicioDet servicioDet = new ServicioDet();
//		
//		//le casteo el objeto o de los parametros
		servicioDet = (ServicioDet) o;
		Boolean retorno = false;
//		
//		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
//		
		ps = cnn.prepareStatement(SQL_DELETE);
		ps.setString(1, servicioDet.getIdServDet());
////		revisarlineacodigoarriba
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
		log.info("Se realizo la baja del service " + servicioDet.toString());
		
		return retorno;
	}
	
	
	public boolean BorrarDatos(Servicio servicio, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		Boolean retorno = false;
//		
//		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
//		
		ps = cnn.prepareStatement(SQL_DELETE_BASE + " WHERE " + BY_IDSERVICIO);
		ps.setString(1, servicio.getIdServicio());
		//ps.setString(2,servicio.getUser().getEmpresa().getIdEmpresa());
////		revisarlineacodigoarriba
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
		log.info("Se realizo la baja del detalle del servicio " + servicio.toString());
		
		return retorno;
	}


	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		ServicioDet servicioDet = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		servicioDet=(ServicioDet)o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
		ps.setString(1, servicioDet.getIdServDet());
		rs=ps.executeQuery();
		
		while(rs.next()) {
			CargarDatos(servicioDet, rs, usuario, cnn);
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		return (Object) servicioDet;
	}
	


	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		List<ServicioDet> listaServicioDet = new ArrayList<ServicioDet>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ServicioDet servicioDet = null;
//		
		try {
//			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDEMPRESA);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			while(rs.next()) {
				servicioDet=new ServicioDet();
				CargarDatos(servicioDet,rs,usuario, cnn);
				listaServicioDet.add(servicioDet);
			}
		} catch(Exception e) {
			log.error("Error al generar la lista de servicios Detalle - " + e.getMessage() 
			+ e.getCause());
			listaServicioDet = null ;
//			
		}finally{
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
	

		
		return listaServicioDet;
	}

	
	/**
	 * Funcion que trae los datos del registro principal de un grupo
	 * @param idGrupo
	 * @param usuario
	 * @return
	 */
	public ServicioDet CargarClaseDePrincipalDeGrupo(String idGrupo, Usuario usuario){
		ServicioDet servicioDet = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_IDGRUPO + " AND " + BY_ESPRINCIPAL );
			ps.setString(1, idGrupo);
			rs=ps.executeQuery();
			
			while(rs.next()) {
				CargarDatos(servicioDet, rs, usuario, cnn);
			}
			
			
			
		} catch (SQLException e) {
			log.error("Error al intentar cargar la clase del detalle principal de un grupo");
			servicioDet = null;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
		}
		return servicioDet;
	}
	
	
	/**
	 * Funcion que retorno una lista de Detalles con los detalles que tienen un mismo idGrupo
	 * @param idGrupo - Id grupo utilizado para pasar presupuestos a todos juntos
	 * @param usuario
	 * @return
	 */
	public List<ServicioDet> ListarPorGrupo(String idGrupo, Usuario usuario){
		List<ServicioDet> detalles = new ArrayList<ServicioDet>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ServicioDet detalle = null;
		
		try {
			cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDGRUPO);
			ps.setString(1, idGrupo);
			rs = ps.executeQuery();
			log.info("Se ejecuta la carga del detalle del servicio por id grupo");
			
			while(rs.next()) {
				detalle = new ServicioDet();
	            CargarDatos(detalle, rs, usuario, cnn);
	            detalles.add(detalle);
			}
			
		} catch (SQLException e) {
			log.error("Error al generar la lista de detalles del servicio por id grupo - " + e.getMessage() + e.getCause());
		    detalles = null;
		} finally {
	        Conex.close(rs);
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
		
		}
		return detalles;
	}
	
	/**
	 * Funcion que retorna una lista de detalles por nro de comprobante
	 * @param nroComprobante
	 * @param usuario
	 * @return
	 */
	public List<ServicioDet> ListarPorComprobante(String nroComprobante, Usuario usuario){
		List<ServicioDet> detalles = new ArrayList<ServicioDet>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ServicioDet detalle = null;
		
		try {
			cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NROCOMPROBANTE + " AND " + BY_IDEMPRESA);
			ps.setString(1, nroComprobante);
			ps.setString(2, usuario.getEmpresa().getIdEmpresa());
			rs = ps.executeQuery();
			log.info("Se ejecuta la carga del detalle del servicio por comprobante");
			
			while(rs.next()) {
				detalle = new ServicioDet();
	            CargarDatos(detalle, rs, usuario, cnn);
	            detalles.add(detalle);
			}
			
		} catch (SQLException e) {
			log.error("Error al generar la lista de detalles del servicio por comprobante - " + e.getMessage() + e.getCause());
		    detalles = null;
		} finally {
	        Conex.close(rs);
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
		
		}
		return detalles;
	}
	
	/**
	 * Recupera una lista de objetos de servicio de servicio asociados con una ID de servicio específica.
	 * Este método obtiene los detalles de los servicios vinculados a la ID de servicio proporcionado
	 * y carga los datos relacionados para un usuario determinado.
	 *
	 * @param idservicio la identificación del servicio para el cual se deben recuperar los detalles
	 * @param usuario El usuario solicita los detalles del servicio, utilizados para el contexto y los permisos
	 * @return una lista de objetos de servicio de servicio que contienen detalles del servicio o nulo si se produce un error
	 */
	public List<ServicioDet>ListarPorIdServicio(String idServicio, Usuario usuario){
		List<ServicioDet> listaServicioDet = new ArrayList<>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ServicioDet servicioDet = null;

		try{
			cnn=this.connTrans!= null? connTrans: Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDSERVICIO + ORDER_BY_LINEA_DETALLE );
			ps.setString(1, idServicio);
			rs=ps.executeQuery();
			log.info("Se ejecuta la carga del detalle del servicio por id servicio");

			while(rs.next()) {
				servicioDet=new ServicioDet();
	            CargarDatos(servicioDet, rs, usuario, cnn);
	            listaServicioDet.add(servicioDet);
			}
		} catch (SQLException e) {
			log.error("Error al generar la lista de servicios Detalle por id servicio - " + e.getMessage() + e.getCause());
			listaServicioDet = null;


		}finally{
			Conex.close(rs);
			Conex.close(ps);
			if (connTrans == null) {
				Conex.close(cnn);
			}
		}

		return listaServicioDet;

	}
	public List<ServicioDet> ListarPorServicio(BeanServicio servicio, Usuario usuario) {
	    List<ServicioDet> listaServicioDet = new ArrayList<>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    ServicioDet servicioDet = null;

	    try {
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
	        ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDSERVICIO);
	        ps.setString(1, servicio.getIdServicio());
	        rs = ps.executeQuery();
	        log.info("Datos del ResultSet:");

	        while (rs.next()) {
	        	 servicioDet = new ServicioDet();
	            CargarDatos(servicioDet, rs, usuario, cnn);
	            listaServicioDet.add(servicioDet);
	        }
	        
	        log.info(listaServicioDet); // Mueve este log aquí para obtener los resultados completos

	    } catch (Exception e) {
	        log.error("Error al generar la lista de servicios Detalle por Servicio - " + e.getMessage() + e.getCause());
	        listaServicioDet = null;
	    } finally {
	        Conex.close(rs);
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
	    }
	    
	    return listaServicioDet;
	}
	
	public List<ServicioServicio.auxIdServDet> ListarUnicamenteIdServDet(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin, String idServicio) throws SQLException {
		 Connection cnn = null;
		 PreparedStatement ps = null;
		 ResultSet rs = null;
		 List<ServicioServicio.auxIdServDet> detAux = new ArrayList<ServicioServicio.auxIdServDet>();
		 ServicioServicio.auxIdServDet auxIdServDet = null;
		 
		 try {
		        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
		        ps = cnn.prepareStatement("SELECT " + Colecciones.servicioDet.ID + " FROM " + Colecciones.servicioDet.NOMBRE_TABLA + " WHERE " + BY_IDSERVICIO);
		        ps.setString(1, idServicio);
		        rs = ps.executeQuery();
		        log.info("Datos del ResultSet:");

		        while (rs.next()) {
		        	auxIdServDet = new ServicioServicio.auxIdServDet();
		        	auxIdServDet.setIdServDet(rs.getString(1));
		        	auxIdServDet.setExisteEnBase(false);
		        	
		            detAux.add(auxIdServDet);
		        }
		        
		    } catch (Exception e) {
		    	log.error("Error al generar el array auxiliar de idServDet - " + e.getMessage() + e.getCause());
		    	detAux = null;
		    	throw new SQLException("Error al generar el array auxiliar de comparacion de Servicio Detalle");
		        
		        
		    } finally {
		        Conex.close(rs);
		        Conex.close(ps);
		        if (connTrans == null) {
		            Conex.close(cnn);
		        }
		    }
		return detAux;
	}
	

	public boolean EsEditableElDetalleDelServicio (HttpServletRequest req, HttpServletResponse resp, String idServdet, Usuario usuarioLogin) throws SQLException {
		boolean retorno = false;
		 Connection cnn = null;
		 PreparedStatement ps = null;
		 ResultSet rs = null;
		 try {
			 cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
			 ps = cnn.prepareStatement("SELECT * FROM ( " + SQL_SERVDET_ESTADOS + " ) AS A WHERE A.idservdet LIKE ? ");
			 ps.setString(1, idServdet);
		     rs = ps.executeQuery();
		     
		     while(rs.next()) {
		    	 if(rs.getInt("R") > 0) {
		    		 
		    	 }else if(rs.getInt("C") > 0) {
		    		 
		    	 }else if(rs.getInt("D")>0) {
		    		 retorno = true;
		    	 }else if(rs.getInt("P")>0) {
		    		 retorno = true;
		    	 }
		     }
		 
		 
		 } catch(SQLException e) {
			 
		 }finally {
	        Conex.close(rs);
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
		 }
		return retorno;
	}
	
	public List<BeanDetalleServicioConEstado> ListarPorBultosEnDespacho(BeanServicio servicio, Usuario usuario) {
	    List<BeanDetalleServicioConEstado> listaServicioDet = new ArrayList<>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    //ServicioDet servicioDet = new ServicioDet();
	    BeanDetalleServicioConEstado servicioDet;
	    try {
	        //String idServ = listaServicioDet.get();  // Asegúrate de que BeanServicio tiene un método getIdServ()

	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
	        ps = cnn.prepareStatement(SQL_SERVDET_ESTADOS  + " WHERE "  + BY_IDSERVICIO);
	        ps.setString(1, servicio.getIdServicio());
	        rs = ps.executeQuery();
	        log.info("Datos del ResultSet:");
	        

	        while (rs.next()) {
	        	 servicioDet = new BeanDetalleServicioConEstado();
	        	 cargarDatosDetalleConEstado(servicioDet, rs, usuario, cnn);
	            listaServicioDet.add(servicioDet);
	        }
	        
	        log.info(listaServicioDet); // Mueve este log aquí para obtener los resultados completos

	    } catch (Exception e) {
	        log.error("Error al generar la lista de servicios Detalle por Servicio - " + e.getMessage() + e.getCause());
	        listaServicioDet = null;
	    } finally {
	        Conex.close(rs);
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
	    }
	    
	    return listaServicioDet;
	}
	
	public List<ServicioDet> ListarPorServicio (Servicio servicio, Usuario usuario ){
		List<ServicioDet> listaServicioDet = new ArrayList<ServicioDet>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ServicioDet servicioDet = null;
//		
		try {
//			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//			
			ps=cnn.prepareStatement(SQL_SERVDET_ESTADOS);
			ps.setString(1,servicio.getIdServicio());
			rs=ps.executeQuery();
			while(rs.next()) {
				servicioDet=new ServicioDet();
				CargarDatos(servicioDet,rs,usuario,cnn);
				listaServicioDet.add(servicioDet);
			}
		} catch(Exception e) {
			log.error("Error al generar la lista de servicios Detalle por Servicio - " + e.getMessage() 
			+ e.getCause());
			listaServicioDet = null ;
//			
		}finally{
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
	
//		
//		log.debug("Se genero la lista de choferes " + listaChoferes);
		
		return listaServicioDet;
	}


	/**
	 * Cuenta la cantidad de registros de ServicioDetalle asociados a un idServicio específico.
	 *
	 * @param idServicio El identificador del servicio para el cual se desean contar los detalles.
	 * @return La cantidad de registros de ServicioDetalle asociados al idServicio.
	 * @throws SQLException Si ocurre un error en la consulta SQL.
	 */
	public static int contar(String idServicio) throws SQLException {
		int cantidad = 0;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			cnn = Conex.getConnection(false);

			String sql = "SELECT COUNT("+ Colecciones.servicioDet.IDSERVICIO + ") as cantidad FROM " + Colecciones.servicioDet.NOMBRE_TABLA +
					" WHERE " + BY_IDSERVICIO;

			ps = cnn.prepareStatement(sql);
			ps.setString(1, idServicio);

			rs = ps.executeQuery();

			if (rs.next()) {
				cantidad = rs.getInt("cantidad");
			}

			return cantidad;
		} catch (SQLException e) {
			log.error("Error al contar los detalles de servicio para idServicio: " + idServicio, e);
			return -1;

		} finally {
			Conex.close(rs);
			Conex.close(ps);
			Conex.close(cnn);

		}
	}

	/**
	 * Obtiene el último número de lineaDetalle para un idServicio específico.
	 * Esto es útil para agregar un nuevo detalle a un servicio existente.
	 *
	 * @param idServicio El identificador del servicio para el cual se desea obtener el último lineaDetalle.
	 * @return El valor del último lineaDetalle o "0" si no hay registros para ese idServicio.
	 * @throws SQLException Si ocurre un error en la consulta SQL.
	 */
	public static String obtenerUltimoLineaDetallePorIdServicio(String idServicio) throws SQLException {
		String ultimoLineaDetalle = "0";
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			cnn=  Conex.getConnection(false);

			String sql = "SELECT MAX(" + Colecciones.servicioDet.LINEADETALLE + ") as ultimaLinea " +
					"FROM " + Colecciones.servicioDet.NOMBRE_TABLA +
					" WHERE " + BY_IDSERVICIO;

			ps = cnn.prepareStatement(sql);
			ps.setString(1, idServicio);

			rs = ps.executeQuery();

			if (rs.next() && rs.getString("ultimaLinea") != null) {
				ultimoLineaDetalle = rs.getString("ultimaLinea");
			}

			return ultimoLineaDetalle;
		} catch (SQLException e) {
			log.error("Error al obtener el último lineaDetalle para idServicio: " + idServicio, e);
			throw e;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			Conex.close(cnn);
		}
	}


	/**
	 * Busca un ServicioDet dentro de un ArrayList según su idGrupo
	 *
	 * @param listaServiciosDet ArrayList que contiene los objetos ServicioDet
	 * @param idGrupo El identificador de grupo a buscar
	 * @return El objeto ServicioDet encontrado o null si no existe
	 */
	public static ServicioDet buscarServicioDetPorIdGrupo(ArrayList<ServicioDet> listaServiciosDet, String idGrupo) {
		if (listaServiciosDet == null || idGrupo == null || idGrupo.isEmpty()) {
			return null;
		}

		// Iteramos sobre la lista actual (que podría haber crecido desde la última búsqueda)
		for (ServicioDet servicioDet : listaServiciosDet) {
			if (idGrupo.equals(servicioDet.getIdGrupo())) {
				return servicioDet;
			}
		}

		// No se encontró ningún ServicioDet con el idGrupo especificado
		return null;
	}



	private void CargarDatos(ServicioDet sd, ResultSet rs, Usuario usuario, Connection cnn) throws SQLException {
		Empresa emp = new Empresa();
		EmpresaDAO eD = new EmpresaDAO(cnn);
		
		emp.setIdEmpresa(rs.getString(Colecciones.servicioDet.IDEMPRESA));
		
		emp=eD.cargarClase(emp.getIdEmpresa(), Colecciones.Empresas.ID);
		
		sd.setIdServDet(rs.getString(Colecciones.servicioDet.ID));
		sd.setIdServicio(rs.getString(Colecciones.servicioDet.IDSERVICIO));;
		sd.setLineaDetalle(rs.getString(Colecciones.servicioDet.LINEADETALLE)); 
		sd.setCantidad(rs.getDouble(Colecciones.servicioDet.CANTIDAD));
		sd.setReferencia(rs.getString(Colecciones.servicioDet.REFERENCIA));
		sd.setDescripcionenvio(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
		sd.setValorDeclarado(rs.getDouble(Colecciones.servicioDet.VALORDECLARADO)); 
		sd.setPeso(rs.getDouble(Colecciones.servicioDet.PESO));
		sd.setLargo(rs.getDouble(Colecciones.servicioDet.LARGO));
		sd.setAncho(rs.getDouble(Colecciones.servicioDet.ANCHO));
		sd.setAlto(rs.getDouble(Colecciones.servicioDet.ALTO));
		sd.setVolumen(rs.getDouble(Colecciones.servicioDet.VOLUMEN));
		sd.setIdListaPrecio(rs.getString(Colecciones.servicioDet.IDLISTAPRECIO));
		sd.setPrecioEnvio(rs.getDouble(Colecciones.servicioDet.PRECIOENVIO));
		sd.setPorcentajeSeguro(rs.getDouble(Colecciones.servicioDet.PORCENTAJESEGURO));
		sd.setMontoSeguro(rs.getDouble(Colecciones.servicioDet.MONTOSEGURO));;
		sd.setPorcentajeDto(rs.getDouble(Colecciones.servicioDet.PORCENTAJEDTO));
		sd.setMontoDescuento(rs.getDouble(Colecciones.servicioDet.MONTODESCUENTO));
		sd.setMontoTotal(rs.getDouble(Colecciones.servicioDet.MONTOTOTAL));
		sd.setSeDespacho(rs.getBoolean(Colecciones.servicioDet.SEDESPACHO));
		sd.setSeCobro(rs.getBoolean(Colecciones.servicioDet.SECOBRO)); 
		sd.setEmpresa(emp);
		sd.setIdListaPeso(rs.getString(Colecciones.servicioDet.ID_LISTA_POR_PESO));
		sd.setIdListaVol(rs.getString(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN));
		sd.setIdListaValor(rs.getString(Colecciones.servicioDet.ID_LISTA_POR_VALOR));
		sd.setPrecioPeso(rs.getDouble(Colecciones.servicioDet.PRECIO_POR_PESO));
		sd.setPrecioVol(rs.getDouble(Colecciones.servicioDet.PRECIO_POR_VOLUMEN));
		sd.setPrecioValor(rs.getDouble(Colecciones.servicioDet.PRECIO_POR_VALOR));
		sd.setCantbultos(rs.getInt(Colecciones.servicioDet.CANTIDAD_BULTOS));
		sd.setMontoiva(rs.getDouble(Colecciones.servicioDet.MONTOIVA));
		sd.setPorcentajeiva(rs.getDouble(Colecciones.servicioDet.PORCENTAJEIVA));
		sd.setPreciomanual(rs.getDouble(Colecciones.servicioDet.MONTOMANUAL));
		sd.setEsFragil(rs.getInt(Colecciones.servicioDet.ES_FRAGIL));
		sd.setMontoCadete(rs.getDouble(Colecciones.servicioDet.MONTO_CADETERIA));
		sd.setTipocadete(rs.getString(Colecciones.servicioDet.TIPO_CADETERIA));
		sd.setPrecioFormula(rs.getDouble(Colecciones.servicioDet.PRECIO_POR_FORMULA));
		sd.setIdListaFormula(rs.getString(Colecciones.servicioDet.ID_LISTA_POR_FORMULA));
		sd.setIdClienteRemite(rs.getString(Colecciones.servicioDet.ID_ORIGEN));
		sd.setNombreClienteRemite(rs.getString(Colecciones.servicioDet.ORIGEN));
		sd.setIdGrupo(rs.getString(Colecciones.servicioDet.ID_GRUPO));
		sd.setPrincipalengrupo(rs.getInt(Colecciones.servicioDet.ES_PRINCIPAL)==1?true:false);
		sd.setMontoembalaje(rs.getDouble(Colecciones.servicioDet.MONTOEMBALAJE));
		sd.setNroComprobante(rs.getString(Colecciones.servicioDet.NRO_COMPROBANTE));
		sd.setMontoPorBulto(rs.getInt(Colecciones.servicioDet.MONTO_POR_BULTO));
	}
///pruebo si sube este archivo
	
	
	
	@SuppressWarnings("unused")
	private void cargarDatosDetalleConEstado (BeanDetalleServicioConEstado servicios, ResultSet rs, Usuario usuario, Connection cnn) throws SQLException {
		
		CargarDatos(servicios,rs,usuario, cnn);
		
		servicios.setPendientes(rs.getInt("P"));
		servicios.setDespachandose(rs.getInt("D"));
		servicios.setEncamino(rs.getInt("C"));
		servicios.setRealizados(rs.getInt("R"));
		
	}
	
	
	
	public static class BeanDetalleServicioConEstado extends ServicioDet {
		
		private int pendientes = 0;
		private int despachandose = 0;
		private int encamino = 0;
		private int realizados = 0;
		
		
		public BeanDetalleServicioConEstado() {
			super();
		}

		public BeanDetalleServicioConEstado(int pendientes, int despachandose, int encamino, int realizados) {
			super();
			this.pendientes = pendientes;
			this.despachandose = despachandose;
			this.encamino = encamino;
			this.realizados = realizados;
		}

		public int getPendientes() {
			return pendientes;
		}

		public void setPendientes(int pendientes) {
			this.pendientes = pendientes;
		}

		public int getDespachandose() {
			return despachandose;
		}

		public void setDespachandose(int despachandose) {
			this.despachandose = despachandose;
		}

		public int getEncamino() {
			return encamino;
		}

		public void setEncamino(int encamino) {
			this.encamino = encamino;
		}

		public int getRealizados() {
			return realizados;
		}

		public void setRealizados(int realizados) {
			this.realizados = realizados;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = super.hashCode();
			result = prime * result + Objects.hash(despachandose, encamino, pendientes, realizados);
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (!super.equals(obj))
				return false;
			if (getClass() != obj.getClass())
				return false;
			BeanDetalleServicioConEstado other = (BeanDetalleServicioConEstado) obj;
			return despachandose == other.despachandose && encamino == other.encamino && pendientes == other.pendientes
					&& realizados == other.realizados;
		}

		@Override
		public String toString() {
			return "BeanDetalleServicioConEstado [pendientes=" + pendientes + ", despachandose=" + despachandose
					+ ", encamino=" + encamino + ", realizados=" + realizados + "]";
		}
		
		
		
	}



	
	
	
	
}
