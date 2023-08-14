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
import servicios.ServicioLogin;
import servicios.ServicioUbicacion;

@WebServlet("/sirplaTransporteServletUbicacion")
public class sirplaTransporteServletUbicacion extends HttpServlet implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletUbicacion.class);

	
	public sirplaTransporteServletUbicacion() {
		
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
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
			
		}
		
		if(accion!=null) {
			switch(accion) {
			case"LISTARUBICACIONES":
				ServicioUbicacion.mostrarListaUbicaciones(req, resp, usuarioLogin);
				break;
			
			case"BORRARUBI":
				String idClienteBaja = req.getParameter("id");
				ServicioUbicacion.borrarDatoUbicacion(req, resp, usuarioLogin, idClienteBaja);
				break;
			
			case "GENERARLISTA":
				ServicioUbicacion.generarListaDeUbicaciones(req, resp, usuarioLogin);
				break;
				
			}}
		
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
			if(accion.equals("ALTAUBI")) {

				try {
					ServicioUbicacion.agregarUbicacion(req,resp,usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error("error al intentar agregar ubicacion");
				}
			}


			if(accion.equals("EDITARUBI")) {
				try {
					ServicioUbicacion.editarUbicacion(req, resp, usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			if(accion.equals("BORRARUBI")) {
				String idUbi = req.getParameter("idABorrar");
				ServicioUbicacion.borrarDatoUbicacion(req, resp, usuarioLogin,idUbi );
			}
		}


		}
		
		@Override
		protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			// TODO Auto-generated method stub
			super.doPut(req, resp);
	}
	
		protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			// TODO Auto-generated method stub
			super.doDelete(req, resp);
		
		}
}
