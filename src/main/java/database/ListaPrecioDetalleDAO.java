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
import entities.Empresa;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import tools.Tools;
import entities.ListaPrecioDetalle;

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
		
		private static final String BY_LIMITEMIN = Colecciones.listaPreciosDetalle.LIMITEMIN + " = ? ";
		
		private static final String BY_ID_LISTA_PRECIO = Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = ? ";
		
		private static final String BY_LIMITEMAX = Colecciones.listaPreciosDetalle.LIMITEMAX + " = ? ";
		
		private static final String BY_ID = Colecciones.listaPreciosDetalle.ID + " = ? ";
		
		private static final String BY_TIPOMAGNITUD = Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = ? ";
		
		private static final String BY_PRECIO = Colecciones.listaPreciosDetalle.PRECIO + " = ? ";
		
		private static final String BY_ESFRAGIL = Colecciones.listaPreciosDetalle.ESFRAGIL + " = ? ";
		
		private static final String BY_PRECIO_FINAL = Colecciones.listaPreciosDetalle.PRECIO_FINAL + " = ? ";


		private static final String SQL_INSERT =
				"INSERT INTO " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + " ( "
				+ Colecciones.listaPreciosDetalle.ID + ", "
				+ Colecciones.listaPreciosDetalle.LIMITEMIN + ", "
				+ Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + ", "
				+ Colecciones.listaPreciosDetalle.LIMITEMAX + ", "
				+ Colecciones.listaPreciosDetalle.TIPOMAGNITUD + ", "
				+ Colecciones.listaPreciosDetalle.PRECIO + ", "
				+ Colecciones.listaPreciosDetalle.ESFRAGIL + ", "
				+ Colecciones.listaPreciosDetalle.IMPUESTO1 + ", "
				+ Colecciones.listaPreciosDetalle.IMPUESTO2 + ", "
				+ Colecciones.listaPreciosDetalle.PRECIO_FINAL + ", "
				+ Colecciones.listaPreciosDetalle.FORMULA +
				" ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		

		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA +
				" SET " + Colecciones.listaPreciosDetalle.LIMITEMIN + " = ? , "
				+ Colecciones.listaPreciosDetalle.LIMITEMAX + " = ? , "
				+ Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = ? , "
				+ Colecciones.listaPreciosDetalle.PRECIO + " = ? , "
				+ Colecciones.listaPreciosDetalle.ESFRAGIL + " = ? , "
				+ Colecciones.listaPreciosDetalle.IMPUESTO1 + "= ? , "
				+ Colecciones.listaPreciosDetalle.IMPUESTO2 + "= ? , "
				+ Colecciones.listaPreciosDetalle.PRECIO_FINAL + "= ? , "
				+ Colecciones.listaPreciosDetalle.FORMULA + "= ? "
				+ " WHERE " + Colecciones.listaPreciosDetalle.ID + " = ?";
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA
				+ " WHERE " + Colecciones.listaPreciosDetalle.ID + " = ?" ;
		
		private static final String SQL_DELETE_BY_ID_LISTA = 
				"DELETE FROM " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA
				+ " WHERE " + Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = ?" ;
		

		
		@Override
		public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;
			Integer registrosAfectados = 0;
			ListaPrecioDetalle listaPrecio = new ListaPrecioDetalle();
			ListaPrecioDetalle retorno = null;
			listaPrecio = (ListaPrecioDetalle) o;
			String auxId="";
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_INSERT);
			auxId = Tools.newId();
			
			ps.setString(1, auxId);
			ps.setDouble(2, listaPrecio.getLimitemin());
			ps.setString(3, listaPrecio.getIdListaPrecio());
			ps.setDouble(4, listaPrecio.getLimitemax());
			ps.setString(5, listaPrecio.getTipomagnitud());
			ps.setDouble(6, listaPrecio.getPrecio());
			ps.setInt(7, ( listaPrecio.getEsfragil()?1:0));
			ps.setDouble(8, listaPrecio.getImpuesto1());
			ps.setDouble(9, listaPrecio.getImpuesto2());
			ps.setDouble(10, listaPrecio.getPrecioTotal());
			ps.setString(11, listaPrecio.getFormula());
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				retorno = (ListaPrecioDetalle) o;
				retorno.setIdListaPrecioDet(auxId);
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
			ListaPrecioDetalle listaPrecio = new ListaPrecioDetalle();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPrecioDetalle) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_UPDATE);
			
			
//			ps.setString(1, auxId);
			ps.setDouble(1, listaPrecio.getLimitemin());
			ps.setDouble(2, listaPrecio.getLimitemax());
			ps.setString(3, listaPrecio.getTipomagnitud());
			ps.setDouble(4, listaPrecio.getPrecio());
			ps.setInt(5, ( listaPrecio.getEsfragil()?1:0));
			ps.setDouble(6, listaPrecio.getImpuesto1());
			ps.setDouble(7, listaPrecio.getImpuesto2());
			ps.setDouble(8, listaPrecio.getPrecioTotal());
			ps.setString(9, listaPrecio.getIdListaPrecioDet());
			ps.setString(10, listaPrecio.getFormula());
			
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Detalle de Lista De Precio Modificado " + listaPrecio.toString());
			
			return retorno;
		}

		@Override
		public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
			//Defino un objeto cliente 
			ListaPrecioDetalle listaPrecio = new ListaPrecioDetalle();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPrecioDetalle) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
			
			ps = cnn.prepareStatement(SQL_DELETE);
			ps.setString(1, listaPrecio.getIdListaPrecioDet());
//			revisarlineacodigoarriba
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la baja del detalle de lista de precio " + listaPrecio.toString());
			
			
			
			
			return retorno;
		}
		
		public boolean BorrarDatosByCabecera(String idLista, Usuario usuario)  {
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
			
			//Defino un objeto cliente 
			ListaPrecioDetalle listaPrecio = new ListaPrecioDetalle();
			//le casteo el objeto o de los parametros
			
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			
			
			try {
				cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
				ps = cnn.prepareStatement(SQL_DELETE_BY_ID_LISTA);
				ps.setString(1, idLista);
				registrosAfectados = ps.executeUpdate();
				
				retorno=true;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				retorno=false;
			} finally {
			
				Conex.close(ps);
				
				if(connTrans==null) {
					Conex.close(cnn);
				}
				
			}
			
			
			log.info("Se realizo la baja de todo el detalle de Lista de Precio " + listaPrecio.toString());
			
			
			return retorno;
		}
		
		
		//esta funcion no estoy seguro de q vaya, ni de que el idlistaprecio este bien
		
		public List<ListaPrecioDetalle> ListarPorCabecera(String IdListaPrecioCabecera) throws SQLException{
			List<ListaPrecioDetalle> listaPrecios = new ArrayList<ListaPrecioDetalle>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPrecioDetalle listaPrecioDetalle = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID_LISTA_PRECIO + " ORDER BY "
						+ Colecciones.listaPreciosDetalle.TIPOMAGNITUD + ", " + Colecciones.listaPreciosDetalle.LIMITEMIN + " ASC" );
				ps.setString(1, IdListaPrecioCabecera);
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecioDetalle = new ListaPrecioDetalle();
					CargarDatos(listaPrecioDetalle, rs);
					listaPrecios.add(listaPrecioDetalle);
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
			ListaPrecioDetalle listaPrecioDetalle = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			listaPrecioDetalle=(ListaPrecioDetalle)o;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
			ps.setString(1, listaPrecioDetalle.getIdListaPrecioDet());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				CargarDatos(listaPrecioDetalle, rs);
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			return (Object) listaPrecioDetalle;
		}
		
		

		@Override
		public List<?> Listar(Usuario usuario) throws SQLException {
			
			return null;
			
			
		}

		private void CargarDatos(ListaPrecioDetalle listaPrecioDet, ResultSet rs) throws SQLException {
			
			listaPrecioDet.setIdListaPrecioDet(rs.getString(Colecciones.listaPreciosDetalle.ID));
			listaPrecioDet.setIdListaPrecio(rs.getString(Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO));
			listaPrecioDet.setLimitemin(rs.getDouble(Colecciones.listaPreciosDetalle.LIMITEMIN));
			listaPrecioDet.setLimitemax(rs.getDouble(Colecciones.listaPreciosDetalle.LIMITEMAX));
			listaPrecioDet.setTipomagnitud(rs.getString(Colecciones.listaPreciosDetalle.TIPOMAGNITUD));
			listaPrecioDet.setPrecio(rs.getDouble(Colecciones.listaPreciosDetalle.PRECIO));
			listaPrecioDet.setEsfragil(rs.getBoolean(Colecciones.listaPreciosDetalle.ESFRAGIL));
			listaPrecioDet.setImpuesto1(rs.getDouble(Colecciones.listaPreciosDetalle.IMPUESTO1));
			listaPrecioDet.setImpuesto2(rs.getDouble(Colecciones.listaPreciosDetalle.IMPUESTO2));
			listaPrecioDet.setPrecioTotal(rs.getDouble(Colecciones.listaPreciosDetalle.PRECIO_FINAL));
			listaPrecioDet.setFormula(rs.getString(Colecciones.listaPreciosDetalle.FORMULA));
			
			log.debug("Se genero registro del detalle de la lista de precios: " + listaPrecioDet.toString());
			
		}

		

		

	
	/**
	 * 
	 */

}
