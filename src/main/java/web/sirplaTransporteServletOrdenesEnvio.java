package web;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.JsonObject;
import org.apache.log4j.Logger;

import colecciones.Colecciones.OrdenCargaDet;
import database.UsuarioDAO;
import entities.OrdenCarga;
import entities.Servicio;
import entities.Usuario;
import entities.beans.BeanBultosDespacho;
import entities.beans.BeanBultosRecepcion;
import entities.beans.BeanServicio;
import servicios.ServicioLogin;
import servicios.ServicioOrdenesDespacho;
import tools.Tools;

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
		String idOrdenEnvio = req.getParameter("id");

		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		usuarioLogin.setIdUsuario(usuarioId);
		try {
			 usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
			 
				if(accion != null) {
					switch (accion) {
					case "LISTARORDENESPENDIENTES": //Hace la llamada al listado de Ordenes de despacho pendientes
						ServicioOrdenesDespacho.listarOrdenesPendientes(req,resp,usuarioLogin);
						break;
						
					case "LISTARORDENESEJEC": //Hace la llamada al listado de Ordenes de despacho pendientes
						ServicioOrdenesDespacho.listarOrdenesejec(req,resp,usuarioLogin);
						break;
						
						
					case "LISTARENTRANSITO": //Hace la llamada al listado de ordenes despachadas
						ServicioOrdenesDespacho.listarOrdenesEnTransito(req,resp,usuarioLogin);
						break;
					case "MOSTRARLISTAENTRANSITO":
						ServicioOrdenesDespacho.mostrarListaOrdenesEnTransito(req,resp,usuarioLogin);
						break;
					case "LISTARREALIZADAS": //Hace la llamada al listado de ordenes recibidas en totalidad
						ServicioOrdenesDespacho.listarOrdenesRealizadas(req,resp,usuarioLogin);
						break;
					case "NUEVAORDEN": //llama a la pantalla de nueva orden
						ServicioOrdenesDespacho.abrirNuevaOrden(req,resp,usuarioLogin);
						break;
					case "BULTOSPENDIENTES": //Access Point de bultos independientes pendientes de despacho
						ServicioOrdenesDespacho.listarBultosPendientes(req,resp, usuarioLogin);
						break;
					case "SERVICIOSPENDIENTES": //Access Point de servicios indivisos pendientes de despacho
						ServicioOrdenesDespacho.ListarServiciosPendientes(req, resp, usuarioLogin);
						break;
					case "BULTOSPORSERVICIO": //Access Point que trae los Bultos de los Servicios Indivisos
						ServicioOrdenesDespacho.agregarBultosPorServicio(req, resp, usuarioLogin);
						break;
					case "DESPACHAR": //Access Point que despacha los envios pendientes
						try {
							ServicioOrdenesDespacho.despacharOrdenesEnvio(req,resp,usuarioLogin);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						break;
					case "RECEPCIONAR": //Hace la llamada a los servicios despachados para hacer la recepcion
						ServicioOrdenesDespacho.recepcionarDespacho(req,resp,usuarioLogin);
						break;
					case "ENTREGAR": //Hace la llamada en los despachos recibidos para comenzar a entregar los bultos
						ServicioOrdenesDespacho.entregarDespacho(req,resp,usuarioLogin);
						break;
					case "EDIT": //PERMITE BAJAR Y AGREGAR BULTOS
						ServicioOrdenesDespacho.editarDespacho(req, resp, usuarioLogin);
						break;
					case "EDITAR": //Permite agregar bultos, ya que el envio esta despachado
						ServicioOrdenesDespacho.editarDespachoEnEjecucion(req,resp,usuarioLogin);
						break;					
					case "DELETE": //Elimina el despacho
						boolean retornoDelete=ServicioOrdenesDespacho.borrarDespacho(req,resp,usuarioLogin);
						Tools.JsonGenerator(resp, retornoDelete);
						break;
					case "CARGARORDENCABECERA": //Access Point que carga la cabecera del envio en la edicion y en la recepcion.
						OrdenCarga ordenCarga = new OrdenCarga();
						
						ordenCarga=ServicioOrdenesDespacho.cargarCabecera(req,resp,usuarioLogin);
						if(ordenCarga!=null) {
							Tools.JsonGenerator(resp, ordenCarga);
						}
						break;
					case "SERVICIOVINCULADO": //Access Point que carga los datos del servicio vinculado al bulto despachado.
						BeanServicio servicio = new BeanServicio();
						try {
							servicio = ServicioOrdenesDespacho.traerServicioVinculado(req,resp,usuarioLogin);
							Tools.JsonGenerator(resp, servicio);
							log.debug("respuesta generada por point SERVICIOVINCULADO: " + Tools.JsonCadena(servicio) );
						} catch (SQLException e) {
							log.error("Error al generar la respuesta del point SERVICIOVINCULADO " + e.getMessage() + " " + e.getCause());
							Tools.JsonGenerator(resp, e);
						}
						
						break;
					case "CARGARORDENDETALLE": //Access Point que carga el vector de las listas de detalle
						
						List<BeanBultosDespacho>ordenes = new ArrayList<BeanBultosDespacho>();
						
						
						ordenes=ServicioOrdenesDespacho.cargarBultosDespachados(req, resp, usuarioLogin);
						if(ordenes!=null) {
							Tools.JsonGenerator(resp, ordenes);
						} else {
							boolean retorno = false;
							Tools.JsonGenerator(resp, retorno);
						}
							
						break;
					case "MODIFICARENVIAJE": //Access point que carga el vector que se va a mostrar en el detalle del despacho
												//que permite la modificacion cuando esta en viaje.
						
						List<BeanBultosRecepcion>ordenesConRecepcion = new ArrayList<BeanBultosRecepcion>();
						
						ordenesConRecepcion=ServicioOrdenesDespacho.cargarBultosConRecepcion(req,resp,usuarioLogin);
						
						log.debug("Lista ordenesConRecepcion recibida: " + ordenesConRecepcion.toString());
						
						if(ordenesConRecepcion!=null) {
							Tools.JsonGenerator(resp, ordenesConRecepcion);
						} 
						break;
					case "DETALLEENVIO": //Access Point que carga el detalle del despacho para modificar antes de enviarse
						List<BeanBultosDespacho>detalles = new ArrayList<BeanBultosDespacho>();
						detalles=ServicioOrdenesDespacho.cargarBultosDeDespacho(req,resp,usuarioLogin);
						
						log.debug("Detalle de una Orden de Despacho: " + detalles.toString());
						
						if(detalles!=null) {
							Tools.JsonGenerator(resp, detalles);
						} 
						
						
						break;
					
					case "EXPORTAR": //Access Point para exportar a excel 
						ServicioOrdenesDespacho.exportarDespacho(req,resp,usuarioLogin);
					}
					
				}
			
		} catch (SQLException e) {
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
			
		}


		
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String accion = req.getParameter("accion");
		String usuarioId = req.getParameter("usuario");
		
		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();

		try {
			usuarioLogin.setIdUsuario(usuarioId);
			usuarioLogin=uD.CargarClase(usuarioLogin);
			log.info("Se cargo la clase usuario: " + usuarioLogin.toString());
			
			if(accion != null) {
				switch (accion) {
				case "ALTADESPACHO":
					try {
						ServicioOrdenesDespacho.altaNuevoDespacho(req,resp,usuarioLogin);
						
					} catch (Exception e) {
						log.error("Error en ALTADESPACHO: " + e.getMessage(), e);
						mostrarErrorSweetAlert(resp, "Error al crear nuevo despacho", e.getMessage());
						return;

					}
					break;
					
				case "RECIBIRDESPACHO":
					try {
						ServicioOrdenesDespacho.recibirDespacho(req,resp,usuarioLogin);
					} catch (Exception e) {
						log.error("Error en RECIBIRDESPACHO: " + e.getMessage(), e);
						mostrarErrorSweetAlert(resp, "Error al recibir despacho", e.getMessage());
						return;
					}
					break;



					case "EDITARENTRANSITO":
					try {
						ServicioOrdenesDespacho.editarEnTransito(req, resp, usuarioLogin);

					} catch (Exception e) {
						log.error("Error en EDITARENTRANSITO: " + e.getMessage(), e);
						mostrarErrorSweetAlert(resp, "Error al editar despacho en tránsito", e.getMessage());
						return;
					}
					break;



					
				case "GRABARMODIFICACION":
					
					try {
						ServicioOrdenesDespacho.grabarModificacion(req,resp,usuarioLogin);
					} catch (Exception e) {
						log.error("Error en GRABARMODIFICACION: " + e.getMessage(), e);
						mostrarErrorSweetAlert(resp, "Error al grabar modificación", e.getMessage());
						return;
					}
					break;

				}	
			}
		} catch (SQLException e) {
			log.error("Error al cargar la clase de Usuario: " + e.getMessage(), e);
			mostrarErrorSweetAlert(resp, "Error de autenticación", "No se pudo cargar la información del usuario");
			return;
		} catch (Exception e) {
			log.error("Error inesperado: " + e.getMessage(), e);
			mostrarErrorSweetAlert(resp, "Error inesperado", e.getMessage());
			return;
		}



	}

	private void mostrarErrorSweetAlert(HttpServletResponse resp, String titulo, String mensaje) throws IOException {
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");

		// Crear objeto JSON con la información del error
		JsonObject jsonResponse = new JsonObject();
		jsonResponse.addProperty("error", true);
		jsonResponse.addProperty("titulo", titulo);
		jsonResponse.addProperty("mensaje", mensaje);

		PrintWriter out = resp.getWriter();
		out.print(jsonResponse.toString());
		out.flush();
	}


}
