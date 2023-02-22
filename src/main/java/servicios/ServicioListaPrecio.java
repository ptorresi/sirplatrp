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
import database.ListaPrecioDAO;
import database.ListaPrecioDetalleDAO;
import database.UbicacionDAO;
import entities.Cliente;
import entities.ListaPrecio;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCamion;
import tools.Tools;

public class ServicioListaPrecio implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioListaPrecio.class);

	
	public ServicioListaPrecio() {
		
	}

	public static void mostrarListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuarioLogin);
		req.setAttribute("listaPrecios", cargarListaPrecio(usuarioLogin)) ;
		
		try {
			req.getRequestDispatcher("listaPrecio.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de camiones " 
					+ e.getMessage() + " " + e.getCause());
		}
	}

	@SuppressWarnings("unchecked")
	private static Object cargarListaPrecio(Usuario usuarioLogin) {
		ListaPrecioDAO listaprecio = new ListaPrecioDAO();
		List<ListaPrecio> precios = new ArrayList<ListaPrecio>();
		
		try {
			precios = (List<ListaPrecio>) listaprecio.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Camiones " + e.getMessage() + " " + e.getCause());
			
		}
		return precios;
	}



public static void agregarListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario user) throws IOException {
	//Defino objeto chofer
	ListaPrecio listaPrecio = new ListaPrecio();
	//Recupero el chofer logineado
	Usuario usuarioLogin = user;
	
	//1 - Cargo los datos del formulario
	AsignarDatosListaPrecio(req, resp, usuarioLogin, listaPrecio);
	//2 - Valido que el cliente cargado no exista
	
	try {
				if (ExisteListaPrecio(req,resp,listaPrecio)) {
					CargarListaPrecioConError(req,resp);
				}else {
					if( GuardarMovil(req,resp,listaPrecio, usuarioLogin)){
						mostrarListaPrecio(req, resp, usuarioLogin);
					}
				}
		} catch (SQLException e) {
//					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error(e);
		}
			
			
}
	


private static boolean ExisteListaPrecio(HttpServletRequest req, HttpServletResponse resp, ListaPrecio lp) throws SQLException {
	boolean existeMovil = false;
	ListaPrecio listaPrecio = new ListaPrecio();
	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
	Usuario usuarioLogin = new Usuario();
	
	usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
	
	listaPrecio = (ListaPrecio) listaprecio.CargarClase(lp, usuarioLogin);
	
	
	if (listaPrecio!=null) {
		if (listaPrecio.getIdListaPrecio()!=null) {	
			if(!listaPrecio.getIdListaPrecio().isEmpty()) {
				existeMovil = true;
			}
		}
	}
	
	return existeMovil;
}





public static void CargarListaPrecioConError(HttpServletRequest req, HttpServletResponse resp) {
	HttpSession session = req.getSession();
	
	
	req.setAttribute("tieneerror", "si");
	req.setAttribute("mensajeerror", "El Camion ya existe. Revise los datos ingresados.");
	ListaPrecio listaPrecio = new ListaPrecio();
	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
	try {		
		List<ListaPrecio> moviles = new ArrayList<ListaPrecio>();
		moviles = (List<ListaPrecio>) listaprecio.Listar(ServicioLogin.usuarioLogineado(req, resp));
		
		req.setAttribute("listaPrecio", moviles);
		
		req.getRequestDispatcher("listaPrecio.jsp").forward(req, resp);
	} catch (ServletException | IOException | SQLException e) {
		log.error("Error al intentar mostrar error en la lista de camiones " + e.getMessage() + " " + e.getCause());
		
		
	}
}







@SuppressWarnings("unused")
private static boolean GuardarMovil(HttpServletRequest req, HttpServletResponse resp, ListaPrecio movil, Usuario usuario) {
	boolean retorno = false;
	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
	ListaPrecio listaPrecio = new ListaPrecio();
    
    try {
    	listaPrecio=(ListaPrecio) (listaprecio.AgregarDatos((Object) movil, usuario));
        if(! listaPrecio.getIdListaPrecio().equals(null)) {
        	retorno=true;
        }
    } catch (SQLException ex) {
        //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
    	log.error("Error al intentar guardar un camion " + ex.getMessage() + " " + ex.getCause());
    
    }
    
	
	return retorno;
}

private static void AsignarDatosListaPrecio (HttpServletRequest request, HttpServletResponse response,Usuario login, ListaPrecio li) {
	
	
	//cam.setIdListaPrecio (login.getUbicacion().getIdUbicacion()); 
	li.setUsuario(login); 
	li.setEmpresa (login.getEmpresa()); 
	li.setNombreLista(request.getParameter("txtNombreLista"));
	li.setFechaCreacion(Tools.DarFormatoFecha(request.getParameter("txtFechaCreacion")));
	//cam.setEstado(request.getParameter("txtEstado"));
	log.debug(request.getParameter("txtEstado"));
	

	

}
private static boolean ExisteCamion(HttpServletRequest request, HttpServletResponse response, ListaPrecio movil) throws ServletException, IOException, SQLException {
boolean existeCamion = false;
ListaPrecio cam = new ListaPrecio();
ListaPrecioDAO listaprecio = new ListaPrecioDAO();
Usuario usuarioLogin = new Usuario();

usuarioLogin = ServicioLogin.usuarioLogineado(request, response);

cam = (ListaPrecio) listaprecio.CargarClase( movil , usuarioLogin);  
if (cam!=null) {
	if(!cam.getIdListaPrecio().equals("")) {
		existeCamion = true;
	}
}



return existeCamion;
}

//public static void borrarDatoCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idCamion) {
//	
//	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
//	ListaPrecio cam = new ListaPrecio();
//	cam.setIdMovil(idCamion);
//	try {
//		
//		
//			
//			if(listaprecio.BorrarDatos(cam, usuarioLogin)) {
//				cargarListaPrecio(req,resp, usuarioLogin);
//			}
//		
//		 else {
//			//TODO Mostrar lista con mensaje de no poder borrar
//			 cargarListaPrecio(req,resp, usuarioLogin);
//		}
//		log.info("Se borro el siguiente dato: " + cam.toString());
//	} catch (SQLException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//}


//private static Movil AsignarDatosCamionesModificados (HttpServletRequest request, HttpServletResponse response,Usuario login) {
//Movil cam = new Movil ();
//	
//	
//	cam.setUserName(login.getUserName()); 
//	cam.setMarca(request.getParameter("txtMarca"));
//	cam.setModelo(request.getParameter("txtModelo"));
//	cam.setDescripcion(request.getParameter("txtDescripcion"));
//	cam.setPatente(request.getParameter("txtPatente"));
//	cam.setTara(Integer.parseInt( request.getParameter("txtTara")));
//	cam.setCargaMax(Integer.parseInt( request.getParameter("txtCargaMax")));
//	cam.setNroBien(request.getParameter("txtNroBien"));
//	cam.setIdMovil(request.getParameter("idCamion"));
//	
//	
//
//	
//return cam;
//}
//
//public static void modificarCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
//	Movil camionold = new Movil();
//	Movil camionNew = new Movil();
//	MovilesDAO movilDaoCamion = new MovilesDAO();
//	try {
//		//1 - Cargo los datos del formulario
//		camionNew = AsignarDatosCamionesModificados(req, resp, usuarioLogin);
//		//2 - Valido que el cliente cargado no exista
//		camionold.setIdMovil(camionNew.getIdMovil());
//		
//		camionold = (Movil) movilDaoCamion.CargarClase(camionold, usuarioLogin);
//	    
//		camionNew.setIdEmpresa(camionold.getIdEmpresa());
//		camionNew.setUserName(camionold.getUserName());
//		camionNew.setIdUbicacion(camionold.getIdUbicacion());
//		
//		
//		if (!camionold.equals(camionNew)) {
//	    	if (movilDaoCamion.ModificarDatos(camionNew, usuarioLogin)){
//	    		cargarListaPrecio(req,resp, usuarioLogin);	
//	    	}else {
//	    		CargarListaCamionConError(req,resp);
//	    	}
//	    }
//
//		} catch (SQLException e) {
////					// TODO Auto-generated catch block
//					e.printStackTrace();
//					log.error(e);
//		}
//			
//			
//}
	

}