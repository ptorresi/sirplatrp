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
import servicios.ServicioConfiguracion;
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
		String accion = req.getParameter("accion");
	    String idConfiguracion = req.getParameter("idConfiguracion");
		Usuario usuarioLogin = new Usuario();
		
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
		} catch (SQLException e) {
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
		}
		
		if(accion!=null) {
			switch(accion) {
			case "LISTARCONFIGURACION":
				ServicioConfiguracion.mostrarListaConfiguracion(req,resp,usuarioLogin);
				break;
			case "ARMARLISTA":
				ServicioConfiguracion.armarListaConfiguracion(req, resp, usuarioLogin);
				break;
			case "ARMARLISTATALONARIOS":
				ServicioConfiguracion.armarListaConfiguracionTalonario(req,resp, usuarioLogin);
				break;
			case "ALTACONFIGIVA":
				ServicioConfiguracion.configurarMuestraIva(req,resp, usuarioLogin );
				break;
			case "ALTACONFIGDTO":
				ServicioConfiguracion.configarMuestraDescuento(req,resp,usuarioLogin);
				break;
			case "ALTACONFIGSEGURO":
				ServicioConfiguracion.configurarMuestraSeguro(req,resp,usuarioLogin);
				break;
			case "NUEVONUMERODESPACHO":
				ServicioConfiguracion.retornarNuevoNumeroDespacho(req,resp,usuarioLogin);
			case "NUEVAFECHA":
				ServicioConfiguracion.retornarNuevaFecha(req,resp,usuarioLogin);
			case "MODIFICARCONFIGURACION":
				try {
                    ServicioConfiguracion.editarConfig(req, resp, idConfiguracion, usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			}
			
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String accion = req.getParameter("accion");
		Usuario usuarioLogin = new Usuario();
		
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
			ServicioConfiguracion.mostrarListaConfiguracion(req,resp,usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
			ServicioConfiguracion.mostrarListaConfiguracionConError(req,resp,usuarioLogin,"Error al generar la lista de configuraciones");
		}
		
		if(accion!=null) {
			switch(accion) {
			case "ALTACONFIGDOCUM":
				try {
					ServicioConfiguracion.agregarConfiguracion(req, resp, usuarioLogin);
				} catch (IOException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error("Error al intentar dar de alta una configuracion" + e.getMessage() + " " + e.getCause());
				}
				
				break;
			
			case "BORRARMODIFICACION":
				break;
				
				
			case "EDITARCONF":
				try {
					ServicioConfiguracion.editConfig(req, resp, usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					log.error("Error al intentar dar de alta una configuracion" + e.getMessage() + " " + e.getCause());
				}
				break;
			
			
			
			}
			
			
		}
		
		
	}
	
}
