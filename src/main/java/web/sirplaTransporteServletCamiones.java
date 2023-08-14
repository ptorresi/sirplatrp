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
import servicios.ServicioUbicacion;


@WebServlet("/sirplaTransporteServletCamiones")
public class sirplaTransporteServletCamiones extends HttpServlet implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletCamiones.class);

	public sirplaTransporteServletCamiones() {
		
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
			if(accion.equals("LISTARCAMIONES")) {
				ServicioCamion.mostrarListaCamiones(req,resp,usuarioLogin);
			} 
			if(accion.equals("BORRARCAMION")) {
				String idCamion = req.getParameter("id");
				ServicioCamion.borrarDatoCamion(req, resp, usuarioLogin,idCamion );	
			} 
			if(accion.equals("BUSCARCAMION")) {
				ServicioCamion.buscarCamion(req, resp, usuarioLogin);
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
			
			if(accion.equals("ALTACAMION")) {
				
				
				ServicioCamion.agregarCamion(req, resp, usuarioLogin);
				

					log.error("Error al intentar agregar camion");
				
				
				
			}
			if(accion.equals("EDITARCAMION")) {
				ServicioCamion.modificarCamion(req,resp,usuarioLogin);
				

			}
			if(accion.equals("BORRARCAMION")) {
				String idCamion = req.getParameter("idABorrar");
				ServicioCamion.borrarDatoCamion(req, resp, usuarioLogin,idCamion );
			}
		}
		
		
		
	}


	

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doPut(req, resp);
	}

	
}
