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
import servicios.ServicioCliente;
import servicios.ServicioLogin;

@WebServlet("/sirplaTransporteServletClientes")
public class sirplaTransporteServletClientes extends HttpServlet implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletClientes.class);

	public sirplaTransporteServletClientes() {
		
	}

	@Override
	protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doDelete(req, resp);
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String accion = req.getParameter("accion");
		String usuarioId="";
		if(req.getParameter("usuario")!=null) {
			 usuarioId = req.getParameter("usuario");
		}else {
			usuarioId=req.getParameter("uId");
		}
		
		
		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		usuarioLogin.setIdUsuario(usuarioId);
		
		try {
			usuarioLogin = uD.CargarClase(usuarioLogin);
			log.info("Se cargo la clase usuario: " + usuarioLogin.toString());
			
		} catch (SQLException e) {
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
		}
		
		
		if (accion != null) {
			switch(accion) {
			case "LISTARCLIENTES":
				ServicioCliente.mostrarListaCliente(req, resp, usuarioLogin);
				break;
			case "MOSTRARCLIENTE":
				String idCliente = req.getParameter("id");
				try {
					ServicioCliente.mostrarDatoCliente(req,resp,usuarioLogin, idCliente);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case "BAJACLIENTE":
				String idClienteBaja = req.getParameter("id");
				ServicioCliente.borrarDatoCliente(req, resp, usuarioLogin, idClienteBaja);
				
				break;
			
						
			case "LISTARCLIENTESSERVICE":
				
				ServicioCliente.listarClientesPorEmpresa(req, resp, usuarioId);
				break;
				
			
			case "BUSCARCLIENTESERVICE":
				
				String searchValue = req.getParameter("srh");
				ServicioCliente.buscarClienteLista(req, resp, usuarioId, searchValue);
				
			break;
			}
				
		}
		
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
		
		
		if(accion != null) {
			switch(accion) {
			case "ALTACLIENTE":
				ServicioCliente.agregarCliente(req,resp);
				break;
			case "EDITARCLIENTE":
				try {
					ServicioCliente.modificarDatosCliente(req, resp, usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case "BAJACLIENTE":
				String idClienteBaja = req.getParameter("idABorrar");
				ServicioCliente.borrarDatoCliente(req, resp, usuarioLogin, idClienteBaja);
				
				break;
			
			
			}
			
			
		}
	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doPut(req, resp);
	}
	
	
	

}
