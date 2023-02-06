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
import servicios.ServicioChofer;
import servicios.ServicioCliente;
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
		
		Usuario usuarioLogin = new Usuario();
		
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
			log.info("Se cargo el usuario logineado " + usuarioLogin.toString());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al intentar cargar el usuario logienado");
			e.printStackTrace();
		}
		
		String accion = req.getParameter("accion");
		
		log.debug(accion);
		
		
		if(accion!=null) {
			
			if(accion.equals("ALTACHOFER")) {
				
				try {
					ServicioChofer.agregarChofer(req, resp, usuarioLogin);
				} catch (IOException | ServletException | SQLException e) {
					log.error("Error al intentar agregar chofer " + e.getMessage() + " " + e.getCause());
					e.printStackTrace();
				}
			
				
			}
		}
		
//		if(accion != null) {
//			switch(accion) {
//			case "ALTACHOFER":
//				ServicioChofer.agregarChofer(req, resp, usuarioLogin);
//				break;
//			case "EDITARCLIENTE":
//				try {
//					ServicioChofer.editarChofer(req, resp, usuarioLogin);
//				} catch (SQLException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//				break;
//			
//			}
//			
//			
//		}
//		
	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doPut(req, resp);
	}
	
	

}
