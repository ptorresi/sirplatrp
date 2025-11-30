package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.mysql.cj.protocol.Resultset;

import colecciones.Colecciones;
import entities.Bulto;
import entities.Servicio;
import entities.Usuario;
import entities.beans.BeanBultosDespacho;
import entities.beans.BeanBultosEstado;
import entities.beans.BeanBultosRecepcion;
import entities.beans.BeanBultosServicio;
import entities.beans.BeanConsultaBultos;
import tools.Tools;

public class BultoDAO extends FuncionesConex implements Serializable {
	
	/**
	 * 
	 */
	
	private static final Logger log = Logger.getLogger(BultoDAO.class);
	
	
	private static final long serialVersionUID = 1L;
		//Conexion Transaccional
		private Connection connTrans;
		
		public BultoDAO() {
			
		}

		public Connection getConnTrans() {
			return connTrans;
		}

		public void setConnTrans(Connection connTrans) {
			this.connTrans = connTrans;
		}

		public BultoDAO(Connection connTrans) {
			this.connTrans = connTrans;
		}
		
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.bultos.NOMBRE_TABLA;
	private static final String SQL_BASE_CONJOIN = "SELECT b.*, s.descripcionenvio, svc.nombreclientedestino, svc.apellidoclientedestino, svc.sefracciona, svc.domicilioclientedestino " +
		    "FROM " + Colecciones.bultos.NOMBRE_TABLA + " b " +
		    "JOIN " + Colecciones.servicioDet.NOMBRE_TABLA + " s ON b." + Colecciones.bultos.ID_SERVDET + " = s." + Colecciones.servicioDet.ID + " " +
		    "JOIN " + Colecciones.servicio.NOMBRE_TABLA + " svc ON b." + Colecciones.bultos.ID_SERVICIO + " = svc." + Colecciones.servicio.ID + " " +
		    "WHERE b." + Colecciones.bultos.ID_SERVICIO + " = ? " +
		    "AND b." + Colecciones.bultos.ESTADO + " = ?";
	
	private static final String SQL_BASE_CONJOINR = "SELECT b.*, s.descripcionenvio, svc.nombreclientedestino, svc.apellidoclientedestino, svc.sefracciona, svc.domicilioclientedestino " +
		    "FROM " + Colecciones.bultos.NOMBRE_TABLA + " b " +
		    "JOIN " + Colecciones.servicioDet.NOMBRE_TABLA + " s ON b." + Colecciones.bultos.ID_SERVDET + " = s." + Colecciones.servicioDet.ID + " " +
		    "JOIN " + Colecciones.servicio.NOMBRE_TABLA + " svc ON b." + Colecciones.bultos.ID_SERVICIO + " = svc." + Colecciones.servicio.ID + " " +
		    "WHERE b." + Colecciones.bultos.ID_SERVICIO + " = ? " +
		    "AND b." + Colecciones.bultos.ESTADO + " = 'R'";
	
	private static final String SQL_BASE_CONJOINC = "SELECT b.*, s.descripcionenvio, svc.nombreclientedestino, svc.apellidoclientedestino, svc.sefracciona, svc.domicilioclientedestino " +
		    "FROM " + Colecciones.bultos.NOMBRE_TABLA + " b " +
		    "JOIN " + Colecciones.servicioDet.NOMBRE_TABLA + " s ON b." + Colecciones.bultos.ID_SERVDET + " = s." + Colecciones.servicioDet.ID + " " +
		    "JOIN " + Colecciones.servicio.NOMBRE_TABLA + " svc ON b." + Colecciones.bultos.ID_SERVICIO + " = svc." + Colecciones.servicio.ID + " " +
		    "WHERE b." + Colecciones.bultos.ID_SERVICIO + " = ? " +
		    "AND b." + Colecciones.bultos.ESTADO + " = 'C'";



	private static final String SQL_COUNT = "SELECT COUNT(" + Colecciones.bultos.ID + ") as cantidad FROM " + Colecciones.bultos.NOMBRE_TABLA;
	
	private static final String SQL_INSERT = "INSERT INTO " + Colecciones.bultos.NOMBRE_TABLA + " ( " 
			+ Colecciones.bultos.ID + " , "
			+ Colecciones.bultos.ID_EMPRESA + " , "
			+ Colecciones.bultos.ID_ORDEN_CARGA + " , "
			+ Colecciones.bultos.ID_ORDEN_CARGA_DET + " , "
			+ Colecciones.bultos.ID_SERVDET + " , "
			+ Colecciones.bultos.ID_SERVICIO + " , "
			+ Colecciones.bultos.ID_UBICACION + " , "
			+ Colecciones.bultos.NRO_COMPROBANTE + " , "
			+ Colecciones.bultos.ESTADO + " , "
			+ Colecciones.bultos.VALOR_DECLARADO + " , "
			+ Colecciones.bultos.PESO + " , "
			+ Colecciones.bultos.VOLUMEN + " , "
			+ Colecciones.bultos.PRECIO_ENVIO + " , "
			+ Colecciones.bultos.MONTO_SEGURO
			+ " ) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )";
	
	private static final String SQL_ENVIAR = "UPDATE " + Colecciones.bultos.NOMBRE_TABLA + " SET "
			 + Colecciones.bultos.ID_ORDEN_CARGA + " = ?, "
		     + Colecciones.bultos.ID_ORDEN_CARGA_DET + " = ? "
		     + " WHERE " + Colecciones.bultos.ID + " = ?";
	
	private static final String SQL_CAMBIAR_ESTADO = "UPDATE " + Colecciones.bultos.NOMBRE_TABLA + " SET "
			+ Colecciones.bultos.ESTADO + " = ? "
			+ " WHERE " + Colecciones.bultos.ID + " = ?";
	
	private static final String SQL_UPDATE = "UPDATE " + Colecciones.bultos.NOMBRE_TABLA + " SET "
	        + Colecciones.bultos.ID_EMPRESA + " = ?, "
	        + Colecciones.bultos.ID_ORDEN_CARGA + " = ?, "
	        + Colecciones.bultos.ID_ORDEN_CARGA_DET + " = ?, "
	        + Colecciones.bultos.ID_SERVDET + " = ?, "
	        + Colecciones.bultos.ID_SERVICIO + " = ?, "
	        + Colecciones.bultos.ID_UBICACION + " = ?, "
	        + Colecciones.bultos.NRO_COMPROBANTE + " = ?, "
	        + Colecciones.bultos.ESTADO + " = ?, "
			+ Colecciones.bultos.VALOR_DECLARADO + " = ?, "
			+ Colecciones.bultos.PESO + " = ?, "
			+ Colecciones.bultos.VOLUMEN + " = ?, "
			+ Colecciones.bultos.PRECIO_ENVIO + " = ?, "
			+ Colecciones.bultos.MONTO_SEGURO + " = ? "
			+ " WHERE " + Colecciones.bultos.ID + " = ?";

	private static final String SQL_BULTOS_DESPACHADOS = "SELECT "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_UBICACION + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.VALOR_DECLARADO + " as VALOR_DECLARADO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PESO + " as PESO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PRECIO_ENVIO + " as PRECIO_ENVIO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CANTIDAD + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VALOR_DECLARADO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SERVICIO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SEGURO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.PESO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VOLUMEN + ", "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + ", "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.FECHA_SERVICIO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.APELLIDOCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.DOMICILIOCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDUBICACIONDESTINO
			+ " FROM " + Colecciones.bultos.NOMBRE_TABLA
			+ " INNER JOIN " + Colecciones.OrdenCargaDet.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET 
			+ " = " + Colecciones.OrdenCargaDet.NOMBRE_TABLA +"."+ Colecciones.OrdenCargaDet.ID
			+ " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET
			+ " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			+ " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA 
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA +"." + Colecciones.bultos.ID_SERVICIO
			+ " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
			+ " WHERE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " = ? "
			+ " AND " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " = ? ";
	
	private static final String SQL_BULTOS_DESPACHADOS_CON_RECEPCION = "SELECT "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_UBICACION + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.VALOR_DECLARADO + " as VALOR_DECLARADO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PESO + " as PESO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PRECIO_ENVIO + " as PRECIO_ENVIO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CANTIDAD + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VALOR_DECLARADO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SERVICIO + " as montototal, "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SEGURO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.PESO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VOLUMEN + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.FECHA_RECEPCION + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.FECHA_DESPACHO + ", "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + ", "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.FECHA_SERVICIO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.APELLIDOCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.DOMICILIOCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDUBICACIONDESTINO
			+ " FROM " + Colecciones.bultos.NOMBRE_TABLA
			+ " INNER JOIN " + Colecciones.OrdenCargaDet.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET 
			+ " = " + Colecciones.OrdenCargaDet.NOMBRE_TABLA +"."+ Colecciones.OrdenCargaDet.ID
			+ " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET
			+ " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			+ " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA 
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA +"." + Colecciones.bultos.ID_SERVICIO
			+ " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
			+ " WHERE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " = ? "
			+ " AND " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " = ? ";
	
	//Reemplazo del select anterior para mostrar el barrio en la lista de entrega
	
	private static final String SQL_BULTOS_ENTREGA = "	SELECT "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_UBICACION + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.VALOR_DECLARADO + "as VALOR_DECLARADO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PESO + "as PESO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + "as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PRECIO_ENVIO + "as PRECIO_ENVIO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + "as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CANTIDAD + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VALOR_DECLARADO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SERVICIO + " as montototal, "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SEGURO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.PESO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VOLUMEN + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.FECHA_RECEPCION + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO + ", "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.FECHA_DESPACHO + ", "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + ", "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.FECHA_SERVICIO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.APELLIDOCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.DOMICILIOCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA + ", "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDUBICACIONDESTINO + ", "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.NOMBRE + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.TELEFONO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.EMAIL + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.APELLIDO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.CALLE + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.NUMERO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.PISO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.DEPARTAMENTO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.CODIGO_POSTAL + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.LOCALIDAD + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.BARRIO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.PROVINCIA
			+ " FROM " + Colecciones.bultos.NOMBRE_TABLA
			+ " INNER JOIN " + Colecciones.OrdenCargaDet.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET 
			+ " = " + Colecciones.OrdenCargaDet.NOMBRE_TABLA +"."+ Colecciones.OrdenCargaDet.ID
			+ " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET
			+ " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			+ " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA 
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA +"." + Colecciones.bultos.ID_SERVICIO
			+ " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
			+ " INNER JOIN " + Colecciones.Clientes.NOMBRE_TABLA
			+ " ON " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO 
			+ " = " + Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.ID
			+ " WHERE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION + " <> '' " 
			+ " AND " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " = ? "
			+ " AND " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.SE_ENTREGO + " = 0 " ;
	
	
	//nueva funcion
	private static final String SQL_BULTOS_ESTADO = 
		    "SELECT "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + ", "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + ", "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + ", "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET + ", "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + ", "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_UBICACION + ", "
		    + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.VALOR_DECLARADO + " as VALOR_DECLARADO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PESO + " as PESO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PRECIO_ENVIO + " as PRECIO_ENVIO_EN_BULTO" + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO" + ", "
		    + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + ", "
   		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.SE_ENTREGO + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CANTIDAD + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VALOR_DECLARADO + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SERVICIO + " as montototal, "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SEGURO + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.PESO + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VOLUMEN + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.FECHA_RECEPCION + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO + ", "
		    + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.FECHA_DESPACHO + ", "
		    + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + ", "
		    + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.FECHA_SERVICIO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.APELLIDOCLIENTEDESTINO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.DOMICILIOCLIENTEDESTINO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA + ", "
		    + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDUBICACIONDESTINO
		    + " FROM " + Colecciones.bultos.NOMBRE_TABLA
		    + " INNER JOIN " + Colecciones.OrdenCarga.NOMBRE_TABLA
		    + " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA
		    + " = " + Colecciones.OrdenCarga.NOMBRE_TABLA +"."+ Colecciones.OrdenCarga.ID_ORDENCARGA		    
		    + " INNER JOIN " + Colecciones.OrdenCargaDet.NOMBRE_TABLA
		    + " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET 
		    + " = " + Colecciones.OrdenCargaDet.NOMBRE_TABLA +"."+ Colecciones.OrdenCargaDet.ID
		    + " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA
		    + " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET
		    + " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
		    + " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA 
		    + " ON " + Colecciones.bultos.NOMBRE_TABLA +"." + Colecciones.bultos.ID_SERVICIO
		    + " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
		    + " WHERE " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION + " <> '' "
		    + " AND " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " = ? "
		    + " AND " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.SE_ENTREGO + " = 0 ";
	//flitarr entregados tmb

	
	private static final String SQL_CONSULTA_BASE_ESTADOS = "Select "
			   + Colecciones.bultos.NOMBRE_TABLA + ".* ,"
			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + ", " 
			   			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.NRO_BIEN + ", " 
			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.FECHA_APERTURA + ", "
			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.NOMBRE_CHOFER + ", "
			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.PATENTE + ", "
			   			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.PATENTE_SEMI + ", "
			   + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.ESTADO + " , "
			   + Colecciones.OrdenCargaDet.NOMBRE_TABLA + ".* ,"
			   + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + ", "
			   			   + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.CANTIDAD + ", "
			   			   			   			   + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.VOLUMEN + ", "
			   			   			   			   			   			   + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.PESO + ", "

			   + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + ", "
			   + Colecciones.servicio.NOMBRE_TABLA + ".* "
			   + "FROM " + Colecciones.bultos.NOMBRE_TABLA 
			   + " LEFT JOIN " + Colecciones.OrdenCarga.NOMBRE_TABLA 
			   + " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA
			   + " = " + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.ID_ORDENCARGA 
			   + " LEFT JOIN " + Colecciones.OrdenCargaDet.NOMBRE_TABLA
			   + " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET
			   + " = " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID
			   + " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA
			   +  " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET
			   + " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			   + " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA
			   + " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO
			   + " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
			   + " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " like ? ";
			   
			
	
	private static final String SQL_BULTOS_ENVIADOS ="SELECT " + Colecciones.bultos.NOMBRE_TABLA + "." +Colecciones.bultos.ID + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.CANTIDAD + " , " 
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." +Colecciones.servicioDet.DESCRIPCIONENVIO + " , " 
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.PESO + " , " 
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.VOLUMEN + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." +  Colecciones.servicio.NROSERVICIO + " , " 
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.FECHA_SERVICIO + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." +  Colecciones.servicio.SEFRACCIONA + " , " 
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.APELLIDOCLIENTEDESTINO + " , " 
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.DOMICILIOCLIENTEDESTINO + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.VALORDECLARADO + " , " 
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicio.MONTO_TOTAL + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.MONTOSEGURO  + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + " , "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.VALOR_DECLARADO + " as VALOR_DECLARADO_EN_BULTO , "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PESO + " as PESO_EN_BULTO , "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.MONTO_SEGURO + " as MONTO_SEGURO_EN_BULTO , "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.PRECIO_ENVIO + " as PRECIO_ENVIO_EN_BULTO , "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.VOLUMEN + " as VOLUMEN_EN_BULTO  "
			+ " FROM " + Colecciones.bultos.NOMBRE_TABLA + " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA 
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			+ " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
			+ " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " like ? "
			+ " AND " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + " = ? "
			+ " AND " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA + " = ? "
			+ " AND ( " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " is null OR " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " = '' ) ";
	
	private static final String BY_ID_BULTO = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + " = ?";
	private static final String BY_ID_SERV = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID + " = ?";
	private static final String BY_BULTOS_ID_SERV = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + " = ?";
	private static final String BY_ID_SERVDET = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " = ?";
	private static final String BY_SIN_DESPACHO = " ( " +  Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " is null OR " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " = '' )" ;
	private static final String BY_DESTINO_UBICACION = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDUBICACIONDESTINO + " = ?";
	private static final String BY_NO_ENTREGADOS = Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE + " = '' ";		
	private static final String BY_ID_ORDEN_CARGA = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " = ? ";
	private static final String BY_ID_EMPRESA = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " = ? ";
	private static final String BY_COD_SERVICIO = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + " = ? ";
	private static final String BY_COD_DESPACHO = Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " = ? ";
	private static final String BY_ID_BULTO_ESTADO =Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + " LIKE ?";
	private static final String BY_COD_SERVICIO_ESTADO = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + " LIKE ? ";
	private static final String BY_COD_DESPACHO_ESTADO = Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " LIKE ? ";
	private static final String BY_NRO_COMPROBANTE = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.NRO_COMPROBANTE + " LIKE ? ";
	private static final String BY_ESTADO_DESPACHO = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ESTADO + " LIKE ? ";
	
	
	@Override
	public Boolean AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		Bulto bulto = new Bulto();

		bulto = (Bulto) o;
		Boolean retorno = false;

		try {
			cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

			ps = cnn.prepareStatement(SQL_INSERT);


			ps.setString(1, bulto.getIdbultos());
			ps.setString(2, bulto.getIdempresa());
			ps.setString(3, bulto.getIdordencarga());
			ps.setString(4, bulto.getIdordencargadet());
			ps.setString(5, bulto.getIdservdet());
			ps.setString(6, bulto.getIdservicio());
			ps.setString(7, bulto.getIdubicacion());
			ps.setString(8, bulto.getNrocomprobante());
			ps.setString(9, bulto.getEstadodespacho());
			ps.setDouble(10, bulto.getValordeclarado());
			ps.setDouble(11, bulto.getPeso());
			ps.setDouble(12, bulto.getVolumen());
			ps.setDouble(13, bulto.getPrecioenvio());
			ps.setDouble(14, bulto.getMontoseguro());


			registrosAfectados = ps.executeUpdate();

			if (registrosAfectados > 0) {
				retorno = true;
			}

			return retorno;

		} catch (SQLException e) {
			log.error("***ERROR*** Error al agregar bultos: " + e.getMessage());
			throw new SQLException("Error al agregar nuevos bultos" + e.getMessage() + " - " + e.getCause());

		}finally{
			Conex.close(ps);
			if (connTrans == null) {
				Conex.close(cnn);
			}
		}

	}

        /**
	 * FUNCION QUE SE UTILIZA PARA ENTREGAR BULTOS
	 * @param IdBulto Es el bulto que se va a entregar
	 * @param idDespacho Es el id de la cabecera del despacho relacionado al bulto
	 * @param idDespachoDet es el id del detalle del despacho vinculado al bulto
	 * @return un booleano si se realizo la modificacion.
	 */
	
	public boolean ModificarDatos(String IdBulto, String idDespacho, String idDespachoDet) {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		
		try {
			cnn	=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_ENVIAR);
			
			ps.setString(1, idDespacho);
			ps.setString(2, idDespachoDet);
			ps.setString(3, IdBulto);
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno=true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("----ERROR AL MODIFICAR LOS DATOS DEL BULTO---" + e.getMessage() + " - " + e.getCause());

		} finally{
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
		}
		
		return retorno;
	}

	/**
	 * Modifica el estado de servicio de un paquete específico identificado por su ID.
	 *
//	 * @param idbulto: El identificador del paquete cuyo estado de servicio debe actualizarse
//	 * @param estado: El nuevo estado de servicio se establecerá para el paquete
	 * @return true Si los datos se actualizaron correctamente, falso de lo contrario
	 */
	public boolean ModificarDatos(String idBulto, Colecciones.ESTADO_SERVICIO estado) {
		boolean retorno = false;
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		
		try {
			cnn	=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_CAMBIAR_ESTADO);
			
			ps.setString(1, estado.getLetra());
			ps.setString(2, idBulto);
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno=true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally{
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
		Bulto bulto = new Bulto();
		
		bulto = (Bulto) o;
		Boolean retorno = false;
		
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_UPDATE);
		
		ps.setString(1, bulto.getIdempresa());
		ps.setString(2, bulto.getIdordencarga());
		ps.setString(3, bulto.getIdordencargadet());
		ps.setString(4, bulto.getIdservdet());
		ps.setString(5, bulto.getIdservicio());
		ps.setString(6, bulto.getIdubicacion());
		ps.setString(7, bulto.getNrocomprobante());
		ps.setString(8, bulto.getEstadodespacho());
		ps.setDouble(9,bulto.getValordeclarado());
		ps.setDouble(10,bulto.getPeso());
		ps.setDouble(11,bulto.getVolumen());
		ps.setDouble(12,bulto.getPrecioenvio());
		ps.setDouble(13,bulto.getMontoseguro());
		ps.setString(14, bulto.getIdbultos());
		registrosAfectados = ps.executeUpdate();
		
		if(registrosAfectados>0) {
			retorno = true;
		}
		
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		return retorno;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		
			Bulto bulto = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			bulto=(Bulto)o;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID_BULTO );
			ps.setString(1, bulto.getIdbultos());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				CargarDatos(bulto, rs, usuario);
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			return (Object) bulto;
		}

	public List<Bulto> CargarBultosPorIdServicio(String idServicio, Usuario usuario) throws SQLException {
        List<Bulto> listaBultos = new ArrayList<>();
        Connection cnn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // Obtenemos la conexión
            cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

            ps = cnn.prepareStatement(SQL_BASE + " WHERE " + Colecciones.bultos.ID_SERVICIO + " = ? AND " + Colecciones.bultos.ESTADO + " = 'P'");
            ps.setString(1, idServicio);

            rs = ps.executeQuery();

            while (rs.next()) {
                Bulto bulto = new Bulto();
                CargarDatos(bulto, rs, usuario);
                listaBultos.add(bulto);
            }

        } finally {
            // Cerramos los recursos
            if (rs != null) Conex.close(rs);
            if (ps != null) Conex.close(ps);
            if (cnn != null && connTrans == null) Conex.close(cnn); 
        }

        return listaBultos;
    }
	public List<BeanBultosServicio> CargarBultosPorIdServicioCabecera(String idServicio, Usuario usuario, String parametro) throws SQLException {
	    List<BeanBultosServicio> listaBultos = new ArrayList<>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        // Obtenemos la conexión
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

	        // Verificamos que la conexión no sea nula
	        if (cnn == null || cnn.isClosed()) {
	            log.error("La conexión a la base de datos no pudo ser establecida o está cerrada.");
	            throw new SQLException("Conexión a la base de datos no disponible.");
	        }

	        log.debug("Conexión establecida correctamente.");

	        // Preparamos la consulta SQL
	        ps = cnn.prepareStatement(SQL_BASE_CONJOIN);
	        ps.setString(1, idServicio);
	        ps.setString(2, parametro);

	        log.debug("Consulta preparada: " + ps.toString());

	        // Ejecutamos la consulta
	        rs = ps.executeQuery();

	        log.debug("Consulta ejecutada con éxito.");

	        // Iteramos sobre los resultados
	        while (rs.next()) {
	            BeanBultosServicio bulto = new BeanBultosServicio();
	            
	            // Cargar datos en el BeanBultosServicio desde el ResultSet
	            CargarBultosServicio(bulto, rs, usuario);

	            // Agregamos el bulto a la lista
	            listaBultos.add(bulto);
	            log.debug("Bulto añadido a la lista: " + bulto);
	        }

	        // Si la lista está vacía, se puede loguear que no se encontraron resultados
	        if (listaBultos.isEmpty()) {
	            log.warn("No se encontraron bultos para el idServicio: " + idServicio + " y parámetro: " + parametro);
	        }

	    } catch (SQLException e) {
	        log.error("Error al cargar bultos por id de servicio: " + e.getMessage(), e);
	        throw e;  // Propaga la excepción de SQL
	    } catch (Exception e) {
	        log.error("Error inesperado al cargar bultos: " + e.getMessage(), e);
	        throw new SQLException("Error inesperado al cargar bultos", e);  // Envuelve la excepción en SQLException
	    } finally {
	        // Cerrar recursos de manera segura
	        if (rs != null) {
	            Conex.close(rs);
	        }

	        if (ps != null) {
	            Conex.close(ps);
	        }

	        // Cerramos la conexión solo si no se está usando una transacción externa
	        if (cnn != null && connTrans == null) {
	            Conex.close(cnn);
	        }
	    }

	    return listaBultos;
	}



	public List<BeanBultosServicio> CargarBultosPorIdServicioCabeceraC(String idServicio, Usuario usuario) throws SQLException {
	    List<BeanBultosServicio> listaBultos = new ArrayList<BeanBultosServicio>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        // Obtenemos la conexión
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

	        // Consulta SQL
	        ps = cnn.prepareStatement(SQL_BASE_CONJOINC);
	        ps.setString(1, idServicio);
	        
	        rs = ps.executeQuery();

	        while (rs.next()) {
	            // Inicializa el objeto BeanBultosServicio en cada iteración
	            BeanBultosServicio bulto = new BeanBultosServicio();
	            
	            // Llena el objeto bulto con los datos del ResultSet
	            CargarBultosServicio(bulto, rs, usuario);
	            
	            // Agrega el objeto bulto a la lista
	            listaBultos.add(bulto);
	        }

	    } finally {
	        // Cerramos los recursos
	        if (rs != null) Conex.close(rs);
	        if (ps != null) Conex.close(ps);
	        if (cnn != null && connTrans == null) Conex.close(cnn); 
	    }

	    return listaBultos;
	}


	public List<BeanBultosServicio> CargarBultosPorIdServicioCabeceraR(String idServicio, Usuario usuario) throws SQLException {
	    List<BeanBultosServicio> listaBultos = new ArrayList<BeanBultosServicio>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        // Obtenemos la conexión
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

	        // Consulta SQL
	        ps = cnn.prepareStatement(SQL_BASE_CONJOINR);
	        ps.setString(1, idServicio);
	        
	        rs = ps.executeQuery();

	        while (rs.next()) {
	            // Inicializa el objeto BeanBultosServicio en cada iteración
	            BeanBultosServicio bulto = new BeanBultosServicio();
	            
	            // Llena el objeto bulto con los datos del ResultSet
	            CargarBultosServicio(bulto, rs, usuario);
	            
	            // Agrega el objeto bulto a la lista
	            listaBultos.add(bulto);
	        }

	    } finally {
	        // Cerramos los recursos
	        if (rs != null) Conex.close(rs);
	        if (ps != null) Conex.close(ps);
	        if (cnn != null && connTrans == null) Conex.close(cnn); 
	    }

	    return listaBultos;
	}

	public boolean BorrarBultosPorIdServDet(String idServDet, Usuario usuario) throws SQLException {
        Connection cnn = null;
        PreparedStatement ps = null;
        Boolean retorno = false;
        Integer registrosAfectados;

        try {
            cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

            String query = "DELETE FROM " + Colecciones.bultos.NOMBRE_TABLA + " WHERE " + Colecciones.bultos.ID_SERVDET + " = ?";
            ps = cnn.prepareStatement(query);
            ps.setString(1, idServDet);

            registrosAfectados= ps.executeUpdate();

            retorno = registrosAfectados>0?true:false;
            
           
        } catch (SQLException e) {
            log.error("Error al borrar bultos por ID de detalle de servicio: " + e.getMessage());
            throw e;
        } finally {
        	
            Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }}
        
        return retorno;
        
        }
	
	
	public boolean BorrarBultosPorIdServicio(String idServicio, Usuario usuario) throws SQLException {
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    Boolean retorno = false;
	    Integer registrosAfectados;

	    try {
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

	        String query = "DELETE FROM " + Colecciones.bultos.NOMBRE_TABLA + " WHERE " + Colecciones.bultos.ID_SERVICIO + " = ? AND " + Colecciones.bultos.ID_EMPRESA + " = ? "  ;
	        ps = cnn.prepareStatement(query);
	        ps.setString(1, idServicio);
	        ps.setString(2, usuario.getEmpresa().getIdEmpresa());

	        registrosAfectados = ps.executeUpdate();

	        retorno = (registrosAfectados > 0? true : false);

	    } catch (SQLException e) {
	        log.error("Error al borrar bultos por ID de servicio: " + e.getMessage());
	        throw e;
	    } finally {
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
	    }

	    return retorno;
	}


	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		return null;
	}
	
	
	/**
	 * FUNCION QUE RETORNA UN ARRAY DE BULTOS POR ID_DESPACHO
	 * @param idEnvio
	 * @param usuarioLogin
	 * @return
	 * @throws SQLException
	 */
	public List<?> Listar(String idEnvio, Usuario usuarioLogin) throws SQLException{
		List<Bulto> bultos=new ArrayList<Bulto>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Bulto bulto = null;

		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
			ps= cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID_ORDEN_CARGA + " AND " + BY_ID_EMPRESA);
		
			ps.setString(1, idEnvio);
			ps.setString(2, usuarioLogin.getEmpresa().getIdEmpresa());
			
			rs=ps.executeQuery();
			while(rs.next()) {
				bulto=new Bulto();
				
				bulto.setIdbultos(rs.getString(Colecciones.bultos.ID));
				bulto.setIdempresa(rs.getString(Colecciones.bultos.ID_EMPRESA));
				bulto.setIdordencarga(rs.getString(Colecciones.bultos.ID_ORDEN_CARGA));
				bulto.setIdordencargadet(rs.getString(Colecciones.bultos.ID_ORDEN_CARGA_DET));
				bulto.setIdservdet(rs.getString(Colecciones.bultos.ID_SERVDET));
				bulto.setIdservicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
				bulto.setIdubicacion(rs.getString(Colecciones.bultos.ID_UBICACION));
				
				bultos.add(bulto);
			}
			
		
		} catch (SQLException e) {
			log.error("Error al generar un vector con los bultos incluidos en un despacho " + e.getMessage() + " " + e.getCause());
			bultos = null;
			throw new SQLException("Error al generar un vector con los bultos incluidos en un despacho");
			
		} finally {
			
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
		return bultos;
	}
	
	
	public List<BeanBultosDespacho> ListarBultosSinDespachar(Usuario usuario){
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    BeanBultosDespacho bulto = null;
		
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_BULTOS_ENVIADOS);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			ps.setInt(2, 0);
			ps.setInt(3, 1);
			
			rs=ps.executeQuery();
			while(rs.next()) {
				bulto=new BeanBultosDespacho();
				
				bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
				bulto.setCantidad(rs.getInt(Colecciones.servicioDet.CANTIDAD));
				bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
				bulto.setPeso(rs.getDouble(Colecciones.servicioDet.PESO));
				bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
				bulto.setVolumen(rs.getDouble(Colecciones.servicioDet.VOLUMEN));
				bulto.setIdServicio(rs.getString(Colecciones.servicio.ID));
				bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
				bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
				bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
				bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
				bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
				bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
				bulto.setValorDeclarado(rs.getDouble(Colecciones.servicioDet.VALORDECLARADO));
				bulto.setMontoTotal(rs.getDouble(Colecciones.servicio.MONTO_TOTAL));
				bulto.setMontoSeguro(rs.getDouble(Colecciones.servicioDet.MONTOSEGURO));
				bulto.setIdServicioDet(rs.getString(Colecciones.servicioDet.ID));
				bulto.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
				bulto.setValorDeclaradoEnBulto(rs.getDouble("VALOR_DECLARADO_EN_BULTO"));
				bulto.setPesoEnBulto(rs.getDouble("PESO_EN_BULTO"));
				bulto.setVolumenEnBulto(rs.getDouble("VOLUMEN_EN_BULTO"));
				bulto.setPrecioEnvioEnBulto(rs.getDouble("PRECIO_ENVIO_EN_BULTO"));
				bulto.setMontoSeguroEnBulto(rs.getDouble("MONTO_SEGURO_EN_BULTO"));
				bultos.add(bulto);
			}
			
		} catch (SQLException e) {
			log.error("Error al generar una lista de bultos por despacharse " + e.getMessage() + " " + e.getCause());
			bultos=null;
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
		
		return bultos;
	}
	
	/**
	 * Esta funcion retorna una lista de los despachados en un envio. Es la que se utiliza para la carga
	 * del listado de bultos en la recepcion de los mismos.
	 * Esta funcion filtra por permisos de usuario. Si el usuario es administrador retorna todos los bultos 
	 * que se pueden recibir en el despacho, pero si el usuario no es administrador filtra unicamente los 
	 * bultos que tienen como destino la ubicacion del usuario.
	 * Tambien filtra pendientes de recepcion, es decir no entregados.
	 * @param usuario Objeto usuario con los permisos correspondientes
	 * @param idEnvio id del envio cabecera que sirve para generar los detalles de ese envio
	 * @return una lista del Bean de bultos despachados.
	 */
	public List<BeanBultosDespacho> ListarBultosDespachados(Usuario usuario, String idEnvio){
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    BeanBultosDespacho bulto = null;
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_BULTOS_DESPACHADOS + " AND " + BY_NO_ENTREGADOS);
			
			ps.setString(1, idEnvio);
			ps.setString(2, usuario.getEmpresa().getIdEmpresa());
			
//			if(usuario.getTipoPermiso()!=Colecciones.TIPOPERMISO_ADMINISTRADOR) {
//				ps.setString(3, usuario.getUbicacion().getIdUbicacion());
//			}
			
			
			rs=ps.executeQuery();
			while(rs.next()) {
				bulto=new BeanBultosDespacho();
				
				bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
				bulto.setCantidad(rs.getInt(Colecciones.OrdenCargaDet.CANTIDAD));
				bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
				bulto.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
				bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
				bulto.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
				bulto.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
				bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
				bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
				bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
				bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
				bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
				bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
				bulto.setValorDeclarado(rs.getDouble(Colecciones.OrdenCargaDet.VALOR_DECLARADO));
				bulto.setMontoTotal(rs.getDouble(Colecciones.OrdenCargaDet.MONTO_SERVICIO));
				bulto.setMontoSeguro(rs.getDouble(Colecciones.OrdenCargaDet.MONTO_SEGURO));
				bulto.setIdServicioDet(rs.getString(Colecciones.bultos.ID_SERVDET));
				bulto.setDestino(rs.getString(Colecciones.servicio.IDUBICACIONDESTINO));
				bultos.add(bulto);
		
				
			}
			
		} catch (SQLException e) {
			log.error("Error al generar una lista de bultos despachados " + e.getMessage() + " " + e.getCause());
			bultos=null;
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
	    return bultos;
	}
	
	public List<BeanBultosDespacho> ListarBultosParaEditar(Usuario usuario, String idEnvio){
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    BeanBultosDespacho bulto = null;
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_BULTOS_DESPACHADOS);
			
			ps.setString(1, idEnvio);
			ps.setString(2, usuario.getEmpresa().getIdEmpresa());
			
//			if(usuario.getTipoPermiso()!=Colecciones.TIPOPERMISO_ADMINISTRADOR) {
//				ps.setString(3, usuario.getUbicacion().getIdUbicacion());
//			}
			
			
			rs=ps.executeQuery();
			while(rs.next()) {
				bulto=new BeanBultosDespacho();
				
				bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
				bulto.setCantidad(rs.getInt(Colecciones.OrdenCargaDet.CANTIDAD));
				bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
				bulto.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
				bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
				bulto.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
				bulto.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
				bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
				bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
				bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
				bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
				bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
				bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
				bulto.setValorDeclarado(rs.getDouble(Colecciones.OrdenCargaDet.VALOR_DECLARADO));
				bulto.setMontoTotal(rs.getDouble(Colecciones.OrdenCargaDet.MONTO_SERVICIO));
				bulto.setMontoSeguro(rs.getDouble(Colecciones.OrdenCargaDet.MONTO_SEGURO));
				bulto.setIdServicioDet(rs.getString(Colecciones.bultos.ID_SERVDET));
				bulto.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
				bulto.setDestino(rs.getString(Colecciones.servicio.IDUBICACIONDESTINO));
				bultos.add(bulto);
		
				
			}
			
		} catch (SQLException e) {
			log.error("Error al generar una lista de bultos despachados " + e.getMessage() + " " + e.getCause());
			bultos=null;
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
	    return bultos;
	}
	
	
	/**
	 * Esta funcion genera un listado con todos los bultos de un despacho. 
	 * Incluyendo a los bultos que ya tienen recepcion
	 */
	public List<BeanBultosRecepcion> ListarBultosConRecepcion(Usuario usuarioLogin, String id) {
		List<BeanBultosRecepcion> bultos = new ArrayList<BeanBultosRecepcion>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		BeanBultosRecepcion bulto = null;
		BeanBultosDespacho bultoDespacho = null;
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps = cnn.prepareStatement(SQL_BULTOS_DESPACHADOS_CON_RECEPCION);
				ps.setString(1, id);
				ps.setString(2, usuarioLogin.getEmpresa().getIdEmpresa());
				
				rs=ps.executeQuery();
				while(rs.next()) {
					bulto=new BeanBultosRecepcion();
					
					bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
					bulto.setCantidad(rs.getInt(Colecciones.OrdenCargaDet.CANTIDAD));
					bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
					bulto.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
					bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
					bulto.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
					bulto.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
					bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
					bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
					bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
					bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
					bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
					bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
					bulto.setValorDeclarado(rs.getDouble(Colecciones.servicioDet.VALORDECLARADO));
					bulto.setMontoTotal(rs.getDouble(Colecciones.servicioDet.MONTOTOTAL));
					bulto.setMontoSeguro(rs.getDouble(Colecciones.servicioDet.MONTOSEGURO));
					bulto.setIdServicioDet(rs.getString(Colecciones.servicioDet.ID));
					bulto.setCodUbicacionDespacho(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO));
					bulto.setIdUbicacionDespacho(rs.getString(Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO));
					bulto.setFechaDespacho(rs.getDate(Colecciones.OrdenCargaDet.FECHA_DESPACHO));
					bulto.setUsuarioDespacho(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA));
					bulto.setCodUbicacionRecepcion(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION));
					bulto.setIdUbicacionRecepcion(rs.getString(Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION));
					bulto.setFechaRecepcion(rs.getDate(Colecciones.OrdenCargaDet.FECHA_RECEPCION));
					bulto.setUsuarioRecepcion(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE));
					bulto.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
					bultos.add(bulto);
					
				}
				log.debug("Listado con bultos recibidos generado: " + bultos.toString());
			} catch (SQLException e) {
				bultos=null;
				log.error("Error al generar el listado de bultos totales despachados: " + e.getMessage() + " " + e.getCause());
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
	            if (connTrans == null) {
	                Conex.close(cnn);
	            }
			}
			
		    return bultos;
		
	}
	
	
	
	//nueva funcion
	public List<BeanBultosEstado> ListarBultosEstado(Usuario usuarioLogin, String id) {
	    List<BeanBultosEstado> bultos = new ArrayList<BeanBultosEstado>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    BeanBultosEstado bulto = null;

	    try {
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

	        ps = cnn.prepareStatement(SQL_BULTOS_ENTREGA);
	        ps.setString(1, usuarioLogin.getEmpresa().getIdEmpresa());

	        rs = ps.executeQuery();
	        while (rs.next()) {
	            bulto = new BeanBultosEstado();

	            bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
	            bulto.setCantidad(rs.getInt(Colecciones.OrdenCargaDet.CANTIDAD));
	            bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
	            bulto.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
	            bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
	            bulto.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
	            bulto.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
	            bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
	            bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
	            bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
	            bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
	            bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
	            bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
	            bulto.setValorDeclarado(rs.getDouble(Colecciones.servicioDet.VALORDECLARADO));
	            bulto.setMontoTotal(rs.getDouble(Colecciones.servicioDet.MONTOTOTAL));
	            bulto.setMontoSeguro(rs.getDouble(Colecciones.servicioDet.MONTOSEGURO));
	            bulto.setIdServicioDet(rs.getString(Colecciones.servicioDet.ID));
	            bulto.setCodUbicacionDespacho(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_DESPACHO));
	            bulto.setIdUbicacionDespacho(rs.getString(Colecciones.OrdenCargaDet.ID_UBICACION_DESPACHO));
	            bulto.setFechaDespacho(rs.getDate(Colecciones.OrdenCargaDet.FECHA_DESPACHO));
	            bulto.setUsuarioDespacho(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_ENVIA));
	            bulto.setCodUbicacionRecepcion(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION));
	            bulto.setIdUbicacionRecepcion(rs.getString(Colecciones.OrdenCargaDet.ID_UBICACION_RECEPCION));
	            bulto.setFechaRecepcion(rs.getDate(Colecciones.OrdenCargaDet.FECHA_RECEPCION));
	            bulto.setUsuarioRecepcion(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE));
	            bulto.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
//	            bulto.setSeEntrego(rs.getInt(Colecciones.OrdenCargaDet.SE_ENTREGO));
//	            bulto.setCodigoEnvio(rs.getString(Colecciones.OrdenCarga.CODIGO_ORDENCARGA));
	            bulto.setClienteNombre(rs.getString(Colecciones.Clientes.NOMBRE));
	            bulto.setClienteTelefono(rs.getString(Colecciones.Clientes.TELEFONO));
	            bulto.setClienteEmail(rs.getString(Colecciones.Clientes.EMAIL));
	            bulto.setClienteApellido(rs.getString(Colecciones.Clientes.APELLIDO));
	            bulto.setClienteCalle(rs.getString(Colecciones.Clientes.CALLE));
	            bulto.setClienteNumero(rs.getString(Colecciones.Clientes.NUMERO));
	            bulto.setClientePiso(rs.getString(Colecciones.Clientes.PISO));
	            bulto.setClienteDepto(rs.getString(Colecciones.Clientes.DEPARTAMENTO));
	            bulto.setClienteCodPost(rs.getString(Colecciones.Clientes.CODIGO_POSTAL));
	            bulto.setClienteLocalidad(rs.getString(Colecciones.Clientes.LOCALIDAD));
	            bulto.setClienteBarrio(rs.getString(Colecciones.Clientes.BARRIO));
	            bulto.setClienteProvincia(rs.getString(Colecciones.Clientes.PROVINCIA));
	           
	            
	            //creo que faltaria usuario  que crea servicio
	            //falta nro envio
	            //falta camion
	            //falta etado despacho(esta se despacho en el bean, no lo voy a poner en el bean)
	            //falta orden transporte
	            //falta se entrego
	            //falta estado (esta se despacho en el bean, no lo voy a poner en el bean)
	            //falta tipo dni y n doc
	            bultos.add(bulto);
	        }

	        log.debug("Listado con bultos recibidos generado: " + bultos.toString());
	    } catch (SQLException e) {
	        bultos = null;
	        log.error("Error al generar el listado de bultos totales despachados: " + e.getMessage() + " " + e.getCause());
	    } finally {
	        Conex.close(rs);
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
	    }

	    return bultos;
	}

	
	public List<BeanBultosDespacho> ListarBultosSinDespachar(Usuario usuario, String idServ){
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    BeanBultosDespacho bulto = null;
		
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_BULTOS_ENVIADOS + " AND " + BY_ID_SERV);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			ps.setInt(2, 0);
			ps.setInt(3, 0);
			ps.setString(4, idServ);
			
			rs=ps.executeQuery();
			while(rs.next()) {
				bulto=new BeanBultosDespacho();
				
				CargarDatosBean(bulto, rs, usuario);
				
				bultos.add(bulto);
				
			}
			
		} catch (SQLException e) {
			log.error("Error al generar una lista de bultos por despacharse " + e.getMessage() + " " + e.getCause());
			bultos=null;
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
		
		return bultos;
	}
	
	
	public int contarPorEstado(String idServ, String estadoDespacho) {
		int cantRegistros = 0;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_COUNT + " WHERE " + BY_ID_SERV + " AND " + BY_ESTADO_DESPACHO );
			ps.setString(1, idServ);
			ps.setString(2, estadoDespacho);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				cantRegistros = rs.getInt("cantidad");
			}
			
		} catch (SQLException e) {
			log.error("Error al contar la cantidad de bultos por estado");
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
		return cantRegistros;
				
		
	}

	public int contarPorDetalleNoEntregado(String idServDet){
		int cantRegistros = 0;
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_COUNT + " WHERE " + BY_ID_SERVDET + " AND " + BY_SIN_DESPACHO );
			ps.setString(1, idServDet);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				cantRegistros = rs.getInt("cantidad");
			}
			
		} catch (SQLException e) {
			log.error("Error al contar la cantidad de bultos sin entregar de un servicio");
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
		return cantRegistros;
	}
	
	public int contarPorServicioNoEntregado(String idServicio) {
		int cantRegistros = 0;
		Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    
	    try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_COUNT + " WHERE " + BY_BULTOS_ID_SERV + " AND " + BY_SIN_DESPACHO );
			ps.setString(1, idServicio);
			rs = ps.executeQuery();
			if(rs.next()) {
				cantRegistros = rs.getInt("cantidad");	
			}
			
			
		} catch (SQLException e) {
			log.error("Error al contar la cantidad de bultos sin entregar de un servicio");
		} finally{
			Conex.close(rs);
			Conex.close(ps);
            if (connTrans == null) {
                Conex.close(cnn);
            }
		}
		
		return cantRegistros;
	}
	
	private void CargarDatos(Bulto b, ResultSet rs, Usuario usuario) throws SQLException {
		b.setIdbultos(rs.getString(Colecciones.bultos.ID)); 
		b.setIdservicio(rs.getString(Colecciones.bultos.ID_SERVICIO)); 
		b.setIdservdet(rs.getString(Colecciones.bultos.ID_SERVDET)); 
		b.setIdordencarga(rs.getString(Colecciones.bultos.ID_ORDEN_CARGA));
		b.setIdordencargadet(rs.getString(Colecciones.bultos.ID_ORDEN_CARGA_DET));
		b.setIdempresa(rs.getString(Colecciones.bultos.ID_EMPRESA));
		b.setIdubicacion(rs.getString(Colecciones.bultos.ID_UBICACION));
		b.setNrocomprobante(rs.getString(Colecciones.bultos.NRO_COMPROBANTE));
		b.setEstadodespacho(rs.getString(Colecciones.bultos.ESTADO));
		b.setValordeclarado(rs.getDouble(Colecciones.bultos.VALOR_DECLARADO));
		b.setPeso(rs.getDouble(Colecciones.bultos.PESO));
		b.setVolumen(rs.getDouble(Colecciones.bultos.VOLUMEN));
		b.setPrecioenvio(rs.getDouble(Colecciones.bultos.PRECIO_ENVIO));
		b.setMontoseguro(rs.getDouble(Colecciones.bultos.MONTO_SEGURO));
		
	}
	
	private void CargarBultosServicio(BeanBultosServicio b, ResultSet rs, Usuario usuario) throws SQLException {
		b.setIdBulto(rs.getString(Colecciones.bultos.ID)); 
		b.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO)); 
		b.setIdServicioDet(rs.getString(Colecciones.bultos.ID_SERVDET)); 
		b.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
		b.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
		b.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
		b.setapellidoclientedestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
		b.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
		
	}

	private void CargarDatosBean (BeanBultosDespacho bulto, ResultSet rs, Usuario usu) throws SQLException {
		bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
		bulto.setCantidad(rs.getInt(Colecciones.OrdenCargaDet.CANTIDAD));
		bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
		bulto.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
		bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
		bulto.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
		bulto.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
		bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
		bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
		bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
		bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
		bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
		bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
		bulto.setValorDeclarado(rs.getDouble(Colecciones.servicioDet.VALORDECLARADO));
		bulto.setMontoTotal(rs.getDouble(Colecciones.servicioDet.MONTOTOTAL));
		bulto.setMontoSeguro(rs.getDouble(Colecciones.servicioDet.MONTOSEGURO));
		bulto.setIdServicioDet(rs.getString(Colecciones.servicioDet.ID));
		bulto.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
		//aqui se toman los valores del query en la base de datos.
		bulto.setValorDeclaradoEnBulto(rs.getDouble("VALOR_DECLARADO_EN_BULTO"));
		bulto.setPesoEnBulto(rs.getDouble("PESO_EN_BULTO"));
		bulto.setVolumenEnBulto(rs.getDouble("VOLUMEN_EN_BULTO"));
		bulto.setMontoSeguroEnBulto(rs.getDouble("MONTO_SEGURO_EN_BULTO"));
		bulto.setPrecioEnvioEnBulto(rs.getDouble("PRECIO_ENVIO_EN_BULTO"));
	}

	
	
	
	
	private void CargarDatosBeanDeEstado(BeanConsultaBultos bulto, ResultSet rs, Usuario usu) throws SQLException {
	    bulto.setIdBulto(rs.getString(Colecciones.bultos.ID));
	    bulto.setCantidad(rs.getInt(Colecciones.OrdenCargaDet.CANTIDAD));
	    bulto.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
	    bulto.setPeso(rs.getDouble(Colecciones.OrdenCargaDet.PESO));
	    bulto.setSedespacho(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
	    bulto.setVolumen(rs.getDouble(Colecciones.OrdenCargaDet.VOLUMEN));
	    bulto.setIdServicio(rs.getString(Colecciones.bultos.ID_SERVICIO));
	    bulto.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
	    bulto.setFechaSolicitud(rs.getDate(Colecciones.servicio.FECHA_SERVICIO));
	    bulto.setSeFracciona(rs.getInt(Colecciones.servicio.SEFRACCIONA));
	    bulto.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
	    bulto.setApellidoClienteDestino(rs.getString(Colecciones.servicio.APELLIDOCLIENTEDESTINO));
	    bulto.setDomicilioClienteDestino(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEDESTINO));
	    bulto.setValorDeclarado(rs.getDouble(Colecciones.servicioDet.VALORDECLARADO));
	    bulto.setMontoTotal(rs.getDouble(Colecciones.servicioDet.MONTOTOTAL));
	    bulto.setMontoSeguro(rs.getDouble(Colecciones.servicioDet.MONTOSEGURO));
	    bulto.setIdServicioDet(rs.getString(Colecciones.servicioDet.ID));
	    bulto.setIdCliente(rs.getString(Colecciones.servicio.IDCLIENTEDESTINO));
	    bulto.setIdOrdenCarga(rs.getString(Colecciones.OrdenCarga.ID_ORDENCARGA));
	    bulto.setCodigoOrdenCarga(rs.getString(Colecciones.OrdenCarga.CODIGO_ORDENCARGA));
	    bulto.setFechaAperturaOrdenCarga(rs.getDate(Colecciones.OrdenCarga.FECHA_APERTURA));
	    bulto.setNombreChoferOrdenCarga(rs.getString(Colecciones.OrdenCarga.NOMBRE_CHOFER));
	    bulto.setPatenteOrdenCarga(rs.getString(Colecciones.OrdenCarga.PATENTE));
	    bulto.setIdOrdenCargaDet(rs.getString(Colecciones.OrdenCargaDet.ID));
	    bulto.setDescripcionEnvioOrdenCargaDet(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
	    bulto.setSeDespachoOrdenCargaDet(rs.getInt(Colecciones.servicioDet.SEDESPACHO));
	    bulto.setDescripcionEnvioServicioDet(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
	    bulto.setSedeDespachoServicioDet(rs.getString(Colecciones.servicioDet.SEDESPACHO));
	    bulto.setIdServicioDetOrdenCargaDet(rs.getString(Colecciones.servicioDet.ID));
	    bulto.setIdServicioOrdenCargaDet(rs.getString(Colecciones.servicio.ID));
	    bulto.setIdServicioDetServicioDet(rs.getString(Colecciones.servicioDet.ID));
	    bulto.setIdServicioServicioDet(rs.getString(Colecciones.servicio.ID));
	    bulto.setIdEmpresa(rs.getString(Colecciones.bultos.ID_EMPRESA));
	    bulto.setOrigen(rs.getString(Colecciones.servicio.DOMICILIOCLIENTEREMITE));
	    bulto.setusuarioServicio(rs.getString(Colecciones.servicio.USERNAME));
	    bulto.setUsuarioRecepcion(rs.getString(Colecciones.OrdenCargaDet.USUARIO_QUE_RECIBE));
	    bulto.setFecharecepcion(rs.getDate(Colecciones.OrdenCargaDet.FECHA_RECEPCION));
	    bulto.setestadoEnvio(rs.getString(Colecciones.OrdenCarga.ESTADO));
	    bulto.setvolumenBulto(rs.getDouble(Colecciones.servicioDet.VOLUMEN));
	    bulto.setcantidadBulto(rs.getInt(Colecciones.servicioDet.CANTIDAD));
	    bulto.setChofer(rs.getString(Colecciones.OrdenCarga.NOMBRE_CHOFER));
	    bulto.setPatenteSemi(rs.getString(Colecciones.OrdenCarga.PATENTE_SEMI));
	    bulto.setNroBien(rs.getString(Colecciones.OrdenCarga.NRO_BIEN));
	    bulto.setFechaEntrega(rs.getDate(Colecciones.OrdenCargaDet.FECHA_ENTREGA));
	    bulto.setRecibio(rs.getString(Colecciones.OrdenCargaDet.PERSONA_RECIBO));
	    bulto.setTipoDoc(rs.getString(Colecciones.OrdenCargaDet.TIPO_DOCUMENTO_RECIBO));
	    bulto.setDni(rs.getString(Colecciones.OrdenCargaDet.DOCUMENTO_RECIBO));
	    bulto.setcodUbRecepcion(rs.getString(Colecciones.OrdenCargaDet.CODIGO_UBICACION_RECEPCION));
	}

	
	///funcion nueva 14-12
	public List<BeanConsultaBultos> ListarBultosPorEstado(Usuario usuario, String tipoBusqueda, String valorBusqueda) {
	    List<BeanConsultaBultos> bultos = new ArrayList<>();
	    Connection cnn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    BeanConsultaBultos bulto = null;
	    String strCadena = SQL_CONSULTA_BASE_ESTADOS;

	    try {
	        cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);

	        switch(tipoBusqueda) {
	            case "bulto":
	                strCadena = strCadena + " AND " + BY_ID_BULTO_ESTADO;
	                break;
	            case "servicio":
	                strCadena = strCadena + " AND " + BY_COD_SERVICIO_ESTADO;
	                break;
	            case "ordendespacho":
	                strCadena = strCadena + " AND " + BY_COD_DESPACHO_ESTADO;
	                break;
	        }

	        ps = cnn.prepareStatement(strCadena);
	        ps.setString(1, usuario.getEmpresa().getIdEmpresa());
	        ps.setString(2, "%" + valorBusqueda + "%");

	        rs = ps.executeQuery();
	        while (rs.next()) {
	            bulto = new BeanConsultaBultos();
	            CargarDatosBeanDeEstado(bulto, rs, usuario);
	            bultos.add(bulto);
	        }

	    } catch (SQLException e) {
	        log.error("Error al generar una lista de bultos por estado " + e.getMessage() + " " + e.getCause());
	        bultos = null;
	    } finally {
	        // Verificar si rs no es nulo antes de intentar cerrarlo
	        if (rs != null) {
	            Conex.close(rs);
	        }
	        Conex.close(ps);
	        if (connTrans == null) {
	            Conex.close(cnn);
	        }
	    }

	    return bultos;
	}

}
