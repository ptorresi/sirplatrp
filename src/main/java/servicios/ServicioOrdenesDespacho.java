package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



import org.apache.log4j.Logger;

import com.google.gson.*;

import colecciones.Colecciones;

import database.BultoDAO;
import database.ChoferDAO;
import database.Conex;
import database.ConfiguracionDAO;
import database.MovilesDAO;
import database.OrdenCargaDAO;
import database.OrdenCargaDetDAO;
import database.ServicioDAO;
import database.ServicioDetalleDAO;
import database.UbicacionDAO;
import entities.*;
import entities.beans.BeanBultosDespacho;
import entities.beans.BeanBultosRecepcion;
import entities.beans.BeanServicio;
import tools.ExcelTools;
import tools.Tools;

public class ServicioOrdenesDespacho implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger log= Logger.getLogger(ServicioOrdenesDespacho.class);
	private static String idServicioAuxiliar;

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
	
	public static void listarOrdenesejec(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		List<entities.OrdenCarga> ordenesCarga = new ArrayList<entities.OrdenCarga>();
		
		ordenesCarga=ocD.Listar(usuarioLogin, "P");
		
		HttpSession session = req.getSession();
		session.setAttribute("listaOrdenes", ordenesCarga);
		
		try {
			req.setAttribute("tipoO", "E");
			req.getRequestDispatcher("despacho.jsp").forward(req,resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de Envios Pendientes " + e.getMessage() + " " + e.getCause());
		}
	}

	public static void listarOrdenesEnTransito(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		List<entities.OrdenCarga> ordenes = new ArrayList<entities.OrdenCarga>();
		
		ordenes = ocD.Listar(usuarioLogin, Colecciones.ESTADO_DESPACHO_CAMINO);
		
		try {
			log.info("ordnes : " + ordenes.toString());
			Tools.JsonGenerator(resp, ordenes);
		} catch (IOException e) {
			log.error("Error al generar el Json de devolucion de la lista de envios ejecutandose " + e.getMessage() + " " + e.getCause());
		}
		
	}

	public static void listarOrdenesRealizadas(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		List<entities.OrdenCarga> ordenes = new ArrayList<entities.OrdenCarga>();
		
		ordenes = ocD.Listar(usuarioLogin, Colecciones.ESTADO_DESPACHO_RECIBIDO);
		
		try {
			log.info("ordenes ejecutadas : " + ordenes.toString());
			Tools.JsonGenerator(resp, ordenes);
		} catch (IOException e) {
			log.error("Error al generar el Json de devolucion de la lista de envios ejecutadas " + e.getMessage() + " " + e.getCause());
		}
		
		
		
		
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
				log.error("Error al abrir la nueva orden de carga " + e.getMessage() + " " + e.getCause());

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


	public static void editarEnTransito(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
		boolean retorno = true;
		boolean actualizarCabecera = false;
		
		JsonObject jDespacho = new JsonObject();
		
		OrdenCargaDAO oD = new OrdenCargaDAO();
		OrdenCarga oCarga = new OrdenCarga();
		OrdenCarga oCargaAux = new OrdenCarga();
		OrdenCargaDetDAO odtD = new OrdenCargaDetDAO();
		OrdenCargaDet oDetalle = new OrdenCargaDet();
		Bulto bulto = new Bulto();
		BultoDAO bD = new BultoDAO();
		Double montoTotalDeclarado, montoTotalSeguro;
		String codOrdenCarga, idOrdenCarga;
		//Leer los json
		jDespacho = Tools.JsonReciber(req, resp);
		JsonObject cabeceraDespacho = jDespacho.getAsJsonObject("envio");
		JsonArray detalleDespacho = jDespacho.getAsJsonArray("nuevoDetalle");
		JsonArray bajaDespacho = jDespacho.getAsJsonArray("detalleBaja");
		
		JsonArray detalleNuevoAGrabar= new JsonArray();
		//Abrir transaccion
		
		Connection cnn = Conex.getConnection(true);
		log.debug("Abro coneccion transaccional " + cnn.toString());	
			try {
			//Actualizar la cabecera
			codOrdenCarga=cabeceraDespacho.get(Colecciones.OrdenCarga.CODIGO_ORDENCARGA).getAsString();
			oCarga.setCodigoordencarga(codOrdenCarga);
			
			oD.setConnTrans(cnn);
			
			oCarga=oD.CargarClasePorCodigo(oCarga, usuarioLogin);
			if(oCarga==null) {
				log.error("Error al cargar el objeto de orden de carga");
				throw new Exception("Orden de Carga no encontrada");
				
			}else {
				idOrdenCarga = oCarga.getIdordencarga();
				montoTotalDeclarado = cabeceraDespacho.get(Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO).getAsDouble();
				montoTotalSeguro = cabeceraDespacho.get(Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO).getAsDouble();
				
				
				if(oCarga.getPreciototaldeclarado() != montoTotalDeclarado ){
					oCarga.setPreciototaldeclarado(montoTotalDeclarado);
					actualizarCabecera=true;
				}
				if(oCarga.getPreciototalseguro()!= montoTotalSeguro ) {
					oCarga.setPreciototalseguro(montoTotalSeguro);
					actualizarCabecera=true;
				}
				
							
				if(!oCarga.getIdubicacionorigen().equals(cabeceraDespacho.get("idubicacionorigen").getAsString())) {
					oCarga.setIdubicacionorigen(cabeceraDespacho.get("idubicacionorigen").getAsString());
					actualizarCabecera=true;
				}
				
				if(!oCarga.getIdubicaciondestino().equals(cabeceraDespacho.get("idubicaciondestino").getAsString())) {
					oCarga.setIdubicaciondestino(cabeceraDespacho.get("idubicaciondestino").getAsString());
					actualizarCabecera=true;
				}
				
				if(!oCarga.getNota().equals(cabeceraDespacho.get("nota").getAsString())) {
					oCarga.setNota(cabeceraDespacho.get("nota").getAsString());
					actualizarCabecera=true;
				}
				
				
				if(actualizarCabecera) {
					oD.ModificarDatos(oCarga, usuarioLogin);
					log.debug("Orden Envio Cabecera Modificada: " + oD.toString());
				}
				
			}
			
			
			//Dar de baja los bultos del envio
			
			if(bajaDespacho.size()>0) {
				borrarDetalleEnTransito(cnn,bajaDespacho ,usuarioLogin);
				
			}
			
			
			//Agregar los datos de los envios nuevos.
			
			detalleNuevoAGrabar=modificarDetalleEnvio(cnn,detalleDespacho,idOrdenCarga, usuarioLogin);
			
			if(detalleNuevoAGrabar != null){
				
				odtD.setConnTrans(cnn);
				
				for(JsonElement bul: detalleNuevoAGrabar) {
					JsonObject item=bul.getAsJsonObject();
					
					//Grabar detalle de bultos nuevos.
					oDetalle = new OrdenCargaDet();
					
					asignarNuevoBultoEnEdicion( oDetalle, item, idOrdenCarga, usuarioLogin);
					oDetalle = (OrdenCargaDet) odtD.AgregarDatos(oDetalle, usuarioLogin);
					odtD.SeDespacho(oDetalle.getIdOrdenCargaDet(), usuarioLogin, Colecciones.TIPO_ENTREGA_INDIVIDUAL);
					
					//Actualizar la tabla Bultos
					if(ServicioBulto.agregarBultoADespacho(idOrdenCarga, oDetalle.getIdOrdenCargaDet(), oDetalle.getIdBulto(), cnn)) {
						
						if(!ServicioBulto.existenBultosPendientesEnServicio(oDetalle.getIdServicio(), oDetalle.getIdServicioDet(), cnn, usuarioLogin)) {
							ServicioServicio.CambiarEnEjecucion(oDetalle.getIdServicio(), usuarioLogin, cnn);
						}
						
					}
						
				}
				
				
			}
			
			
			cnn.commit();
		} catch (Exception e) {
			cnn.rollback();
			log.error("No se pudo completar la transaccion al modificar un envio en transito. " + e.getMessage() + " " + e.getCause() );
			
		} finally {
			
			log.debug("cierro la conexion transaccional - " + cnn.toString());
			Conex.close(cnn);
			
		}
		
		
		
		//comitear		
	}
	
	private static void asignarNuevoBultoEnEdicion(OrdenCargaDet oDetalle, JsonObject item,String idOrdenCarga, Usuario usuarioLogin) throws SQLException {
		
		
		BeanServicio servicioAux = new BeanServicio();
		ServicioDAO sDAO = new ServicioDAO();
		
		servicioAux.setIdServicio(item.get("idServicio").getAsString());

		oDetalle.setIdServicio(item.get("idServicio").getAsString());
		servicioAux = ServicioServicio.cargarClase(item.get("idServicio").getAsString(), usuarioLogin);

		oDetalle.setIdOrdenCarga(idOrdenCarga);
		oDetalle.setIdServicioDet(item.get("idServicioDet").getAsString());
		oDetalle.setIdBulto(item.get("idBulto").getAsString());
		oDetalle.setCantidad(item.get(Colecciones.OrdenCargaDet.CANTIDAD).getAsString());
		oDetalle.setSeEntrego(0);
		oDetalle.setFechaEntrega(null);
		oDetalle.setObservaciones("");
		oDetalle.setValorDeclarado(item.get("valorDeclarado").getAsDouble());
		oDetalle.setIdCliente(item.get("idCliente").getAsString());
		oDetalle.setPeso(item.get(Colecciones.OrdenCargaDet.PESO).getAsDouble());
		oDetalle.setVolumen(item.get(Colecciones.OrdenCargaDet.VOLUMEN).getAsDouble());
		oDetalle.setMontoServicio(servicioAux.getMontoServicio());
		oDetalle.setMontoSeguro(item.get("montoSeguro").getAsDouble());
		oDetalle.setFechaDespacho(Tools.FechaHoy());
		
		





		
	}


	private static JsonArray modificarDetalleEnvio(Connection cnn, JsonArray detalleDespacho, String idOrdenCarga, Usuario usuarioLogin) throws SQLException {
		
		JsonArray retorno = new JsonArray();
		
		
		
		
		List<Bulto> bultos = new ArrayList<Bulto>();
		
		bultos=ServicioBulto.bultosDeDespacho(idOrdenCarga, usuarioLogin, cnn);
		
		retorno=filtrarBultosNuevos(cnn,detalleDespacho,bultos);
		
		return retorno;
	}
	
	
	private static boolean contieneIdBulto(List<Bulto> bultos, String idBulto) {
		boolean retorno = false;
		
		for(Bulto item:bultos) {
			if(item.getIdbultos().equals(idBulto)) {
				retorno = true;
				break;
			}
		}
		
		
		return retorno;
	}
	
	
	
	private static JsonArray filtrarBultosNuevos(Connection cnn, JsonArray detalleDespacho, List<Bulto> bultos) {
		
		JsonArray retorno= new JsonArray();
		
		for(JsonElement detalle: detalleDespacho) {
			JsonObject item = detalle.getAsJsonObject();
			String idBulto = item.get("idBulto").getAsString();
			
			if (!contieneIdBulto(bultos, idBulto)) {
                retorno.add(item);
            }
			
			
		}
		
		return retorno;
		
	}




	


	/**
	 * PROCEDIMIENTO QUE ADMINISTRA EL BORRADO DE LOS BULTOS DEL DESPACHO EN TRAMITE:
	 * - Elimina el bulto del detalle del despacho
	 * - Limpia los datos del despacho de la tabla de bultos
	 * - cambia el estado del servicio si corresponde
	 * @param cnn : CONEXION TRANSACCIONAL
	 * @param bajaDespacho : ARRAY CON LOS BULTOS A DARSE DE BAJA
	 * @param usuarioLogin : USUARIO CONECTADO
	 * @throws SQLException
	 */
	private static void borrarDetalleEnTransito(Connection cnn, JsonArray bajaDespacho, Usuario usuarioLogin) throws SQLException {
		Bulto bulto = null;
		BultoDAO bD = new BultoDAO(cnn);
		
		//Recorro el vector
		for(JsonElement baja : bajaDespacho) {
			//Elmino de Bultos los datos del detalle de despacho
			JsonObject item = baja.getAsJsonObject();
			bulto = new Bulto();
			bulto.setIdbultos(item.get("idBulto").getAsString());
			bulto=(Bulto) bD.CargarClase(bulto, usuarioLogin);
			
			String idDespachoDet = bulto.getIdordencargadet();
			
			if(ServicioOrdenesDespacho.quitarBultoDeDespacho(idDespachoDet, cnn, usuarioLogin)) {
				//Elimina el despacho del bulto, liberando el bulto para otro despacho
				
				ServicioBulto.quitarBultoDeDespacho(bulto.getIdbultos(), cnn, usuarioLogin);
				
				ServicioServicio.cambiarEstadoRecepcion(bulto.getIdservdet(), cnn, usuarioLogin, false);
			
				String idServ = item.get("idServicio").getAsString();
				
							
				//Consultar el servicio si quedo con bultos remanentes., 
				if(bD.contarPorServicioNoEntregado(idServ) > 0) {
					ServicioServicio.CambiarEnEjecucion(idServ, usuarioLogin, cnn);
				}
			}
			
			
			
			

			
		}	
	}

	/**
	 * FUNCION QUE DA DE BAJA EL BULTO DE LA TABLA DETALLE DEL DESPACHO
	 * @param idDespachoDet: ID DE LA TABLA DETALLE
	 * @param cnn: CONEXION TRANSACCIONAL
	 * @param usuarioLogin: USUARIO QUE ESTA CONECTADO AL SISTEMA.
	 * @throws SQLException 
	 */
	private static boolean quitarBultoDeDespacho(String idDespachoDet, Connection cnn, Usuario usuarioLogin) throws SQLException {
		OrdenCargaDetDAO ocdD = new OrdenCargaDetDAO(cnn);
		OrdenCargaDet ocd = new OrdenCargaDet();
		boolean retorno = true;
		
		ocd.setIdOrdenCargaDet(idDespachoDet);
		
		if(!ocdD.BorrarDatos(ocd, usuarioLogin)) {
			retorno=false;
		}

		return retorno;
		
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
					actualizarDetalleConEnvio(ordenCargaDet.getIdServicioDet(),cnn);
						//Aqui tengo que actualizar la cabecera de servicio para saber
						//si todos los detalles del servicio fueron despachados
					actualizarServicioConEnvio(ordenCargaDet.getIdServicio(),cnn);
						
					
				}
			}
			
			
			
		} 
			cnn.commit();
			retorno=true;
			
		} catch (Exception e) {
			log.error("No se pudo alta el envio: " + e.getMessage() + " " + e.getCause() );
			cnn.rollback();
			retorno=false;
		} finally {
			Tools.JsonGenerator(resp, retorno);
			Conex.close(cnn);
			
		}
		
		
				
		
	}

	private static void actualizarServicioConEnvio(String idServicio, Connection cnn) throws SQLException  {
		//Aqui se cuenta la cantidad de bultos no entregados por el id_Servicio.
		//Y actualizo el estado del servicio en funcion a la cantidad de bultos entregados.
		
		BultoDAO bD = new BultoDAO(cnn);
		int cantBultosEnServicio = 0 ;
		cantBultosEnServicio = bD.contarPorServicioNoEntregado(idServicio);
		
		ServicioDAO sD = new ServicioDAO(cnn);
		
		
		try {
			
			if(cantBultosEnServicio == 0) {
				sD.cambiarEstado(idServicio, "R");
				log.debug("Se actualizo el estado del servicio a 'R'");
				
			} else {
				if (!idServicio.equals(idServicioAuxiliar)) {
					idServicioAuxiliar = idServicio;
					sD.cambiarEstado(idServicio, "C");
					log.debug("Se actualizo el estado del servicio a 'C'");
				
				}
				
			}
			
		} catch (SQLException e) {
			log.error("No pudo acutalizarce el Servicio " + e.getMessage() + " " + e.getCause() );
			throw (e);
		}
		
	}


	private static int actualizarDetalleConEnvio(String idServicioDet, Connection cnn) throws SQLException {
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
				if(sD.SeDespacho(idServicioDet)){
					log.debug("Se modifico el registro de detalle: " + idServicioDet);
				}
			}
		} catch (SQLException e) {
			throw (e);
		}
		return cantBultosSinEntregar;
	}


	private static void CargarValoresDetalle(OrdenCargaDet ocd, JsonObject item, String idOrdenCarga, Usuario usuarioLogin) throws SQLException {

		ocd.setIdOrdenCargaDet("");
		ocd.setIdOrdenCarga(idOrdenCarga);
		ocd.setIdBulto(item.get("idBulto").getAsString());
		ocd.setIdServicioDet(item.get("idServicioDet").getAsString());
		ocd.setCantidad(item.get("cantidad").getAsString());
		//ocd.setIdServicio(item.get("nroServicio").getAsString());
		ocd.setIdServicio(item.get("idServicio").getAsString());
		ocd.setSeEntrego(0);
		ocd.setFechaEntrega(null);
		ocd.setObservaciones("");
		ocd.setRecibio("");
		ocd.setDocumento("");
		ocd.setTipoDni("");
		ocd.setValorDeclarado(item.get("valorDeclarado").getAsDouble());
		ocd.setIdCliente("");
		ocd.setPeso(item.get("peso").getAsDouble());
		ocd.setVolumen(item.get("volumen").getAsDouble());
		ocd.setMontoServicio(item.get("montoTotal").getAsDouble());
		ocd.setMontoSeguro(item.get("montoSeguro").getAsDouble());
		ocd.setFechaDespacho(null);
		
		
		
		
		
	}


	private static void CargarValoresCabecera(OrdenCarga ordenCarga, JsonObject cabeceraDespacho) throws ParseException {
		log.debug(cabeceraDespacho.toString());
		try {
			ordenCarga.setIdmovil(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_MOVIL).getAsString());
			ordenCarga.setIdchofer(cabeceraDespacho.get(Colecciones.OrdenCarga.ID_CHOFER).getAsString());
			ordenCarga.setCodigoordencarga(cabeceraDespacho.get(Colecciones.OrdenCarga.CODIGO_ORDENCARGA).getAsString());
			ordenCarga.setMarca(cabeceraDespacho.get(Colecciones.OrdenCarga.MARCA).getAsString());
			ordenCarga.setModelo(cabeceraDespacho.get(Colecciones.OrdenCarga.MODELO).getAsString());
			ordenCarga.setPatente(cabeceraDespacho.get(Colecciones.OrdenCarga.PATENTE).getAsString());
			ordenCarga.setNrobien(cabeceraDespacho.get(Colecciones.OrdenCarga.NRO_BIEN).getAsString());
			ordenCarga.setLlevasemi(cabeceraDespacho.get(Colecciones.OrdenCarga.LLEVA_SEMI).getAsInt() == 1 ? true : false);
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

//			Formateo el numero a 2 decimales unicamente.
//			- Mantiene precisión decimal
//			- Evita errores de punto flotante
//			- No involucra conversiones de String que puedan causar el error "multiple points"
//			- Usa `HALF_EVEN` (redondeo bancario) que es el más común para valores monetarios

			Double valorAuxiliarTotalDeclarado = cabeceraDespacho.get(Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO).getAsDouble();
			BigDecimal bd = new BigDecimal(valorAuxiliarTotalDeclarado).setScale(2, RoundingMode.HALF_EVEN);
			ordenCarga.setPreciototaldeclarado(bd.doubleValue());

			Double valorAuxiliarTotalSeguro = cabeceraDespacho.get(Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO).getAsDouble();
			BigDecimal bd2 = new BigDecimal(valorAuxiliarTotalSeguro).setScale(2, RoundingMode.HALF_EVEN);
			ordenCarga.setPreciototalseguro(bd2.doubleValue());

			log.debug(ordenCarga.toString());
		} catch (Exception e) {
			log.error("Error al cargar los valores de la cabecera del despacho " + e.getMessage() + " " + e.getCause());
			throw (e);
		}
	}


	


	public static void despacharOrdenesEnvio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
		String idOrdenDespacho = req.getParameter("ide");
		Connection cnn = null;
		OrdenCargaDetDAO odetD = new OrdenCargaDetDAO();
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		boolean retorno = false;
		try {
			cnn = Conex.getConnection(true);
			odetD.setConnTrans(cnn);
			if(odetD.SeDespacho(idOrdenDespacho, usuarioLogin, Colecciones.TIPO_ENTREGA_TOTAL)) {
				if(cambiarEstado(idOrdenDespacho, Colecciones.ESTADO_DESPACHO_CAMINO, cnn, usuarioLogin)) {
					retorno=true;
					cnn.commit();
					Tools.JsonGenerator(resp, retorno);
					log.info("Envio despachado");
				}
			}
		
		} catch (SQLException e) {
			log.error("Error al realizar el despacho " + e.getMessage() + " " + e.getCause());
			try {
				cnn.rollback();
				Tools.JsonGenerator(resp, retorno);
			} catch (SQLException | IOException e1) {
				
				log.error("Error al generar la devolucion del json del despacho " + e.getMessage() + " " + e.getCause());
			}
		} catch (IOException e) {
			log.error("Error al generar la devolucion del json del despacho " + e.getMessage() + " " + e.getCause());
		} finally {
			Conex.close(cnn);
		}
		
		
	}


	@SuppressWarnings("unchecked")
	private static boolean cambiarEstado(String idOrdenDespacho, String estadoDespacho, Connection cnn, Usuario usuarioLogin) throws Exception {
		OrdenCargaDAO oD = new OrdenCargaDAO(cnn);
		OrdenCarga oCarga = new OrdenCarga();
		boolean retorno = false;
		List<Bulto>bultos = new ArrayList<Bulto>();
		BultoDAO bD = new BultoDAO(cnn);
		
		
		oCarga.setIdordencarga(idOrdenDespacho);
		try {
			oCarga=(OrdenCarga) oD.CargarClase(oCarga, null);
			oCarga.setEstado(estadoDespacho);
			
			
			if(oD.ModificarDatos(oCarga, null)){
				bultos =  (List<Bulto>) bD.Listar(idOrdenDespacho, usuarioLogin);
			
				if(estadoDespacho.equals(Colecciones.ESTADO_DESPACHO_CAMINO)) {
				
					for (Bulto bulto : bultos) {
						retorno=bD.ModificarDatos(bulto.getIdbultos(), Colecciones.ESTADO_SERVICIO.EnCamino);
					}
					
				}else if (estadoDespacho.equals(Colecciones.ESTADO_DESPACHO_RECIBIDO)) {
					for (Bulto bulto : bultos) {
						bD.ModificarDatos(bulto.getIdbultos(), Colecciones.ESTADO_SERVICIO.Realizado);
					}
				}
				
				
				
				
			}
			
		
			
		} catch (SQLException e) {
			log.error("Error al cambiar el estado a En camino del despacho " + e.getMessage() + " " + e.getCause());
			throw new Exception("Error al cambiar el estado a En camino del despacho"); 
			
		}
		return retorno;
	}

	public static void editarDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		//String nroDespacho = ServicioConfiguracion.nuevoNumeroDespacho(usuarioLogin);
		//String fechaHoy=Tools.FechaDeHoy();
		
		OrdenCarga ordenCarga = new OrdenCarga();
		Ubicacion origen = new Ubicacion();
		Ubicacion destino = new Ubicacion();
		Movil camion = new Movil();
		Movil semi = new Movil();
		Chofer chofer = new Chofer();
		
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		UbicacionDAO uD = new UbicacionDAO();
		MovilesDAO mD = new MovilesDAO();
		ChoferDAO chD = new ChoferDAO();
		
		String tipoABM = "M";
		String idDespacho = req.getParameter("id");
		
		ordenCarga.setIdordencarga(idDespacho);
		
		try {
			ordenCarga=(OrdenCarga) ocD.CargarClase(ordenCarga, usuarioLogin);
			origen.setIdUbicacion(ordenCarga.getIdubicacionorigen());
			destino.setIdUbicacion(ordenCarga.getIdubicaciondestino());
			camion.setIdMovil(ordenCarga.getIdmovil());
			semi.setIdMovil(ordenCarga.getIdmovilsemi());
			chofer.setIdChoferes(ordenCarga.getIdchofer());
			
			origen=(Ubicacion) uD.CargarClase(origen, usuarioLogin);
			destino=(Ubicacion) uD.CargarClase(destino, usuarioLogin);
			camion=(Movil) mD.CargarClase(camion, usuarioLogin);
			semi=(Movil) mD.CargarClase(semi, usuarioLogin);
			chofer=(Chofer) chD.CargarClase(chofer, usuarioLogin);
			
			
			
		} catch (SQLException e) {
			log.error("Error al cargar la cabecera del despacho " + e.getMessage() + " " + e.getCause());
		}
		
		
		
		
		
		HttpSession session = req.getSession();
		//Aqui tengo que pasarle el numero nuevo y la fecha
			
			try {
				req.setAttribute("nuevoDespachoTipoABM", tipoABM);
				req.setAttribute("idDespacho", idDespacho);
				req.setAttribute("despacho", ordenCarga);
				req.setAttribute("origen", origen);
				req.setAttribute("destino", destino);
				req.setAttribute("camion", camion);
				req.setAttribute("semi", semi);
				req.setAttribute("chofer", chofer);
				req.setAttribute("idOrigen", origen.getIdUbicacion());
				req.setAttribute("idDestino",destino.getIdUbicacion());
				req.setAttribute("idCamion", camion.getIdMovil());
				req.setAttribute("idSemi", camion.getIdMovil());
				req.setAttribute("idChofer", chofer.getIdChofer());
				req.getRequestDispatcher("nuevodespacho.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				log.error("Error al generar la vista de despacho " + e.getMessage() + " " + e.getCause());
			}
		
		
	}
	
	
	private static boolean borrarDespacho(OrdenCarga ordenCarga, Usuario usuarioLogin, Connection cnn) {
		boolean retorno = false;
		OrdenCargaDAO ocD = new OrdenCargaDAO(cnn);
		
		try {
			retorno = ocD.BorrarDatos(ordenCarga, usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al intentar borrar la cabecera del despacho");
			e.printStackTrace();
		}
		
		
		
		return retorno;
	}

//	private static boolean borrarDetalleDespachoPorCodigo(OrdenCarga ordenCarga, Usuario usuarioLogin, Connection cnn) {
//		boolean retorno = false;
//		OrdenCargaDetDAO ocdD = new OrdenCargaDetDAO(cnn);
//
//		try{
//			retorno = ocdD.BorrarDatos(ordenCarga,usuarioLogin);
//		} catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//		return retorno;
//    }

	private static boolean borrarDetalleDespacho(String idDespacho, Usuario usuarioLogin, Connection cnn) {
		boolean retorno = false;
		OrdenCargaDetDAO ocdD = new OrdenCargaDetDAO(cnn);
		
		try {
			retorno = ocdD.BorrarDetalles(idDespacho, usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al intentar borrar todos los detalles de un despacho");
			e.printStackTrace();
		}
		
		
		return retorno;
	}
	

	/**
	 * Deletes a despacho (dispatch) from the database and updates related records in multiple tables as necessary.
	 * This method processes the details of the despacho, removes associated data in related tables, and ensures
	 * the database remains consistent through transactional operations.
	 * It handles exceptions and performs rollback if errors occur during execution.
	 *
	 * @param req the HttpServletRequest containing the required parameters, particularly the despacho ID
	 * @param resp the HttpServletResponse for sending responses back to the client
	 * @param usuarioLogin the user initiating the operation, used for authorization and context in database operations
	 * @return true if the despacho and all related records were successfully deleted and updated; false otherwise
	 * @throws SQLException if an SQL error occurs during the operation, including issues with database connections or transactions
	 */
	public static boolean borrarDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws SQLException {
		//Abre conexion transaccional
		//comienza a recorrer el detalle del despacho
		//por cada bulto del detalle:
			// - Modifica la tabla bultos quitando los datos del despacho
			// - Modifica la tabla Servicios Detalles con el estado
			// - Modifica el estado de la tabla Servicios.
		// Cuando termina de recorrer todos los bultos del detalle, borra todos los detalles del despacho.
		// Borra cabecera del despacho
		// Borra el despacho del array.
		// cierra transaccion
		boolean retorno = false;
		
		String tipoABM = "B";
		OrdenCarga ordenCarga = new OrdenCarga();
		OrdenCargaDet ordenCargaDet = new OrdenCargaDet();
		OrdenCargaDetDAO ocDD = new OrdenCargaDetDAO();
		OrdenCargaDAO oCD = new OrdenCargaDAO();
		List<OrdenCargaDet>detalles = new ArrayList<OrdenCargaDet>();
		Bulto bulto = null;
		BultoDAO bD = new BultoDAO();
		int cantProcesados = 0;

		Boolean esId = false;
		
		Connection cnnTr = null;
		String idDespacho = req.getParameter("id");



			if (idDespacho.trim().length() > 30) {
				ordenCarga.setIdordencarga(idDespacho);
				ordenCarga = (OrdenCarga) oCD.CargarClase(ordenCarga, usuarioLogin);
				esId=true;
			} else if (!idDespacho.trim().isEmpty()) {
				ordenCarga.setCodigoordencarga(idDespacho);
				ordenCarga = oCD.CargarClasePorCodigo(ordenCarga, usuarioLogin);
			} else {
				log.error("Error al cargar la cabecera del despacho. ");
				return false;
			}





		try{
			cnnTr = Conex.getConnection(true);

			detalles=ocDD.ListarPorOrdenCarga(idDespacho, usuarioLogin);
			
			//Recorro el vector
			for(OrdenCargaDet det : detalles) {
				//Elmino de Bultos los datos del detalle de despacho
				
				bulto = new Bulto();
				bulto.setIdbultos(det.getIdBulto());
				bulto=(Bulto) bD.CargarClase(bulto, usuarioLogin);
				if(ServicioBulto.quitarBultoDeDespacho(bulto.getIdbultos(), cnnTr, usuarioLogin)) {
					
					cantProcesados ++;
					
					if(ServicioServicio.cambiarEstadoRecepcion(bulto.getIdservdet(), cnnTr, usuarioLogin, false)) {
						String idServ = det.getIdServicio();
						
						
						//Consultar el servicio si quedo con bultos remanentes., 
						//if(bD.contarPorServicioNoEntregado(idServ) > 0) {
							ServicioServicio.CambiarEnEjecucion(idServ, usuarioLogin, cnnTr);
							log.debug("Se actualizo el estado de ejecucion de la tabla servicios");
							
						//}
						log.debug("Se actualizo el estado de recepcion del detalle del servicio");
						
					}
					log.debug("Se actualizo el registro de bultos quitando los datos relacionados al despacho");
				}
				
				
			}


			if(detalles.size()==cantProcesados) {
				boolean borrarTodoDespacho = false;
				if(cantProcesados==0) {
					borrarTodoDespacho=true;
				}

				if (borrarDetalleDespacho(idDespacho, usuarioLogin, cnnTr)) {
					borrarTodoDespacho = true;
				}


				if(borrarTodoDespacho){
					if (borrarDespacho(ordenCarga, usuarioLogin, cnnTr)) {
						retorno = true;
					}
				}

			}



			if(retorno) {
				cnnTr.commit();
			}
				

		} catch (SQLException e) {
			try {
				cnnTr.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				log.error("No pudo volverse atras con la transaccion. Error Inesperado");
				
			}
			e.printStackTrace();
		}finally{
			Conex.close(cnnTr);
		}
		
		
		
		
		return retorno;
	}




	public static void recepcionarDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		String tipoABM = "R";
		OrdenCarga ordenCarga = new OrdenCarga();
		Ubicacion origen = new Ubicacion();
		Ubicacion destino = new Ubicacion();
		Movil camion = new Movil();
		Movil semi = new Movil();
		Chofer chofer = new Chofer();
		
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		UbicacionDAO uD = new UbicacionDAO();
		MovilesDAO mD = new MovilesDAO();
		ChoferDAO chD = new ChoferDAO();
		
		
		String idDespacho = req.getParameter("id");
		
		ordenCarga.setIdordencarga(idDespacho);
		
		try {
			ordenCarga=(OrdenCarga) ocD.CargarClase(ordenCarga, usuarioLogin);
			origen.setIdUbicacion(ordenCarga.getIdubicacionorigen());
			destino.setIdUbicacion(ordenCarga.getIdubicaciondestino());
			camion.setIdMovil(ordenCarga.getIdmovil());
			semi.setIdMovil(ordenCarga.getIdmovilsemi());
			chofer.setIdChoferes(ordenCarga.getIdchofer());
			
			origen=(Ubicacion) uD.CargarClase(origen, usuarioLogin);
			destino=(Ubicacion) uD.CargarClase(destino, usuarioLogin);
			camion=(Movil) mD.CargarClase(camion, usuarioLogin);
			semi=(Movil) mD.CargarClase(semi, usuarioLogin);
			chofer=(Chofer) chD.CargarClase(chofer, usuarioLogin);
			
			
			
		} catch (SQLException e) {
			log.error("Error al cargar la cabecera del despacho " + e.getMessage() + " " + e.getCause());
		}
		
		
		HttpSession session = req.getSession();
		//Aqui tengo que pasarle el numero nuevo y la fecha
			
			try {
				req.setAttribute("nuevoDespachoTipoABM", tipoABM);
				req.setAttribute("idDespacho", idDespacho);
				req.setAttribute("despacho", ordenCarga);
				req.setAttribute("origen", origen);
				req.setAttribute("destino", destino);
				req.setAttribute("camion", camion);
				req.setAttribute("semi", semi);
				req.setAttribute("chofer", chofer);
				req.setAttribute("idOrigen", origen.getIdUbicacion());
				req.setAttribute("idDestino",destino.getIdUbicacion());
				req.setAttribute("idCamion", camion.getIdMovil());
				req.setAttribute("idSemi", camion.getIdMovil());
				req.setAttribute("idChofer", chofer.getIdChofer());
				req.getRequestDispatcher("nuevodespacho.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
	}


	public static void editarDespachoEnEjecucion(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		String tipoABM = "E";
		
		OrdenCarga ordenCarga = new OrdenCarga();
		Ubicacion origen = new Ubicacion();
		Ubicacion destino = new Ubicacion();
		Movil camion = new Movil();
		Movil semi = new Movil();
		Chofer chofer = new Chofer();
		
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		UbicacionDAO uD = new UbicacionDAO();
		MovilesDAO mD = new MovilesDAO();
		ChoferDAO chD = new ChoferDAO();
		
		
		String idDespacho = req.getParameter("id");
		
		ordenCarga.setIdordencarga(idDespacho);
		
		try {
			ordenCarga=(OrdenCarga) ocD.CargarClase(ordenCarga, usuarioLogin);
			origen.setIdUbicacion(ordenCarga.getIdubicacionorigen());
			destino.setIdUbicacion(ordenCarga.getIdubicaciondestino());
			camion.setIdMovil(ordenCarga.getIdmovil());
			semi.setIdMovil(ordenCarga.getIdmovilsemi());
			chofer.setIdChoferes(ordenCarga.getIdchofer());
			
			origen=(Ubicacion) uD.CargarClase(origen, usuarioLogin);
			destino=(Ubicacion) uD.CargarClase(destino, usuarioLogin);
			camion=(Movil) mD.CargarClase(camion, usuarioLogin);
			semi=(Movil) mD.CargarClase(semi, usuarioLogin);
			chofer=(Chofer) chD.CargarClase(chofer, usuarioLogin);
			
			
			
		} catch (SQLException e) {
			log.error("Error al cargar la cabecera del despacho " + e.getMessage() + " " + e.getCause());
		}
		
		
		HttpSession session = req.getSession();
		//Aqui tengo que pasarle el numero nuevo y la fecha
			
			try {
				req.setAttribute("nuevoDespachoTipoABM", tipoABM);
				req.setAttribute("idDespacho", idDespacho);
				req.setAttribute("despacho", ordenCarga);
				req.setAttribute("origen", origen);
				req.setAttribute("destino", destino);
				req.setAttribute("camion", camion);
				req.setAttribute("semi", semi);
				req.setAttribute("chofer", chofer);
				req.setAttribute("idOrigen", origen.getIdUbicacion());
				req.setAttribute("idDestino",destino.getIdUbicacion());
				req.setAttribute("idCamion", camion.getIdMovil());
				req.setAttribute("idSemi", camion.getIdMovil());
				req.setAttribute("idChofer", chofer.getIdChofer());
				req.getRequestDispatcher("nuevodespacho.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
	}


	public static void entregarDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}


	public static OrdenCarga  cargarCabecera(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		String id = req.getParameter("id");
		OrdenCarga ordenCarga = new OrdenCarga();
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		
		ordenCarga.setIdordencarga(id);
		
		
		try {
			ordenCarga = (OrdenCarga) ocD.CargarClase(ordenCarga, usuarioLogin);
			
		} catch (SQLException e) {
			log.error("Error al generar la consulta de la cabecera del despacho" + e.getMessage() + " " + e.getCause());
			ordenCarga=null;
		}
		
		return ordenCarga;
		
	}


	public static List<BeanBultosDespacho> cargarBultosDespachados(HttpServletRequest req,
			HttpServletResponse resp, Usuario usuarioLogin) {
		
		List<BeanBultosDespacho>detalles = new ArrayList<BeanBultosDespacho>();
		String id = req.getParameter("id");
		
		BultoDAO bD = new BultoDAO();
		detalles=bD.ListarBultosDespachados(usuarioLogin, id);
		
		return detalles;
	}

	public static List<BeanBultosRecepcion> cargarBultosConRecepcion(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		List<BeanBultosRecepcion> detalles = new ArrayList<BeanBultosRecepcion>();
		String id = req.getParameter("id");
		
		BultoDAO bD = new BultoDAO();
		detalles = bD.ListarBultosConRecepcion(usuarioLogin,id);
		
		log.debug("Listado de bultos con recepcion a retornar " + detalles.toString());
		
		return detalles;
	}

	public static boolean recibirDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
		String[] bultosEntregados;
		String nroDespachoDet, idDespachoCabecera="";
		String idServicio, idServicioAnterior="";
		Bulto bulto = new Bulto();
		boolean retorno = true;
		
		
		boolean primeraPosicion=true;
		int i=0;
		int cant=0;
		Connection cnn = null;		
		
		bultosEntregados=(String[]) leerJsonParaRecibir( req, resp, usuarioLogin );
		
		try {
			//abro conexion transaccional
			cnn=Conex.getConnection(true);
			
			BultoDAO bD = new BultoDAO();
			OrdenCargaDetDAO ocdD = new OrdenCargaDetDAO(cnn);
			ServicioDAO sD = new ServicioDAO(cnn);
		
		
			for (String nroEntrega : bultosEntregados) {
				
				bulto.setIdbultos(nroEntrega);
				
					bulto=(Bulto) bD.CargarClase(bulto, usuarioLogin);
					nroDespachoDet = bulto.getIdordencargadet();
					idServicio = bulto.getIdservicio();
					//Se realiza la recepcion del bulto
					ocdD.SeRecepciono(nroDespachoDet, usuarioLogin, Colecciones.TIPO_ENTREGA_INDIVIDUAL);
					
					//Cuando estoy en la primera posicion del array
					if(primeraPosicion) {
						primeraPosicion=false;
						idDespachoCabecera = bulto.getIdordencarga();
						idServicioAnterior=idServicio;
						
					} else {
						
						//Si el servicio anterior es distinto al actual, 
						//quiere decir que cambio el idServicio en el bloque
						//de bultos en el array
						if(!idServicio.equals(idServicioAnterior)) {
						//Hago la consulta a cantidad de bultos sin entregar del idServicio
						//anterior
							cant = ocdD.contarSinRecepcionPorServicio(idServicioAnterior);
							if(cant==0) {
								sD.cambiarEstado(idServicioAnterior, "C");
							}
						}
					
						idServicioAnterior = idServicio;
					
					}
					//Si estoy en la ultima posicion
					if(i==bultosEntregados.length - 1) {
						cant = ocdD.contarSinRecepcionPorServicio(idServicio);
						if(cant==0) {
							sD.cambiarEstado(idServicio, "C");
						}
					}
					
					i++;
			}
			
			if(ocdD.contarSinRecepcionPorEnvio(idDespachoCabecera)==0) {
				//Se recepciono todo el pedido
				//Cambio estado orden de despacho cabecera
				cambiarEstado(idDespachoCabecera, Colecciones.ESTADO_DESPACHO_RECIBIDO, cnn, usuarioLogin);
			}
			cnn.commit();
			
		} catch (SQLException e) {
				retorno=false;
				log.error("Error al intentar recibir el despacho " + e.getMessage() + e.getCause());
				try {
					cnn.rollback();
				} catch (SQLException e1) {
					log.error("Error al intentar hacer el rollback en la funcion de recepcionar el despacho " + e.getMessage() + " " + e.getCause());
				}
		} finally {
			Conex.close(cnn);
		}
		
		return retorno;
		
	}

	

	private static Object leerJsonParaRecibir(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		Gson gson = new Gson();
		String jsonCampo = "";
		String[] nroBultosEntregados = null;
		
		try {
			BufferedReader brBuffer = new BufferedReader(new InputStreamReader(req.getInputStream()));
			if (brBuffer!=null) {
			
				jsonCampo = brBuffer.readLine();
				
				JsonArray jsonArray=gson.fromJson(jsonCampo, JsonArray.class);
			
				nroBultosEntregados = new String[jsonArray.size()];
				
				for(int i=0;i<jsonArray.size(); i++) {
					nroBultosEntregados[i] = jsonArray.get(i).getAsString();
				}
			}	
				
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return nroBultosEntregados;
	}


	public static BeanServicio traerServicioVinculado(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) throws SQLException {
		BeanServicio retorno = new BeanServicio();
		
		String idServicio = req.getParameter("idServ");
		retorno=ServicioServicio.cargarClase(idServicio, usuarioLogin);
		
		return retorno;
	}


	public static void mostrarListaOrdenesEnTransito(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		List<entities.OrdenCarga> ordenes = new ArrayList<entities.OrdenCarga>();
		
		ordenes = ocD.Listar(usuarioLogin, Colecciones.ESTADO_DESPACHO_CAMINO);
		
		HttpSession session = req.getSession();
		session.setAttribute("tipoLista", "E");
		
		try {
			Tools.JsonGenerator(resp, ordenes);
			req.getRequestDispatcher("despacho.jsp").forward(req,resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de Envios Pendientes " + e.getMessage() + " " + e.getCause());
		}
		
		
	}


	public static List<BeanBultosDespacho> cargarBultosDeDespacho(HttpServletRequest req, HttpServletResponse resp,
			 Usuario usuarioLogin) {
		
		List<BeanBultosDespacho>detalles = new ArrayList<BeanBultosDespacho>();
		String id = req.getParameter("id");
		
		
		BultoDAO bD = new BultoDAO();
		detalles=bD.ListarBultosParaEditar(usuarioLogin, id);
		
		return detalles;
	}


	public static void grabarModificacion(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
		
		try {
			editarEnTransito(req,resp,usuarioLogin);
		}catch(Exception e){
			log.error("Error al querer grabar la modificacion de los envios sin despachar");
			throw new Exception("Error al intentar graar el dao");
		}
		
		
		
	}


	public static void exportarDespacho(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
		OrdenCarga ordenCarga = new OrdenCarga();
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		Chofer chofer = new Chofer();
		ChoferDAO chD = new ChoferDAO();
		try {
			String idOrden = req.getParameter("id");
			ordenCarga.setIdordencarga(idOrden);		
			ordenCarga = (OrdenCarga) ocD.CargarClase(ordenCarga,usuarioLogin);
			
			chofer.setIdChoferes(ordenCarga.getIdchofer());
			chofer=(Chofer) chD.CargarClase(chofer, usuarioLogin);
			
			ExcelTools excelTools = new ExcelTools();
			excelTools.CrearCartaPorte(req, resp, ordenCarga, chofer, usuarioLogin);
			
		} catch (SQLException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}



	


	

	

	

}
