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

import database.ClienteDAO;
import database.MovilesDAO;
import database.UbicacionDAO;
import entities.Cliente;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import tools.Tools;

public class ServicioUbicacion implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioUbicacion.class);

	
	public ServicioUbicacion() {
		
	}

	public static void mostrarListaUbicaciones(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuarioLogin);
	    req.setAttribute("listaUbicaciones", cargarListaUbicaciones(usuarioLogin));
		try {
			req.getRequestDispatcher("ubicaciones.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de ubicaciones " 
					+ e.getMessage() + " " + e.getCause());
		}
		
	}

	@SuppressWarnings("unchecked")
	private static List<Ubicacion> cargarListaUbicaciones(Usuario usuarioLogin) {
		UbicacionDAO uD = new UbicacionDAO();
		List<Ubicacion> ubicaciones = new ArrayList<Ubicacion>();
		try {
			ubicaciones = (List<Ubicacion>) uD.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Ubicaciones " + e.getMessage() + " " + e.getCause());
			ubicaciones = null;
		}
		
		return ubicaciones;
	}

	
	public static void agregarUbicacion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws SQLException {
		Ubicacion ubicacion = new Ubicacion();
		
		ubicacion = AsignarDatosUbicacion(req,resp,usuarioLogin);
		
		if(ExisteUbicacion(req,resp,ubicacion)) {
			CargarListaUbicacionConError(req, resp, usuarioLogin);
		}else {
			if(GuardarUbicacion(req,resp,ubicacion, usuarioLogin)) {
				mostrarListaUbicaciones(req, resp, usuarioLogin);
			}
		}
		
	}
	
	public static void editarUbicacion(HttpServletRequest req, HttpServletResponse resp, Usuario usuariologin) throws SQLException {
		Ubicacion ubicacion = new Ubicacion();
		Ubicacion ubicacionNew = new Ubicacion();
		UbicacionDAO ud= new UbicacionDAO();
		
		ubicacionNew = AsignarDatosUbicacion(req, resp, usuariologin);
		ubicacion = ud.CargarClase(ubicacionNew.getIdUbicacion(),usuariologin.getEmpresa().getIdEmpresa());
		
		if (!ubicacion.equals(ubicacionNew)) {
			ud.ModificarDatos(ubicacionNew, usuariologin);
			mostrarListaUbicaciones(req, resp, usuariologin);
		}
	}

	private static void CargarListaUbicacion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
		HttpSession session = req.getSession();
		session.setAttribute("usuarioLogin", usuarioLogin);
		req.setAttribute("listaUbicaciones", cargarListaUbicaciones(usuarioLogin)) ;
		
		try {
			req.getRequestDispatcher("ubicaciones.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de ubicaciones " 
					+ e.getMessage() + " " + e.getCause());
		}
	}

	
	
	private static void CargarListaUbicacionConError(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}

	private static boolean GuardarUbicacion(HttpServletRequest req, HttpServletResponse resp, Ubicacion ubicacion, Usuario usuarioLogin) throws SQLException {
		boolean retorno = false;
		UbicacionDAO uD = new UbicacionDAO();
		Ubicacion ubi = null;
		
		ubi = (Ubicacion) uD.AgregarDatos(ubicacion, usuarioLogin);
		
		if(ubi!=null) {
			retorno = true;
		}
		
		return retorno;
	}

	private static boolean ExisteUbicacion(HttpServletRequest req, HttpServletResponse resp, Ubicacion ubicacion) {
		boolean retorno = false;
			Ubicacion ubiAux = new Ubicacion();
			UbicacionDAO uD = new UbicacionDAO();
			
			try {
				ubiAux = uD.CargarClase(ubicacion.getIdUbicacion(), ubicacion.getEmpresa().getIdEmpresa());
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error("Error al intentar saber si existe una ubicacion");
				ubiAux.setCodUbicacion("-");
			}
		    if(!(ubiAux.getCodUbicacion()==null)) {
		    	if(!ubiAux.getCodUbicacion().isEmpty()) {
		    		retorno = true;
		    	}
		    }
		return retorno;
	}

	private static Ubicacion AsignarDatosUbicacion(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		Ubicacion ubi = new Ubicacion();
		
		ubi.setCodUbicacion(req.getParameter("txtCodUbicacion"));
		ubi.setNombreUbicacion(req.getParameter("txtNombreUbicacion"));
		ubi.setEmpresa(usuarioLogin.getEmpresa());
		
		String tipoAbm=req.getParameter("tipoABM");
		
		if (tipoAbm=="A"){
			ubi.setIdUbicacion(Tools.newId());
		} else {
			ubi.setIdUbicacion(req.getParameter("idUbicacion"));
		}
		
		
		
		return ubi;
	}

	public static void borrarDatoUbicacion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idUbicacion) {
		
		UbicacionDAO cd = new UbicacionDAO();
		Ubicacion ubicacion = new Ubicacion();
		ubicacion.setIdUbicacion(idUbicacion);
		try {
			
			
			if(cd.BorrarDatos(ubicacion, usuarioLogin)) {
				mostrarListaUbicaciones(req,resp, usuarioLogin);
			}
			log.info("Se borro el siguiente dato: " + ubicacion.toString());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
