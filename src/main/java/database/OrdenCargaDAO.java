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
import entities.OrdenCarga;
import entities.Servicio;
import entities.Usuario;
import entities.beans.CartaPorte;
import tools.Tools;

public class OrdenCargaDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(OrdenCargaDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public OrdenCargaDAO() {
		
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public OrdenCargaDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.OrdenCarga.NOMBRE_TABLA ;
	private static final String BY_ID = Colecciones.OrdenCarga.ID_ORDENCARGA + " = ? ";
	private static final String BY_IDMOVIL = Colecciones.OrdenCarga.ID_MOVIL + " = ? ";
	private static final String BY_IDCHOFER = Colecciones.OrdenCarga.ID_CHOFER + " = ? ";
	private static final String BY_CODIGO = Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " = ? ";
	private static final String BY_NROBIEN = Colecciones.OrdenCarga.NRO_BIEN + " = ? ";
	private static final String BY_IDMOVILSEMI = Colecciones.OrdenCarga.ID_MOVIL_SEMI + " = ? ";
	private static final String BY_USERNAMEAPERTURA = Colecciones.OrdenCarga.USERNAME_APERTURA + " = ? ";
	private static final String BY_NROBIENSEMI = Colecciones.OrdenCarga.NRO_BIEN_SEMI + " = ? ";
	private static final String BY_ESTADO = Colecciones.OrdenCarga.ESTADO + " = ? ";
	private static final String BY_IDEMPRESA = Colecciones.OrdenCarga.ID_EMPRESA + " = ? ";
	private static final String BY_IDUBICACIONORIGEN = Colecciones.OrdenCarga.ID_UBICACION_ORIGEN + " = ? ";
	private static final String BY_IDUBICACIONDESTINO= Colecciones.OrdenCarga.ID_UBICACION_DESTINO + " = ? ";
	private static final String BY_FECHAAPERTURA = Colecciones.OrdenCarga.FECHA_APERTURA + " = ? ";
	private static final String BY_FECHACIERRE = Colecciones.OrdenCarga.FECHA_CIERRE + " = ? ";
	
	
	
	private static final String SQL_INSERT = "INSERT INTO " +  Colecciones.OrdenCarga.NOMBRE_TABLA + " ( " +
            Colecciones.OrdenCarga.ID_ORDENCARGA + ", " +
            Colecciones.OrdenCarga.ID_MOVIL + ", " +
            Colecciones.OrdenCarga.ID_CHOFER + ", " +
            Colecciones.OrdenCarga.CODIGO_ORDENCARGA + ", " +
            Colecciones.OrdenCarga.MARCA + ", " +
            Colecciones.OrdenCarga.MODELO + ", " +
            Colecciones.OrdenCarga.PATENTE + ", " +
            Colecciones.OrdenCarga.NRO_BIEN + ", " +
            Colecciones.OrdenCarga.LLEVA_SEMI + ", " +
            Colecciones.OrdenCarga.ID_MOVIL_SEMI + ", " +
            Colecciones.OrdenCarga.MARCA_SEMI + ", " +
            Colecciones.OrdenCarga.MODELO_SEMI + ", " +
            Colecciones.OrdenCarga.PATENTE_SEMI + ", " +
            Colecciones.OrdenCarga.NRO_BIEN_SEMI + ", " +
            Colecciones.OrdenCarga.NOMBRE_CHOFER + ", " +
            Colecciones.OrdenCarga.USERNAME_APERTURA + ", " +
            Colecciones.OrdenCarga.ESTADO + ", " +
            Colecciones.OrdenCarga.ID_EMPRESA + ", " +
            Colecciones.OrdenCarga.FECHA_APERTURA + ", " +
            Colecciones.OrdenCarga.ID_UBICACION_ORIGEN + ", " +
            Colecciones.OrdenCarga.ID_UBICACION_DESTINO + ", " +
            Colecciones.OrdenCarga.COD_UBICACION_ORIGEN + ", " +
            Colecciones.OrdenCarga.COD_UBICACION_DESTINO + ", " +
            Colecciones.OrdenCarga.NOTA + ", " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO + ", " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO +
            ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
            		+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
            		+ "?, ?, ?, ?, ?, ? )";
	
	private static final String SQL_UPDATE = "UPDATE " + Colecciones.OrdenCarga.NOMBRE_TABLA + " SET " +
            Colecciones.OrdenCarga.ID_MOVIL + " = ?, " +
            Colecciones.OrdenCarga.ID_CHOFER + " = ?, " +
            Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " = ?, " +
            Colecciones.OrdenCarga.MARCA + " = ?, " +
            Colecciones.OrdenCarga.MODELO + " = ?, " +
            Colecciones.OrdenCarga.PATENTE + " = ?, " +
            Colecciones.OrdenCarga.NRO_BIEN + " = ?, " +
            Colecciones.OrdenCarga.LLEVA_SEMI + " = ?, " +
            Colecciones.OrdenCarga.ID_MOVIL_SEMI + " = ?, " +
            Colecciones.OrdenCarga.MARCA_SEMI + " = ?, " +
            Colecciones.OrdenCarga.MODELO_SEMI + " = ?, " +
            Colecciones.OrdenCarga.PATENTE_SEMI + " = ?, " +
            Colecciones.OrdenCarga.NRO_BIEN_SEMI + " = ?, " +
            Colecciones.OrdenCarga.NOMBRE_CHOFER + " = ?, " +
            Colecciones.OrdenCarga.FECHA_CIERRE + " = ?, " +
            Colecciones.OrdenCarga.USERNAME_APERTURA + " = ?, " +
            Colecciones.OrdenCarga.USERNAME_CIERRE + " = ?, " +
            Colecciones.OrdenCarga.ESTADO + " = ?, " +
            Colecciones.OrdenCarga.ID_EMPRESA + " = ?, " +
            Colecciones.OrdenCarga.FECHA_APERTURA + " = ?, " +
            Colecciones.OrdenCarga.ID_UBICACION_ORIGEN + " = ?, " +
            Colecciones.OrdenCarga.ID_UBICACION_DESTINO + " = ?, " +
            Colecciones.OrdenCarga.COD_UBICACION_ORIGEN + " = ?, " +
            Colecciones.OrdenCarga.COD_UBICACION_DESTINO + " = ?, " +
            Colecciones.OrdenCarga.NOTA + " = ?, " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO + " = ?, " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO + " = ? " +
            "WHERE " + Colecciones.OrdenCarga.ID_ORDENCARGA + " = ?";
	
	private static final String SQL_DELETE =
			"DELETE FROM " + Colecciones.OrdenCarga.NOMBRE_TABLA 
			+ " WHERE " + Colecciones.OrdenCarga.ID_ORDENCARGA + " = ? ";
	
	private static final String SQL_CARTA_PORTE = "SELECT "
			+ Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " , "
			+ Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.ID_EMPRESA + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + " , "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_ORDEN_CARGA +  " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.IDSERVICIO + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEREMITE + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + " , "
			+ "COUNT( " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_BULTO + ") AS 'CantBultos' , "  
			+ "SUM( " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.PESO + ") AS 'PesoTotal', "
			+ "SUM( " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.VALOR_DECLARADO + ") AS 'ValorDeclarado' , "
			+ "SUM( " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.MONTO_SEGURO + ") AS 'ValorSeguro' , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.NRO_COMPROBANTE + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.LOCALIDAD +  " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.PROVINCIA   
			+ " FROM "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA 
			+ " JOIN " + Colecciones.servicioDet.NOMBRE_TABLA 
			+ " ON " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_SERVICIO_DET + " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			+ " JOIN " + Colecciones.servicio.NOMBRE_TABLA
			+ " ON " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.IDSERVICIO + " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID 
			+ " JOIN " + Colecciones.Clientes.NOMBRE_TABLA 
			+ " ON " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.IDCLIENTEDESTINO + " = " + Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.ID 
			+ " JOIN " + Colecciones.OrdenCarga.NOMBRE_TABLA
			+ " ON " + Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " = " + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.ID_ORDENCARGA
			+ " WHERE " + Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.ID_EMPRESA + " = ? AND "
			+ Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " = ? "
			+ "GROUP BY "
			+ Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " , "
			+ Colecciones.OrdenCarga.NOMBRE_TABLA + "." + Colecciones.OrdenCarga.ID_EMPRESA + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NROSERVICIO + " , "
			+ Colecciones.OrdenCargaDet.NOMBRE_TABLA + "." + Colecciones.OrdenCargaDet.ID_ORDEN_CARGA + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.IDSERVICIO + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEREMITE + " , "
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.NOMBRECLIENTEDESTINO + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.DESCRIPCIONENVIO + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.LOCALIDAD + " , "
			+ Colecciones.Clientes.NOMBRE_TABLA + "." + Colecciones.Clientes.PROVINCIA ;
	
	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
        PreparedStatement ps = null;
       
		OrdenCarga ordenCarga = (OrdenCarga) o;
        
        String auxId = Tools.newId();
        Integer registrosAfectados = 0;
		
        
        try {
        	cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
			ps=cnn.prepareStatement(SQL_INSERT);
			
			ps.setString(1, auxId); 
	        ps.setString(2, ordenCarga.getIdmovil());
	        ps.setString(3, ordenCarga.getIdchofer());
	        ps.setString(4, ordenCarga.getCodigoordencarga());
	        ps.setString(5, ordenCarga.getMarca());
	        ps.setString(6, ordenCarga.getModelo());
	        ps.setString(7, ordenCarga.getPatente());
	        ps.setString(8, ordenCarga.getNrobien());
	        ps.setBoolean(9, ordenCarga.getLlevasemi());
	        ps.setString(10, ordenCarga.getIdmovilsemi());
	        ps.setString(11,ordenCarga.getMarcasemi());
	        ps.setString(12, ordenCarga.getModelosemi());
	        ps.setString(13, ordenCarga.getPatentesemi());
	        ps.setString(14, ordenCarga.getNrobiensemi());
	        ps.setString(15, ordenCarga.getNombrechofer());
	        ps.setString(16, (usuario!=null?usuario.getUserName():ordenCarga.getUsernameapertura()));
	        ps.setString(17, ordenCarga.getEstado());
	        ps.setString(18, (usuario!=null?usuario.getEmpresa().getIdEmpresa():ordenCarga.getIdempresa()));
	        ps.setDate(19, ordenCarga.getFechaapertura());
	        ps.setString(20, ordenCarga.getIdubicacionorigen());
	        ps.setString(21, ordenCarga.getIdubicaciondestino());
	        ps.setString(22,ordenCarga.getCodubicacionorigen());
	        ps.setString(23,ordenCarga.getCodubicaciondestino());
	        ps.setString(24, ordenCarga.getNota());
	        ps.setDouble(25, ordenCarga.getPreciototaldeclarado());
	        ps.setDouble(26, ordenCarga.getPreciototalseguro());
	          
	      
			registrosAfectados=ps.executeUpdate();
			
			if(registrosAfectados>0) {
				ordenCarga.setIdordencarga(auxId);
				
			}
        } finally {
            // Cerrar recursos (en este caso, el PreparedStatement y la conexión)
            Conex.close(ps);
            if(connTrans==null) {
				Conex.close(cnn);
			}
        }
        
        return ordenCarga;
    }
	

	@Override
	public boolean ModificarDatos(Object o, Usuario usuario)  {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		//Defino un objeto cliente 
		OrdenCarga ordenCarga = new OrdenCarga();
		//le casteo el objeto o de los parametros
		ordenCarga = (OrdenCarga) o;
		Boolean retorno = false;
		//si existe una conexxion transaccional 
		try {
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
		
			ps = cnn.prepareStatement(SQL_UPDATE);
		    ps.setString(1, ordenCarga.getIdmovil());
	        ps.setString(2, ordenCarga.getIdchofer());
	        ps.setString(3, ordenCarga.getCodigoordencarga());
	        ps.setString(4, ordenCarga.getMarca());
	        ps.setString(5, ordenCarga.getModelo());
	        ps.setString(6, ordenCarga.getPatente());
	        ps.setString(7, ordenCarga.getNrobien());
	        ps.setBoolean(8, ordenCarga.getLlevasemi());
	        ps.setString(9, ordenCarga.getIdmovilsemi());
	        ps.setString(10,ordenCarga.getMarcasemi());
	        ps.setString(11, ordenCarga.getModelosemi());
	        ps.setString(12, ordenCarga.getPatentesemi());
	        ps.setString(13, ordenCarga.getNrobiensemi());
	        ps.setString(14, ordenCarga.getNombrechofer());
	        ps.setDate(15, ordenCarga.getFechacierre());
	        ps.setString(16, ordenCarga.getUsernameapertura());
	        ps.setString(17, ordenCarga.getUsernamecierre());
	        ps.setString(18, ordenCarga.getEstado());
	        ps.setString(19, ordenCarga.getIdempresa());
	        ps.setDate(20, ordenCarga.getFechaapertura());
	        ps.setString(21, ordenCarga.getIdubicacionorigen());
	        ps.setString(22, ordenCarga.getIdubicaciondestino());
	        ps.setString(23,ordenCarga.getCodubicacionorigen());
	        ps.setString(24,ordenCarga.getCodubicaciondestino());
	        ps.setString(25, ordenCarga.getNota());
	        ps.setDouble(26, ordenCarga.getPreciototaldeclarado());
	        ps.setDouble(27, ordenCarga.getPreciototalseguro());
			
	        ps.setString(28, ordenCarga.getIdordencarga()); 
	     
	        registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
		
			log.info("Se realizo la modificacion de la Orden de Transporte " + ordenCarga.toString());
		
		} catch (SQLException e) {
			log.error("Error al modificar la orden de despacho: " + e.getMessage() + " " + e.getCause());
			retorno = false;
		} finally {
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
		}	
		

		return retorno;
	}
        
        

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		OrdenCarga ordenCarga = new OrdenCarga();

		ordenCarga = (OrdenCarga) o;
		Boolean retorno = false;
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
		ps = cnn.prepareStatement(SQL_DELETE);
		ps.setString(1, ordenCarga.getIdordencarga());
		registrosAfectados = ps.executeUpdate();
		retorno=registrosAfectados>0?true:false;
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		log.info("Se realizo la baja de la Orden de Carga  " + ordenCarga.getIdordencarga());
		
		
		return retorno;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		OrdenCarga ordenCarga = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		ordenCarga=(OrdenCarga)o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
		ps.setString(1, ordenCarga.getIdordencarga());
		rs=ps.executeQuery();
		
		while(rs.next()) {
			CargarDatos(ordenCarga, rs, usuario);
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		return (Object) ordenCarga;
	}
	
	public OrdenCarga CargarClasePorCodigo(OrdenCarga o, Usuario usuario) throws SQLException {
		OrdenCarga ordenCarga = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		ordenCarga=o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_CODIGO + " AND " + BY_IDEMPRESA );
		ps.setString(1, ordenCarga.getCodigoordencarga());
		ps.setString(2, usuario.getEmpresa().getIdEmpresa());
		rs=ps.executeQuery();
		
		while(rs.next()) {
			CargarDatos(ordenCarga, rs, usuario);
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		return ordenCarga;
	}

	
	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		List<OrdenCarga> ordenes = new ArrayList<OrdenCarga>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		OrdenCarga orden = null;
//		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_IDEMPRESA);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			while(rs.next()) {

				orden=new OrdenCarga();
				CargarDatos(orden,rs,usuario);
				ordenes.add(orden);
			}
			log.debug("Se genero la lista de ordenes de envio " + ordenes);
			
		} catch(Exception e) {
			log.error("Error al generar la lista de Ordenes de Envio - " + e.getMessage() 
			+ e.getCause());
			ordenes = null ;
			
		}finally{
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		return ordenes;
	}
	
	public List<CartaPorte> CargarCartaPorte(Usuario usuario, String codOrdenEnvio) {
		CartaPorte cartaPorte = null;
		List<CartaPorte>Detalles = new ArrayList<CartaPorte>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			String cadena = SQL_CARTA_PORTE;
			ps=cnn.prepareStatement(cadena);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			ps.setString(2, codOrdenEnvio);
			rs=ps.executeQuery();
			
			while(rs.next()) {
				cartaPorte = new CartaPorte();
				CargarDatosCartaPorte(rs, cartaPorte);
				Detalles.add(cartaPorte);
			}
			
			log.debug("Se genero la carta de porte: " + cartaPorte.toString());
			
			
		} catch (SQLException e) {
			log.error("Error al generar la carta de porte : " + e.getMessage() + e.getCause());
			cartaPorte = null;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		
		
		return Detalles;
	}
	
	

	public List<OrdenCarga> Listar(Usuario usuario, String estado){
		List<OrdenCarga> ordenes = new ArrayList<OrdenCarga>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		OrdenCarga orden = null;
//		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			String cadena = SQL_BASE + " WHERE " + BY_IDEMPRESA + " AND " + BY_ESTADO;
				if(estado==Colecciones.ESTADO_DESPACHO_RECIBIDO) {
					cadena = cadena + " LIMIT 300 ";
				}
			
			ps=cnn.prepareStatement(cadena);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			ps.setString(2, estado);
			rs=ps.executeQuery();
			while(rs.next()) {

				orden=new OrdenCarga();
				CargarDatos(orden,rs,usuario);
				ordenes.add(orden);
			}
			log.debug("Se genero la lista de ordenes de envio " + ordenes);
			
		} catch(Exception e) {
			log.error("Error al generar la lista de Ordenes de Envio - " + e.getMessage() 
			+ e.getCause());
			ordenes = null ;
			
		}finally{
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		return ordenes;
	}
	
	private void CargarDatos(OrdenCarga oc, ResultSet rs, Usuario usuario) throws SQLException {
		oc.setIdordencarga(rs.getString(Colecciones.OrdenCarga.ID_ORDENCARGA));
		oc.setIdmovil(rs.getString(Colecciones.OrdenCarga.ID_MOVIL));

		oc.setIdchofer(rs.getString(Colecciones.OrdenCarga.ID_CHOFER));
		oc.setCodigoordencarga(rs.getString(Colecciones.OrdenCarga.CODIGO_ORDENCARGA ));
		oc.setMarca(rs.getString(Colecciones.OrdenCarga.MARCA ));
		oc.setModelo(rs.getString(Colecciones.OrdenCarga.MODELO ));
		oc.setPatente(rs.getString(Colecciones.OrdenCarga.PATENTE ));
		oc.setNrobien(rs.getString(Colecciones.OrdenCarga.NRO_BIEN ));
		oc.setLlevasemi(rs.getBoolean(Colecciones.OrdenCarga.LLEVA_SEMI ));
		oc.setIdmovilsemi(rs.getString(Colecciones.OrdenCarga.ID_MOVIL_SEMI ));
		oc.setMarcasemi(rs.getString(Colecciones.OrdenCarga.MARCA_SEMI ));
		oc.setModelosemi(rs.getString(Colecciones.OrdenCarga.MODELO_SEMI ));
		oc.setPatentesemi(rs.getString(Colecciones.OrdenCarga.PATENTE_SEMI ));
		oc.setNrobiensemi(rs.getString(Colecciones.OrdenCarga.NRO_BIEN_SEMI ));
		oc.setNombrechofer(rs.getString(Colecciones.OrdenCarga.NOMBRE_CHOFER ));
		oc.setFechacierre(rs.getDate(Colecciones.OrdenCarga.FECHA_CIERRE ));
		oc.setUsernameapertura(rs.getString(Colecciones.OrdenCarga.USERNAME_APERTURA ));
		oc.setUsernamecierre(rs.getString(Colecciones.OrdenCarga.USERNAME_CIERRE ));
		oc.setEstado(rs.getString(Colecciones.OrdenCarga.ESTADO ));
		oc.setIdempresa(rs.getString(Colecciones.OrdenCarga.ID_EMPRESA ));
		oc.setFechaapertura(rs.getDate(Colecciones.OrdenCarga.FECHA_APERTURA ));
		oc.setIdubicacionorigen(rs.getString(Colecciones.OrdenCarga.ID_UBICACION_ORIGEN ));
		oc.setIdubicaciondestino(rs.getString(Colecciones.OrdenCarga.ID_UBICACION_DESTINO ));
		oc.setCodubicacionorigen(rs.getString(Colecciones.OrdenCarga.COD_UBICACION_ORIGEN ));
		oc.setCodubicaciondestino(rs.getString(Colecciones.OrdenCarga.COD_UBICACION_DESTINO ));
		oc.setNota(rs.getString(Colecciones.OrdenCarga.NOTA ));
		oc.setPreciototaldeclarado(rs.getDouble(Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO ));
		oc.setPreciototalseguro(rs.getDouble(Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO  ));
        
	}

	private void CargarDatosCartaPorte(ResultSet rs, CartaPorte cp) throws SQLException {
		cp.setCodigoOrdenCarga(rs.getString(Colecciones.OrdenCarga.CODIGO_ORDENCARGA));
		cp.setIdEmpresa(rs.getString(Colecciones.OrdenCarga.ID_EMPRESA));
		cp.setNroServicio(rs.getString(Colecciones.servicio.NROSERVICIO));
		cp.setIdOrdenCarga(rs.getString(Colecciones.OrdenCargaDet.ID_ORDEN_CARGA));
		cp.setIdServicio(rs.getString(Colecciones.OrdenCargaDet.ID_SERVICIO));
		cp.setNombreClienteRemite(rs.getString(Colecciones.servicio.NOMBRECLIENTEREMITE));
		cp.setNombreClienteDestino(rs.getString(Colecciones.servicio.NOMBRECLIENTEDESTINO));
		cp.setCantBultos(rs.getDouble(8));
		cp.setPesoTotal(rs.getDouble(9));
		cp.setValorDeclaradoTotal(rs.getDouble(10));
		cp.setMontoSeguroTotal(rs.getDouble(11));
		cp.setDescripcion(rs.getString(Colecciones.servicioDet.DESCRIPCIONENVIO));
		cp.setLocalidad(rs.getString(Colecciones.Clientes.LOCALIDAD));
		cp.setProvincia(rs.getString(Colecciones.Clientes.PROVINCIA));
		cp.setNroDocumento(rs.getString(Colecciones.servicioDet.NRO_COMPROBANTE));
	}

}
