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
import entities.ListaPrecio;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCampoSelect;
import entities.beans.BeanPrecio;
import servicios.ServicioUbicacion;
import tools.Tools;

public class ListaPrecioDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(ListaPrecioDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	
	public ListaPrecioDAO() {
		
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public ListaPrecioDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	/**
	 * Sentencias SQL
	 */
		private static final String SQL_BASE = "SELECT * FROM " + Colecciones.listaPrecios.NOMBRE_TABLA ;
		
		private static final String BY_NOMBRE_LISTA = Colecciones.listaPrecios.NOMBRE_LISTA + " = ? ";
		
		private static final String BY_FECHA_DE_CREACION = Colecciones.listaPrecios.FECHA_DE_CREACION + " = ? ";
		
		private static final String BY_ESTA_ACTIVA = Colecciones.listaPrecios.ESTA_ACTIVA + " = ? ";
		
		private static final String BY_ID = Colecciones.listaPrecios.ID + " = ? ";
		
		private static final String BY_ID_USUARIO = Colecciones.listaPrecios.ID_USUARIO + " = ? ";

		private static final String BY_ID_EMPRESA = Colecciones.listaPrecios.ID_EMPRESA + " = ? ";

		private static final String BY_ID_UBICACION = Colecciones.listaPrecios.ID_UBICACION + " = ? ";
		
		private static final String BY_CODIGO_LISTA = Colecciones.listaPrecios.CODIGO_LISTA + " = ?";
		
		private static final String BY_ES_FORMULA = Colecciones.listaPrecios.ES_FORMULA + " = ? ";
		
		private static final String BY_ES_FORMULA_VALOR_1 = " (" + Colecciones.listaPrecios.ES_FORMULA + " = 1) ";

		private static final String BY_SIRVE_CALCULO = Colecciones.listaPrecios.SIRVE_PARA_CALCULO + " = ? ";
		
		private static final String SQL_SELECT_LISTAS_A_CLONAR =  "SELECT distinct( " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID + ") , " 
		+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.NOMBRE_LISTA + ", " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID_EMPRESA 
		+ " FROM " + Colecciones.listaPrecios.NOMBRE_TABLA + " inner join " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA 
		+ " on " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID + " = " 
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO 
		+ " WHERE " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID_EMPRESA + " = ? ";

		private static final String SQL_INSERT =
				"INSERT INTO " + Colecciones.listaPrecios.NOMBRE_TABLA + " ( "
				+ Colecciones.listaPrecios.ID + ", "
				+ Colecciones.listaPrecios.NOMBRE_LISTA + ", "
				+ Colecciones.listaPrecios.FECHA_DE_CREACION + ", "
				+ Colecciones.listaPrecios.ID_USUARIO + ", "
				+ Colecciones.listaPrecios.ID_EMPRESA + ", "
				+ Colecciones.listaPrecios.ID_UBICACION + ", "
				+ Colecciones.listaPrecios.ESTA_ACTIVA + ", "
				+ Colecciones.listaPrecios.ES_FORMULA + ", "
				+ Colecciones.listaPrecios.SIRVE_PARA_CALCULO + ", "
				+ Colecciones.listaPrecios.CODIGO_LISTA +
				" ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? )";
		

		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.listaPrecios.NOMBRE_TABLA +
				" SET " + Colecciones.listaPrecios.NOMBRE_LISTA + " = ? , "
				+ Colecciones.listaPrecios.FECHA_DE_CREACION + " = ? , "
				+ Colecciones.listaPrecios.ESTA_ACTIVA + " = ? , "
				+ Colecciones.listaPrecios.ID_USUARIO + " = ? , "
				+ Colecciones.listaPrecios.ID_EMPRESA + " = ? , "
				+ Colecciones.listaPrecios.ID_UBICACION + " = ? , "
				+ Colecciones.listaPrecios.ES_FORMULA + " = ? , "
				+ Colecciones.listaPrecios.SIRVE_PARA_CALCULO + " = ? , "
				+ Colecciones.listaPrecios.CODIGO_LISTA + " = ? "
				+ " WHERE " + Colecciones.listaPrecios.ID + " = ?";
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.listaPrecios.NOMBRE_TABLA
				+ " WHERE " + Colecciones.listaPrecios.ID + " = ?" ;
		
		
		private static final String SQL_LISTA_EN_USO = 
				"SELECT COUNT(" + Colecciones.servicio.ID + ") FROM (" 
				+ " SELECT " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID + "," + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ESTADOCOBRO + " , "
				+ Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.ID + ", " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.IDLISTAPRECIO 
				+ " FROM " + Colecciones.servicio.NOMBRE_TABLA + " INNER JOIN " + Colecciones.servicioDet.NOMBRE_TABLA
				+ " ON " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ID
				+ " = " + Colecciones.servicioDet.NOMBRE_TABLA + "." + Colecciones.servicioDet.IDSERVICIO
				+ " WHERE " + Colecciones.servicio.NOMBRE_TABLA + "." + Colecciones.servicio.ESTADODESPACHO + " <> 'R' ) AS A" 
				+ " WHERE A." + Colecciones.servicioDet.IDLISTAPRECIO + " = ? ";
			
		

		
		private static final String SQL_TRAER_PRECIO_FORMULA_BUSCAR = "SELECT " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID + " , "
		+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.FECHA_DE_CREACION + " , " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.NOMBRE_LISTA + " , "
		+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.CODIGO_LISTA + " , "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " , "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.PRECIO_FINAL + " , " 
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.LIMITEMIN + " , "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.LIMITEMAX + " , "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ESFRAGIL
		+ " FROM "
		+ Colecciones.listaPrecios.NOMBRE_TABLA + " INNER JOIN " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA 
		+ " ON " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID 
		+ " WHERE "
		+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID_EMPRESA + " = ? AND "
		+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ESTA_ACTIVA + " = 1 AND "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = ? AND "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.LIMITEMIN + " <= ? AND "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.LIMITEMAX + " >= ? AND "
		+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ESFRAGIL + " = ? AND "
		+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.CODIGO_LISTA + " = ? ";
		
		private static final String SQL_TRAER_PRECIO_POR_DESCRIPCION_BUSCAR = "SELECT " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID + " , "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.FECHA_DE_CREACION + " , " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.NOMBRE_LISTA + " , "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.CODIGO_LISTA + " , "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " , "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.PRECIO_FINAL + " , " 
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.FORMULA 
				+ " FROM "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + " INNER JOIN " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA 
				+ " ON " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID 
				+ " WHERE "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID_EMPRESA + " = ? AND "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ESTA_ACTIVA + " = 1 AND "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = 4 AND "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.FORMULA + " = ? AND "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.CODIGO_LISTA + " = ? ";

		
		
		
		
				
		private static final String SQL_TRAER_PRECIO = "SELECT " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID + " , " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.FECHA_DE_CREACION + " , " 
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.NOMBRE_LISTA + " , " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." +  Colecciones.listaPreciosDetalle.PRECIO_FINAL 
				+ " FROM "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + " INNER JOIN " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA 
				+ " ON " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO + " = " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID 
				+ " WHERE ("
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID_EMPRESA + " = ? AND "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ESTA_ACTIVA + " = 1 AND "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.TIPOMAGNITUD + " = ? AND "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.LIMITEMIN + " <= ? AND "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.LIMITEMAX + " >= ? AND "
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ESFRAGIL + " = ? )";
		
		private static final String SQL_CARGAR_CLASE_BY_ID_LISTA_DETALLE = "SELECT "
				+ Colecciones.listaPrecios.NOMBRE_TABLA + "." + "* ,"
				+ Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID
				+ " FROM " + Colecciones.listaPrecios.NOMBRE_TABLA + " INNER JOIN " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA 
				+ " ON " + Colecciones.listaPrecios.NOMBRE_TABLA + "." + Colecciones.listaPrecios.ID 
				+ " = " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID_LISTA_PRECIO
				+ " WHERE " + Colecciones.listaPreciosDetalle.NOMBRE_TABLA + "." + Colecciones.listaPreciosDetalle.ID + " = ?";
		
		@Override
		public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;
			Integer registrosAfectados = 0;
			ListaPrecio listaPrecio = new ListaPrecio();
			ListaPrecio retorno = null;
			listaPrecio = (ListaPrecio) o;
			String auxId="";
//comentario
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_INSERT);
			auxId = Tools.newId();
			
			ps.setString(1, auxId);
			ps.setString(2, listaPrecio.getNombreLista());
			ps.setDate(3, listaPrecio.getFechaCreacion());
			ps.setString(4, usuario.getIdUsuario());
			ps.setString(5, usuario.getEmpresa().getIdEmpresa());
			ps.setString(6, usuario.getUbicacion().getIdUbicacion());
			ps.setBoolean(7, listaPrecio.isEstado());
			ps.setBoolean(8, listaPrecio.isEsformula());
			ps.setBoolean(9, listaPrecio.isSirveCalculo());
			ps.setString(10, listaPrecio.getCodListaPrecio());
			
			registrosAfectados = ps.executeUpdate();
			
			if(registrosAfectados>0) {
				
				retorno = (ListaPrecio) o;
				retorno.setIdListaPrecio(auxId);
				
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
			ListaPrecio listaPrecio = new ListaPrecio();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPrecio) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_UPDATE);
//			
			ps.setString(1, listaPrecio.getNombreLista());
			ps.setDate(2, listaPrecio.getFechaCreacion());
			ps.setBoolean(3, listaPrecio.isEstado());
			ps.setString(4, usuario.getIdUsuario());
			ps.setString(5, usuario.getEmpresa().getIdEmpresa());
			ps.setString(6, usuario.getUbicacion().getIdUbicacion());
			
			ps.setBoolean(7, listaPrecio.isEsformula());
			ps.setBoolean(8, listaPrecio.isSirveCalculo());
			ps.setString(9, listaPrecio.getCodListaPrecio());
			
			ps.setString(10, listaPrecio.getIdListaPrecio());
			
			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la modificacion de la lista de precio " + listaPrecio.toString());
			
			return retorno;
		}

		@Override
		public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
			Connection cnn = null;
			PreparedStatement ps = null;		
			Integer registrosAfectados = 0;
			
			//Defino un objeto cliente 
			ListaPrecio listaPrecio = new ListaPrecio();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPrecio) o;
			Boolean retorno = false;
			
			//si existe una conexxion transaccional 
			cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
			
			ps = cnn.prepareStatement(SQL_DELETE);
			ps.setString(1, listaPrecio.getIdListaPrecio());

			registrosAfectados = ps.executeUpdate();
			
			retorno=registrosAfectados>0?true:false;
			
			Conex.close(ps);
			
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			log.info("Se realizo la baja del cliente " + listaPrecio.toString());
			
			
			
			
			return retorno;
		}
		public List<ListaPrecio> ListarPorUbicacion(String idUbicacion, Usuario usuario) throws SQLException{
			List<ListaPrecio> listaPrecios = new ArrayList<ListaPrecio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPrecio listaPrecio = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID_UBICACION);
				ps.setString(1, idUbicacion);
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio = new ListaPrecio();
					CargarDatos(listaPrecio, rs, usuario,cnn);
					listaPrecios.add(listaPrecio);
				}	
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error("Error al generar la lista de Precios por Ubicacion " + e.getMessage() + " " + e.getCause());
				listaPrecios = null;
			} finally {
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
			
			log.info("Se genero la lista de Precios por ubicacion " + listaPrecios.toString());
			return listaPrecios;
			
		}


		@Override
		public Object CargarClase(Object o, Usuario usuario) throws SQLException {
			ListaPrecio listaPrecio = new ListaPrecio();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			listaPrecio=(ListaPrecio)o;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
			ps.setString(1, listaPrecio.getIdListaPrecio());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				CargarDatos(listaPrecio, rs, usuario,cnn);
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			return (Object) listaPrecio;
		}
		
		
		
		public ListaPrecio CargarClase(String nombre, String fechaCreacion, Usuario usuario) throws SQLException {
			ListaPrecio retorno = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_NOMBRE_LISTA + " AND " + BY_FECHA_DE_CREACION + " AND " + BY_ID_EMPRESA );
			ps.setString(1, nombre);
			ps.setString(2, fechaCreacion);
			ps.setString(3, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			
			while(rs.next()) {
				retorno=new ListaPrecio();
				CargarDatos(retorno, rs, usuario,cnn);
				
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			if (retorno!=null) {
				log.info("Lista de Precio: " + retorno.toString());
			} else {
				log.info("No se encontro una lista de precio");
			}
			
			
			return retorno;
			
			
		}
		
		public Integer SePuedeBorrar(String idListaPrecio) throws SQLException{
			Integer retorno = 0;
			Connection cnn = null;
			PreparedStatement ps=null;
			ResultSet rs = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps = cnn.prepareStatement(SQL_LISTA_EN_USO);
				ps.setString(1, idListaPrecio);
				rs = ps.executeQuery();
				
				if(rs.next()) {
					retorno = rs.getInt(1);
				}
			}
			catch(SQLException e) {
				log.error("Error al ejecutar la consulta de verificacion para borrado de Listas de precio" + e.getMessage() + " - " + e.getCause());
				retorno = -1;
			}finally {
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans==null) {
					Conex.close(cnn);
				}
			}
			
			return retorno;
			
			
		}
		
		
		public ListaPrecio CargarClase (String idListaPrecioDet, Usuario usuario) throws SQLException {
			ListaPrecio retorno = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps = cnn.prepareStatement(SQL_CARGAR_CLASE_BY_ID_LISTA_DETALLE);
			ps.setString(1, idListaPrecioDet);
			rs=ps.executeQuery();
			
			while(rs.next()) {
				retorno=new ListaPrecio();
				CargarDatos(retorno, rs, usuario,cnn);
				
			}
			
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans==null) {
				Conex.close(cnn);
			}
			
			if (retorno!=null) {
				log.info("Lista de Precio Seleccionada por idDetalle: " + retorno.toString());
			} else {
				log.info("No se encontro una Lista de Precio");
			}
			
			
			return retorno;
		}

		@Override
		public List<?> Listar(Usuario usuario) throws SQLException {
			List<ListaPrecio> listaChoferes = new ArrayList<ListaPrecio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPrecio listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID_EMPRESA);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio=new ListaPrecio();
					CargarDatos(listaPrecio,rs,usuario,cnn);
					listaChoferes.add(listaPrecio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de Precio - " + e.getMessage() 
				+ e.getCause());
				listaChoferes = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			log.debug("Se genero la lista de Precio " + listaChoferes);
			
			return listaChoferes;
			
			
		}
		
		
		
		public List<?> ListarConFormula(Usuario usuario) throws SQLException {
			List<ListaPrecio> lp = new ArrayList<ListaPrecio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPrecio listaPrecio = null;
			
			try {

				cnn = this.connTrans != null ? connTrans : Conex.getConnection(false);
				ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_ID_EMPRESA + " AND " + BY_ES_FORMULA_VALOR_1
						+ " AND " + Colecciones.listaPrecios.ESTA_ACTIVA + " = 1");
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio=new ListaPrecio();
					CargarDatos(listaPrecio,rs,usuario, cnn);
					lp.add(listaPrecio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de Precio - " + e.getMessage() 
				+ e.getCause());
				lp = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			log.debug("Se genero la lista de Precio " + lp);
			
			return lp;
			
			
		}
		
		/**
		 * Funcion que se utiliza para generar el listado de listas de precio que estan disponibles para clonar
		 * @param usuario
		 * @return retorna el bean de CampoSelect con los datos de las listas de precio disponibles
		 */
		public List<BeanCampoSelect> listasParaClonar (Usuario usuario){
			List<BeanCampoSelect> listas = new ArrayList<BeanCampoSelect>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			BeanCampoSelect listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_SELECT_LISTAS_A_CLONAR);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio=new BeanCampoSelect();
					listaPrecio.setCampoId(rs.getString(Colecciones.listaPrecios.ID));
					listaPrecio.setCampoValor(rs.getString(Colecciones.listaPrecios.NOMBRE_LISTA));
					listas.add(listaPrecio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de Precio - " + e.getMessage() 
				+ e.getCause());
				listas = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			log.debug("Se genero la lista de Precio " + listas);
			
			return listas;
			
			
		}

		
		
		private void CargarDatos(ListaPrecio listaPrecio, ResultSet rs, Usuario usuario, Connection cnn) throws SQLException {
			
			Usuario usu = new Usuario();
			UsuarioDAO uD = new UsuarioDAO(cnn);
			
			Ubicacion ubi = new Ubicacion();
			UbicacionDAO ubiD = new UbicacionDAO(cnn);
			
			Empresa empresa = new Empresa();
			EmpresaDAO eD = new EmpresaDAO(cnn);
			
			usu.setIdUsuario(rs.getString(Colecciones.listaPrecios.ID_USUARIO));
			usu = uD.CargarClase(usu);
			
			ubi.setIdUbicacion(rs.getString(Colecciones.listaPrecios.ID_UBICACION));
			ubi=(Ubicacion) ubiD.CargarClase(ubi, usuario);
			
			empresa.setIdEmpresa(rs.getString(Colecciones.listaPrecios.ID_EMPRESA));			
			empresa=eD.cargarClase(rs.getString(Colecciones.listaPrecios.ID_EMPRESA), Colecciones.listaPrecios.ID_EMPRESA);
			
			
			
			listaPrecio.setIdListaPrecio(rs.getString(Colecciones.listaPrecios.ID));
			listaPrecio.setNombreLista(rs.getString(Colecciones.listaPrecios.NOMBRE_LISTA));
			listaPrecio.setFechaCreacion(rs.getDate(Colecciones.listaPrecios.FECHA_DE_CREACION));
			listaPrecio.setEstado(rs.getBoolean(Colecciones.listaPrecios.ESTA_ACTIVA));		
			listaPrecio.setEsformula(rs.getBoolean(Colecciones.listaPrecios.ES_FORMULA));
			listaPrecio.setSirveCalculo(rs.getBoolean(Colecciones.listaPrecios.SIRVE_PARA_CALCULO));
			listaPrecio.setCodListaPrecio(rs.getString(Colecciones.listaPrecios.CODIGO_LISTA));
			
			listaPrecio.setUsuario(usu);
			listaPrecio.setUbicacion(ubi);
			listaPrecio.setEmpresa(empresa);
			
			
			log.debug("Se genero registro de la lista de Precios: " + listaPrecio.toString());
			
		}

		/**
		 * Funcion que retorna una lista con los precios activos
		 * @param usuario = Usuario que esta logineado
		 * @param activa = indica si las listas deben ser activas o no
		 * @param cantidad = es el valor por el cual va a filtrar la lista de precio
		 * @param magnitud = es la magnitud asociada a la cantiad para filtra la lista de precio.
		 * @return Lista de BeanPrecio.
		 */
		public List<BeanPrecio> preciosDisponibles (String idEmpresa, Boolean activa, Double cantidad, String magnitud, Boolean esFragil){
			List<BeanPrecio> listas = new ArrayList<BeanPrecio>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			BeanPrecio listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_TRAER_PRECIO);
				ps.setString(1, idEmpresa);
				ps.setString(2, magnitud);
				ps.setDouble(3, cantidad);
				ps.setDouble(4, cantidad);
				ps.setBoolean(5, esFragil);
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio=new BeanPrecio();
					listaPrecio.setIdLista(rs.getString(Colecciones.listaPrecios.ID));
					listaPrecio.setFechaCreacion(rs.getDate(Colecciones.listaPrecios.FECHA_DE_CREACION));
					listaPrecio.setNombreLista(rs.getString(Colecciones.listaPrecios.NOMBRE_LISTA));
					listaPrecio.setPrecioTotal(rs.getDouble(Colecciones.listaPreciosDetalle.PRECIO_FINAL));
					listas.add(listaPrecio);
				}
			} catch(Exception e) {
				log.error("Error al generar la lista de Precio - " + e.getMessage() 
				+ e.getCause());
				listas = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			
			log.debug("Se genero la lista de Precio " + listas);
			
			return listas;
			
		}
		
		
		
		/**
		 * Funcion que retorna un BeanListaPrecio con el precio final de una lista utilizada
		 * para el calculo de la funcion Lista de Precio. La busqueda la realiza por codigo de Lista
		 * @param idEmpresa
		 * @param activa
		 * @param cantidad
		 * @param magnitud
		 * @param esFragil
		 * @param codLista
		 * @return
		 */
		public BeanPrecio precioEnListaDeCalculo (String idEmpresa, Double cantidad, String magnitud, Boolean esFragil, String codLista) {
			BeanPrecio retorno = new BeanPrecio();
			
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			//BeanPrecio listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				// pruebo esta consulta en la bd y no me muestra nada
				ps=cnn.prepareStatement(SQL_TRAER_PRECIO_FORMULA_BUSCAR);
				ps.setString(1, idEmpresa);
				ps.setString(2, magnitud);
				ps.setDouble(3, cantidad);
				ps.setDouble(4, cantidad);
				ps.setBoolean(5, esFragil);
				ps.setString(6, codLista);
				rs=ps.executeQuery();
				
				//no entra aca
				while(rs.next()) {
					
					retorno.setIdLista(rs.getString(Colecciones.listaPrecios.ID));
					retorno.setFechaCreacion(rs.getDate(Colecciones.listaPrecios.FECHA_DE_CREACION));
					retorno.setNombreLista(rs.getString(Colecciones.listaPrecios.NOMBRE_LISTA));
					retorno.setPrecioTotal(rs.getDouble(Colecciones.listaPreciosDetalle.PRECIO_FINAL));
					
				}
			} catch(Exception e) {
				log.error("Error al buscar un precio en una lista por codigo de lista - " + e.getMessage() 
				+ e.getCause());
				retorno = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
		
			return retorno;
		}

		public BeanPrecio precioEnListaDeCalculoPorDescripcion(String idEmpresa, String valor, String codLista) {
			// TODO Auto-generated method stub
			BeanPrecio beanPrecio = new BeanPrecio();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			//BeanPrecio listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				// pruebo esta consulta en la bd y no me muestra nada
				ps=cnn.prepareStatement(SQL_TRAER_PRECIO_POR_DESCRIPCION_BUSCAR);
				ps.setString(1, idEmpresa);
				ps.setString(2, valor);
				ps.setString(3, codLista);
				rs=ps.executeQuery();
				
				//no entra aca
				while(rs.next()) {
					
					beanPrecio.setIdLista(rs.getString(Colecciones.listaPrecios.ID));
					beanPrecio.setFechaCreacion(rs.getDate(Colecciones.listaPrecios.FECHA_DE_CREACION));
					beanPrecio.setNombreLista(rs.getString(Colecciones.listaPrecios.NOMBRE_LISTA));
					beanPrecio.setPrecioTotal(rs.getDouble(Colecciones.listaPreciosDetalle.PRECIO_FINAL));
					
				}
			} catch(Exception e) {
				log.error("Error al buscar un precio en una lista por codigo de lista - " + e.getMessage() 
				+ e.getCause());
				beanPrecio = null ;
				
			}finally{
				Conex.close(rs);
				Conex.close(ps);
				if(connTrans == null) {
					Conex.close(cnn);
				}
			}
			return beanPrecio;
		}
		

		

	
	/**
	 * 
	 */

}
