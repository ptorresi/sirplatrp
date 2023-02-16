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
			ListaPrecioDetalle listaPrecio = new ListaPrecioDetalle();
			ListaPrecioDetalle retorno = null;
			listaPrecio = (ListaPrecioDetalle) o;
			String auxId="";
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			
			ps=cnn.prepareStatement(SQL_INSERT);
			auxId = Tools.newId();
			
			ps.setString(1, auxId);
			ps.setString(2, listaPrecio.getPrecio());
			ps.setString(3, listaPrecio.getIdListaPrecioDet());
			ps.setString(4, listaPrecio.getIdListaPrecio());
			ps.setString(5, usuario.getEmpresa().getIdEmpresa());
			ps.setString(6, usuario.getUbicacion().getIdUbicacion());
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
			ps.setString(1, listaPrecio.getPrecio());
			ps.setString(2, listaPrecio.getIdListaPrecioDet());
			ps.setString(3, usuario.getEmpresa().getIdEmpresa());
			ps.setString(4, usuario.getUbicacion().getIdUbicacion());
			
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
			ListaPrecioDetalle listaPrecio = new ListaPrecioDetalle();
			//le casteo el objeto o de los parametros
			listaPrecio = (ListaPrecioDetalle) o;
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
		
		
		//esta funcion no estoy seguro de q vaya, ni de que el idlistaprecio este bien
		public List<ListaPrecioDetalle> ListarPorUbicacion(String idUbicacion, Usuario usuario) throws SQLException{
			List<ListaPrecioDetalle> listaPrecios = new ArrayList<ListaPrecioDetalle>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPrecioDetalle listaPrecio = null;
			
			try {
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + ID_LISTA_PRECIO);
				ps.setString(1, idUbicacion);
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio = new ListaPrecioDetalle();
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
			ListaPrecioDetalle listaPrecio = null;
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			listaPrecio=(ListaPrecioDetalle)o;
			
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
		
		public ListaPrecioDetalle CargarClase(String nombre, String fechaCreacion, Usuario usuario) throws SQLException {
			ListaPrecioDetalle retorno = null;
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
				retorno=new ListaPrecioDetalle();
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
			List<ListaPrecioDetalle> listaChoferes = new ArrayList<ListaPrecioDetalle>();
			Connection cnn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			ListaPrecioDetalle listaPrecio = null;
			
			try {
				
				cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
				
				ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
				ps.setString(1, usuario.getEmpresa().getIdEmpresa());
				rs=ps.executeQuery();
				while(rs.next()) {
					listaPrecio=new ListaPrecioDetalle();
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

		private void CargarDatos(ListaPrecioDetalle listaPrecio, ResultSet rs, Usuario usuario) throws SQLException {
			Usuario usu = new Usuario();
			UsuarioDAO uD = new UsuarioDAO();
			
			Ubicacion ubi = new Ubicacion();
			UbicacionDAO ubiD = new UbicacionDAO();
			
			Empresa empresa = new Empresa();
			EmpresaDAO eD = new EmpresaDAO();
			
			usu.setIdUsuario(rs.getString(Colecciones.listaPrecios.ID_USUARIO));
			usu = uD.CargarClase(usu);
			
			ubi.setIdUbicacion(rs.getString(Colecciones.listaPrecios.ID_UBICACION));
			ubi=(Ubicacion) ubiD.CargarClase(ubiD, usuario);
			
			empresa.setIdEmpresa(rs.getString(Colecciones.listaPrecios.ID_EMPRESA));			
			empresa=eD.cargarClase(rs.getString(Colecciones.listaPrecios.ID_EMPRESA), Colecciones.listaPrecios.ID_EMPRESA);
			
			listaPrecio.setIdListaPrecio(rs.getString(Colecciones.listaPreciosDetalle.ID));
			//listaPrecio.setNombreLista(rs.getString(Colecciones.listaPreciosDetalle.NOMBRE_TABLA));
			//listaPrecio.setTipoMagintud(rs.getString(Colecciones.listaPreciosDetalle.TIPOMAGNITUD));		
			
			
			//listaPrecio.setUsuario(usu);
			//listaPrecio.setUbicacion(ubi);
			//listaPrecio.setEmpresa(empresa);
			//todo lo comentado tira error. no se xq se puede reemplazar
			log.debug("Se genero registro de la lista de choferes: " + listaPrecio.toString());
			
		}

		

		

	
	/**
	 * 
	 */

}
