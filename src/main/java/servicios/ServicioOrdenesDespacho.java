package servicios;

import java.io.IOException;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.google.gson.*;

import colecciones.Colecciones;

import database.BultoDAO;
import database.Conex;
import database.ConfiguracionDAO;
import database.OrdenCargaDAO;
import database.OrdenCargaDetDAO;
import database.ServicioDAO;
import database.ServicioDetalleDAO;
import entities.*;
import entities.beans.BeanBultosDespacho;
import entities.beans.BeanServicio;
import tools.Tools;

public class ServicioOrdenesDespacho implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger log= Logger.getLogger(ServicioOrdenesDespacho.class);
	

	public ServicioOrdenesDespacho() {
		
	}
	
	
	public static void listarOrdenesPendientes(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		List<entities.OrdenCarga> ordenesCarga = new ArrayList<entities.OrdenCarga>();
		
		ordenesCarga=ocD.Listar(usuarioLogin, "P");
		
		HttpSession session = req.getSession();
		session.setAttribute("listaOrdenes", ordenesCarga);
		
		try {
			req.getRequestDispatcher("despacho.jsp").forward(req,resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de Envios Pendientes " + e.getMessage() + " " + e.getCause());
		}
	}

	public static void listarOrdenesEnTransito(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}

	public static void listarOrdenesRealizadas(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}


	public static void abrirNuevaOrden(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
		String nroDespacho = ServicioConfiguracion.nuevoNumeroDespacho(usuarioLogin);
		String fechaHoy=Tools.FechaDeHoy();
		String tipoABM = "A";
		
		HttpSession session = req.getSession();
		//Aqui tengo que pasarle el numero nuevo y la fecha
			
			try {
				req.setAttribute("nuevoDespachoTipoABM", tipoABM);
				req.setAttribute("nroDespacho", nroDespacho);
				req.setAttribute("fechaHoy",fechaHoy);
				req.getRequestDispatcher("nuevodespacho.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
	}


	public static void listarBultosPendientes(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		BultoDAO bD = new BultoDAO();
		bultos=bD.ListarBultosSinDespachar(usuarioLogin);
		try {
			Tools.JsonGenerator(resp, bultos);
		} catch (IOException e) {
			log.error("Error al generar el listado de bultos pendientes" + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
	}


	public static void ListarServiciosPendientes(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		List<BeanServicio> servicios = new ArrayList<BeanServicio>();
		ServicioDAO sD = new ServicioDAO();
		try {
			servicios=sD.Listar(usuarioLogin, "P");
			Tools.JsonGenerator(resp, servicios);
		} catch (SQLException e) {
			log.error("Error al generar el listado de Servicios " + e.getMessage() + " " + e.getCause());
		} catch (IOException e) {
			log.error("Error de IO al generar el listado de Servicios " + e.getMessage() + " " + e.getCause());
			
		}
		
	}


	public static void agregarBultosPorServicio(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		String idServ = req.getParameter("idServ");
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		BultoDAO bD = new BultoDAO();
		bultos=bD.ListarBultosSinDespachar(usuarioLogin, idServ);
		try {
			Tools.JsonGenerator(resp, bultos);
		} catch (IOException e) {
			log.error("Error al generar el listado de bultos pendientes" + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
		
	}


	public static void altaNuevoDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws SQLException, IOException {
		boolean retorno = true;
		JsonObject jDespacho = new JsonObject();
		Connection cnn = Conex.getConnection(true);
		OrdenCargaDAO oD = new OrdenCargaDAO(cnn);
		OrdenCarga ordenCarga = new OrdenCarga();
		OrdenCargaDetDAO odtD = new OrdenCargaDetDAO(cnn);
		
		
		jDespacho = Tools.JsonReciber(req, resp);
		JsonObject cabeceraDespacho = jDespacho.getAsJsonObject("envio");
		JsonArray detalleDespacho = jDespacho.getAsJsonArray("envioDet");
	
		
		log.debug(cabeceraDespacho.toString());
		log.debug(detalleDespacho.toString());
		
		try {
			
		
		
		// Seteo los valores de la cabecera del despacho	
		CargarValoresCabecera(ordenCarga, cabeceraDespacho);
		// Grabo la cabecera
		oD.AgregarDatos(ordenCarga, null);
		if(ordenCarga.getIdordencarga()!=null) {
			int ia = 0;
			//comienzo a grabar el detalle del envio
			for(JsonElement detalle : detalleDespacho) {
				JsonObject item = detalle.getAsJsonObject();
				OrdenCargaDet ordenCargaDet = new OrdenCargaDet();
				
				CargarValoresDetalle(ordenCargaDet, item, ordenCarga.getIdordencarga(), usuarioLogin);
				odtD.AgregarDatos(ordenCargaDet, usuarioLogin);
				
				if(ordenCargaDet.getIdOrdenCargaDet()!=null) {
					ia++;
					log.debug(ia);
					//Aqui tengo que actualizar la tabla bultos con el campo correspondiente a envio
					ServicioBulto.agregarBultoADespacho(ordenCarga.getIdordencarga(), ordenCargaDet.getIdOrdenCargaDet(), ordenCargaDet.getIdBulto(), cnn);
					// Y tengo que actualizar el detalle del servicio para indicar que el servicio
					// esta en un despacho vinculado
					actualizarDetalleConEnvio(ordenCargaDet.getIdServicioDet(),cnn,usuarioLogin);
						//Aqui tengo que actualizar la cabecera de servicio para saber
						//si todos los detalles del servicio fueron despachados
					actualizarServicioConEnvio(ordenCargaDet.getIdServicio(),cnn, usuarioLogin);
						
					
				}
			}
			
			
			
		} 
			cnn.commit();
			retorno=true;
			
		} catch (Exception e) {
			cnn.rollback();
			retorno=false;
		} finally {
			Tools.JsonGenerator(resp, retorno);
			Conex.close(cnn);
			
		}
		
		
				
		
	}

	private static void actualizarServicioConEnvio(String idServicio, Connection cnn, Usuario usuarioLogin) throws SQLException  {
		//Aqui se cuenta la cantidad de bultos no entregados por el id_Servicio.
		//Y actualizo el estado del servicio en funcion a la cantidad de bultos entregados.
		BultoDAO bD = new BultoDAO(cnn);
		int cantBultosEnServicio = 0 ;
		cantBultosEnServicio = bD.contarPorServicioNoEntregado(idServicio);
		Servicio serv = new Servicio();
		ServicioDAO sD = new ServicioDAO(cnn);
		
		serv.setIdServicio(idServicio);
		try {
			serv = (Servicio) sD.CargarClase(serv, usuarioLogin);
			if(cantBultosEnServicio == 0) {
				serv.setEstadoDespacho("R");
				log.debug("Se actualizo el estado del servicio a 'R'");
				sD.ModificarDatos(serv, usuarioLogin);
			} else {
				if (serv.getCantidadBultos()>cantBultosEnServicio && serv.getEstadoDespacho()!="C") {
					serv.setEstadoDespacho("C");
					log.debug("Se actualizo el estado del servicio a 'C'");
					sD.ModificarDatos(serv, usuarioLogin);
				}
				
			}
			
		
		
		} catch (SQLException e) {
			throw new SQLException("No se pudo actualizar el servicio");
		}
		
	}


	private static int actualizarDetalleConEnvio(String idServicioDet, Connection cnn, Usuario user) throws SQLException {
		// tengo que traer una lista con todos los bultos de un idServDet
		// esto es asi porque el sistema permite crear varios bultos en un mismo 
		// registro del detalle, pero cuando lo guarda lo hace por bultos separados.
		
		BultoDAO bD = new BultoDAO(cnn);
		int cantBultosSinEntregar = 0;
		cantBultosSinEntregar = bD.contarPorDetalleNoEntregado(idServicioDet);
		log.debug("Cantidad de bultos sin despachar: " + cantBultosSinEntregar);
		try {
			if(cantBultosSinEntregar == 0) {
				//Aqui actualizo el detalle del servicio
				
				ServicioDetalleDAO sD = new ServicioDetalleDAO(cnn);
				if(sD.SeDespacho(idServicioDet){
					log.debug("Se modifico el registro de detalle: " + idServicioDet);
				}
			}
		} catch (SQLException e) {
			throw (e);
		}
		return cantBultosSinEntregar;
	}


	private static void CargarValoresDetalle(OrdenCargaDet ocd, JsonObject item, String idOrdenCarga, Usuario usuarioLogin) throws SQLException {

		
		Bulto bulto = new Bulto();
		BultoDAO bD = new BultoDAO();
		ServicioDet servDet = new ServicioDet();
		ServicioDetalleDAO sD = new ServicioDetalleDAO();
		
		log.debug("Item JsonObject: " + item);
		
		bulto.setIdbultos(item.get("idBulto").getAsString());
		bulto=(Bulto) bD.CargarClase(bulto, usuarioLogin);
		
		log.debug("Objeto Bulto: " + bulto.toString());
		
		servDet.setIdServDet(bulto.getIdservdet());
		servDet=(ServicioDet) sD.CargarClase(servDet, usuarioLogin);
		
		
		
		ocd.setIdOrdenCargaDet("");
		ocd.setIdOrdenCarga(idOrdenCarga);
		ocd.setIdBulto(item.get("idBulto").getAsString());
		ocd.setIdServicioDet(bulto.getIdservdet());
		ocd.setCantidad(item.get("cantidad").getAsString());
		//ocd.setIdServicio(item.get("nroServicio").getAsString());
		ocd.setIdServicio(bulto.getIdservicio());
		ocd.setSeEntrego(0);
		ocd.setFechaEntrega(null);
		ocd.setObservaciones("");
		ocd.setRecibio("");
		ocd.setDocumento("");
		ocd.setTipoDni("");
		ocd.setValorDeclarado(item.get("valorDeclarado").getAsDouble());
		ocd.setIdCliente("");
		ocd.setPeso(item.get("peso").getAsDouble());
		ocd.setVolumen(servDet.getVolumen());
		ocd.setMontoServicio(item.get("montoTotal").getAsDouble());
		ocd.setMontoSeguro(item.get("montoSeguro").getAsDouble());
		ocd.setFechaDespacho(null);
		
		
		
		
		
	}


	private static void CargarValoresCabecera(OrdenCarga ordenCarga, JsonObject cabeceraDespacho) throws ParseException {
		log.debug(cabeceraDespacho.toString());
		ordenCarga.setIdmovil(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_MOVIL).getAsString());
		ordenCarga.setIdchofer(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_CHOFER).getAsString());
		ordenCarga.setCodigoordencarga(cabeceraDespacho.get(Colecciones.OrdenCarga.CODIGO_ORDENCARGA).getAsString());
		ordenCarga.setMarca(cabeceraDespacho.get(Colecciones.OrdenCarga.MARCA).getAsString());
		ordenCarga.setModelo(cabeceraDespacho.get(Colecciones.OrdenCarga.MODELO).getAsString());
		ordenCarga.setPatente(cabeceraDespacho.get(Colecciones.OrdenCarga.PATENTE).getAsString());
		ordenCarga.setNrobien(cabeceraDespacho.get(Colecciones.OrdenCarga.NRO_BIEN).getAsString());
		ordenCarga.setLlevasemi(cabeceraDespacho.get(Colecciones.OrdenCarga.LLEVA_SEMI).getAsInt()==1?true:false);
		ordenCarga.setIdmovilsemi(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_MOVIL_SEMI).getAsString());
		ordenCarga.setMarcasemi(cabeceraDespacho.get(Colecciones.OrdenCarga.MARCA_SEMI).getAsString());
		ordenCarga.setModelosemi(cabeceraDespacho.get(Colecciones.OrdenCarga.MODELO_SEMI).getAsString());
		ordenCarga.setPatentesemi(cabeceraDespacho.get(Colecciones.OrdenCarga.PATENTE_SEMI).getAsString());
		ordenCarga.setNrobiensemi(cabeceraDespacho.get(Colecciones.OrdenCarga.NRO_BIEN_SEMI).getAsString());
		ordenCarga.setNombrechofer(cabeceraDespacho.get(Colecciones.OrdenCarga.NOMBRE_CHOFER).getAsString());
		ordenCarga.setFechacierre(null);
		ordenCarga.setUsernameapertura(cabeceraDespacho.get(Colecciones.OrdenCarga.USERNAME_APERTURA).getAsString());
		ordenCarga.setFechaapertura(Tools.FormatearFecha(cabeceraDespacho.get(Colecciones.OrdenCarga.FECHA_APERTURA).getAsString()));
		ordenCarga.setIdubicacionorigen(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_UBICACION_ORIGEN).getAsString());
		ordenCarga.setIdubicaciondestino(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_UBICACION_DESTINO).getAsString());
		ordenCarga.setCodubicacionorigen(cabeceraDespacho.get(Colecciones.OrdenCarga.COD_UBICACION_ORIGEN).getAsString());
		ordenCarga.setCodubicaciondestino(cabeceraDespacho.get(Colecciones.OrdenCarga.COD_UBICACION_DESTINO).getAsString());
		ordenCarga.setUsernamecierre(null);
		ordenCarga.setEstado(cabeceraDespacho.get(Colecciones.OrdenCarga.ESTADO).getAsString());
		ordenCarga.setIdempresa(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_EMPRESA).getAsString());
		ordenCarga.setNota(cabeceraDespacho.get(Colecciones.OrdenCarga.NOTA).getAsString());
		ordenCarga.setPreciototaldeclarado(cabeceraDespacho.get(Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO).getAsDouble());
		ordenCarga.setPreciototalseguro(cabeceraDespacho.get(Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO).getAsDouble());
		log.debug(ordenCarga.toString());
		
	}


	

}
