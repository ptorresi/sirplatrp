package web;

import java.io.IOException;
import java.io.Serializable;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import database.UsuarioDAO;
import entities.Usuario;
import servicios.ServicioCamion;
import servicios.ServicioChofer;
import servicios.ServicioLogin;



@WebServlet("/sirplaTransporteServletChofer")
public class sirplaTransporteServletChofer extends HttpServlet implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletChofer.class);

	public sirplaTransporteServletChofer() {
	
	}

	@Override
	protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doDelete(req, resp);
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String accion = req.getParameter("accion");
		String usuarioId = req.getParameter("usuario");
		
		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		usuarioLogin.setIdUsuario(usuarioId);
		
		try {
			usuarioLogin=uD.CargarClase(usuarioLogin);
			log.info("Se cargo la clase usuario: " + usuarioLogin.toString());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
		}
		
		if(accion!=null) {
			if(accion.equals("LISTARCHOFERES")) {
				ServicioChofer.mostrarListaChoferes(req,resp,usuarioLogin);
			}
		}
		
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String accion = req.getParameter("accion");
		
		try {
			Usuario usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
			
		} catch (SQLException e) {
			log.error("Error al cargar la clase de choferes" + e.getMessage() + " " + e.getCause());
			
		}
		super.doPost(req, resp);
	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doPut(req, resp);
	}
	
	

}
