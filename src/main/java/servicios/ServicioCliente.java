package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.google.gson.Gson;

import colecciones.Colecciones;
import colecciones.Colecciones.Clientes;
import database.ClienteDAO;
import database.ConfiguracionDAO;
import database.EmpresaDAO;
import database.UsuarioDAO;
import entities.Cliente;
import entities.Empresa;
import entities.Usuario;
import entities.beans.BeanCliente;
import entities.beans.BeanClienteSearch;
import entities.beans.BeanConfiguracion;


public class ServicioCliente implements Serializable {

	
	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioCliente.class);

	private Usuario usuarioLogin = null;
	
	
	public ServicioCliente() {
		
	}
	
	public ServicioCliente(Usuario usuarioLogin) {
		this.usuarioLogin = usuarioLogin;
	}
	
	public Usuario getUsuarioLogin() {
		return usuarioLogin;
	}

	public void setUsuarioLogin(Usuario usuarioLogin) {
		this.usuarioLogin = usuarioLogin;
	}

	public static void mostrarListaCliente (HttpServletRequest req, HttpServletResponse res, Usuario usuario){
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuario);
	    //req.setAttribute("listaclientes", cargarListaClientes(usuario));
			
		try {
			req.getRequestDispatcher("clientesvista.jsp").forward(req, res);
		} catch (ServletException | IOException e) {
			// TODO Auto-generated catch block
			log.error("Error al intentar mostrar la lista de clientes "
					+ e.getMessage() + " - " + e.getCause());
		}
			
				
		
	}
	
	public static void mostrarListaClienteServerSide(HttpServletRequest req, HttpServletResponse res, Usuario usuario) {
		
		Empresa empresa = new Empresa();
		EmpresaDAO eD = new EmpresaDAO();
		
		empresa = usuario.getEmpresa();
				
//		empresa.setIdEmpresa(usuario.getEmpresa().getIdEmpresa());
//		empresa=eD.cargarClase(empresa.getIdEmpresa(), Colecciones.Empresas.ID);
		
		BeanConfiguracion bConfig = new BeanConfiguracion();
		ConfiguracionDAO cDAO = new ConfiguracionDAO();
		
		try {
			bConfig=cDAO.CargarBeanConfiguracion(usuario);
		} catch (SQLException e) {
			bConfig.setMostrarDescuento("TO");
			bConfig.setMostrarIva("TO");
			bConfig.setMostrarSeguro("TO");
		}
		
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuario);
		session.setAttribute("empresaUsuario", empresa );
		session.setAttribute("ubicacionUsuario", usuario.getUbicacion());
		session.setAttribute("beanConfiguracion", bConfig);
		try {
			req.getRequestDispatcher("clientesvista.jsp").forward(req, res);
		} catch (ServletException | IOException e) {
			// TODO Auto-generated catch block
			log.error("Error al intentar mostrar la lista de clientes "
					+ e.getMessage() + " - " + e.getCause());
		}
	}
	
	public static void mostrarListaClienteTabulator(HttpServletRequest req, HttpServletResponse res, Usuario usuario) {
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuario);
		try {
			req.getRequestDispatcher("clientestabulator.jsp").forward(req, res);
		} catch (ServletException | IOException e) {
			// TODO Auto-generated catch block
			log.error("Error al intentar mostrar la lista de clientes "
					+ e.getMessage() + " - " + e.getCause());
		}
	}
	
	@SuppressWarnings("unchecked")
	private static List<Cliente> cargarListaClientes(Usuario usuarioLogin) {
		ClienteDAO cD = new ClienteDAO();
		return (List<Cliente>) cD.Listar(usuarioLogin);
	}
	

	public static void agregarCliente(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		//Defino objeto cliente
		Cliente cliente = new Cliente();
		//Recupero el usuario logineado
		Usuario usuarioLogin = null;
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		//1 - Cargo los datos del formulario
		cliente = AsignarDatosClientes(req, resp);
		//2 - Valido que el cliente cargado no exista
		
				try {
					if (ExisteCliente(req,resp,cliente)) {
						CargarListaClienteConError(req,resp, "El Cliente ya existe. Verifique los datos..");
					}else {
						if( GuardarCliente(req,resp,cliente, usuarioLogin)){
							mostrarListaCliente(req,resp, usuarioLogin);
						}
						
					}
				} catch (ServletException | IOException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		
	}
	
	private static boolean GuardarCliente(HttpServletRequest req, HttpServletResponse resp, Cliente cliente, Usuario usuario) {
		boolean retorno = false;
		ClienteDAO cDAO = new ClienteDAO();
		Cliente cli = null;
        
        try {
        	cli=(Cliente) (cDAO.AgregarDatos((Object) cliente, usuario));
            if(! cli.getIdCliente().equals(null)) {
            	retorno=true;
            }
        } catch (SQLException ex) {
            //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
        	log.error("Error al intentar guardar un cliente " + ex.getMessage() + " " + ex.getCause());
        
        }
        
		
		return retorno;
	}

	
	/**
	 * Procedimiento que carga la lista de clientes cuando hay un error
	 * @param req
	 * @param resp
	 */
	@SuppressWarnings("unchecked")
	public static void CargarListaClienteConError(HttpServletRequest req, HttpServletResponse resp, String msg) {
		HttpSession session = req.getSession();
		
		
		req.setAttribute("tieneerror", "si");
		req.setAttribute("mensajeerror", msg);
		Cliente cli = new Cliente();
		ClienteDAO cDao = new ClienteDAO();
		try {		
			List<Cliente> clientes = new ArrayList<Cliente>();
			clientes = (List<Cliente>) cDao.Listar(ServicioLogin.usuarioLogineado(req, resp));
			
			req.setAttribute("listaclientes", clientes);
			
			req.getRequestDispatcher("clientes.jsp").forward(req, resp);
		} catch (ServletException | IOException | SQLException e) {
			log.error("Error al intentar mostrar error en la lista de clientes " + e.getMessage() + " " + e.getCause());
			
			
		}
		
	}

	private static Cliente AsignarDatosClientes(HttpServletRequest request, HttpServletResponse response) {
		Cliente cli = new Cliente();
			
			
			cli.setNombre(request.getParameter("txtNombre"));
			cli.setApellido(request.getParameter("txtApellido"));
			cli.setCalle(request.getParameter("txtCalle"));
			cli.setNumero(request.getParameter("txtNum"));
			cli.setPiso(request.getParameter("txtPiso"));
			cli.setDto(request.getParameter("txtDepto"));
			cli.setLocalidad(request.getParameter("txtLocalidad"));
			cli.setCodPost(request.getParameter("txtCodigoPostal"));
			cli.setProvincia(request.getParameter("txtProvincia"));
			cli.setPais(request.getParameter("txtPais"));
			cli.setTelefono(request.getParameter("txtTelefono"));
			cli.setEmail(request.getParameter("txtMail"));
			cli.setTipoDoc(request.getParameter("tdp"));
			cli.setDocumento(request.getParameter("nroDocumento"));
			cli.setCondicionIva(request.getParameter("condicionAfip"));
			cli.setTipoCliente(request.getParameter("tipoCliente"));
			cli.setBarrio(request.getParameter("txtBarrio"));
			cli.setCodUbicacionCliente(request.getParameter("txtTUbicacionCliente"));;
			
			if(request.getParameter("tdp").equals("CUIT")) {
				cli.setNombreFantasia(request.getParameter("txtNombre"));
			}
			
		return cli;
	}
	
/**
 * Funcion que valida la existencia del cliente
 * @param request Requerimiento del cliente	
 * @param response
 * @param cliente Objeto Cliente con los datos del cliente a dar de alta.
 * @return Retorna Verdadero si el cliente existe.
 * @throws ServletException
 * @throws IOException
 * @throws SQLException
 */
	private static boolean ExisteCliente(HttpServletRequest request, HttpServletResponse response, Cliente cliente) throws ServletException, IOException, SQLException {
		boolean existeCliente = false;
		Cliente cliAux = new Cliente();
		ClienteDAO CD = new ClienteDAO();
		Usuario usuarioLogin = new Usuario();
		
		usuarioLogin = ServicioLogin.usuarioLogineado(request, response);
		
		cliAux = CD.CargarClase(cliente.getTipoDoc(), cliente.getDocumento(), usuarioLogin);
		if (cliAux!=null) {
			if(!cliAux.getIdCliente().isEmpty()) {
				existeCliente = true;
			}
		}
		
		return existeCliente;
	}

	public static void mostrarDatoCliente(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
			String idCliente) throws SQLException{
		
		Cliente cliente=new Cliente();	//Defino objeto Cliente
		ClienteDAO cD = new ClienteDAO(); //Defino objeto ClienteDAO
		BeanCliente bCliente = new BeanCliente(); //Defino objeto del tipo BeanCliente
		
		
		cliente.setIdCliente(idCliente);  //Seteo el id del cliente;
		
		cliente = (Cliente) cD.CargarClase(cliente, usuarioLogin); //Cargo los datos del objeto cliente
		
		log.info("Se cargo el objeto cliente a modificar " + cliente.toString());
		try {
			if(cliente!=null) {
				asignarDatosBeanCliente(bCliente, cliente); //Le paso los datos del objeto cliente al bean.
				
				Gson gson = new Gson(); //Defino un objeto Gson
				String clienteJson = gson.toJson(bCliente); //transformo en Json el Bean
				PrintWriter printWriter;
				printWriter = resp.getWriter();  //Inicializo un objeto Writer
				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				printWriter.write(clienteJson);
				printWriter.close();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			log.info("La consulta de cliente no devolvio respuesta valida - idCliente: " + idCliente);
		}
	}

		private static void asignarDatosBeanCliente(BeanCliente bC, Cliente c) {
			bC.setIdCliente(c.getIdCliente());
			 bC.setNombre(c.getNombre());;
			 bC.setApellido(c.getApellido());
			 bC.setTelefono(c.getTelefono());
			 bC.setEmail(c.getEmail());
			 bC.setCalle(c.getCalle());
			 bC.setNumero(c.getNumero());
			 bC.setPiso(c.getPiso());
			 bC.setDto(c.getDto());
			 bC.setCodPost(c.getCodPost());
			 bC.setLocalidad(c.getLocalidad());
			 bC.setProvincia(c.getProvincia());
			 bC.setPais(c.getPais());
			 bC.setCondicionIva(c.getCondicionIva());
			 bC.setDocumento(c.getDocumento());
			 bC.setNombreFantasia(c.getNombreFantasia());
			 bC.setTipoDoc(c.getTipoDoc());
			 bC.setIdUbicacion(c.getUsuario().getUbicacion().getIdUbicacion());
			 bC.setIdEmpresa(c.getUsuario().getEmpresa().getIdEmpresa());
			 bC.setUserName(c.getUsuario().getUserName());
			 bC.setTipoCliente(c.getTipoCliente());
			 bC.setBarrio(c.getBarrio());
			 bC.setCodUbicacionCliente(c.getCodUbicacionCliente());
		}

	
	
	


	

	public static void modificarDatosCliente(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws SQLException  {
		Cliente clienteOld = new Cliente();
		Cliente clienteNew = new Cliente();
		ClienteDAO cD = new ClienteDAO();
		
		clienteNew = AsignarDatosClientes(req, resp);
		clienteNew.setIdCliente(req.getParameter("idCliente"));
		
		log.info("Se cargo el cliente a modificar -" + clienteNew.toString());
		
		clienteOld.setIdCliente(req.getParameter("idCliente"));
		clienteOld = (Cliente) cD.CargarClase(clienteOld, usuarioLogin);
		log.info("Se cargo el cliente original - " + clienteOld.toString());
		clienteNew.setUsuario(clienteOld.getUsuario());
		
		if(clienteNew.getUsuario()==null) {
			clienteNew.setUsuario(usuarioLogin);
		}
		
		
		if(!clienteOld.equals(clienteNew)) {
			if(cD.ModificarDatos(clienteNew, usuarioLogin)) {
				log.info("Se grabo la actualizacion del cliente");
				
				mostrarListaCliente(req,resp, usuarioLogin);
			}else{
				CargarListaClienteConError(req,resp, "Fallo en la actualización del cliente. No se afectaros registros");
			}
		}
		
	}

	public static void borrarDatoCliente(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idCliente) {
		
		ClienteDAO cd = new ClienteDAO();
		Cliente cliente = new Cliente();
		cliente.setIdCliente(idCliente);
		try {
			if(cd.BorrarDatos(cliente, usuarioLogin)) {
				mostrarListaCliente(req,resp, usuarioLogin);
			}
			log.info("Se borro el siguiente dato: " + cliente.toString());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@SuppressWarnings("unchecked")
	public static void listarClientesPorEmpresa(HttpServletRequest req, HttpServletResponse resp, String userId) {
		Usuario usuario = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		List<Clientes> Clientes = new ArrayList<Clientes>();
		ClienteDAO cDAO = new ClienteDAO();
		
		
		usuario.setIdUsuario(userId);
		try {
			usuario = uD.CargarClase(usuario);
			Clientes = (List<colecciones.Colecciones.Clientes>) cDAO.Listar(usuario);
		
			log.info("Se genero la lista de clientes para pasarla por Json");
			log.debug("Cantidad de items en lista:" + Clientes.size());
			
			if(Clientes!=null) {
				
				Gson gson = new Gson(); //Defino un objeto Gson
				String clientesJson = gson.toJson(Clientes); //transformo en Json el Bean
				PrintWriter printWriter;
				printWriter = resp.getWriter();  //Inicializo un objeto Writer
				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				printWriter.write(clientesJson);
				printWriter.close();
				
				log.info("Se gneero el json con la lista de clientes");
			}
			
		} catch (SQLException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			log.error("Se produjo un error al tratar de generar la lista de clientes en Json " + e.getMessage() + " " + e.getCause());
			
		
		}
		
	}

	public static void buscarClienteLista(HttpServletRequest req, HttpServletResponse resp, String userid, String searchValue) {
		//echo
		List<BeanClienteSearch> clientes = new ArrayList<BeanClienteSearch>();
		ClienteDAO cD = new ClienteDAO();
		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		try {
			
			usuarioLogin.setIdUsuario(userid);
			usuarioLogin=uD.CargarClase(usuarioLogin);
			//probando
			clientes=cD.ListaClientesBusqueda(usuarioLogin.getEmpresa().getIdEmpresa(),searchValue);
		
			if(clientes!=null) {
				Gson gson = new Gson(); //Defino un objeto Gson
				String clientesJson = gson.toJson(clientes); //transformo en Json el Bean
				PrintWriter printWriter;
				
					printWriter = resp.getWriter();
				 //Inicializo un objeto Writer
				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				printWriter.write(clientesJson);
				
				log.info("Se genera Json de Clientes");
				
				printWriter.close();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
			log.info("Se gneero el json con la lista de clientes");
		
		
		
		
	}

}
