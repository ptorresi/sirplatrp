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
import entities.Chofer;
import entities.Usuario;

public class ChoferDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(ChoferDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public ChoferDAO() {
		
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public ChoferDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	/**
	 * Sentencias SQL
	 */
		private static final String SQL_BASE = "SELECT * FROM " + Colecciones.choferes.NOMBRE_TABLA ;
		
		private static final String BY_EMPRESA = Colecciones.choferes.EMPRESA + " = ? ";
		
		private static final String BY_UBICACION = Colecciones.choferes.UBICACION + " = ? ";
		
		private static final String BY_USUARIO = Colecciones.choferes.USERNAME + " = ? ";
		
		private static final String BY_ID = Colecciones.choferes.ID + " = ? ";
		
		private static final String BY_NOMBRE = Colecciones.choferes.NOMBRE + " = ? AND " 
		+ Colecciones.choferes.APELLIDO + " = ? ";
		
		private static final String BY_NROREGISTRO = Colecciones.choferes.NUMERO_REGISTRO + " = ? ";

		@Override
		public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
			// TODO Auto-generated method stub
			return null;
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
		public Object CargarClase(Object o, Usuario usuario) throws SQLException {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public List<?> Listar(Usuario usuario) throws SQLException {
			List<Chofer> listaChoferes = new ArrayList<Chofer>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Chofer chofer = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					chofer=new Chofer();
					CargarDatos(chofer,rs,usuario);
					listaChoferes.add(chofer);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de choferes - " + e.getMessage() 
				+ e.getCause());
				listaChoferes = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			log.debug("Se genero la lista de choferes " + listaChoferes);
			
			return listaChoferes;
			
			
		}

		private void CargarDatos(Chofer chofer, ResultSet rs, Usuario usuario) throws SQLException {
			chofer.setIdChoferes(rs.getString(Colecciones.choferes.ID));
			chofer.setNombre(rs.getString(Colecciones.choferes.NOMBRE));
			chofer.setApellido(rs.getString(Colecciones.choferes.APELLIDO));
			chofer.setNroRegistro(rs.getString(Colecciones.choferes.NUMERO_REGISTRO));
			chofer.setCategoria(rs.getString(Colecciones.choferes.CATEGORIA_REGISTRO));
			chofer.setVencimiento(rs.getDate(Colecciones.choferes.VENCIMIENTO_REGISTRO));
			chofer.setEmail(rs.getString(Colecciones.choferes.EMAIL));
			chofer.setCalle(rs.getString(Colecciones.choferes.CALLE));
			chofer.setNumero(rs.getString(Colecciones.choferes.NUMERO));
			chofer.setPiso(rs.getInt(Colecciones.choferes.PISO));
			chofer.setDto(rs.getString(Colecciones.choferes.DTO));
			chofer.setCodPost(rs.getString(Colecciones.choferes.CODIGO_POSTAL));
			chofer.setLocalidad(rs.getString(Colecciones.choferes.LOCALIDAD));
			chofer.setProvincia(rs.getString(Colecciones.choferes.PROVINCIA));
			chofer.setPais(rs.getString(Colecciones.choferes.PAIS));
			chofer.setIdUbicacion(rs.getString(Colecciones.choferes.UBICACION));
			chofer.setUserName(rs.getString(Colecciones.choferes.USERNAME));
			chofer.setIdEmpresa(rs.getString(Colecciones.choferes.EMPRESA));
			
			
			log.debug("Se genero registro de la lista de choferes: " + chofer.toString());
			
		}

	
	/**
	 * 
	 */

}
