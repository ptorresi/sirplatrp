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
import entities.Cliente;
import entities.Movil;
import entities.Usuario;
import tools.Tools;

public class ListaPrecioDetalleDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(ListaPrecioDetalleDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public ListaPrecioDetalleDAO() {
		
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public ListaPrecioDetalleDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	/**
	 * Sentencias SQL
	 */
		private static final String SQL_BASE = "SELECT * FROM " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA ;
		
		private static final String LIMITEMIN = Colecciones.listaPreciosDetalle.LIMITEMIN + " = ? ";
		
		private static final String ID_LISTA_PRECIO = Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = ? ";
		
		private static final String LIMITEMAX = Colecciones.listaPreciosDetalle.LIMITEMAX + " = ? ";
		
		private static final String BY_ID = Colecciones.listaPreciosDetalle.ID + " = ? ";
		
		private static final String TIPOMAGNITUD = Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = ? ";
		
		private static final String PRECIO = Colecciones.listaPreciosDetalle.PRECIO + " = ? ";
		
		private static final String ESFRAGIL = Colecciones.listaPreciosDetalle.ESFRAGIL + " = ? ";


		private static final String SQL_INSERT =
				"INSERT INTO " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + " ( "
				+ Colecciones.listaPreciosDetalle.ID + ", "
				+ Colecciones.listaPreciosDetalle.LIMITEMIN + ", "
				+ Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + ", "
				+ Colecciones.listaPreciosDetalle.LIMITEMAX + ", "
				+ Colecciones.listaPreciosDetalle.TIPOMAGNITUD + ", "
				+ Colecciones.listaPreciosDetalle.PRECIO + ", "
				+ Colecciones.listaPreciosDetalle.ESFRAGIL + 
				" ) VALUES (?, ?, ?, ?, ?, ?, ?)";
		

		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA +
				" SET " + Colecciones.listaPreciosDetalle.LIMITEMIN + " = ? , "
				+ Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = ? , "
				+ Colecciones.listaPreciosDetalle.LIMITEMAX + " = ? , "
				+ Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = ? , "
				+ Colecciones.listaPreciosDetalle.PRECIO + " = ? , "
				+ Colecciones.listaPreciosDetalle.ESFRAGIL + " = ? , "
				+ " WHERE " + Colecciones.listaPreciosDetalle.ID + " = ?";
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA
				+ " WHERE " + Colecciones.listaPreciosDetalle.ID + " = ?" ;

		
		@Override
		public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;
			Integer registrosAfectados = 0;
			ListaPreciodet listaPrecio = new ListaPreciodet();
			ListaPreciodet retorno = null;
			listaPrecio = (ListaPreciodet) o;
			String auxId="";
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_INSERT);
			auxId = Tools.newId();
			
			ps.setString(1, auxId);
			ps.setString(2, listaPrecio.getNombreLista());
			ps.setString(3, listaPrecio.getFechaCreacion());
			ps.setString(4, listaPrecio.getEstaActiva());
			ps.setString(5, listaPrecio.getCategoria());
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				listaPrecio.setIdChoferes(auxId);
				listaPrecio.setUserName(usuario.getUserName());
				listaPrecio.setIdEmpresa(usuario.getEmpresa().getIdEmpresa());
				listaPrecio.setIdUbicacion(usuario.getUbicacion().getIdUbicacion());
				
				retorno = listaPrecio;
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
			ListaPreciodet listaPrecio = new ListaPreciodet();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPreciodet) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_UPDATE);
//			ps.setString(1, auxId);
			ps.setString(1, listaPrecio.getNombreLista());
			ps.setString(2, listaPrecio.getFechaCreacion());
			ps.setString(3, listaPrecio.getEstaActiva());
			ps.setString(4, listaPrecio.getCategoria());
			
			
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la modificacion del chofer " + listaPrecio.toString());
			
			return retorno;
		}

		@Override
		public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
			//Defino un objeto cliente 
			ListaPreciodet listaPrecio = new ListaPreciodet();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPreciodet) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
			
			ps = cnn.prepareStatement(SQL_DELETE);
			ps.setString(1, listaPrecio.getIdListaPrecio());
//			revisarlineacodigoarriba
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la baja del cliente " + listaPrecio.toString());
			
			
			
			
			return retorno;
		}
		public List<ListaPreciodet> ListarPorUbicacion(String idUbicacion, Usuario usuario) throws SQLException{
			List<ListaPreciodet> listaPrecios = new ArrayList<ListaPreciodet>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPreciodet listaPrecio = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_UBICACION);
				ps.setString(1, idUbicacion);
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio = new ListaPreciodet();
					CargarDatos(listaPrecio, rs, usuario);
					listaPrecios.add(listaPrecio);
				}	
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error("Error al generar la lista de Equipos por Ubicacion " + e.getMessage() + " " + e.getCause());
				listaPrecios = null;
			} finally {
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
			
			log.info("Se genero la lista de moviles por ubicacion " + listaPrecios.toString());
			return listaPrecios;
			
		}


		@Override
		public Object CargarClase(Object o, Usuario usuario) throws SQLException {
			ListaPreciodet listaPrecio = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			listaPrecio=(ListaPreciodet)o;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
			ps.setString(1, listaPrecio.getIdListaPrecio());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				CargarDatos(listaPrecio, rs, usuario);
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			return (Object) listaPrecio;
		}
		
		public ListaPrecio CargarClase(String nombre, String fechaCreacion, Usuario usuario) throws SQLException {
			ListaPreciodet retorno = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + NOMBRE_LISTA + " AND " + FECHA_DE_CREACION + " AND " + BY_EMPRESA );
			ps.setString(1, nombre);
			ps.setString(2, fechaCreacion);
			ps.setString(3, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				retorno=new ListaPreciodet();
				CargarDatos(retorno, rs, usuario);
				
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			if (retorno!=null) {
				log.info("Retorno el objeto de Chofer cargado: " + retorno.toString());
			} else {
				log.info("No se encontro el Chofer buscado");
			}
			
			
			return retorno;
			
			
		}

		@Override
		public List<?> Listar(Usuario usuario) throws SQLException {
			List<ListaPreciodet> listaChoferes = new ArrayList<ListaPreciodet>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPreciodet listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio=new ListaPreciodet();
					CargarDatos(listaPrecio,rs,usuario);
					listaChoferes.add(listaPrecio);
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

		private void CargarDatos(ListaPreciodet listaPrecio, ResultSet rs, Usuario usuario) throws SQLException {
			listaPrecio.setIdListaPrecio(rs.getString(Colecciones.listaPreciosDetalle.ID));
			listaPrecio.setNombreLista(rs.getString(Colecciones.listaPreciosDetalle.NOMBRE_TABLA));
			listaPrecio.setTipoMagintud(rs.getString(Colecciones.listaPreciosDetalle.TIPOMAGNITUD));		
			
			log.debug("Se genero registro de la lista de choferes: " + listaPrecio.toString());
			
		}

		

		

	
	/**
	 * 
	 */

}
