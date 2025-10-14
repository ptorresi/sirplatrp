package web;

import java.io.IOException;
import java.io.Serializable;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.jfree.util.Log;

import database.ServicioDetalleDAO;
import database.UsuarioDAO;
import entities.Bulto;
import entities.Usuario;
import servicios.ServicioCamion;
import servicios.ServicioLogin;
import servicios.ServicioServicio;
import servicios.ServicioUbicacion;
import tools.Tools;


@WebServlet("/sirplaTransporteServletServicio")
public class sirplaTransporteServletServicio extends HttpServlet implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletServicio.class);

	public sirplaTransporteServletServicio() {
		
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
			log.info("id usuario: " + usuarioId + 					
					"Se cargo la clase usuario: " + usuarioLogin.toString());
			log.debug(accion);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
		}
		
		
		
		if(accion!=null) {
			if(accion.equals("LISTARSERVICIOS")) {   //Esta rama llama a la pantalla de listas..
				ServicioServicio.mostrarListaServicio(req,resp,usuarioLogin);
				
			} 
			if(accion.equals("BORRARSERVICIO")) {
				String idser = req.getParameter("id");
				ServicioServicio.borrarServicio(req, resp, usuarioLogin, idser);	
				}
			
			if(accion.equals("VERIFICARBULTOSANTESBORRAR")) {
				String idser = req.getParameter("id");
				ServicioServicio.verificarBultosAntesBorrarSer(req, resp, usuarioLogin, idser);	
				}
			
			if(accion.equals("EDITARSERVICIO")) {
				ServicioServicio.editarServicio(req, resp, usuarioLogin, "M");
			}
			
			if(accion.equals("EDITARSERVICIODESPACHANDOSE")) {
				ServicioServicio.editarServicio(req, resp, usuarioLogin, "D");
			}
			if(accion.equals("VERSERVICIOC")) {
				ServicioServicio.verBultosC(req, resp, usuarioLogin);
			}
			if(accion.equals("VERSERVICIOR")) {
				ServicioServicio.verBultosR(req, resp, usuarioLogin);
			}
			
			if(accion.equals("VERSERVICIOD")) {
				ServicioServicio.verBultosD(req, resp, usuarioLogin);
			}
			
			if(accion.equals("NUEVOSERVICIO")) {
				ServicioServicio.nuevoServicio(req,resp,usuarioLogin);
			}
			
			if(accion.equals("MOSTRARBULTOSPORESTADO")) {
				List<ServicioDetalleDAO.BeanDetalleServicioConEstado> detallesConEstado = new ArrayList<ServicioDetalleDAO.BeanDetalleServicioConEstado>(); 
				    
						try {
							detallesConEstado=ServicioServicio.mostrarBultosPorEstado(req,resp,usuarioLogin);
							
							Tools.JsonGenerator(resp, detallesConEstado);
							
						} catch (IOException | SQLException e) {
							
							Log.error("Error al mostrar detalle de servicio para editar. " + e.getMessage() + e.getCause());
							//Mostramos ventana error
							
						}
					
			}
			if(accion.equals("TRAERBULTOS")) {
		        String idServicio = req.getParameter("id");

				 List<Bulto> bultos = null;
				try {
					bultos = ServicioServicio.TraerBultos(idServicio,usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					log.error("Error al traer los bultos del servicio. " + e.getMessage() + e.getCause());

				}
	                
	                // Convertimos la lista de bultos a JSON y la enviamos como respuesta
	              Tools.JsonGenerator(resp, bultos);
			}
			
			if(accion.equals("MOSTRARLISTASERVPENDIENTE")) {
				String userId = req.getParameter("uId");
				
				
				try {
					ServicioServicio.CargarListaServiciosPendientes( req, resp, userId);
				} catch (SQLException e) {
					// TODO llamar a pantalla de error
					log.error("Error al cargar lista de servicios pendientes. " + e.getMessage() + e.getCause());

				}
			}
			if(accion.equals("MOSTRARLISTASERVCAMINO")) {
				String userId = req.getParameter("uId");
				try {
					ServicioServicio.CargarListaServiciosCamino(req,resp,userId);
				} catch (SQLException e) {
					// TODO llamar a pantalla de error
					log.error("Error al cargar lista de servicios camino. " + e.getMessage() + e.getCause());

				}
			}
			
			
			if(accion.equals("MOSTRARLISTASERVREALIZADO")) {
				String userId = req.getParameter("uId");
				try {
					ServicioServicio.CargarListaServiciosRealizados(req,resp,userId);
				} catch (SQLException e) {
					// TODO llamar a pantalla de error
					e.printStackTrace();
				}
			}
			
			if(accion.equals("MOSTRARLISTASERVDESPACHANDOSE")) {
				String userId = req.getParameter("uId");
				try {
					ServicioServicio.CargarListaServiciosEnDespacho(req, resp, userId);
					log.debug("pasa");
				} catch (SQLException e) {
					// TODO llamar a pantalla de error
					e.printStackTrace();
				}
				
				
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
			if(accion.equals("ALTASERVICIO")) {
				ServicioServicio.altaNuevoServicio(req,resp,usuarioLogin);
				
			}
			if(accion.equals("EDICIONERVICIO")) {
				try {
					ServicioServicio.edicionServicio(req,resp,usuarioLogin);
				} catch (ParseException e) {
					log.error("Error al editar servicio. " + e.getMessage() + e.getCause());
					e.printStackTrace();
				} catch (Exception e) {
					log.error("Error al editar servicio. " + e.getMessage() + e.getCause());
					e.printStackTrace();
				}
			} 
		
		}
		
		
		
	}


	
}