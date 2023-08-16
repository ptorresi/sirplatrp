package database;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import entities.Bulto;
import entities.Servicio;
import entities.Usuario;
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
		
	
	private static final String SQL_INSERT = "INSERT INTO " + Colecciones.bultos.NOMBRE_TABLA + " ( " 
			+ Colecciones.bultos.ID + " , "
			+ Colecciones.bultos.ID_EMPRESA + " , "
			+ Colecciones.bultos.ID_ORDEN_CARGA + " , "
			+ Colecciones.bultos.ID_ORDEN_CARGA_DET + " , "
			+ Colecciones.bultos.ID_SERVDET + " , "
			+ Colecciones.bultos.ID_SERVICIO + " , "
			+ Colecciones.bultos.ID_UBICACION + " ) VALUES ( ?, ?, ?, ?, ?, ?, ? )";
	
	private static final String SQL_UPDATE = "UPDATE " + Colecciones.bultos.NOMBRE_TABLA + " SET "
	        + Colecciones.bultos.ID_EMPRESA + " = ?, "
	        + Colecciones.bultos.ID_ORDEN_CARGA + " = ?, "
	        + Colecciones.bultos.ID_ORDEN_CARGA_DET + " = ?, "
	        + Colecciones.bultos.ID_SERVDET + " = ?, "
	        + Colecciones.bultos.ID_SERVICIO + " = ?, "
	        + Colecciones.bultos.ID_UBICACION + " = ? WHERE " + Colecciones.bultos.ID + " = ?";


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

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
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

	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
