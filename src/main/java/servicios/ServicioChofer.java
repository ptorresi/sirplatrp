package servicios;

import java.io.IOException;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import database.ChoferDAO;
import database.ClienteDAO;
import database.MovilesDAO;
import database.UbicacionDAO;
import entities.Chofer;
import entities.Cliente;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import tools.Tools;

public class ServicioChofer implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioChofer.class);

	
public ServicioChofer() {
		
	}
	
	public static void mostrarListaChoferes(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuarioLogin", usuarioLogin);
		req.setAttribute("listaChoferes", cargarListaChoferes(usuarioLogin));
		
		try {
			req.getRequestDispatcher("choferes.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar l a lista de Choferes " 
					+ e.getMessage() + " " + e.getCause());
		}
	}




	@SuppressWarnings("unchecked")
	private static List<Chofer> cargarListaChoferes(Usuario usuarioLogin) {
		ChoferDAO chD = new ChoferDAO();
		List<Chofer> choferes = new ArrayList<Chofer>();
		
		try {
			choferes = (List<Chofer>) chD.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Choferes " + e.getMessage() + " " + e.getCause());
			choferes = null;

		}
		
		
		return choferes;
	}
	
	
	public static void agregarChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, ServletException, SQLException {
		//Defino objeto chofer
		Chofer chofer = new Chofer();
		
		
		//1 - Cargo los datos del formulario
		chofer = AsignarDatosChoferes(req, resp, usuarioLogin);
		//2 - Valido que el cliente cargado no exista
		try {	
		if (ExisteChofer(req,resp,chofer)) { //Valida si el chofer esta repetido
				CargarListaChoferConError(req,resp,usuarioLogin); //muestro la lista de choferes con error
		}else {
				if( GuardarChofer(req,resp,chofer, usuarioLogin)){ //Guarda los datos del chofer
					mostrarListaChofer(req,resp, usuarioLogin);		//Muestra la lista con datos nuevos
				}
				
		}
	} catch (ServletException | IOException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	
					
					
	}
			
		
	}
	
	private static void mostrarListaChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
			HttpSession session = req.getSession();
			session.setAttribute("usuariologin", usuarioLogin);
		    req.setAttribute("listaChoferes", cargarListaChoferes(usuarioLogin));
				
			try {
				req.getRequestDispatcher("choferes.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				
				log.error("Error al intentar mostrar la lista de clientes "
						+ e.getMessage() + " - " + e.getCause());
			}
				
					
			
		}
		


	

	public static void CargarListaChoferConError(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		
		
		req.setAttribute("tieneerror", "si");
		req.setAttribute("mensajeerror", "El Camion ya existe. Revise los datos ingresados.");
		Chofer chofer = new Chofer();
		ChoferDAO cDAO = new ChoferDAO();					//Inicializo el DAO de chofer
		try {		
			List<Chofer> choferes = new ArrayList<Chofer>();
			choferes = (List<Chofer>) cDAO.Listar(ServicioLogin.usuarioLogineado(req, resp));
			
			req.setAttribute("listachoferes", choferes);
			
			req.getRequestDispatcher("choferes.jsp").forward(req, resp);
		} catch (ServletException | IOException | SQLException e) {
			log.error("Error al intentar mostrar error en la lista de camiones " + e.getMessage() + " " + e.getCause());
			
			
		}
	}

	
	


	private static boolean GuardarChofer(HttpServletRequest req, HttpServletResponse resp, Chofer chofer, Usuario usuario) throws SQLException {
		boolean retorno = false;							//Inicializo Valor de Retorno
		ChoferDAO cDAO = new ChoferDAO();					//Inicializo el DAO de chofer
		Chofer chof = null;									//Inicializo Objeto Auxiliar
        
       try {
    	chof=(Chofer) (cDAO.AgregarDatos( chofer, usuario));
    	
    	if(chof!=null) {
            	retorno=true;
            }}
       catch (SQLException ex) {
           //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
       	log.error("Error al intentar guardar un camion " + ex.getMessage() + " " + ex.getCause());
       
       }
       
        
      
		
		return retorno;
	}


private static Chofer AsignarDatosChoferes (HttpServletRequest request, HttpServletResponse response, Usuario userLogin) {
	Chofer chof = new Chofer ();
		
		chof.setNombre(request.getParameter("txtNombre")); 
		chof.setApellido(request.getParameter("txtApellido")); 
		chof.setCalle(request.getParameter("txtCalle")); 
		chof.setNumero(request.getParameter("txtNumero")); 
		chof.setPiso(request.getParameter("txtPiso")); 
		chof.setDto(request.getParameter("txtDto"));
		chof.setLocalidad(request.getParameter("txtLocalidad")); 
		chof.setCodPost(request.getParameter("txtCodPost")); 
		chof.setProvincia(request.getParameter("txtProvincia")); 
		chof.setPais(request.getParameter("txtPais")); 
		chof.setTelefono(request.getParameter("txtTelefono")); 
		chof.setEmail(request.getParameter("txtMail")); 
		chof.setNroRegistro(request.getParameter("txtNroRegistro")); 
		chof.setCategoria(request.getParameter("txtCategoria")); 
		chof.setVencimiento(Tools.DarFormatoFecha(request.getParameter("txtVencimiento"))); 
		
		
		chof.setIdUbicacion(userLogin.getUbicacion().getIdUbicacion()); 
		chof.setUserName(userLogin.getUserName()); 
		chof.setIdEmpresa(userLogin.getEmpresa().getIdEmpresa()); 
		
        String tipoAbm=request.getParameter("tipoABM");
		
		if (tipoAbm=="A"){
			chof.setIdChoferes(Tools.newId());
		} else {
			chof.setIdChoferes(request.getParameter("idChofer"));
		}
		
		
		
		return chof;
		
}
private static boolean ExisteChofer(HttpServletRequest request, HttpServletResponse response, Chofer chofer) throws ServletException, IOException, SQLException {
	boolean existeChofer = false;				//Valor de Retorno de la funcion, devuelve verdadero si el chofer existe
	Chofer chofAux = new Chofer();				//Objeto chofer auxiliar
	ChoferDAO CD = new ChoferDAO();				//Objeto DAO de Chofer - maneja las conexiones a la base de datos.
	Usuario usuarioLogin = new Usuario();		//Objeto Usuario Logineado
	
	usuarioLogin = ServicioLogin.usuarioLogineado(request, response);	//Cargo el usuario logineado
	
	chofAux = CD.CargarClase(chofer.getNombre(), chofer.getApellido(), chofer.getNroRegistro(), usuarioLogin);
	if (chofAux!=null) {
		if(!chofAux.getIdChofer().equals("")) {
			existeChofer = true;
		}
	}
	
	return existeChofer;
}
public static void borrarDatoChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idChofer) {
	
	ChoferDAO cDAO = new ChoferDAO();					//Inicializo el DAO de chofer
	Chofer chofer = new Chofer();
	chofer.setIdChoferes(idChofer);
	try {

		
		if(cDAO.BorrarDatos(chofer, usuarioLogin)) {
			mostrarListaChoferes(req,resp, usuarioLogin);
		}
		else {
			//TODO Mostrar lista con mensaje de no poder borrar
			mostrarListaChoferes(req,resp, usuarioLogin);
		}
		log.info("Se borro el siguiente chofer: " + chofer.toString());
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

public static void editarChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuariologin,String idChofer) throws SQLException {
	
//	Cliente clienteOld = new Cliente();
//	Cliente clienteNew = new Cliente();
//	ClienteDAO cD = new ClienteDAO();
//	
//	clienteNew = AsignarDatosClientes(req, resp);
//	clienteNew.setIdCliente(req.getParameter("idCliente"));
//	
//	log.info("Se cargo el cliente a modificar -" + clienteNew.toString());
//	
//	clienteOld.setIdCliente(req.getParameter("idCliente"));
//	clienteOld = (Cliente) cD.CargarClase(clienteOld, usuarioLogin);
//	log.info("Se cargo el cliente original - " + clienteOld.toString());
//	clienteNew.setUsuario(clienteOld.getusuario());
//	
//	if(clienteNew.getusuario()==null) {
//		clienteNew.setUsuario(usuarioLogin);
//	}
	
	
	
	
	Chofer chofer = new Chofer();
	Chofer choferNew = new Chofer();
	ChoferDAO cDAO = new ChoferDAO();					//Inicializo el DAO de chofer
	
	choferNew = AsignarDatosChoferes(req, resp, usuariologin);
	choferNew.setIdChoferes(idChofer);
	
	chofer.setIdChoferes(idChofer);
	chofer = (Chofer) cDAO.CargarClase(chofer,usuariologin);
	
	choferNew.setUserName(chofer.getUserName());
	choferNew.setIdEmpresa(chofer.getIdEmpresa());
	
	
	
	
	if (!chofer.equals(choferNew)) {
		cDAO.ModificarDatos(choferNew, usuariologin);
		mostrarListaChoferes(req, resp, usuariologin);
	}
}

@SuppressWarnings("unchecked")
public static void buscarChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	List<Chofer> choferes = new ArrayList<Chofer>();
	ChoferDAO chD = new ChoferDAO();
	
	try {
		choferes=(List<Chofer>) chD.Listar(usuarioLogin);
		Tools.JsonGenerator(resp, choferes);
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
}
}