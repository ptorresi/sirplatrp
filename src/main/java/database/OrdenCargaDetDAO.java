package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import entities.Bulto;
import entities.Cliente;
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
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.OrdenCarga.NOMBRE_TABLA ;
	
	private static final String BY_IDBULTO = Colecciones.OrdenCargaDet.ID_BULTO + " = ? "; 
	private static final String BY_IDCARGA = Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " = ? ";
			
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
			+ " WHERE " + Colecciones.OrdenCargaDet.ID + " = ?" ;
	
	
	
	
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
        	if (ps != null) {
                ps.close();
            }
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
		// TODO Auto-generated method stub
		return false;
	}

	
	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
	
	


	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	
}
