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
	private static final String SQL_COUNT = "SELECT COUNT(" + Colecciones.bultos.ID + ") as cantidad FROM " + Colecciones.bultos.NOMBRE_TABLA;
	
	private static final String SQL_INSERT = "INSERT INTO " + Colecciones.bultos.NOMBRE_TABLA + " ( " 
			+ Colecciones.bultos.ID + " , "
			+ Colecciones.bultos.ID_EMPRESA + " , "
			+ Colecciones.bultos.ID_ORDEN_CARGA + " , "
			+ Colecciones.bultos.ID_ORDEN_CARGA_DET + " , "
			+ Colecciones.bultos.ID_SERVDET + " , "
			+ Colecciones.bultos.ID_SERVICIO + " , "
			+ Colecciones.bultos.ID_UBICACION + " ) VALUES ( ?, ?, ?, ?, ?, ?, ? )";
	
	private static final String SQL_ENVIAR = "UPDATE " + Colecciones.bultos.NOMBRE_TABLA + " SET "
			 + Colecciones.bultos.ID_ORDEN_CARGA + " = ?, "
		     + Colecciones.bultos.ID_ORDEN_CARGA_DET + " = ? "
		     + " WHERE " + Colecciones.bultos.ID + " = ?";
	
	private static final String SQL_UPDATE = "UPDATE " + Colecciones.bultos.NOMBRE_TABLA + " SET "
	        + Colecciones.bultos.ID_EMPRESA + " = ?, "
	        + Colecciones.bultos.ID_ORDEN_CARGA + " = ?, "
	        + Colecciones.bultos.ID_ORDEN_CARGA_DET + " = ?, "
	        + Colecciones.bultos.ID_SERVDET + " = ?, "
	        + Colecciones.bultos.ID_SERVICIO + " = ?, "
	        + Colecciones.bultos.ID_UBICACION + " = ? WHERE " + Colecciones.bultos.ID + " = ?";

	private static final String SQL_BULTOS_DESPACHADOS = "SELECT "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA_DET + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_UBICACION + ", "
			+ Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + ", "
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
			+ Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA 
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
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.VALORDECLARADO + " , " 
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicio.MONTO_TOTAL + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.MONTOSEGURO  + " , "
			+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID 
			+ " FROM " + Colecciones.bultos.NOMBRE_TABLA + " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA 
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID
			+ " INNER JOIN " + Colecciones.servicio.NOMBRE_TABLA
			+ " ON " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + " = " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
			+ " WHERE " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_EMPRESA + " like ? "
			+ " AND " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.SEDESPACHO + " = ? "
			+ " AND " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.SEFRACCIONA + " = ? "
			+ " AND " + Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " is null ";
	
	private static final String BY_ID_BULTO = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID + " = ?";
	private static final String BY_ID_SERV = Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID + " = ?";
	private static final String BY_BULTOS_ID_SERV = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVICIO + " = ?";
	private static final String BY_ID_SERVDET = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_SERVDET + " = ?";
	private static final String BY_SIN_DESPACHO = Colecciones.bultos.NOMBRE_TABLA + "." + Colecciones.bultos.ID_ORDEN_CARGA + " is null";
			
	
	@Override
	public Boolean AgregarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		Bulto bulto = new Bulto();
		
		bulto = (Bulto) o;
		Boolean retorno = false;
		
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_INSERT);
		
		
		ps.setString(1, bulto.getIdbultos());
		ps.setString(2, bulto.getIdempresa());
		ps.setString(3, bulto.getIdordencarga());
		ps.setString(4, bulto.getIdordencargadet());
		ps.setString(5, bulto.getIdservdet());
		ps.setString(6, bulto.getIdservicio());
		ps.setString(7, bulto.getIdubicacion());
		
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
		
		ps.setString(7, bulto.getIdbultos());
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

	        String query = "DELETE FROM " + Colecciones.bultos.NOMBRE_TABLA + " WHERE " + Colecciones.bultos.ID_SERVICIO + " = ?";
	        ps = cnn.prepareStatement(query);
	        ps.setString(1, idServicio);

	        registrosAfectados = ps.executeUpdate();

	        retorno = registrosAfectados > 0;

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
		// TODO Auto-generated method stub
		return null;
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
				
				bulto.setIdBulto(rs.getString(1));
				bulto.setCantidad(rs.getInt(2));
				bulto.setDescripcion(rs.getString(3));
				bulto.setPeso(rs.getDouble(4));
				bulto.setSedespacho(rs.getInt(5));
				bulto.setVolumen(rs.getDouble(6));
				bulto.setIdServicio(rs.getString(7));
				bulto.setNroServicio(rs.getString(8));
				bulto.setFechaSolicitud(rs.getDate(9));
				bulto.setSeFracciona(rs.getInt(10));
				bulto.setNombreClienteDestino(rs.getString(11));
				bulto.setApellidoClienteDestino(rs.getString(12));
				bulto.setDomicilioClienteDestino(rs.getString(13));
				bulto.setValorDeclarado(rs.getDouble(14));
				bulto.setMontoTotal(rs.getDouble(15));
				bulto.setMontoSeguro(rs.getDouble(16));
				bulto.setIdServicioDet(rs.getString(17));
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
	
	public List<BeanBultosDespacho> ListarBultosDespachados(Usuario usuario, String idEnvio){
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
				
				bulto.setIdBulto(rs.getString(1));
				bulto.setCantidad(rs.getInt(2));
				bulto.setDescripcion(rs.getString(3));
				bulto.setPeso(rs.getDouble(4));
				bulto.setSedespacho(rs.getInt(5));
				bulto.setVolumen(rs.getDouble(6));
				bulto.setIdServicio(rs.getString(7));
				bulto.setNroServicio(rs.getString(8));
				bulto.setFechaSolicitud(rs.getDate(9));
				bulto.setSeFracciona(rs.getInt(10));
				bulto.setNombreClienteDestino(rs.getString(11));
				bulto.setApellidoClienteDestino(rs.getString(12));
				bulto.setDomicilioClienteDestino(rs.getString(13));
				bulto.setValorDeclarado(rs.getDouble(14));
				bulto.setMontoTotal(rs.getDouble(15));
				bulto.setMontoSeguro(rs.getDouble(16));
				bulto.setIdServicioDet(rs.getString(17));
				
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
		b.setIdempresa(rs.getString(Colecciones.bultos.ID_EMPRESA));
		b.setIdubicacion(rs.getString(Colecciones.bultos.ID_UBICACION));
		
	}
}
