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

import org.apache.bcel.generic.IF_ACMPEQ;
import org.apache.log4j.Logger;

import com.google.gson.Gson;

import database.ClienteDAO;
import database.MovilesDAO;
import database.ServicioDAO;
import database.UbicacionDAO;
import entities.Cliente;
import entities.Movil;
import entities.Servicio;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCamion;

public class ServicioServicio implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioCamion.class);

	
	public ServicioServicio() {
		
	}

	public static void mostrarListaServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuarioLogin);
		req.setAttribute("listaServicio", cargarListaServicio(usuarioLogin)) ;
		
		try {
			req.getRequestDispatcher("servicio.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de servicio " 
					+ e.getMessage() + " " + e.getCause());
		}
	}
	
	public static void mostrarAltaServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuarioLogin);
		req.setAttribute("nuevoservice.jsp", cargarListaServicio(usuarioLogin)) ;
		
		try {
			req.getRequestDispatcher("servicio.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de servicio " 
					+ e.getMessage() + " " + e.getCause());
		}
	}

	@SuppressWarnings("unchecked")
	private static Object cargarListaServicio(Usuario usuarioLogin) {
		ServicioDAO sD = new ServicioDAO();
		List<Servicio> servicios = new ArrayList<Servicio>();
		
		try {
			servicios = (List<Servicio>) sD.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de servicios " + e.getMessage() + " " + e.getCause());
			
		}
		return servicios;
	}



public static void agregarCamion(HttpServletRequest req, HttpServletResponse resp, Usuario user) throws IOException {
	//Defino objeto chofer
	Servicio sD = new Servicio();

	//Recupero el chofer logineado
	Usuario usuarioLogin = user;
	
	//1 - Cargo los datos del formulario
	sD = AsignarDatosServicio(req, resp, usuarioLogin);
	//2 - Valido que el cliente cargado no exista
	
	try {
				
					if( GuardarServicio(req,resp,sD, usuarioLogin)){
						mostrarListaServicio(req,resp, usuarioLogin);
					}
				
		} catch (SQLException e) {
//					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error(e);
		}
			
			
}
	









@SuppressWarnings("unused")
private static boolean GuardarServicio(HttpServletRequest req, HttpServletResponse resp, Servicio servicio, Usuario usuario) {
	boolean retorno = false;
	ServicioDAO sDAO = new ServicioDAO();
	Servicio sD = new Servicio();
    
    try {
    	sD=(Servicio) (sDAO.AgregarDatos((Object) servicio, usuario));
        if(! sD.getIdServicio().equals(null)) {
        	retorno=true;
        }
    } catch (SQLException ex) {
        //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
    	log.error("Error al intentar guardar un camion " + ex.getMessage() + " " + ex.getCause());
    
    }
    
	
	return retorno;
}

private static Servicio AsignarDatosServicio (HttpServletRequest request, HttpServletResponse response,Usuario login) {
	Servicio sD = new Servicio();
	
	
	sD.setIdUbicacion(login.getUbicacion().getIdUbicacion()); 
	cam.setUserName(login.getUserName()); 
	cam.setIdEmpresa (login.getEmpresa().getIdEmpresa()); 
	cam.setMarca(request.getParameter("txtMarca"));
	cam.setModelo(request.getParameter("txtModelo"));
	cam.setDescripcion(request.getParameter("txtDescripcion"));
	cam.setPatente(request.getParameter("txtPatente"));
	cam.setTara(Integer.parseInt( request.getParameter("txtTara")));
	cam.setCargaMax(Integer.parseInt( request.getParameter("txtCargaMax")));
	cam.setNroBien(request.getParameter("txtNroBien"));
	
	
	

	
return sD;
}
private static boolean ExisteCamion(HttpServletRequest request, HttpServletResponse response, Movil movil) throws ServletException, IOException, SQLException {
boolean existeCamion = false;
Movil camAux = new Movil();
MovilesDAO CD = new MovilesDAO();
Usuario usuarioLogin = new Usuario();

usuarioLogin = ServicioLogin.usuarioLogineado(request, response);

camAux = (Movil) CD.CargarClase( movil , usuarioLogin);  
if (camAux!=null) {
	if(!camAux.getNroBien().equals("")) {
		existeCamion = true;
	}
}



return existeCamion;
}

public static void borrarDatoCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idCamion) {
	
	MovilesDAO CD = new MovilesDAO();
	Movil cam = new Movil();
	cam.setIdMovil(idCamion);
	try {
		
		
			
			if(CD.BorrarDatos(cam, usuarioLogin)) {
				mostrarListaServicio(req,resp, usuarioLogin);
			}
		
		 else {
			//TODO Mostrar lista con mensaje de no poder borrar
			mostrarListaServicio(req,resp, usuarioLogin);
		}
		log.info("Se borro el siguiente dato: " + cam.toString());
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}


private static Movil AsignarDatosCamionesModificados (HttpServletRequest request, HttpServletResponse response,Usuario login) {
Movil cam = new Movil ();
	
	
	cam.setUserName(login.getUserName()); 
	cam.setMarca(request.getParameter("txtMarca"));
	cam.setModelo(request.getParameter("txtModelo"));
	cam.setDescripcion(request.getParameter("txtDescripcion"));
	cam.setPatente(request.getParameter("txtPatente"));
	cam.setTara(Integer.parseInt( request.getParameter("txtTara")));
	cam.setCargaMax(Integer.parseInt( request.getParameter("txtCargaMax")));
	cam.setNroBien(request.getParameter("txtNroBien"));
	cam.setIdMovil(request.getParameter("idCamion"));
	
	

	
return cam;
}

public static void modificarCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	Movil camionold = new Movil();
	Movil camionNew = new Movil();
	MovilesDAO movilDaoCamion = new MovilesDAO();
	try {
		//1 - Cargo los datos del formulario
		camionNew = AsignarDatosCamionesModificados(req, resp, usuarioLogin);
		//2 - Valido que el cliente cargado no exista
		camionold.setIdMovil(camionNew.getIdMovil());
		
		camionold = (Movil) movilDaoCamion.CargarClase(camionold, usuarioLogin);
	    
		camionNew.setIdEmpresa(camionold.getIdEmpresa());
		camionNew.setUserName(camionold.getUserName());
		camionNew.setIdUbicacion(camionold.getIdUbicacion());
		
		
		if (!camionold.equals(camionNew)) {
	    	if (movilDaoCamion.ModificarDatos(camionNew, usuarioLogin)){
	    		mostrarListaServicio(req,resp, usuarioLogin);	
	    	}else {
	    		CargarListaCamionConError(req,resp);
	    	}
	    }
////				if (ExisteMovil(req,resp,camionold)) {
//					CargarListaCamionConError(req,resp);
//				}else {
//					if( GuardarMovil(req,resp,camionNew, usuarioLogin)){
//						mostrarListaCamiones(req,resp, usuarioLogin);
//					}
//				}
		} catch (SQLException e) {
//					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error(e);
		}
			
			
}
	

}