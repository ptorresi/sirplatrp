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
			e.printStackTrace();
		}
		return moviles;
	}

}
