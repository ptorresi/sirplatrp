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

import database.UbicacionDAO;
import entities.Ubicacion;
import entities.Usuario;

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
			log.error("Error al intentar mostrar l a lista de ubicaciones " 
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

}
