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
import entities.Chofer;
import entities.Usuario;

public class ServicioChofer implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioChofer.class);

	
	
	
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
	private static Object cargarListaChoferes(Usuario usuarioLogin) {
		ChoferDAO chD = new ChoferDAO();
		List<Chofer> choferes = new ArrayList<Chofer>();
		
		try {
			choferes = (List<Chofer>) chD.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Choferes " + e.getMessage() + " " + e.getCause());
			
		}
		
		
		return choferes;
	}
	
	

}
