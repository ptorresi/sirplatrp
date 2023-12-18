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
import servicios.ServicioEntregas;
import servicios.ServicioLogin;
import servicios.ServicioUbicacion;

@WebServlet("/sirplaTransporteServletEntregas")
public class sirplaTransporteServletEntregas extends HttpServlet implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletEntregas.class);

	
	public sirplaTransporteServletEntregas() {
		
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
			case"LISTARENTREGAS":
				ServicioEntregas.mostrarListaEntregas(req, resp, usuarioLogin);
				break;
			}}
		if(accion!=null) {
			switch(accion) {
			case"BUSCARBULTOS":
				String tipoBusqueda = req.getParameter("tipobusqueda");
				String valorBusqueda = req.getParameter("valor");
				
				ServicioEntregas.buscarBultos(req, resp, usuarioLogin, tipoBusqueda, valorBusqueda);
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
			if(accion.equals("ALTAENTREGA")) {

				try {
					ServicioEntregas.altaEntrega(req, resp, usuarioLogin);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}


			
		}


		}
		
}

