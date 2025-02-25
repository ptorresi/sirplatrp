package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.apache.xalan.templates.ElemForEach;

import colecciones.Colecciones;
import entities.Configuracion;
import entities.Empresa;
import entities.Usuario;
import entities.beans.BeanConfiguracion;
import tools.Tools;

public class ConfiguracionDAO extends FuncionesConex  implements Serializable {

	private static final Logger log = Logger.getLogger(ConfiguracionDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public ConfiguracionDAO(Connection connTrans) {
	
		this.connTrans = connTrans;
	}

	public ConfiguracionDAO() {
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	
	/**
	 * Sentencias SQL
	 * 
	 * 
	 */
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.configuracion.NOMBRE_TABLA ;
	
	private static final String BY_ID = Colecciones.configuracion.ID_CONFIGURACION + " = ? ";
	
	private static final String BY_NOMBRE = Colecciones.configuracion.NOMBRE_CONFIGURACION + " = ? ";
	
	private static final String BY_CODIGO = Colecciones.configuracion.CODIGO_CONFIGURACION + " = ? ";
	
	private static final String BY_EMPRESA = Colecciones.configuracion.ID_EMPRESA + " = ? ";
	
	private static final String BY_UBICACION = Colecciones.configuracion.ID_UBICACION + " = ? ";
	
	private static final String BY_NOT_UBICACION = Colecciones.configuracion.ID_UBICACION + " != ? ";
	
	private static final String BY_CODIGO_UBICACION = Colecciones.configuracion.CODIGO_UBICACION + " = ? ";
	
	public static final String SQL_INSERT =
		        "INSERT INTO " + Colecciones.configuracion.NOMBRE_TABLA + " (" +
		        		Colecciones.configuracion.ID_CONFIGURACION + ", " +
		        		Colecciones.configuracion.NOMBRE_CONFIGURACION + ", " +
		        		Colecciones.configuracion.VALOR_CONFIGURABLE + ", " +
		        		Colecciones.configuracion.DESCRIPCION + ", " +
		        		Colecciones.configuracion.CODIGO_CONFIGURACION + ", " +
		        		Colecciones.configuracion.ID_EMPRESA + ", " +
		        		Colecciones.configuracion.ID_UBICACION + ", " +
		        		Colecciones.configuracion.CODIGO_UBICACION + ", " +
		        		Colecciones.configuracion.INICIO_TALONARIO + ", " +
		        		Colecciones.configuracion.FINAL_TALONARIO + ", " + 
		        		Colecciones.configuracion.CANTIDAD_COPIAS + ", " + 
		        		Colecciones.configuracion.FECHA_VTO_TALONARIO + ", " +
		        		Colecciones.configuracion.ESTA_HABILITADO + ") " +
		        		"VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	
	public static final String SQL_UPDATE =
	        "UPDATE " + Colecciones.configuracion.NOMBRE_TABLA + " SET " +
	        		Colecciones.configuracion.NOMBRE_CONFIGURACION + " = ?, " +
	        		Colecciones.configuracion.VALOR_CONFIGURABLE + " = ?, " +
	        		Colecciones.configuracion.DESCRIPCION + " = ?, " +
	        		Colecciones.configuracion.CODIGO_CONFIGURACION + " = ?, " +
	        		Colecciones.configuracion.ID_EMPRESA + " = ?, " +
	        		Colecciones.configuracion.ID_UBICACION + " = ?, " +
	        		Colecciones.configuracion.CODIGO_UBICACION + " = ?, " +
	        		Colecciones.configuracion.INICIO_TALONARIO + " = ?, " +
	        		Colecciones.configuracion.FINAL_TALONARIO + " = ?, " +
	        		Colecciones.configuracion.CANTIDAD_COPIAS + " = ?, " +
	        		//Colecciones.configuracion.FECHA_VTO_TALONARIO + " = ?, " +
	        		Colecciones.configuracion.ESTA_HABILITADO + " = ? " +
	        		"WHERE " + Colecciones.configuracion.ID_CONFIGURACION + " = ?";
	
	public static final String SQL_DELETE =
	        "DELETE FROM " + Colecciones.configuracion.NOMBRE_TABLA + " WHERE " + Colecciones.configuracion.ID_CONFIGURACION + " = ?";

	public static final String SQL_UPDATE_FECHA_VTO = 
			"UPDATE " + Colecciones.configuracion.NOMBRE_TABLA + " SET " + 
					Colecciones.configuracion.FECHA_VTO_TALONARIO + " = ? " +
					"WHERE " + Colecciones.configuracion.ID_CONFIGURACION + " = ?";
	
	
	public String insertarConfiguracion(Configuracion configuracion, Usuario usuario) throws SQLException {
		Configuracion conf = (Configuracion) AgregarDatos((Object) configuracion, usuario);
		return conf.getIdConfiguracion();
	}
	
	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;
		    String id = Tools.newId();
		    Configuracion resultado = null;
		    resultado = (Configuracion) o;
		    try {
		    	
		    	cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
		        ps = cnn.prepareStatement(SQL_INSERT);
		        ps.setString(1, id);
		        ps.setString(2, resultado.getNombreConfiguracion());
		        ps.setString(3, resultado.getValorConfigurable());
		        ps.setString(4, resultado.getDescripcion());
		        ps.setDouble(5, resultado.getCodigoConfiguracion());
		        ps.setString(6, resultado.getIdEmpresa());
		        ps.setString(7, resultado.getIdUbicacion());
		        ps.setString(8, resultado.getCodUbicacion());
		        ps.setDouble(9, resultado.getInicioTalonario());
		        ps.setDouble(10, resultado.getFinTalonario());
		        ps.setInt(11, resultado.getCantCopiasImpre());
		        ps.setDate(12, resultado.getFechaVtoTalonario());
		        ps.setInt(13,resultado.getHabilitado());
		        
		     
		        int filasAfectadas = ps.executeUpdate();

		        if (filasAfectadas > 0) {
		            resultado.setIdConfiguracion(id);
		            log.debug("Se dio de alta el objeto configuracion" + resultado.toString());
		        }

		        
		    } catch (SQLException e) {
		        log.error("Error al agregar datos: " + resultado.toString() + e.getMessage() + e.getCause());
		    }finally {
		    	Conex.close(ps);
		    	if(connTrans==null) {
					Conex.close(cnn);
				}
				
		    }

		    return resultado;
		}

	

	@Override
	public boolean ModificarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		boolean retorno = false;
		PreparedStatement ps = null;
		Configuracion resultado = null;
		resultado = (Configuracion) o;
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_UPDATE);
			ps.setString(1, resultado.getNombreConfiguracion());
	        ps.setString(2, resultado.getValorConfigurable());
	        ps.setString(3, resultado.getDescripcion());
	        ps.setDouble(4, resultado.getCodigoConfiguracion());
	        ps.setString(5, resultado.getIdEmpresa());
	        ps.setString(6, resultado.getIdUbicacion());
	        ps.setString(7, resultado.getCodUbicacion());
	        ps.setDouble(8, resultado.getInicioTalonario());
	        ps.setDouble(9, resultado.getFinTalonario());
	        ps.setInt(10, resultado.getCantCopiasImpre());
	        ps.setInt(11,resultado.getHabilitado());
			ps.setString(12, resultado.getIdConfiguracion());
			
			int filasAfectadas = ps.executeUpdate();
			
			if ( filasAfectadas > 0) {
				retorno=true;
				log.debug("Se modifico el objeto Configuracion " + resultado.toString());
			}
		} catch(SQLException e) {
			log.error("Error al modificar el registro de configuracion." + e.getMessage() + e.getCause());
		}finally {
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
		boolean retorno = false;
		PreparedStatement ps = null;
		Configuracion configuracion = null;
		configuracion = (Configuracion) o;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_DELETE);
			
			ps.setString(1, configuracion.getIdConfiguracion());
			int filasAfectadas = ps.executeUpdate();
			
			if (filasAfectadas>1) {
				log.debug("Se elimino el objeto Configuracion");
				retorno=true;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
		}
		
				
		return retorno;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		Configuracion configuracion=null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		configuracion = (Configuracion)o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement( SQL_BASE +  " WHERE " + BY_ID);
		ps.setString(1,configuracion.getIdConfiguracion());
		rs=ps.executeQuery();
		
		while(rs.next()) {
			CargarDatosConfiguracion(configuracion, rs, usuario);
		}
		
		return configuracion;
	}
	
	public Object CargarClaseByNombreEmpUbi(Object o, Usuario usuario) throws SQLException {
		Configuracion configuracion = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		configuracion=(Configuracion) o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRE + " AND " + BY_EMPRESA + " AND " + BY_UBICACION);
		ps.setString(1, configuracion.getNombreConfiguracion());
		ps.setString(2, usuario.getEmpresa().getIdEmpresa());
		ps.setString(3, usuario.getUbicacion().getIdUbicacion());
		
		rs=ps.executeQuery();
		while(rs.next()) {
			CargarDatosConfiguracion(configuracion,rs,usuario);
		}
		
		return configuracion;
	}
	
	public Object CargarClaseByNombreEmpUbiConCNN(Object o, Usuario usuario, Connection cnn) throws SQLException {
	    Configuracion configuracion = (Configuracion) o;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        // Preparar la consulta SQL utilizando la conexión pasada como parámetro
	        ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRE + " AND " + BY_EMPRESA + " AND " + BY_UBICACION);
	        ps.setString(1, configuracion.getNombreConfiguracion());
	        ps.setString(2, usuario.getEmpresa().getIdEmpresa());
	        ps.setString(3, usuario.getUbicacion().getIdUbicacion());

	        // Ejecutar la consulta y cargar los datos
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            CargarDatosConfiguracion(configuracion, rs, usuario);
	        }

	    } catch (SQLException e) {
	        log.error("Error al cargar la configuración por nombre, empresa y ubicación: " + e.getMessage(), e);
	        throw e; // Relanzamos la excepción para que el manejador superior pueda gestionarla
	    } finally {
	        // Cerrar ResultSet y PreparedStatement
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException e) {
	                log.error("Error al cerrar el ResultSet: " + e.getMessage(), e);
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException e) {
	                log.error("Error al cerrar el PreparedStatement: " + e.getMessage(), e);
	            }
	        }
	    }

	    return configuracion;
	}

	
	public Object CargarClaseByNombreEmpUbi(Object o, Empresa empresa, String codUbicacion) throws SQLException {
		Configuracion configuracion = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		configuracion=(Configuracion) o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRE + " AND " + BY_EMPRESA + " AND " + BY_CODIGO_UBICACION);
		ps.setString(1, configuracion.getNombreConfiguracion());
		ps.setString(2, empresa.getIdEmpresa());
		ps.setString(3, codUbicacion);
		
		rs=ps.executeQuery();
		while(rs.next()) {
			CargarDatosConfiguracion(configuracion,rs,null);
		}
		
		return configuracion;
	}
	
	
	public Configuracion CargarClase(Object o, String idEmpresa, String idUbicacion) throws SQLException {
		Configuracion configuracion = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		configuracion=(Configuracion) o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRE + " AND " + BY_EMPRESA + " AND " + BY_UBICACION);
		ps.setString(1, configuracion.getNombreConfiguracion());
		ps.setString(2, idEmpresa);
		ps.setString(3, idUbicacion);
		
		rs=ps.executeQuery();
		while(rs.next()) {
			CargarDatosConfiguracion(configuracion,rs,null);
		}
		
		Conex.close(rs);
		Conex.close(ps);
		
		if(connTrans == null) {
			Conex.close(cnn);
		}
		
		
		
		
		return configuracion;
	}
	
	private List<Configuracion> Listar(Usuario usuario, String codigoConfig) throws SQLException{
		List<Configuracion>configuraciones = new ArrayList<Configuracion>();
		Connection cnn = null;
		PreparedStatement ps=null;
		ResultSet rs = null;
		Configuracion configuracion = null;
		
		try {
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA + " AND " + BY_UBICACION);
		ps.setString(1, usuario.getEmpresa().getIdEmpresa());
		ps.setString(2, codigoConfig);
		rs=ps.executeQuery();
		while(rs.next()) {
			configuracion = new Configuracion();
			CargarDatosConfiguracion(configuracion,rs,usuario);
			configuraciones.add(configuracion);
		}
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		
		return configuraciones;
		
	}
	

	
	public List<Configuracion> ListarFiltrandoDocumentos(Usuario usuario, String codigoConfig) throws SQLException{
		List<Configuracion>configuraciones = new ArrayList<Configuracion>();
		Connection cnn = null;
		PreparedStatement ps=null;
		ResultSet rs = null;
		Configuracion configuracion = null;
		
		try {
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA + " AND " + BY_NOT_UBICACION);
		ps.setString(1, usuario.getEmpresa().getIdEmpresa());
		ps.setString(2, codigoConfig);
		rs=ps.executeQuery();
		while(rs.next()) {
			configuracion = new Configuracion();
			CargarDatosConfiguracion(configuracion,rs,usuario);
			configuraciones.add(configuracion);
		}
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		
		return configuraciones;
		
	}
	
	
	
	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		List<Configuracion>configuraciones = new ArrayList<Configuracion>();
		Connection cnn = null;
		PreparedStatement ps=null;
		ResultSet rs = null;
		Configuracion configuracion = null;
		
		try {
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
		ps.setString(1, usuario.getEmpresa().getIdEmpresa());
		rs=ps.executeQuery();
		while(rs.next()) {
			configuracion = new Configuracion();
			CargarDatosConfiguracion(configuracion,rs,usuario);
			configuraciones.add(configuracion);
		}
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		
		return configuraciones;
	}

	public BeanConfiguracion CargarBeanConfiguracion(Usuario usuarioLogin) throws SQLException {
		BeanConfiguracion bC = new BeanConfiguracion();
		List<Configuracion>configuraciones = new ArrayList<Configuracion>();
		
		configuraciones=Listar(usuarioLogin, "XXIV");
		
		for(Configuracion cnf :configuraciones) {
		      switch(cnf.getNombreConfiguracion()) {
		      case "MUESTROSEGURO":
		    	  bC.setMostrarSeguro(!cnf.getValorConfigurable().equals(null)?cnf.getValorConfigurable():"TO");
		    	  break;
		      case "MUESTROIVA":
		    	  bC.setMostrarIva(!cnf.getValorConfigurable().equals(null)?cnf.getValorConfigurable():"TO");
		    	  break;
		      case "MUESTRODTO":
		    	  bC.setMostrarDescuento(!cnf.getValorConfigurable().equals(null)?cnf.getValorConfigurable():"TO" );
		    	  break;
		      }
		    }
		
		if(bC.getMostrarIva()==null) {
			bC.setMostrarIva("TO");
		}
		if(bC.getMostrarDescuento()==null) {
			bC.setMostrarDescuento("TO");
		}
		if(bC.getMostrarSeguro()==null) {
			bC.setMostrarSeguro("TO");
		}
		return bC;
		
	}
	
	private void CargarDatosConfiguracion(Configuracion configuracion, ResultSet rs, Usuario usuario) throws SQLException {
		
		configuracion.setIdConfiguracion(rs.getString(Colecciones.configuracion.ID_CONFIGURACION));
		configuracion.setNombreConfiguracion(rs.getString(Colecciones.configuracion.NOMBRE_CONFIGURACION));
		configuracion.setValorConfigurable(rs.getString(Colecciones.configuracion.VALOR_CONFIGURABLE));
		configuracion.setDescripcion(rs.getString(Colecciones.configuracion.DESCRIPCION));
		configuracion.setCodigoConfiguracion(rs.getInt(Colecciones.configuracion.CODIGO_CONFIGURACION));
		configuracion.setIdEmpresa(rs.getString(Colecciones.configuracion.ID_EMPRESA));
		configuracion.setIdUbicacion(rs.getString(Colecciones.configuracion.ID_UBICACION));
		configuracion.setCodUbicacion(rs.getString(Colecciones.configuracion.CODIGO_UBICACION));
		configuracion.setInicioTalonario(rs.getDouble(Colecciones.configuracion.INICIO_TALONARIO));
		configuracion.setFinTalonario(rs.getDouble(Colecciones.configuracion.FINAL_TALONARIO));
		configuracion.setCantCopiasImpre(rs.getInt(Colecciones.configuracion.CANTIDAD_COPIAS));
		configuracion.setFechaVtoTalonario(rs.getDate(Colecciones.configuracion.FECHA_VTO_TALONARIO));
		configuracion.setHabilitado(rs.getInt(Colecciones.configuracion.ESTA_HABILITADO));
		
	}
	//**********
	
	
	


	
}
