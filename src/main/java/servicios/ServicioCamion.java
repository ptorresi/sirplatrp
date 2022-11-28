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

import database.MovilesDAO;
import entities.Movil;
import entities.Usuario;

public class ServicioCamion implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioCamion.class);

	
	public ServicioCamion() {
		
	}

	public static void mostrarListaCamiones(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuarioLogin", usuarioLogin);
		req.setAttribute("listaCamiones", cargarListaCamiones(usuarioLogin)) ;
		
		try {
			req.getRequestDispatcher("camiones.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar l a lista de camiones " 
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



public static void agregarCamion(HttpServletRequest req, HttpServletResponse resp) throws IOException {
	//Defino objeto chofer
	Movil camion = new Movil();
	//Recupero el chofer logineado
	Usuario usuarioLogin = null;
	try {
		usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
	} catch (SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
	//1 - Cargo los datos del formulario
	camion = AsignarDatosCamion(req, resp);
	//2 - Valido que el cliente cargado no exista
	
			try {
				if (ExisteMovil(req,resp,camion)) {
					CargarListaCamionConError(req,resp);
				}else {
					if( GuardarMovil(req,resp,camion, usuarioLogin)){
						mostrarListaCamion(req,resp, usuarioLogin);
					}
					
				}
			} catch (ServletException | IOException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	
}

private static boolean ExisteMovil(HttpServletRequest req, HttpServletResponse resp, Movil camion) {
	// TODO Auto-generated method stub
	return false;
}

private static boolean GuardarMovil(HttpServletRequest req, HttpServletResponse resp, Movil camion,
		Usuario usuarioLogin) {
	// TODO Auto-generated method stub
	return false;
}

private static void mostrarListaCamion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	// TODO Auto-generated method stub
	
}

private static boolean GuardarCamion1(HttpServletRequest req, HttpServletResponse resp, Movil movil,
		Usuario usuarioLogin) {
	// TODO Auto-generated method stub
	return false;
}

private static void CargarListaCamionConError(HttpServletRequest req, HttpServletResponse resp) {
	// TODO Auto-generated method stub
	
}

private static boolean ExisteCamion(HttpServletRequest req, HttpServletResponse resp, Movil movil) {
	// TODO Auto-generated method stub
	return false;
}

private static Movil AsignarDatosCamion(HttpServletRequest req, HttpServletResponse resp) {
	// TODO Auto-generated method stub
	return null;
}

@SuppressWarnings("unused")
private static boolean GuardarCamion(HttpServletRequest req, HttpServletResponse resp, Movil movil, Usuario usuario) {
	boolean retorno = false;
	MovilesDAO cDAO = new MovilesDAO();
	Movil cam = null;
    
    try {
    	cam=(Movil) (cDAO.AgregarDatos((Object) cam, usuario));
        if(! cam.setPatente().equals(null)) {
        	retorno=true;
        }
    } catch (SQLException ex) {
        //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
    	log.error("Error al intentar guardar un camion " + ex.getMessage() + " " + ex.getCause());
    
    }
    
	
	return retorno;
}

private static Movil AsignarDatosCamiones (HttpServletRequest request, HttpServletResponse response) {
Movil cam = new Movil ();
	
	
	cam.setIdUbicacion(request.getParameter("txtIdUbic")); 
	cam.setUserName(request.getParameter("txtUsername")); 
	cam.setIdEmpresa(request.getParameter("txtIdEmpresa")); 
	cam.setMarca(request.getParameter("txtMarca"));
	cam.setModelo(request.getParameter("txtModelo"));
	cam.setDescripcion(request.getParameter("txtDescripcion"));
	cam.setPatente(request.getParameter("txtPatente"));
	cam.setTara(request.getParameter("txtTara"));
	cam.setCargaMax(request.getParameter("txtCargaMax"));
	cam.setNroBien(request.getParameter("txtNroBien"));
	
	
	
	
	
	if(request.getParameter("tdp").equals("USERNAME")) {
		cam.setNombreFantasia(request.getParameter("txtPatente"));
	}
	
return cam;
}
private static boolean ExisteCamion1(HttpServletRequest request, HttpServletResponse response, Movil movil) throws ServletException, IOException, SQLException {
boolean existeCamion = false;
Movil camAux = new Movil();
MovilesDAO CD = new MovilesDAO();
Usuario usuarioLogin = new Usuario();

usuarioLogin = ServicioLogin.usuarioLogineado(request, response);

camAux = CD.CargarClase1(movil.setPatente(), movil.setNroBien(), usuarioLogin);  
if (camAux!=null) {
	if(!camAux.setNroBien().equals("")) {
		existeCamion = true;
	}
}

return existeCamion;
}

}