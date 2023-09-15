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
import servicios.ServicioOrdenesDespacho;

@WebServlet("/sirplaTransporteServletOrdenesEnvio")
public class sirplaTransporteServletOrdenesEnvio extends HttpServlet implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletOrdenesEnvio.class);
	
	public sirplaTransporteServletOrdenesEnvio() {
		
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
			log.error("Error al cargar la clase de Usuario" + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}

		if(accion != null) {
			switch (accion) {
			case "LISTARORDENESPENDIENTES":
				ServicioOrdenesDespacho.listarOrdenesPendientes(req,resp,usuarioLogin);
				break;
			case "LISTARENTRANSITO":
				ServicioOrdenesDespacho.listarOrdenesEnTransito(req,resp,usuarioLogin);
				break;
			case "LISTARREALIZADAS":
				ServicioOrdenesDespacho.listarOrdenesRealizadas(req,resp,usuarioLogin);
				break;
			case "NUEVAORDEN":
				ServicioOrdenesDespacho.abrirNuevaOrden(req,resp,usuarioLogin);
				break;
			case "BULTOSPENDIENTES":
				ServicioOrdenesDespacho.listarBultosPendientes(req,resp, usuarioLogin);
				break;
			case "SERVICIOSPENDIENTES":
				ServicioOrdenesDespacho.ListarServiciosPendientes(req, resp, usuarioLogin);
				break;
			case "BULTOSPORSERVICIO":
				ServicioOrdenesDespacho.agregarBultosPorServicio(req, resp, usuarioLogin);
				break;
			case "DESPACHAR":
				ServicioOrdenesDespacho.despacharOrdenesEnvio(req,resp,usuarioLogin);
				break;
			case "RECEPCIONAR":
				ServicioOrdenesDespacho.recepcionarDespacho(req,resp,usuarioLogin);
				break;
			case "ENTREGAR":
				ServicioOrdenesDespacho.entregarDespacho(req,resp,usuarioLogin);
				break;
			case "EDIT": //PERMITE BAJAR Y AGREGAR BULTOS
				ServicioOrdenesDespacho.editarDespacho(req, resp, usuarioLogin);
				break;
			case "EDITAR":
				ServicioOrdenesDespacho.editarDespachoEnEjecucion(req,resp,usuarioLogin);
				break;					
			case "DELETE":
				ServicioOrdenesDespacho.borrarDespacho(req,resp,usuarioLogin);
				break;
			}
		}
		
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String accion = req.getParameter("accion");
		String usuarioId = req.getParameter("usuario");
		
		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		usuarioLogin.setIdUsuario(usuarioId);
		try {
			usuarioLogin=uD.CargarClase(usuarioLogin);
			log.info("Se cargo la clase usuario: " + usuarioLogin.toString());
		} catch (SQLException e) {
			log.error("Error al cargar la clase de Usuario" + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}

		if(accion != null) {
			switch (accion) {
			case "ALTADESPACHO":
				try {
					ServicioOrdenesDespacho.altaNuevoDespacho(req,resp,usuarioLogin);
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
				
			
			}
		}
	}
	
	

}
