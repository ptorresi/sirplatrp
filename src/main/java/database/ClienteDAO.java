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
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCliente;
import entities.beans.BeanClienteSearch;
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
		

		
		private static final String SQL_SEARCH = "SELECT " + Colecciones.Clientes.ID + " , CONCAT( " + Colecciones.Clientes.NOMBRE + " , ' ' ," + Colecciones.Clientes.APELLIDO + " ) AS Nombre ,"
												+ Colecciones.Clientes.TELEFONO + " , " + Colecciones.Clientes.EMAIL + " , CONCAT( " 
												+ Colecciones.Clientes.CALLE + " , ' ' ," + Colecciones.Clientes.NUMERO + " , ' ' , " + Colecciones.Clientes.PISO + " , ' ' , " + Colecciones.Clientes.DEPARTAMENTO 
												+ " ) as Direccion , " + Colecciones.Clientes.TIPO_DOCUMENTO + ", " + Colecciones.Clientes.DOCUMENTO + " , " + Colecciones.Clientes.TIPO_CLIENTE + " , " +   Colecciones.Clientes.APELLIDO + " , "
												+ Colecciones.Clientes.CALLE + " , " + Colecciones.Clientes.NUMERO + " , " + Colecciones.Clientes.PISO + " , " + Colecciones.Clientes.DEPARTAMENTO + " , " + Colecciones.Clientes.CODIGO_POSTAL
												+ " , " + Colecciones.Clientes.LOCALIDAD + " , " + Colecciones.Clientes.PROVINCIA + " , " + Colecciones.Clientes.PAIS + " , " + Colecciones.Clientes.UBICACION + " , " + Colecciones.Clientes.USUARIO + " , " + Colecciones.Clientes.BARRIO
												+ " FROM "
												+ Colecciones.Clientes.NOMBRE_TABLA 
												+ " WHERE " //( "
//												+ Colecciones.Clientes.NOMBRE + " LIKE ? OR "
//												+ Colecciones.Clientes.APELLIDO + " LIKE ? OR "
//												+ Colecciones.Clientes.TELEFONO + " LIKE ? OR "
//												+ Colecciones.Clientes.EMAIL + " LIKE ? OR "
//												+ Colecciones.Clientes.CALLE + " LIKE ? OR "
//												+ Colecciones.Clientes.NUMERO + " LIKE ? OR " 
//												+ Colecciones.Clientes.PISO + " LIKE ? OR "
//												+ Colecciones.Clientes.DEPARTAMENTO + " LIKE ? OR "
//												+ Colecciones.Clientes.LOCALIDAD + " LIKE ? OR "
//												+ Colecciones.Clientes.PROVINCIA + " LIKE ? OR "
//												+ Colecciones.Clientes.CODIGO_POSTAL + " LIKE ? OR "
//												+ Colecciones.Clientes.TIPO_DOCUMENTO + " LIKE ? OR "
//												+ Colecciones.Clientes.DOCUMENTO + " LIKE ? OR "
//												+ Colecciones.Clientes.TIPO_CLIENTE + " LIKE ? ) AND "
												+ Colecciones.Clientes.EMPRESA + " = ? ";
												//+ " LIMIT 500";
		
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
						+ Colecciones.Clientes.USUARIO + " , "
						+ Colecciones.Clientes.TIPO_CLIENTE + " , "
						+ Colecciones.Clientes.BARRIO + " , "
						+ Colecciones.Clientes.CODBUICACIONCLIENTE +

			            " ) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
		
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
				+ Colecciones.Clientes.USUARIO + "= ?, "
				+ Colecciones.Clientes.TIPO_CLIENTE + "= ?, "
				+ Colecciones.Clientes.BARRIO + "= ?, "
				+ Colecciones.Clientes.CODBUICACIONCLIENTE + " = ?"
				+ " WHERE " + Colecciones.Clientes.ID + " = ?";
		
		
		private static final String SQL_DELETE = 
				"DELETE FROM " + Colecciones.Clientes.NOMBRE_TABLA
				+ " WHERE ( " 
				 + Colecciones.Clientes.ID + " = ?)";
				
			
		
		private static final String SQL_LISTA_CLIENTES = SQL_BASE +
				" WHERE ( " 
				+ Colecciones.Clientes.ID + " = ? OR " 
				+ Colecciones.Clientes.NOMBRE + " = ?  OR "
				+ Colecciones.Clientes.APELLIDO + " = ? OR "
				+ Colecciones.Clientes.TELEFONO+ " = ? OR "
				+ Colecciones.Clientes.EMAIL+ " = ? OR "
				+ Colecciones.Clientes.CALLE+ " = ? OR "
				+ Colecciones.Clientes.NUMERO+ " = ? OR "
				+ Colecciones.Clientes.PISO+ " = ? OR "
				+ Colecciones.Clientes.DEPARTAMENTO+ " = ? OR "
				+ Colecciones.Clientes.CODIGO_POSTAL+ " = ? OR "
				+ Colecciones.Clientes.LOCALIDAD+ " = ? OR "
				+ Colecciones.Clientes.PROVINCIA+ " = ? OR "
				+ Colecciones.Clientes.PAIS+ " = ? OR "
				+ Colecciones.Clientes.CONDICION_IVA+ " = ? OR "
				+ Colecciones.Clientes.DOCUMENTO+ " = ? OR "
				+ Colecciones.Clientes.NOMBRE_COMERCIAL + " = ? OR "
				+ Colecciones.Clientes.TIPO_DOCUMENTO + " = ? OR "
				+ Colecciones.Clientes.EMPRESA + " = ? OR "				
				+ Colecciones.Clientes.USUARIO + " = ? OR "
				+ Colecciones.Clientes.TIPO_CLIENTE + " = ? ) AND " 
				+ Colecciones.Clientes.UBICACION+ " = ? ";
		
		private static final String SQL_ORDER = " ORDER BY ? ?";
		
		private static final String SQL_LIMIT = "LIMIT ? , ? ";
				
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
		ps.setString(21,cliente.getTipoCliente());
		ps.setString(22, cliente.getBarrio());
		ps.setString(23, cliente.getCodUbicacionCliente());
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
		ps.setString(17, cliente.getUsuario().getEmpresa().getIdEmpresa());
		ps.setString(18, cliente.getUsuario().getUbicacion().getIdUbicacion());
		ps.setString(19, cliente.getUsuario().getUserName());
		ps.setString(20, cliente.getTipoCliente());
		ps.setString(21, cliente.getBarrio());		
		ps.setString(22, cliente.getCodUbicacionCliente());
		ps.setString(23, cliente.getIdCliente());
		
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
		cli.setTipoCliente(rs.getString(Colecciones.Clientes.TIPO_CLIENTE));
		cli.setBarrio(rs.getString(Colecciones.Clientes.BARRIO));
		cli.setCodUbicacionCliente(rs.getString(Colecciones.Clientes.CODBUICACIONCLIENTE));

		log.debug("Se genero registro de la lista de clientes: " + cli.toString());
	}
		
	
	@SuppressWarnings("null")
	public List<BeanCliente> ListaClientesServerSide (int inicio, int largo , String idEmpresa, String valorBusqueda, String ordenColumna, String ordenDireccion) {
		List<BeanCliente> clientes = new ArrayList<>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet resultSet = null;
		Usuario usu = new Usuario();
        Empresa emp = new Empresa();
        Ubicacion ubi = new Ubicacion();
        BeanCliente cliente = null;
		String cadenaConsulta = "";
		int opcionBusqueda = 0;
		
		Empresa empresa = new Empresa();
		EmpresaDAO eD = new EmpresaDAO();
		UsuarioDAO uD = new UsuarioDAO();
		
		
		
		cadenaConsulta = SQL_BASE + " WHERE " + BY_EMPRESA;
		opcionBusqueda = 1;
		
		
		if (largo!=0) {
			if(!ordenColumna.equals("0")) {
				cadenaConsulta = cadenaConsulta + SQL_ORDER + SQL_LIMIT;
				opcionBusqueda = 3;
			} else {
				cadenaConsulta = cadenaConsulta + SQL_LIMIT;
				opcionBusqueda = 4;
			}
		}else {
			if(!ordenColumna.equals("0")) {
				cadenaConsulta = cadenaConsulta + SQL_ORDER;
				opcionBusqueda = 2;
			}
			
		}
		
		
		
		try {
			
			
			//cadenaConsulta = SQL_LISTA_CLIENTES;
			
			cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(cadenaConsulta);			
			ps.setString(1, idEmpresa);
			ps.setInt(2, inicio);
			ps.setInt(3, largo);
			
//			for (int i = 0; i < 20; i++) {
//				ps.setString(i+1, valorBusqueda ); 
//			}
//			ps.setString(21, idEmpresa);
//			
//			switch (opcionBusqueda) {
//			case 2:
//				ps.setString(22, ordenColumna);
//				ps.setString(23, ordenDireccion);
//				break;
//			case 3:
//				ps.setString(22, ordenColumna);
//				ps.setString(23, ordenDireccion);
//				ps.setInt(24, inicio);
//				ps.setInt(25, largo);
//				break;
//				
//			case 4:
//				ps.setInt(22, inicio);
//				ps.setInt(23, largo);
//				
//				break;
//			default:
//			}
			
			resultSet=ps.executeQuery();
			
			log.debug(resultSet.toString());
			
			while (resultSet.next()) {
			    
				
				cliente = new BeanCliente();
			    
			    cliente.setIdCliente(resultSet.getString("idCliente"));
			    cliente.setNombre(resultSet.getString("Nombre"));
			    cliente.setApellido(resultSet.getString("Apellido"));
			    cliente.setTelefono(resultSet.getString("Telefono"));
			    cliente.setEmail(resultSet.getString("Email"));
			    cliente.setCalle(resultSet.getString("Calle"));
			    cliente.setNumero(resultSet.getString("Numero"));
			    cliente.setPiso(resultSet.getString("Piso"));
			    cliente.setDto(resultSet.getString("Dto"));
			    cliente.setCodPost(resultSet.getString("CodPost"));
			    cliente.setLocalidad(resultSet.getString("Localidad"));
			    cliente.setProvincia(resultSet.getString("Provincia"));
			    cliente.setPais(resultSet.getString("Pais"));
			    cliente.setCondicionIva(resultSet.getString("CondicionIva"));
			    cliente.setDocumento(resultSet.getString("Documento"));
			    cliente.setNombreFantasia(resultSet.getString("NombreFantasia"));
			    cliente.setTipoDoc(resultSet.getString("TipoDoc"));
			    cliente.setUserName(resultSet.getString("userName"));
			    cliente.setIdEmpresa(resultSet.getString("id_empresa"));
			    cliente.setIdUbicacion(resultSet.getString("id_Ubicacion"));
//	                    cliente.setUsuario().setIdEmpresa(resultSet.getString("id_empresa"));
//	                    cliente.setUsuario().setIdUbicacion(resultSet.getString("id_Ubicacion"));
//	                    cliente.setUsuario().setUserName(resultSet.getString("userName"));
			    cliente.setTipoCliente(resultSet.getString("tipoCliente"));
			    clientes.add(cliente);
			}
			
		} catch (SQLException e) {
			log.error("Error al generar el resultSet de Clientes." + e.getMessage() + " " + e.getCause());
			resultSet = null;
		} finally {
			Conex.close(resultSet);
			Conex.close(ps);
			
				Conex.close(cnn);
			
		}
		
		
		
		return clientes;
		
	}
	
	public List<BeanClienteSearch> ListaClientesBusqueda(String idEmpresa,String valorBusqueda){
		List<BeanClienteSearch> clientesBusqueda = new ArrayList<>();
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet resultSet = null;
        BeanClienteSearch cliente = null;
        
        try {
        	cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
			ps = cnn.prepareStatement(SQL_SEARCH);
//			for (int i = 0; i < 14; i++) {
//				ps.setString(i+1, "%" + valorBusqueda + "%");
//			}
			ps.setString(1, idEmpresa);
			
			resultSet = ps.executeQuery();
			
			while(resultSet.next()) {
				cliente = new BeanClienteSearch();
				cliente.setIdCliente(resultSet.getString(Colecciones.Clientes.ID));
				cliente.setNombre(resultSet.getString(Colecciones.Clientes.NOMBRE));			    
			    cliente.setTelefono(resultSet.getString(Colecciones.Clientes.TELEFONO));
			    cliente.setEmail(resultSet.getString(Colecciones.Clientes.EMAIL));
			    cliente.setDomicilio(resultSet.getString("Direccion"));
			    cliente.setTipoDoc(resultSet.getString(Colecciones.Clientes.TIPO_DOCUMENTO));
			    cliente.setDocumento(resultSet.getString(Colecciones.Clientes.DOCUMENTO));
			    cliente.setTipoCliente(resultSet.getString(Colecciones.Clientes.TIPO_CLIENTE));
			    cliente.setApellido(resultSet.getString(Colecciones.Clientes.APELLIDO));
			    cliente.setCalle(resultSet.getString(Colecciones.Clientes.CALLE));
			    cliente.setNumero(resultSet.getString(Colecciones.Clientes.NUMERO));
			    cliente.setPiso(resultSet.getString(Colecciones.Clientes.PISO));
			    cliente.setDto(resultSet.getString(Colecciones.Clientes.DEPARTAMENTO));
			    cliente.setCodPost(resultSet.getString(Colecciones.Clientes.CODIGO_POSTAL));
			    cliente.setLocalidad(resultSet.getString(Colecciones.Clientes.LOCALIDAD));
			    cliente.setProvincia(resultSet.getString(Colecciones.Clientes.PROVINCIA));
			    cliente.setPais(resultSet.getString(Colecciones.Clientes.PAIS));
			    cliente.setUbicacion(resultSet.getString(Colecciones.Clientes.UBICACION));
			    cliente.setUsuario(resultSet.getString(Colecciones.Clientes.USUARIO));
			    cliente.setBarrio(resultSet.getString(Colecciones.Clientes.BARRIO));;
			   
			    clientesBusqueda.add(cliente);
				
			}
        
		} catch (SQLException e) {
			log.error("Error al generar el resultSet de Clientes." + e.getMessage() + " " + e.getCause());
			clientesBusqueda=null;
		} finally {
			Conex.close(resultSet);
			Conex.close(ps);
			
				Conex.close(cnn);
			
		}
		return clientesBusqueda;
	}

}
