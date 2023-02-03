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
import entities.Cliente;
import entities.Empresa;
import entities.Movil;
import entities.Usuario;
import tools.Tools;

public class ClienteDAO extends FuncionesConex implements Serializable {

	private static final Logger log = Logger.getLogger(ClienteDAO.class);
	
	private static final long serialVersionUID = 1L;
	//Conexion Transaccional
	private Connection connTrans;
	

	public ClienteDAO() {
		
	}
	
	public ClienteDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}
	
	/**
	 * SENTENCIAS SQL
	 */

		private static final String SQL_BASE= "SELECT * FROM " + Colecciones.Clientes.NOMBRE_TABLA;
		
		private static final String BY_EMPRESA = Colecciones.Clientes.EMPRESA + " = ? ";
		
		private static final String BY_UBICACION = Colecciones.Clientes.UBICACION + " = ? ";
		
		private static final String BY_USUARIO = Colecciones.Clientes.USUARIO + " = ? ";
		
		private static final String BY_ID = Colecciones.Clientes.ID + " = ? ";
		
		private static final String BY_DOCUMENTO = Colecciones.Clientes.TIPO_DOCUMENTO + " = ? AND " + Colecciones.Clientes.DOCUMENTO + " = ? ";
		
		private static final String SQL_INSERT = 
				"INSERT INTO " + Colecciones.Clientes.NOMBRE_TABLA + " ( "
			            + Colecciones.Clientes.ID + " , "
						+ Colecciones.Clientes.NOMBRE + " , "
						+ Colecciones.Clientes.APELLIDO + " , "
						+ Colecciones.Clientes.TELEFONO+ " , "
						+ Colecciones.Clientes.EMAIL+ " , "
						+ Colecciones.Clientes.CALLE+ " , "
						+ Colecciones.Clientes.NUMERO+ " , "
						+ Colecciones.Clientes.PISO+ " , "
						+ Colecciones.Clientes.DEPARTAMENTO+ " , "
						+ Colecciones.Clientes.CODIGO_POSTAL+ " , "
						+ Colecciones.Clientes.LOCALIDAD+ " , "
						+ Colecciones.Clientes.PROVINCIA+ " , "
						+ Colecciones.Clientes.PAIS+ " , "
						+ Colecciones.Clientes.CONDICION_IVA+ " , "
						+ Colecciones.Clientes.DOCUMENTO+ " , "
						+ Colecciones.Clientes.NOMBRE_COMERCIAL+ " , "
						+ Colecciones.Clientes.TIPO_DOCUMENTO+ " , "
						+ Colecciones.Clientes.EMPRESA+ " , "
						+ Colecciones.Clientes.UBICACION+ " , "
						+ Colecciones.Clientes.USUARIO +
			            " ) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
		
		/**
		UPDATE ubicaciones
		SET cod_ubicacion = 'TRW'
		WHERE id_ubicacion = '0008';*/
		
		private static final String SQL_UPDATE = 
				"UPDATE " + Colecciones.Clientes.NOMBRE_TABLA +
				" SET " + Colecciones.Clientes.NOMBRE + " = ? , "
				+ Colecciones.Clientes.APELLIDO + " = ? , "
				+ Colecciones.Clientes.TELEFONO+ " = ?, "
				+ Colecciones.Clientes.EMAIL+ " = ?, "
				+ Colecciones.Clientes.CALLE+ " = ?, "
				+ Colecciones.Clientes.NUMERO+ " = ?, "
				+ Colecciones.Clientes.PISO+ " = ?, "
				+ Colecciones.Clientes.DEPARTAMENTO+ " = ?, "
				+ Colecciones.Clientes.CODIGO_POSTAL+ " = ?, "
				+ Colecciones.Clientes.LOCALIDAD+ " = ?, "
				+ Colecciones.Clientes.PROVINCIA+ " = ?, "
				+ Colecciones.Clientes.PAIS+ " = ?, "
				+ Colecciones.Clientes.CONDICION_IVA+ " = ?, "
				+ Colecciones.Clientes.DOCUMENTO+ " = ?, "
				+ Colecciones.Clientes.NOMBRE_COMERCIAL+ " = ?, "
				+ Colecciones.Clientes.TIPO_DOCUMENTO+ " = ?, "
				+ Colecciones.Clientes.EMPRESA+ " = ?, "
				+ Colecciones.Clientes.UBICACION+ " = ?, "
				+ Colecciones.Clientes.USUARIO + "= ? "
				+ " WHERE " + Colecciones.Clientes.ID + " = ?";
		
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.Clientes.NOMBRE_TABLA
				+ " WHERE " + Colecciones.Clientes.ID + " = ?" ;
	
	
	/**
	 * FIN SENTENCIAS SQL
	 */
	
	
	
	/**
	 * Funcion que que Agrega los datos del cliente a la base de datos
	 *
	 * @param o : Es el objeto cliente con los datos a agregar. Internamente se Castea a Cliente
	 * @param usuario : Objeto que contiene los datos de usuario logineado. 
	 * @return objeto cargado o null si no pudo guardar los datos del cliente.
	 * @throws SQLException es elevada al llamador.
	 */	
	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		
		Connection cnn = null;
		PreparedStatement ps = null;
		Integer registrosAfectados = 0;
		Cliente cliente = new Cliente();
		cliente = (Cliente) o;
		Cliente retorno = null;
		String auxId ="";
		
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
				
		ps=cnn.prepareStatement(SQL_INSERT);
		auxId = Tools.newId();
		ps.setString(1, auxId);
		ps.setString(2, cliente.getNombre());
		ps.setString(3, cliente.getApellido());
		ps.setString(4, cliente.getTelefono());
		ps.setString(5, cliente.getEmail());
		ps.setString(6, cliente.getCalle());
		ps.setString(7, cliente.getNumero());
		ps.setString(8, cliente.getPiso());
		ps.setString(9, cliente.getDto());
		ps.setString(10, cliente.getCodPost());
		ps.setString(11, cliente.getLocalidad());
		ps.setString(12,cliente.getProvincia());
		ps.setString(13, cliente.getPais());
		ps.setString(14, cliente.getCondicionIva());
		ps.setString(15,cliente.getDocumento());
		ps.setString(16,cliente.getNombreFantasia());
		ps.setString(17, cliente.getTipoDoc());
		ps.setString(18, usuario.getEmpresa().getIdEmpresa());
		ps.setString(19, usuario.getUbicacion().getIdUbicacion());
		ps.setString(20, usuario.getUserName());

		registrosAfectados=ps.executeUpdate();
		
		if(registrosAfectados>0) {
			cliente.setIdCliente(auxId);
			cliente.setUsuario(usuario);
			retorno = cliente;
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
		//Defino Conexion
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		//Defino un objeto cliente 
		Cliente cliente = new Cliente();
		//le casteo el objeto o de los parametros
		cliente = (Cliente) o;
		Boolean retorno = false;
		
		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);
		
		ps = cnn.prepareStatement(SQL_UPDATE);
		ps.setString(1, cliente.getNombre());
		ps.setString(2, cliente.getApellido());
		ps.setString(3, cliente.getTelefono());
		ps.setString(4, cliente.getEmail());
		ps.setString(5, cliente.getCalle());
		ps.setString(6, cliente.getNumero());
		ps.setString(7, cliente.getPiso());
		ps.setString(8, cliente.getDto());
		ps.setString(9, cliente.getCodPost());
		ps.setString(10, cliente.getLocalidad());
		ps.setString(11,cliente.getProvincia());
		ps.setString(12, cliente.getPais());
		ps.setString(13, cliente.getCondicionIva());
		ps.setString(14,cliente.getDocumento());
		ps.setString(15,cliente.getNombreFantasia());
		ps.setString(16, cliente.getTipoDoc());
		ps.setString(17, cliente.getusuario().getEmpresa().getIdEmpresa());
		ps.setString(18, cliente.getusuario().getUbicacion().getIdUbicacion());
		ps.setString(19, cliente.getusuario().getUserName());
		ps.setString(20, cliente.getIdCliente());
		
		registrosAfectados = ps.executeUpdate();
		
		retorno=registrosAfectados>0?true:false;
		
		Conex.close(ps);
		
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		log.info("Se realizo la modificacion del cliente " + cliente.toString());
		
		return retorno;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;		
		Integer registrosAfectados = 0;
		
		//Defino un objeto cliente 
		Cliente cliente = new Cliente();
		//le casteo el objeto o de los parametros
		cliente = (Cliente) o;
		Boolean retorno = false;
		
		//si existe una conexxion transaccional 
		cnn=this.connTrans!=null?connTrans:Conex.getConnection(false);	
		
		ps = cnn.prepareStatement(SQL_DELETE);
		ps.setString(1, cliente.getIdCliente());
		
		registrosAfectados = ps.executeUpdate();
		
		retorno=registrosAfectados>0?true:false;
		
		Conex.close(ps);
		
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		log.info("Se realizo la baja del cliente " + cliente.toString());
		
		
		
		
		return retorno;
	}
	public List<Cliente> ListarPorUbicacion(String idUbicacion, Usuario usuario) throws SQLException{
		List<Cliente> clientes = new ArrayList<Cliente>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Cliente cliente = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_UBICACION);
			ps.setString(1, idUbicacion);
			rs=ps.executeQuery();
			while(rs.next()) {
				cliente = new Cliente();
				CargarDatos(cliente, rs, usuario);
				clientes.add(cliente);
			}	
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al generar la lista de Equipos por Ubicacion " + e.getMessage() + " " + e.getCause());
			clientes = null;
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
		}
		
		log.info("Se genero la lista de moviles por ubicacion " + clientes.toString());
		return clientes;
		
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		Cliente cliente = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		cliente=(Cliente)o;
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps=cnn.prepareStatement(SQL_BASE + " WHERE "  + BY_ID );
		ps.setString(1, cliente.getIdCliente());
		rs=ps.executeQuery();
		
		while(rs.next()) {
			CargarDatos(cliente, rs, usuario);
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		return (Object) cliente;
	}
	
	/**
	 * Funcion que carga la clase de cliente por tipo y numero de documento por empresa
	 *
	 * @param tipoDocumento Tipo de documento del cliente DNI-Pasaporte-CUIT
	 * @param nroDocumento: Nro de documento del cliente 
	 * @param usuario: Usuario que esta conectado, para filtrar por empresa
	 * @return objeto cargado o null si no encuentra el cliente.
	 * @throws SQLException se escala al llamador
	 */
	public Cliente CargarClase(String tipoDocumento, String nroDocumento, Usuario usuario) throws SQLException {
		Cliente retorno = null;
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		
		cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
		ps = cnn.prepareStatement(SQL_BASE + " WHERE " + BY_DOCUMENTO + " AND " + BY_EMPRESA);
		ps.setString(1, tipoDocumento);
		ps.setString(2, nroDocumento);
		ps.setString(3, usuario.getEmpresa().getIdEmpresa());
		rs=ps.executeQuery();
		while(rs.next()) {
			retorno=new Cliente();
			CargarDatos(retorno,rs,usuario);
			
		}
		
		Conex.close(rs);
		Conex.close(ps);
		if(connTrans==null) {
			Conex.close(cnn);
		}
		
		if (retorno!=null) {
			log.info("Retorno el objeto de clientes cargado: " + retorno.toString());
		} else {
			log.info("No se encontro el cliente buscado");
		}
		return retorno;
	}
	

	@Override
	public List<?> Listar(Usuario usuario) {
		List<Cliente> listaClientes = new ArrayList<Cliente>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Cliente cli = null;
		
		try {
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
		
			ps=cnn.prepareStatement(SQL_BASE + " WHERE " + BY_EMPRESA);
			ps.setString(1, usuario.getEmpresa().getIdEmpresa());
			rs=ps.executeQuery();
			while(rs.next()) {
				cli = new Cliente();
				CargarDatos(cli, rs, usuario);
				listaClientes.add(cli);
			}
		} catch (SQLException e) {
			log.error("Error al generar la lista de clientes - " + e.getMessage() + " - " 
					+ e.getCause());
			listaClientes=null;
			
		} finally {
			Conex.close(rs);
			Conex.close(ps);
			if(connTrans == null) {
				Conex.close(cnn);
			}
			
		}
		
		log.debug("Se genero la lista de clientes " + listaClientes.toString());
		return listaClientes;
	}

	private void CargarDatos(Cliente cli, ResultSet rs, Usuario usu) throws SQLException {
		Usuario userOwner = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		Empresa empresa = new Empresa();
		EmpresaDAO eD = new EmpresaDAO();
		
		empresa.setIdEmpresa(rs.getString(Colecciones.Clientes.EMPRESA));
		empresa=eD.cargarClase(empresa.getIdEmpresa(), Colecciones.Empresas.ID);
		
		userOwner = uD.CargarClase(rs.getString(Colecciones.Clientes.USUARIO), empresa.getIdEmpresa());
		
		//TODO CARGAR LA CLASE DE USUARIO PROPIETARIO DEL REGISTRO
		
		cli.setIdCliente(rs.getString(Colecciones.Clientes.ID));
		cli.setNombre(rs.getString(Colecciones.Clientes.NOMBRE));
		cli.setApellido(rs.getString(Colecciones.Clientes.APELLIDO));
		cli.setTelefono(rs.getString(Colecciones.Clientes.TELEFONO));
		cli.setEmail(rs.getString(Colecciones.Clientes.EMAIL));
		cli.setCalle(rs.getString(Colecciones.Clientes.CALLE));
		cli.setNumero(rs.getString(Colecciones.Clientes.NUMERO));
		cli.setPiso(rs.getString(Colecciones.Clientes.PISO));
		cli.setDto(rs.getString(Colecciones.Clientes.DEPARTAMENTO));
		cli.setCodPost(rs.getString(Colecciones.Clientes.CODIGO_POSTAL));
		cli.setLocalidad(rs.getString(Colecciones.Clientes.LOCALIDAD));
		cli.setProvincia(rs.getString(Colecciones.Clientes.PROVINCIA));
		cli.setPais(rs.getString(Colecciones.Clientes.PAIS));
		cli.setCondicionIva(rs.getString(Colecciones.Clientes.CONDICION_IVA));
		cli.setDocumento(rs.getString(Colecciones.Clientes.DOCUMENTO));
		cli.setNombreFantasia(rs.getString(Colecciones.Clientes.NOMBRE_COMERCIAL));
		cli.setTipoDoc(rs.getString(Colecciones.Clientes.TIPO_DOCUMENTO));
		cli.setUsuario(userOwner);
		
		log.debug("Se genero registro de la lista de clientes: " + cli.toString());
	}
			
	
	

}
