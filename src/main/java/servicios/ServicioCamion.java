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
import database.UbicacionDAO;
import entities.Cliente;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCamion;
import tools.Tools;

public class ServicioCamion implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioCamion.class);

	
	public ServicioCamion() {
		
	}

	public static void mostrarListaCamiones(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuarioLogin);
		req.setAttribute("listaCamiones", cargarListaCamiones(usuarioLogin)) ;
		
		try {
			req.getRequestDispatcher("camiones.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de camiones " 
					+ e.getMessage() + " " + e.getCause());
		}
	}

	@SuppressWarnings("unchecked")
	private static Object cargarListaCamiones(Usuario usuarioLogin) {
		MovilesDAO mD = new MovilesDAO();
		List<Movil> moviles = new ArrayList<Movil>();
		
		try {
			moviles = (List<Movil>) mD.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Camiones " + e.getMessage() + " " + e.getCause());
			
		}
		return moviles;
	}



public static void agregarCamion(HttpServletRequest req, HttpServletResponse resp, Usuario user) throws IOException {
	//Defino objeto chofer
	Movil camion = new Movil();
	//Recupero el chofer logineado
	Usuario usuarioLogin = user;
	
	//1 - Cargo los datos del formulario
	camion = AsignarDatosCamiones(req, resp, usuarioLogin);
	//2 - Valido que el cliente cargado no exista
	
	try {
				if (ExisteMovil(req,resp,camion)) {
					CargarListaCamionConError(req,resp);
				}else {
					if( GuardarMovil(req,resp,camion, usuarioLogin)){
						mostrarListaCamiones(req,resp, usuarioLogin);
					}
				}
		} catch (SQLException e) {
//					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error(e);
		}
			
			
}
	


private static boolean ExisteMovil(HttpServletRequest req, HttpServletResponse resp, Movil camion) throws SQLException {
	boolean existeMovil = false;
	Movil movilAux = new Movil();
	MovilesDAO CD = new MovilesDAO();
	Usuario usuarioLogin = new Usuario();
	
	usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
	
	movilAux = (Movil) CD.CargarClase(camion.getNroBien(), usuarioLogin);
	
	
		if (movilAux!=null) {
		if(!movilAux.getIdMovil().isEmpty()) {
			existeMovil = true;
		}
	}
	
	return existeMovil;
}





public static void CargarListaCamionConError(HttpServletRequest req, HttpServletResponse resp) {
	HttpSession session = req.getSession();
	
	
	req.setAttribute("tieneerror", "si");
	req.setAttribute("mensajeerror", "El Camion ya existe. Revise los datos ingresados.");
	Movil cli = new Movil();
	MovilesDAO cDao = new MovilesDAO();
	try {		
		List<Movil> moviles = new ArrayList<Movil>();
		moviles = (List<Movil>) cDao.Listar(ServicioLogin.usuarioLogineado(req, resp));
		
		req.setAttribute("listaCamiones", moviles);
		
		req.getRequestDispatcher("camiones.jsp").forward(req, resp);
	} catch (ServletException | IOException | SQLException e) {
		log.error("Error al intentar mostrar error en la lista de camiones " + e.getMessage() + " " + e.getCause());
		
		
	}
}







@SuppressWarnings("unused")
private static boolean GuardarMovil(HttpServletRequest req, HttpServletResponse resp, Movil movil, Usuario usuario) {
	boolean retorno = false;
	MovilesDAO cDAO = new MovilesDAO();
	Movil cam = new Movil();
    
    try {
    	cam=(Movil) (cDAO.AgregarDatos((Object) movil, usuario));
        if(! cam.getNroBien().equals(null)) {
        	retorno=true;
        }
    } catch (SQLException ex) {
        //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
    	log.error("Error al intentar guardar un camion " + ex.getMessage() + " " + ex.getCause());
    
    }
    
	
	return retorno;
}

private static Movil AsignarDatosCamiones (HttpServletRequest request, HttpServletResponse response,Usuario login) {
Movil cam = new Movil ();
	
	
	cam.setIdUbicacion (login.getUbicacion().getIdUbicacion()); 
	cam.setUserName(login.getUserName()); 
	cam.setIdEmpresa (login.getEmpresa().getIdEmpresa()); 
	cam.setMarca(request.getParameter("txtMarca"));
	cam.setModelo(request.getParameter("txtModelo"));
	cam.setDescripcion(request.getParameter("txtDescripcion"));
	cam.setPatente(request.getParameter("txtPatente"));
	cam.setTara(Integer.parseInt( request.getParameter("txtTara")));
	cam.setCargaMax(Integer.parseInt( request.getParameter("txtCargaMax")));
	cam.setNroBien(request.getParameter("txtNroBien"));
	
	
	

	
return cam;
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
				mostrarListaCamiones(req,resp, usuarioLogin);
			}
		
		 else {
			//TODO Mostrar lista con mensaje de no poder borrar
			mostrarListaCamiones(req,resp, usuarioLogin);
		}
		log.info("Se borro el siguiente dato: " + cam.toString());
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

//public static void mostrarDatoCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
//		String idMovil) throws SQLException {
//	Movil camion = new Movil();
//		MovilesDAO cD = new MovilesDAO();
//
//		camion.setIdMovil(idMovil);
//
//		camion = (Movil) cD.CargarClase((Object)camion, usuarioLogin);
//		BeanCamion bCamion = new BeanCamion();
//		asignarDatosBeanCamion(bCamion,camion);
//		log.info("Se cargo el objeto camin a modificar " + camion.toString());
//
//		if (camion!=null) {
//			Gson gson = new Gson();
//			String caminJson = gson.toJson(null);
//			//TODO terminar de transformar el cliente en json
//		}
//
//	}
//
//private static void asignarDatosBeanCamion(BeanCamion bC, Movil c) {
//	bC.setIdMovil(c.getIdMovil()); 
//	 bC.setuserName(c.getUserName());  
//	 bC.setidEmpresa(c.getIdEmpresa()); 
//	 bC.setMarca(c.getMarca()); 
//	 bC.setModelo(c.getModelo()); 
//	 bC.setDescripcion(c.getDescripcion());
//	 bC.setPatente(c.getPatente()); 
//	 bC.setTara(c.getTara()); 
//	 bC.setCargaMax(c.getCargaMax());
//	 bC.setidUbicacion(c.getIdUbicacion()); 
//	 bC.setNroBien(c.getNroBien()); 
//	 
//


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
	    		mostrarListaCamiones(req,resp, usuarioLogin);	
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

@SuppressWarnings("unchecked")
public static void buscarCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	List<Movil>camiones = new ArrayList<Movil>();
	MovilesDAO mD = new MovilesDAO();
	
	try {
		camiones=(List<Movil>) mD.Listar(usuarioLogin);
		Tools.JsonGenerator(resp, camiones);
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
	

}