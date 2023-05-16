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

import entities.Usuario;
import servicios.ServicioLogin;

@WebServlet("/sirplaTransporteServletConfiguracion")
public class sirplaTransporteServletConfiguracion extends HttpServlet implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletConfiguracion.class);

	public sirplaTransporteServletConfiguracion() {
		
	}
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doGet(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String accion = req.getParameter("accion");
		Usuario usuarioLogin = new Usuario();
		
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
		} catch (SQLException e) {
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
		}
		
		if(accion!=null) {
			switch(accion) {
			case "NUEVOSERVICIO":
				break;
			case "NUEVODESPACHO":
				break;
			}
		}
		
		
	}
	
}
