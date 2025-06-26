package servicios;

/**
 *  Carne cortada Cuchillo: 2
 *  Salteña: 3
 *  Hamburgusa y Chedar: 2
 *  Carne Picante: 3
 *  Salchicha y Chedar: 2
 *  Pollo y Chedar: 1
 *  Carne Dulce: 1
 *  Carbonara: 1
 *  Roquefort y Jamon: 1
 */


import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.bcel.generic.IF_ACMPEQ;
import org.apache.log4j.Logger;


import com.google.gson.*;

import colecciones.Colecciones;
import colecciones.Colecciones.ESTADO_SERVICIO;
import database.BultoDAO;
import database.ClienteDAO;
import database.Conex;
import database.ConfiguracionDAO;
import database.ListaPrecioDAO;
import database.ListaPrecioDetalleDAO;
import database.MovilesDAO;
import database.ServicioDAO;
import database.ServicioDetalleDAO;
import database.UbicacionDAO;
import database.UsuarioDAO;
import entities.*;
import entities.beans.BeanBultosServicio;
import entities.beans.BeanServicio;
import entities.beans.BeanServicioListaPendiente;
import tools.Tools;



public class ServicioServicio implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioServicio.class);

	
	public ServicioServicio() {
		
	}

	public static void mostrarListaServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
		ServicioDAO sD = new ServicioDAO();
		
		
		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuarioLogin);
		
		//req.setAttribute("listaServicio", cargarListaServicio(usuarioLogin, "P")) ;
		
		
		try {
			req.getRequestDispatcher("servicio.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de servicio " 
					+ e.getMessage() + " " + e.getCause());
		}
	}
	
	/**
	 * Este método procesa la creación de un nuevo servicio extrayendo y mapeo
	 * datos de la solicitud de carga útil JSON, construyendo el servicio y su asociación
	 * Detalles, y persistirlo en la base de datos.
	 *
	 * @param req El objeto de solicitud HTTP que contiene los datos del servicio en su carga útil
	 * @param resp el objeto de respuesta HTTP utilizado para enviar respuestas al cliente
	 * @param usuariologin El objeto de usuario que representa al usuario iniciado que realiza la operación
	 */
	@SuppressWarnings("null")
	public static void altaNuevoServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	    BeanServicio bServicio = new BeanServicio();
	    JsonObject jServicio = new JsonObject();
	    Servicio servicio = new Servicio();
	    Configuracion config = new Configuracion();
	    Cliente origen = new Cliente();
	    Cliente destino = new Cliente();
	    ClienteDAO cliD = new ClienteDAO();
	    Bulto bulto = null;
	    BultoDAO bD = null;
	    ServicioDetalleDAO sDetDAO = null;
	    Connection cnn = null;
	    
	    try {
	      //aca mirando lo que tiene el json reciber, veo que esta mal. tiene el ultimo 
	        jServicio = Tools.JsonReciber(req, resp);
	        JsonObject cabeceraServicio = jServicio.getAsJsonObject("servicio");
	        JsonArray detalleServicio = jServicio.getAsJsonArray("servicioDet");
	        
	        
	        log.info("=====JSON DE ALTA DE SERVICIO=====");
	        log.debug(cabeceraServicio.toString());
	       

	        cnn =  Conex.getConnection(true);

	      		if(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString().equals("n/a") ||
					cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).isJsonNull() || cabeceraServicio.get(
							Colecciones.servicio.IDCLIENTEREMITE).getAsString().equals("")
				 ){

					  log.info("Cargando datos del origen cuando el origen es manual");

					  origen.setNombre(cabeceraServicio.get(Colecciones.servicio.NOMBRECLIENTEREMITE).getAsString());
					  origen.setApellido(cabeceraServicio.get(Colecciones.servicio.APELLIDOCLIENTEREMITE).getAsString());
					  origen.setTelefono(cabeceraServicio.get(Colecciones.servicio.TELEFONOCLIENTEREMITE).getAsString());
					  origen.setCalle(""); origen.setNumero(""); origen.setPiso(""); origen.setDto("");
					  origen.setCodPost(""); origen.setLocalidad(""); origen.setProvincia(""); origen.setPais("");
					  origen.setTipoDoc(""); origen.setDocumento(""); origen.setEmail(""); origen.setBarrio("");

					  origen.setUsuario(usuarioLogin);

					  log.debug(origen.toString());
				}else{

					 log.info("Cargando datos del origen cuando el origen es de Base de Datos");
					origen.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString());

					origen=(Cliente) cliD.CargarClase(origen, usuarioLogin);

					log.debug(origen.toString());

				}

				servicio.setOrigen(origen);
				log.info("Cargando datos del destino");
				destino.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEDESTINO).getAsString());
	       
	        	destino=(Cliente) cliD.CargarClase(destino, usuarioLogin);

				log.debug(destino.toString());

				servicio.setDestino(destino);
		        //..
				log.info("Cargando datos restantes de la cabecera del servicio");
				servicio.setSeFracciona(cabeceraServicio.get(Colecciones.servicio.SEFRACCIONA).getAsBoolean());
				servicio.setEsMudanza(cabeceraServicio.get(Colecciones.servicio.ES_MUDANZA).getAsBoolean());
		        servicio.setEstadoDespacho(cabeceraServicio.get(Colecciones.servicio.ESTADODESPACHO).getAsString());
				servicio.setEstadoCobro(cabeceraServicio.get(Colecciones.servicio.ESTADOCOBRO).getAsString());
		        servicio.setNota(cabeceraServicio.get(Colecciones.servicio.NOTA).getAsString());
		        
		        servicio.setUser(usuarioLogin);
		        servicio.setEmpresa(usuarioLogin.getEmpresa());
		        servicio.setAlicDescuento(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_DESCUENTO).getAsDouble());
		        servicio.setMontoDescuento(cabeceraServicio.get(Colecciones.servicio.MONTO_DESCUENTO).getAsDouble());
		        servicio.setAlicSeguro(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_SEGURO).getAsDouble());
		        servicio.setMontoSeguro(cabeceraServicio.get(Colecciones.servicio.MONTO_SEGURO).getAsDouble());
		        servicio.setAlicIva(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_IVA).getAsDouble());
		        servicio.setMontoIva(cabeceraServicio.get(Colecciones.servicio.MONTO_IVA).getAsDouble());
		        servicio.setMontoServicio(cabeceraServicio.get(Colecciones.servicio.MONTO_SERVICIO).getAsDouble());
		        servicio.setCantidadBultos(cabeceraServicio.get(Colecciones.servicio.CANTIDAD_BULTOS).getAsInt());
		        servicio.setMontoTotal(cabeceraServicio.get(Colecciones.servicio.MONTO_TOTAL).getAsDouble());
		        servicio.setCodigoRecorrido(cabeceraServicio.get(Colecciones.servicio.CODIGO_RECORRIDO).getAsString());
	        
		        
		        String codUbi = servicio.getCodigoRecorrido();
		        String auxCod[] = codUbi.split("-");
		        
		        
		        //Pedir numero de servicio
		        
		        String nuevoNroServicio = ServicioConfiguracion.nuevoNumeroServicio(usuarioLogin.getEmpresa(), auxCod[0] );
		        servicio.setNroservicio(nuevoNroServicio);
				log.info("Pidiendo nuevo nro de servicio");
		        log.debug("numero de Servicio: " + nuevoNroServicio );
		        
		        //abrir transaccion
	       
	        	
	        	ServicioDAO sDAO= new ServicioDAO(cnn);
	        	
				//guardar los datos de cabecera
				
	        	
	        	 servicio = (Servicio) sDAO.AgregarDatos(servicio, usuarioLogin);

	        	    // Obtener el ID de la cabecera del servicio
	        	    String idCabeceraServicio = servicio.getIdServicio();
	        	    Integer AuxLinea = 0;
					log.info("Comienza la Iteracion por el Json del detalle del servicio");
	        	    for (JsonElement detalleElement : detalleServicio) {
	        	        JsonObject detalleObj = detalleElement.getAsJsonObject();


	        	        log.debug("Linea de detalle a procesar: " + detalleObj.toString());

						AuxLinea++;
	        	        ServicioDet detalle = new ServicioDet();
		        	    //String idServDet = detalle.getIdServDet();

	        	        // Asignar valores al objeto Detalle
	        	        detalle.setIdServicio(idCabeceraServicio);
	        	        detalle.setLineaDetalle((String.valueOf(AuxLinea)));
	        	        detalle.setCantidad(detalleObj.get(Colecciones.servicioDet.CANTIDAD).getAsDouble());
	        	        detalle.setReferencia(detalleObj.get(Colecciones.servicioDet.REFERENCIA).getAsString());
	        	        detalle.setDescripcionenvio(detalleObj.get(Colecciones.servicioDet.DESCRIPCIONENVIO).getAsString());
	        	        detalle.setValorDeclarado(detalleObj.get(Colecciones.servicioDet.VALORDECLARADO).getAsDouble());
	        	        detalle.setPeso(detalleObj.get(Colecciones.servicioDet.PESO).getAsDouble());
	        	        detalle.setLargo(detalleObj.get(Colecciones.servicioDet.LARGO).getAsDouble());
	        	        detalle.setAncho(detalleObj.get(Colecciones.servicioDet.ANCHO).getAsDouble());
	        	        detalle.setAlto(detalleObj.get(Colecciones.servicioDet.ALTO).getAsDouble());
	        	        detalle.setVolumen(detalleObj.get(Colecciones.servicioDet.VOLUMEN).getAsDouble());
	        	        detalle.setIdListaPrecio(detalleObj.get(Colecciones.servicioDet.IDLISTAPRECIO).getAsString());
	        	        detalle.setPrecioEnvio(detalleObj.get(Colecciones.servicioDet.PRECIOENVIO).getAsDouble());
	        	        detalle.setPorcentajeSeguro(detalleObj.get(Colecciones.servicioDet.PORCENTAJESEGURO).getAsDouble());
	        	        detalle.setMontoSeguro(detalleObj.get(Colecciones.servicioDet.MONTOSEGURO).getAsDouble());
	        	        detalle.setPorcentajeDto(detalleObj.get(Colecciones.servicioDet.PORCENTAJEDTO).getAsDouble());
	        	        detalle.setMontoDescuento(detalleObj.get(Colecciones.servicioDet.MONTODESCUENTO).getAsDouble());
	        	        detalle.setMontoTotal(detalleObj.get(Colecciones.servicioDet.MONTOTOTAL).getAsDouble());
	        	        detalle.setSeDespacho(detalleObj.get(Colecciones.servicioDet.SEDESPACHO).getAsBoolean());
	        	        detalle.setSeCobro(detalleObj.get(Colecciones.servicioDet.SECOBRO).getAsBoolean());
	        	        detalle.setEmpresa(servicio.getEmpresa());
	        	        detalle.setIdListaPeso(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_PESO).getAsString());
	        	        detalle.setIdListaVol(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN).getAsString());
	        	        detalle.setIdListaValor(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR).getAsString());
	        	        detalle.setPrecioPeso(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_PESO).getAsDouble());
	        	        detalle.setPrecioVol(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_VOLUMEN).getAsDouble());
	        	        detalle.setPrecioValor(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_VALOR).getAsDouble());
	        	        detalle.setCantbultos(detalleObj.get(Colecciones.servicioDet.CANTIDAD_BULTOS).getAsInt());
	        	        detalle.setMontoiva(detalleObj.get(Colecciones.servicioDet.MONTOIVA).getAsDouble());
	        	        detalle.setPorcentajeiva(detalleObj.get(Colecciones.servicioDet.PORCENTAJEIVA).getAsDouble());
	        	        detalle.setPreciomanual(detalleObj.get(Colecciones.servicioDet.MONTOMANUAL).getAsDouble());
	        	        detalle.setEsFragil(Integer.parseInt(detalleObj.get(Colecciones.servicioDet.ES_FRAGIL).getAsString()));
	        	        detalle.setMontoCadete((detalleObj.get(Colecciones.servicioDet.MONTO_CADETERIA).getAsDouble()));
	        	        
	        	        detalle.setTipocadete((detalleObj.get(Colecciones.servicioDet.TIPO_CADETERIA).getAsString()));
	   
	        	        detalle.setPrecioFormula(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_FORMULA).getAsDouble());
	        	        detalle.setIdListaFormula(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_FORMULA).getAsString());
	        	        
	        	        detalle.setIdClienteRemite(detalleObj.get(Colecciones.servicioDet.ID_ORIGEN).getAsString());
	        	        detalle.setNombreClienteRemite(detalleObj.get(Colecciones.servicioDet.ORIGEN).getAsString());
	        	        detalle.setIdGrupo(detalleObj.get(Colecciones.servicioDet.ID_GRUPO).getAsString());
	        	        detalle.setPrincipalengrupo(detalleObj.get(Colecciones.servicioDet.ES_PRINCIPAL).getAsBoolean());
	        	        detalle.setMontoembalaje(detalleObj.get(Colecciones.servicioDet.MONTOEMBALAJE).getAsDouble());
	        	        detalle.setNroComprobante(detalleObj.get(Colecciones.servicioDet.NRO_COMPROBANTE).getAsString());
						detalle.setMontoPorBulto(detalleObj.get(Colecciones.servicioDet.MONTO_POR_BULTO).getAsInt());
	        	        sDetDAO = new ServicioDetalleDAO(cnn);
	        	        
	        	        
	        	        // Agregar el detalle a la base de datos
	        	        //puse un punto aca, dirrctamente agarro el ultimo detalle. 
	        	        detalle = (ServicioDet) sDetDAO.AgregarDatos(detalle, usuarioLogin);
	        	        
	        	        
	        	        //esto se ejecuta unicamente con los registros que no son principales
	        	        // o sea no son cabecera de grupo.
	        	        if(!detalle.getPrincipalengrupo()) {
	        	        
		        	        for (int i = 1; i <= detalle.getCantbultos(); i++) {
		        	        	
		        	            bulto=new Bulto();
		        	            bD=new BultoDAO(cnn);
		        	            bulto.setIdempresa(usuarioLogin.getEmpresa().getIdEmpresa());
		        	            bulto.setIdservdet(detalle.getIdServDet());
		        	            bulto.setIdservicio(servicio.getIdServicio());
		        	            bulto.setIdubicacion(usuarioLogin.getUbicacion().getIdUbicacion());
		        	            bulto.setEstadodespacho(Colecciones.ESTADO_DESPACHO_PENDIENTE);

		        	        	String numeroBulto = servicio.getNroservicio() + "-"+ detalle.getLineaDetalle() +"-" + i;
		        	        	bulto.setIdbultos(numeroBulto);
		        	            
		        	        	bD.AgregarDatos(bulto, usuarioLogin);
		        	        	
		        	        	log.info(i + " bulto ");
								log.trace("bulto: " + bulto.toString());
		        	            
		        	        }
		        	        
	        	        }
	        	    }

	        	    // Cerrar transacción
	        	    cnn.commit();
	        	    log.info("Transaccion de ALTA DE SERVICIO realizada con éxito");				
				
		
	        
	        
	
	    } catch(SQLException e) { 
	    	log.error("Error al generar el servicio " + e.getMessage() + " " + e.getCause());
		    try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("Error al hacer rollback de una transaccion" );
			}
	        
	    } catch (IOException e) {
	        log.error("Error de transaccion en el alta de servicio: " + e.getMessage() + " " + e.getCause());
	        try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("Error al hacer rollback de una transaccion" );
				
			}
	        
	    } catch(Exception e) {
	    	log.error("Error desconocido al generar el alta del servicio: " + e.getMessage() + " - " + e.getCause());
	    	try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("Error al hacer rollback de una transaccion" );
				
			}
	    }finally {
	    	Conex.close(cnn);
	    }
	    
	}
	
	
	
	/**
	 * Funcion que guarda los datos modificados del servicio
	 * @param req request del servlet
	 * @param resp response del servlet
	 * @param usuarioLogin usuario que esta conectado a la base de datos
	 * @throws Exception
	 * @throws SQLException
	 */
	@SuppressWarnings("null")
	public static void edicionServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
	    BeanServicio bServicio = new BeanServicio();
	    JsonObject jServicio = new JsonObject();
	    Servicio servicio = new Servicio();
	    Servicio servicioAnterior = new Servicio();
	    ServicioDet detalleAnterior = null;
	    ServicioDet detalle = null;
	    Configuracion config = new Configuracion();
	    Cliente origen = new Cliente();
	    Cliente destino = new Cliente();
	    Cliente origenAnterior = new Cliente();
	    Cliente destinoAnterior=new Cliente();
	    ClienteDAO cliD = new ClienteDAO();
	    Bulto bulto = null;
	    BultoDAO bD = null;
	    ServicioDAO sDAO = null;
	    ServicioDetalleDAO sDetDAO = null;
	    Connection cnn = null;
	    String idServDetAux = "";
	    Boolean auxExisteEnBase = false, auxEsEditable = false;
	    
	    
	    
	    // traducir todos los json recibidos
	    
	    try {
	    	
	        jServicio = Tools.JsonReciber(req, resp);
	        JsonObject cabeceraServicio = jServicio.getAsJsonObject("servicio");
	        JsonArray detalleServicio = jServicio.getAsJsonArray("servicioDet");
	        JsonArray bultos = jServicio.getAsJsonArray("bultos");
	        log.debug(bultos.toString());       
	        log.debug(cabeceraServicio.toString());
	        log.debug(detalleServicio.toString());
	        
	        // Abrir la conexion transaccionalmente.
	        cnn =  Conex.getConnection(true);
		    
		    // Comparar las cabeceras del servicio, si se modifico grabo la nueva.
	        
	        sDAO = new ServicioDAO(cnn);

	        bD = new BultoDAO(cnn);
	        
	        //Cargo el id de Servicio 
	        servicio.setIdServicio(cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
	        servicioAnterior.setIdServicio(servicio.getIdServicio());
	        //Carga el objeto servicio que esta grabado en el database

	        servicioAnterior=(Servicio) sDAO.CargarClase(servicioAnterior, usuarioLogin);
			log.debug("Servicio guardado: " + servicioAnterior.toString());


			if(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString()!=null
					&& !cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString().equals("")) {
				origen.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString());
				origen=(Cliente) cliD.CargarClase(origen, usuarioLogin);

			}else{
				origen.setIdCliente("");
				origen.setNombre(cabeceraServicio.get(Colecciones.servicio.NOMBRECLIENTEREMITE).getAsString());
				origen.setApellido(cabeceraServicio.get(Colecciones.servicio.APELLIDOCLIENTEREMITE).getAsString());
				origen.setTelefono(cabeceraServicio.get(Colecciones.servicio.TELEFONOCLIENTEREMITE).getAsString());
				origen.setCalle(""); origen.setNumero(""); origen.setPiso(""); origen.setDto("");
				origen.setCodPost(""); origen.setLocalidad(""); origen.setProvincia(""); origen.setPais("");
				origen.setTipoDoc(""); origen.setDocumento(""); origen.setEmail(""); origen.setBarrio("");
			}
			servicio.setOrigen(origen);

			destino.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEDESTINO).getAsString());
	        destino=(Cliente) cliD.CargarClase(destino, usuarioLogin);
			servicio.setDestino(destino);
			
			//Cargo el resto de los datos de la cabecera
			servicio.setNroservicio(cabeceraServicio.get(Colecciones.servicio.NROSERVICIO).getAsString());
			servicio.setSeFracciona(cabeceraServicio.get(Colecciones.servicio.SEFRACCIONA).getAsBoolean());
			servicio.setEsMudanza(cabeceraServicio.get(Colecciones.servicio.ES_MUDANZA).getAsBoolean());
	        servicio.setEstadoDespacho(cabeceraServicio.get(Colecciones.servicio.ESTADODESPACHO).getAsString());
			servicio.setEstadoCobro(cabeceraServicio.get(Colecciones.servicio.ESTADOCOBRO).getAsString());
	        servicio.setNota(cabeceraServicio.get(Colecciones.servicio.NOTA).getAsString());
	        servicio.setEmpresa(usuarioLogin.getEmpresa());
	        servicio.setUser(usuarioLogin);		        
	        servicio.setAlicDescuento(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_DESCUENTO).getAsDouble());
	        servicio.setMontoDescuento(cabeceraServicio.get(Colecciones.servicio.MONTO_DESCUENTO).getAsDouble());
	        servicio.setAlicIva(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_IVA).getAsDouble());
	        servicio.setMontoIva(cabeceraServicio.get(Colecciones.servicio.MONTO_IVA).getAsDouble());
	        servicio.setAlicSeguro(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_SEGURO).getAsDouble());
	        servicio.setMontoSeguro(cabeceraServicio.get(Colecciones.servicio.MONTO_SEGURO).getAsDouble());		       
	        servicio.setMontoServicio(cabeceraServicio.get(Colecciones.servicio.MONTO_SERVICIO).getAsDouble());
	        servicio.setCantidadBultos(cabeceraServicio.get(Colecciones.servicio.CANTIDAD_BULTOS).getAsInt()); 
	        servicio.setMontoTotal(cabeceraServicio.get(Colecciones.servicio.MONTO_TOTAL).getAsDouble());
	        servicio.setCodigoRecorrido(cabeceraServicio.get(Colecciones.servicio.CODIGO_RECORRIDO).getAsString());
	        servicio.setIdServicio(cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
			
	        //Si hubo cambio en la cabecera del servicio, guardo la nueva cabecera
	        if(!servicio.equals(servicioAnterior)) {
	        	sDAO.ModificarDatos(servicio, usuarioLogin);
	        }
		        
	        // Cargar un array auxiliar con los idServDet de la base de datos. (hacerlo)
	        List<auxIdServDet> detAux = new ArrayList<auxIdServDet>();
	        
	        sDetDAO = new ServicioDetalleDAO(cnn);
	        detAux= sDetDAO.ListarUnicamenteIdServDet(req,resp,usuarioLogin,servicio.getIdServicio());
	        
	        
	        Integer auxLinea = 0;
		    // Comienzo a recorrer el array recibido del detalle del servicio uno a uno
	        for (JsonElement detalleElement : detalleServicio) {
	        	JsonObject detalleObj = detalleElement.getAsJsonObject();
	        
	        
		    // valido idservdet del array recibido contra array auxiliar, si existe marcamos en el arrayAuxiliar (hacerlo)
	        	String idServDeJson = detalleObj.get("idServDet").getAsString();
	        	
	        	for (auxIdServDet aux : detAux) {
	        		detalleAnterior = new ServicioDet();
					if(aux.getIdServDet().equals(idServDeJson)) {
						aux.setExisteEnBase(true);
						auxExisteEnBase = true;
						 // validamos que el detalle sea modificable, si no es modificable pasamos al proximo (hacerlo)
			        	
						auxEsEditable = sDetDAO.EsEditableElDetalleDelServicio(req, resp, idServDeJson, usuarioLogin);
						//Este paso se ignora si el registro es una cabecera de grupo
						if(!detalleObj.get(Colecciones.servicioDet.ES_PRINCIPAL).getAsBoolean()) {
							if(auxEsEditable) {
				        		 // Cargamos clase del detalle de base de datos. (hacerlo)
				        		detalleAnterior.setIdServDet(idServDeJson);
				        		detalleAnterior = (ServicioDet) sDetDAO.CargarClase(detalleAnterior, usuarioLogin);
				        		auxLinea = Integer.parseInt(detalleAnterior.getLineaDetalle());
							}
				        	break;

						} else {
							detalleAnterior.setIdServDet(idServDeJson);
			        		detalleAnterior = (ServicioDet) sDetDAO.CargarClase(detalleAnterior, usuarioLogin);
			        		auxLinea = Integer.parseInt(detalleAnterior.getLineaDetalle());
			        		break;
						}
			        }
				}
	        	
		   

	        	//Carga de clase con datos de pantalla
	        	 
		        detalle = new ServicioDet();
		        
		        //preguntar si es principal y dar de alta segun corresponda.
		        cargarClaseConDatosPantalla(detalle, detalleObj, servicio);
		        
		        detalle.setLineaDetalle((String.valueOf(auxLinea)));
		        detalle.setIdServDet(idServDeJson);  
    	        
    	        
    	        
	        	
		    // Comparamos objetos y si son distintos modificamos con clase de pantalla.
    	        log.debug("detalleAnterior: " + detalleAnterior.toString());
    	        log.debug("----detalle----: " + detalle.toString());
    	        
    	        if(!detalleAnterior.equals(detalle)) {
    	        	//Si el idServDet del detalle anterior esta nulo quiere decir que no existe detalle anterior
    	        	//por lo tanto es un detalle nuevo de servicio
    	        	if(detalleAnterior.getIdServDet()==null) {
    	        		//Se agrega el detalle
    	        		detalle=(ServicioDet) sDetDAO.AgregarDatos(detalle, usuarioLogin);
    	        		//Si el detalle no es una cabecera de grupo se agregan los bultos correspondientes.
    	        		if (!detalleObj.get("principalengrupo").getAsBoolean()) {
							log.debug("Agregando los bultos del detalle del servicio: " + detalle.toString());
    	        	        AgregarBulto(cnn, usuarioLogin, bultos,detalle.getIdServDet(), idServDeJson);
    	        	    } else {
    	        	        log.debug("El detalle es principal en grupo, no se agregan bultos para idServDet: " + detalle.getIdServDet());
    	        	    }
    	        		 
    	        	}else {
    	        		
    	        		  	        		
    	        		
    	        		//Cuando es una modificacion y todos los bultos del detalle del servicio estan en estado Pendiente
    	        		//puedo preguntar si se modifico la cantidad de bultos y eliminar y generarlos de nuevo.
    	        		//Pero si los bultos estan en estado Despachandose, ya no se puede tocar la cantidad de bultos, solamente se puede
    	        		//Tocar los precios, por tal motivo deberia actualizar solamente el servdet.
    	        		//Ahora si yo tengo bultos de ese detalle en estado En Camino o Realizado ya no puedo modificar nada.
    	    	        log.info("Validando cantidad de bultos por estado para realizar la modificacion del detalle del servicio");
						log.debug("Bultos Pendientes: " + detalleObj.get("campoP").getAsInt());
						log.debug("Bultos Despachandose: " + detalleObj.get("campoD").getAsInt());
						log.debug("Bultos En Camino: " + detalleObj.get("campoC").getAsInt());
						log.debug("Bultos Realizado: " + detalleObj.get("campoR").getAsInt());
    	    	        if(detalleObj.get("campoD").getAsInt()==0 && detalleObj.get("campoC").getAsInt()==0 && detalleObj.get("campoR").getAsInt()==0 ) {
    	    	        	sDetDAO.ModificarDatos(detalle, usuarioLogin);
    	    	        	if(detalleAnterior.getCantbultos() != detalle.getCantbultos()) {
    	    	        		
    	    	        		bD.BorrarBultosPorIdServDet(idServDeJson, usuarioLogin);
    	     	    	        if (!detalleObj.get("principalengrupo").getAsBoolean()) {
    	     	    	            AgregarBulto(cnn, usuarioLogin, bultos,detalle.getIdServDet());
    	     	    	        } else {
    	     	    	            log.debug("El detalle es principal en grupo, no se agregan bultos para idServDet: " + detalle.getIdServDet());
    	     	    	        } 
    	    	        	}
    	    	       
    	    	        } else {
    	    	        	if(detalleObj.get("campoD").getAsInt()> 0 && detalleObj.get("campoC").getAsInt()==0 && detalleObj.get("campoR").getAsInt()==0 ) {
    	    	        		sDetDAO.ModificarDatos(detalle, usuarioLogin);
    	    	        	}
    	    	        }
    	    	        
    	        	}
    	        	
    	        }
		    
		    // cuando finalizo de recorrer todo el array de servdet
	        }
		    // elimino los servdet del array auxiliar que no estan marcados, ya que serian los servdet borrados. (hacerlo)
		    log.info("Eliminando los servdet del array auxiliar que no estan marcados.");
	        for (auxIdServDet aux : detAux) {
	        	ServicioDet aBorrar = new ServicioDet();
	        	if(!aux.isExisteEnBase()) {
	        		aBorrar.setIdServDet(aux.getIdServDet());
					log.debug("IdServDet a borrar: " + aBorrar.getIdServDet());
	        		if(sDetDAO.BorrarDatos(aBorrar, usuarioLogin)) {
	        			bD.BorrarBultosPorIdServDet(aux.getIdServDet(), usuarioLogin);
	        		}
	        	}
	        }
	        
		    // doy de alta el array de bultos. 
	       
	        log.info("Modificacion realizada con exito");
	        cnn.commit();
	    
	 } catch(Exception e) { 
	    	log.error("Error al modificar el servicio " + e.getMessage() + " " + e.getCause());
		    try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("Error al hacer rollback de una transaccion" );
				
			}
	    
	    }finally {
	    	Conex.close(cnn);
	    }
	    
    
	}
	
	
	private static void cargarClaseConDatosPantalla(ServicioDet detalle, JsonObject detalleObj, Servicio servicio) {
		detalle.setIdServicio(servicio.getIdServicio());    	
    	detalle.setCantidad(detalleObj.get(Colecciones.servicioDet.CANTIDAD).getAsDouble());
        detalle.setReferencia(detalleObj.get(Colecciones.servicioDet.REFERENCIA).getAsString());
        detalle.setDescripcionenvio(detalleObj.get(Colecciones.servicioDet.DESCRIPCIONENVIO).getAsString());
        detalle.setValorDeclarado(detalleObj.get(Colecciones.servicioDet.VALORDECLARADO).getAsDouble());
        detalle.setPeso(detalleObj.get(Colecciones.servicioDet.PESO).getAsDouble());
        detalle.setLargo(detalleObj.get(Colecciones.servicioDet.LARGO).getAsDouble());
        detalle.setAncho(detalleObj.get(Colecciones.servicioDet.ANCHO).getAsDouble());
        detalle.setAlto(detalleObj.get(Colecciones.servicioDet.ALTO).getAsDouble());
        detalle.setVolumen(detalleObj.get(Colecciones.servicioDet.VOLUMEN).getAsDouble());
        detalle.setIdListaPrecio(detalleObj.get(Colecciones.servicioDet.IDLISTAPRECIO).getAsString());
        detalle.setPrecioEnvio(detalleObj.get(Colecciones.servicioDet.PRECIOENVIO).getAsDouble());
        detalle.setPorcentajeSeguro(detalleObj.get(Colecciones.servicioDet.PORCENTAJESEGURO).getAsDouble());
        detalle.setMontoSeguro(detalleObj.get(Colecciones.servicioDet.MONTOSEGURO).getAsDouble());
        detalle.setPorcentajeDto(detalleObj.get(Colecciones.servicioDet.PORCENTAJEDTO).getAsDouble());
        detalle.setMontoDescuento(detalleObj.get(Colecciones.servicioDet.MONTODESCUENTO).getAsDouble());
        detalle.setMontoTotal(detalleObj.get(Colecciones.servicioDet.MONTOTOTAL).getAsDouble());
        detalle.setSeDespacho(detalleObj.get(Colecciones.servicioDet.SEDESPACHO).getAsBoolean());
        detalle.setSeCobro(detalleObj.get(Colecciones.servicioDet.SECOBRO).getAsBoolean());
        detalle.setEmpresa(servicio.getEmpresa());
        detalle.setIdListaPeso(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_PESO).getAsString());
        detalle.setIdListaVol(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN).getAsString());
        detalle.setIdListaValor(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR).getAsString());
        detalle.setPrecioPeso(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_PESO).getAsDouble());
        detalle.setPrecioVol(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_VOLUMEN).getAsDouble());
        detalle.setPrecioValor(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_VALOR).getAsDouble());
        detalle.setCantbultos(detalleObj.get(Colecciones.servicioDet.CANTIDAD_BULTOS).getAsInt());
        detalle.setMontoiva(detalleObj.get(Colecciones.servicioDet.MONTOIVA).getAsDouble());
        detalle.setPorcentajeiva(detalleObj.get(Colecciones.servicioDet.PORCENTAJEIVA).getAsDouble());
        detalle.setPreciomanual(detalleObj.get(Colecciones.servicioDet.MONTOMANUAL).getAsDouble());
        detalle.setEsFragil(detalleObj.get(Colecciones.servicioDet.ES_FRAGIL).getAsInt());
        detalle.setMontoCadete((detalleObj.get(Colecciones.servicioDet.MONTO_CADETERIA).getAsDouble()));
        detalle.setTipocadete((detalleObj.get(Colecciones.servicioDet.TIPO_CADETERIA).getAsString()));
        detalle.setPrecioFormula(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_FORMULA).getAsDouble());
        detalle.setIdListaFormula(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_FORMULA).getAsString());    	      
        detalle.setIdClienteRemite(detalleObj.get(Colecciones.servicioDet.ID_ORIGEN).getAsString());
        detalle.setNombreClienteRemite(detalleObj.get(Colecciones.servicioDet.ORIGEN).getAsString());
        detalle.setIdGrupo(detalleObj.get(Colecciones.servicioDet.ID_GRUPO).getAsString());
        detalle.setPrincipalengrupo(detalleObj.get(Colecciones.servicioDet.ES_PRINCIPAL).getAsBoolean());
        detalle.setMontoembalaje(detalleObj.get(Colecciones.servicioDet.MONTOEMBALAJE).getAsDouble());
        detalle.setNroComprobante(detalleObj.get(Colecciones.servicioDet.NRO_COMPROBANTE).getAsString());
		detalle.setMontoPorBulto(detalleObj.get(Colecciones.servicioDet.MONTO_POR_BULTO).getAsInt());
	}

	private static void AgregarBulto (Connection cnn, Usuario usuarioLogin, JsonArray Bultos, String...param) throws SQLException {
		BultoDAO bD = new BultoDAO(cnn);
		
		String idServDet = "";
		String idServDetAux = "";
		
		for (int i = 0; i < param.length; i++) {
			switch(i) {
			case 0:
				idServDet = param[i];
				break;
			case 1:
				idServDetAux=param[i];
				break;
			}
		}
		

		for (JsonElement detalleElementBultos : Bultos) {
			 JsonObject detalleBultos = detalleElementBultos.getAsJsonObject();
			 	log.debug(idServDet);
			 	log.debug("id ServDet: " + detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString());
			 if(detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString().equals(idServDet)) {
				 
				 Bulto bultoAGuardar = new Bulto();
				 bultoAGuardar.setIdbultos(detalleBultos.get(Colecciones.bultos.ID).getAsString());
				 bultoAGuardar.setIdempresa(usuarioLogin.getEmpresa().getIdEmpresa());
 	             bultoAGuardar.setIdservdet(idServDet);
 	             bultoAGuardar.setIdservicio(detalleBultos.get(Colecciones.bultos.ID_SERVICIO).getAsString());
 	             bultoAGuardar.setIdubicacion(usuarioLogin.getUbicacion().getIdUbicacion());
 	         	 bultoAGuardar.setEstadodespacho("P");
 	             bultoAGuardar.setIdordencarga("");
 	             bultoAGuardar.setIdordencargadet("");
 	             bultoAGuardar.setNrocomprobante("");
 	        	 bD.AgregarDatos(bultoAGuardar, usuarioLogin);
			 } else {
				 if(detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString().equals(idServDetAux)) {
					 Bulto bultoAGuardar = new Bulto();
					 
					 bultoAGuardar.setIdbultos(detalleBultos.get(Colecciones.bultos.ID).getAsString());
					 bultoAGuardar.setIdempresa(usuarioLogin.getEmpresa().getIdEmpresa());
	 	             bultoAGuardar.setIdservdet(idServDet);
	 	             bultoAGuardar.setIdservicio(detalleBultos.get(Colecciones.bultos.ID_SERVICIO).getAsString());
	 	             bultoAGuardar.setIdubicacion(usuarioLogin.getUbicacion().getIdUbicacion());
	 	         	 bultoAGuardar.setEstadodespacho("P");
	 	             bultoAGuardar.setIdordencarga("");
	 	             bultoAGuardar.setIdordencargadet("");
	 	             bultoAGuardar.setNrocomprobante("");
	 	        	 bD.AgregarDatos(bultoAGuardar, usuarioLogin);
				 }
			 }
		}
	}
	
	//funcion que me da chat gpt
	
//	public static void altaNuevoServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws SQLException {
//	    BeanServicio bServicio = new BeanServicio();
//	    Servicio servicio = new Servicio();
//	    Configuracion config = new Configuracion();
//	    Cliente origen = new Cliente();
//	    Cliente destino = new Cliente();
//	    ClienteDAO cliD = new ClienteDAO();
//	    
//	    try {
//	      
//	        bServicio = Tools.JsonReciber(req, BeanServicio.class);
//	        
//	        log.debug(bServicio.toString());
//	        
//	        // Pedir número de servicio
//	        String numeroServicio = ServicioConfiguracion.nuevoNumeroServicio(usuarioLogin);
//	        
//	        // Armar los datos de servicio cabecera
//	        origen.setIdCliente(bServicio.getIdclienteremite());
//	        try {
//	            origen = (Cliente) cliD.CargarClase(origen, usuarioLogin);
//	        } catch (SQLException e) {
//	            destino.setNombre("N/D");
//	            log.error("Error al cargar los datos del remitente: " + e.getMessage() + " " + e.getCause());
//	        }
//	        servicio.setOrigen(origen);
//	        
//	        destino.setIdCliente(bServicio.getIdclienteremite());
//	        try {
//	            destino = (Cliente) cliD.CargarClase(origen, usuarioLogin);
//	        } catch (SQLException e) {
//	            origen.setNombre("N/D");
//	            log.error("Error al cargar los datos del remitente: " + e.getMessage() + " " + e.getCause());
//	        }
//	        servicio.setDestino(destino);
//	        
//	        servicio.setNroservicio(numeroServicio);
//	        servicio.setMontoTotal(bServicio.getMontoTotal());
//	        servicio.setAlicSeguro(bServicio.getAlicSeguro());
//	        servicio.setMontoSeguro(bServicio.getMontoSeguro());
//	        servicio.setAlicIva(bServicio.getAlicIva());
//	        servicio.setMontoIva(bServicio.getMontoIva());
//	        servicio.setAlicDescuento(bServicio.getAlicDescuento());
//	        servicio.setMontoDescuento(bServicio.getMontoDescuento());
//	        
//	        // Armar los datos de servicio detalle
//	        List<ServicioDet> detalles = new ArrayList<>();
//	        List<BeanServicioDet> detallesServicio = bServicio.getDetalles();
//	        
//	        for (BeanServicioDet beanDetalle : detallesServicio) {
//	            ServicioDet detalle = new ServicioDet();
//	            
//	            // Establecer los valores del detalle
//	            detalle.setCampo1(beanDetalle.getCampo1());
//	            detalle.setCampo2(beanDetalle.getCampo2());
//	            // ...
//	            
//	            // Agregar el detalle a la lista
//	            detalles.add(detalle);
//	        }
//	        
//	        // Abrir transacción
//	        Connection cnn = null;
//	        Boolean retorno = false;
//	        cnn = Conex.getConnection(true);
//	        cliD.setConnTrans(cnn);
//	        
//	        // Guardar los datos de cabecera
//	        
//	        // Recorrer el detalle
//	        
//	        // Grabar los bultos
//	        
//	        // Grabar datos detalle
//	        
//	        // Cerrar transacción
//	        if (retorno) {
//	            cnn.commit();
//	        } else {
//	            cnn.rollback();
//	        }
//	        
//	    } catch (IOException e) {
//	        e.printStackTrace();
//	    }
//	}



//	@SuppressWarnings("unchecked")
	


//	public static void generarJsonListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
//			String idListaPrecio, Boolean activa, Double cantidad ,String magnitud) {
//		
//		List<BeanPrecio> listaPrecio = new ArrayList<BeanPrecio>();
//		ListaPrecioDAO lpD = new ListaPrecioDAO();
//		PrintWriter printWriter;
//		
//		try {
//			listaPrecio = lpD.preciosDisponibles(usuarioLogin.getEmpresa().getIdEmpresa(), activa, cantidad, magnitud);
//			
//			Gson gson = new Gson();
//			String detalleJson = gson.toJson(listaPrecio);
//			
//			printWriter = resp.getWriter();  //Inicializo un objeto Writer
//			resp.setContentType("application/json");
//			resp.setCharacterEncoding("UTF-8");
//			printWriter.write(detalleJson);
//			printWriter.close();
//		
//		
//		} catch (IOException e) {
//			log.error("Error al generar json de precios" + e.getMessage() + " " + e.getCause());
//			
//		}
//	}

private static Servicio AsignarDatosServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	// TODO Auto-generated method stub
	return null;
}




/**
 * Funcion que llama a la pantalla de edicion con todos los datos cargados
 * @param req
 * @param resp
 * @param usuarioLogin
 * @throws IOException
 */
public static void editarServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String parametro) throws IOException {
	String idServicio = req.getParameter("id");
	BeanServicio ser = new BeanServicio();
	//Servicio ser = new Servicio();
	List<ServicioDet>servicioDetalles = new ArrayList<ServicioDet>();
	Cliente origen = new Cliente();
	Cliente destino = new Cliente();
	ClienteDAO cD = null;
	ServicioDetalleDAO sdD = null;
	ServicioDAO lD = null;
	Connection cnn = null;
	try {
		cnn = Conex.getConnection(false);
		cD=new ClienteDAO(cnn);
		sdD = new ServicioDetalleDAO(cnn);
		lD = new ServicioDAO(cnn);
	} catch (SQLException e) {
		log.error("No se genero la conexion en la clase de Servicios. " + e.getMessage() + " - " + e.getCause());
		cD=new ClienteDAO();
		sdD = new ServicioDetalleDAO();
		lD = new ServicioDAO();
	}
	

	
	try {
//	
		ser.setIdServicio(idServicio);
	
		ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);

		if(ser.getIdclienteremite() == null || ser.getIdclienteremite().equals("")) {
			origen.setNombre(ser.getNombreclienteremite());
			origen.setApellido(ser.getApellidoclienteremite());
			origen.setEmail(ser.getEmailclienteremite());
			origen.setTelefono(ser.getTelefonoclienteremite());

		} else {
			origen.setIdCliente(ser.getIdclienteremite());
			origen=(Cliente) cD.CargarClase(origen, usuarioLogin);
		}

		
		destino.setIdCliente(ser.getIdclientedestino());
		

		
		
		destino=(Cliente) cD.CargarClase(destino, usuarioLogin);
		
		servicioDetalles = sdD.ListarPorServicio(ser, usuarioLogin);
		
		mostrarServicioEnEdit(req, resp, usuarioLogin, ser, servicioDetalles,origen,destino,parametro);	

	} catch (SQLException e) {
		log.error("Error al intentar mostrar el servicio en edicion: " + e.getMessage() + " " + e.getCause());
		
	} finally{
		Conex.close(cnn);
	}
			
}

public static void editarServicioDespachandose(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException {
//	String idServicio = req.getParameter("id");
//	BeanServicio ser = new BeanServicio();
//	//Servicio ser = new Servicio();
//	List<ServicioDet>servicioDetalles = new ArrayList<ServicioDet>();
//	Cliente origen = new Cliente();
//	Cliente destino = new Cliente();
//	ClienteDAO cD = null;
//	ServicioDetalleDAO sdD = null;
//	ServicioDAO lD = null;
//	BultoDAO bD = null;
//	Connection cnn = null;
//	try {
//		cnn = Conex.getConnection(false);
//		cD=new ClienteDAO(cnn);
//		sdD = new ServicioDetalleDAO(cnn);
//		lD = new ServicioDAO(cnn);
//		bD = new BultoDAO(cnn);
//	} catch (SQLException e) {
//		log.error("No se genero la conexion en la clase de Servicios. " + e.getMessage() + " - " + e.getCause());
//		cD=new ClienteDAO();
//		sdD = new ServicioDetalleDAO();
//		lD = new ServicioDAO();
//		bD = new BultoDAO();
//	}
//	
//
//	
//	try {
////	
//		ser.setIdServicio(idServicio);
//	
//		ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);
//		
//		//origen.setIdCliente(ser.getIdclienteremite());
//		
//		destino.setIdCliente(ser.getIdclientedestino());
//		
//		//origen=(Cliente) cD.CargarClase(origen, usuarioLogin);
//		
//		
//		destino=(Cliente) cD.CargarClase(destino, usuarioLogin);
//		
//		servicioDetalles = bD.ListarBultosDespachandose(ser, usuarioLogin);
//		
//		mostrarServicioEnEdit(req, resp, usuarioLogin, ser, servicioDetalles,origen,destino);	
//
//	} catch (SQLException e) {
//		log.error("Error al intentar mostrar el servicio en edicion: " + e.getMessage() + " " + e.getCause());
//		
//	} finally{
//		Conex.close(cnn);
//	}
//			
}


/**
 * FUNCION QUE ARMA LA LISTA DE DETALLES CON LA CANTIDAD DE BULTOS EN CADA ESTADO
 * @param req
 * @param resp
 * @param usuarioLogin
 * @throws IOException
 */

public static List<ServicioDetalleDAO.BeanDetalleServicioConEstado> mostrarBultosPorEstado(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, SQLException {
	String idServicio = req.getParameter("id");
	BeanServicio ser = new BeanServicio();
	//Servicio ser = new Servicio();
	List<ServicioDetalleDAO.BeanDetalleServicioConEstado>servicioDetalles = new ArrayList<ServicioDetalleDAO.BeanDetalleServicioConEstado>();
	
	Cliente destino = new Cliente();
	ClienteDAO cD = null;
	ServicioDetalleDAO sdD = null;
	ServicioDAO lD = null;
	Connection cnn = null;
	try {
		cnn = Conex.getConnection(false);
		cD=new ClienteDAO(cnn);
		sdD = new ServicioDetalleDAO(cnn);
		lD = new ServicioDAO(cnn);
	} catch (SQLException e) {
		log.error("No se genero la conexion en la clase de Servicios. " + e.getMessage() + " - " + e.getCause());
		cD=new ClienteDAO();
		sdD = new ServicioDetalleDAO();
		lD = new ServicioDAO();
	}
	

	
//	
	try {
		ser.setIdServicio(idServicio);
	
		ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);
		
		//origen.setIdCliente(ser.getIdclienteremite());
		
		destino.setIdCliente(ser.getIdclientedestino());
		
		//origen=(Cliente) cD.CargarClase(origen, usuarioLogin);
		
		
		destino=(Cliente) cD.CargarClase(destino, usuarioLogin);
		
		servicioDetalles = sdD.ListarPorBultosEnDespacho((BeanServicio) ser, usuarioLogin);
		
		
	} catch (SQLException e) {
		servicioDetalles = null;
		throw new SQLException("Error al intentar cargar los detalles con estado.");
	} finally{
		Conex.close(cnn);
	}
	
	return servicioDetalles;
			
}
/**
 * FUNCION QUE MODIFICA EL ESTADO DE DESPACHO DEL DETALLE DEL SERVICIO.
 * @param idServicioDet IDENTIFICADOR DEL SERVICIO
 * @param cnn CONEXION TRANSACCIONAL
 * @param usuarioLogin USUARIO QUE ESTA CONECTADO AL SISTEMA
 * @param estadoRecepcion ESTADO DE DESPACHO POR EL QUE QUIERO CAMBIAR
 * @return RETORNA VERDADERO
 * @throws SQLException
 */
public static boolean cambiarEstadoRecepcion(String idServicioDet,Connection cnn, Usuario usuarioLogin, Boolean estadoRecepcion) throws SQLException {
	
	Boolean retorno = false ;
	
	ServicioDetalleDAO sD = new ServicioDetalleDAO(cnn);
	
	ServicioDet sDet = new ServicioDet();
	
	sDet.setIdServDet(idServicioDet);
	try {
		sDet = (ServicioDet) sD.CargarClase(sDet, usuarioLogin);
		
		if(sDet.getSeDespacho() != estadoRecepcion) {
			sDet.setSeDespacho(estadoRecepcion);
			
			retorno = sD.ModificarDatos(sDet, usuarioLogin);
			
		} else {
			retorno = true;
		}
		
		
	} catch (SQLException e) {
		String cadenaError = "Error al cambiar el estado de despacho del detalle del servicio "; 
		log.error(cadenaError + e.getMessage() + " " + e.getCause());
		throw new SQLException(cadenaError);
			
	}
	
	return retorno;
	
}
public static void verBultosD(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, ServletException {
    String idServicio = req.getParameter("id");  // Obtenemos el id del servicio desde la solicitud
    BeanServicio ser = new BeanServicio();
    List<BeanBultosServicio> bulto = new ArrayList<BeanBultosServicio>();
    BultoDAO bD = null;
   
    ServicioDAO lD = null;
    Connection cnn_Servicios = null;

    try {
        // Inicializamos la conexión y los DAO
        cnn_Servicios = Conex.getConnection(false);
        lD = new ServicioDAO(cnn_Servicios);
        bD = new BultoDAO(cnn_Servicios);
    } catch (SQLException e) {
        log.error("Error al abrir conexion de la clase de servicios: " + e.getMessage() + " - " + e.getCause());
    
        bD = new BultoDAO();
    }

    try {
        // Cargamos el servicio
        ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);

   
        bulto = bD.CargarBultosPorIdServicioCabecera(ser.getIdServicio(), usuarioLogin, "D");
                
        String jsonListaDetall = Tools.JsonCadena(bulto);

        // Enviar el JSON directamente en la respuesta
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(jsonListaDetall);
        
        req.setAttribute("jsonDataD", jsonListaDetall);
        req.setAttribute("seFracciona",ser.getSeFracciona());
        req.setAttribute("esmudanza", ser.getEsMudanza());
        req.setAttribute("nombreclientedestino", ser.getNombreclientedestino());
        req.setAttribute("apellidoclientedestino", ser.getApellidoclientedestino());
        req.setAttribute("domicilioclientedestino", ser.getDomicilioclientedestino());

        req.getRequestDispatcher("verserviceD.jsp").forward(req, resp);

    //    mostrarServicioConBultos(req, resp, usuarioLogin, ser, bulto,origen,destino);	
        
        log.debug(jsonListaDetall);
        } catch (SQLException e) {
        log.error("Error al intentar mostrar el servicio en edición: " + e.getMessage() + " " + e.getCause());
    } finally {
        // Cerramos la conexión
        Conex.close(cnn_Servicios);
    }
}


public static void verBultosR(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, ServletException {
    String idServicio = req.getParameter("id");  // Obtenemos el id del servicio desde la solicitud
    BeanServicio ser = new BeanServicio();
    List<BeanBultosServicio> bultor = new ArrayList<BeanBultosServicio>();
    BultoDAO bD = null;
   
    ServicioDAO lD = null;
    Connection cnn_Servicios = null;

    try {
        // Inicializamos la conexión y los DAO
        cnn_Servicios = Conex.getConnection(false);
        lD = new ServicioDAO(cnn_Servicios);
        bD = new BultoDAO(cnn_Servicios);
    } catch (SQLException e) {
        log.error("Error al abrir conexion de la clase de servicios: " + e.getMessage() + " - " + e.getCause());
    
        bD = new BultoDAO();
    }

    try {
        // Cargamos el servicio
        ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);

   
        bultor = bD.CargarBultosPorIdServicioCabeceraR(ser.getIdServicio(), usuarioLogin);
                
        String jsonListaDetallee = Tools.JsonCadena(bultor);

        // Enviar el JSON directamente en la respuesta
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(jsonListaDetallee);
        
        req.setAttribute("jsonDat", jsonListaDetallee);
        req.setAttribute("seFraccionaR",ser.getSeFracciona());
        req.setAttribute("esmudanza", ser.getEsMudanza());
        req.setAttribute("nombreclientedestinoR", ser.getNombreclientedestino());
        req.setAttribute("apellidoclientedestinoR", ser.getApellidoclientedestino());
        req.setAttribute("domicilioclientedestinoR", ser.getDomicilioclientedestino());

        req.getRequestDispatcher("verserviceR.jsp").forward(req, resp);

    //    mostrarServicioConBultos(req, resp, usuarioLogin, ser, bulto,origen,destino);	
        
        log.debug(jsonListaDetallee);
        } catch (SQLException e) {
        log.error("Error al intentar mostrar el servicio en edición: " + e.getMessage() + " " + e.getCause());
    } finally {
        // Cerramos la conexión
        Conex.close(cnn_Servicios);
    }
}

public static void verBultosC(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, ServletException {
    String idServicio = req.getParameter("id");  // Obtenemos el id del servicio desde la solicitud
    BeanServicio ser = new BeanServicio();
    List<BeanBultosServicio> bultoc = new ArrayList<BeanBultosServicio>();
    BultoDAO bD = null;
   
    ServicioDAO lD = null;
    Connection cnn_Servicios = null;

    try {
        // Inicializamos la conexión y los DAO
        cnn_Servicios = Conex.getConnection(false);
        lD = new ServicioDAO(cnn_Servicios);
        bD = new BultoDAO(cnn_Servicios);
    } catch (SQLException e) {
        log.error("Error al abrir conexion de la clase de servicios: " + e.getMessage() + " - " + e.getCause());
    
        bD = new BultoDAO();
    }

    try {
        // Cargamos el servicio
        ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);

   
        bultoc = bD.CargarBultosPorIdServicioCabeceraC(ser.getIdServicio(), usuarioLogin);
                
        String jsonListaDetalle = Tools.JsonCadena(bultoc);

        // Enviar el JSON directamente en la respuesta
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(jsonListaDetalle);
        req.setAttribute("seFraccionaD",ser.getSeFracciona());
        req.setAttribute("esmudanza", ser.getEsMudanza());
        req.setAttribute("nombreclientedestinoD", ser.getNombreclientedestino());
        req.setAttribute("apellidoclientedestinoD", ser.getApellidoclientedestino());
        req.setAttribute("domicilioclientedestinoD", ser.getDomicilioclientedestino());
        req.setAttribute("jsonData", jsonListaDetalle);
        req.getRequestDispatcher("verservice.jsp").forward(req, resp);

    //    mostrarServicioConBultos(req, resp, usuarioLogin, ser, bulto,origen,destino);	
        
        log.debug(jsonListaDetalle);
        } catch (SQLException e) {
        log.error("Error al intentar mostrar el servicio en edición: " + e.getMessage() + " " + e.getCause());
    } finally {
        // Cerramos la conexión
        Conex.close(cnn_Servicios);
    }
}
private static void mostrarServicioEnEditR(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
		BeanServicio ser, List<ServicioDet> servicioDetalles, Cliente origen, Cliente destino) {
	List<Cliente>Clientes = new ArrayList<Cliente>();
	
  	HttpSession session = req.getSession();
	session.setAttribute("usuariologin", usuarioLogin);
	req.setAttribute("servicioCabecera", ser);
	
	String jsonListaDetalle = Tools.JsonCadena(servicioDetalles);
	
	String comillasDobles = 
	jsonListaDetalle = jsonListaDetalle.replace("\"", "'");
	
	req.setAttribute("listaServDet", servicioDetalles);
	req.setAttribute("tipoABM", "R");
	req.setAttribute("attribOrigen", origen);
	req.setAttribute("attribDestino", destino);
	req.setAttribute("idUbicacionOrigen",origen.getUsuario().getUbicacion().getIdUbicacion());
	req.setAttribute("idUbicacionDestino", destino.getUsuario().getUbicacion().getIdUbicacion());
	
	try {
		req.getRequestDispatcher("verservice.jsp").forward(req, resp);
	} catch (ServletException | IOException e) {
		log.error("Error al intentar mostrar la lista de servicio " 
				+ e.getMessage() + " " + e.getCause());
	}
	
	
	
}


private static void mostrarServicioConBultos(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
		BeanServicio ser, List<Bulto> bultos, Cliente origen, Cliente destino) {
	
	req.setAttribute("servicioCabecera", ser);
	
	String jsonListaDetalle = Tools.JsonCadena(bultos);
	
	jsonListaDetalle = jsonListaDetalle.replace("\"", "'");
	
	req.setAttribute("listaServDet", bultos);
	req.setAttribute("attribDestino", destino);
	
	try {
		req.getRequestDispatcher("verserviceR.jsp").forward(req, resp);
	} catch (ServletException | IOException e) {
		log.error("Error al intentar mostrar la lista de servicio " 
				+ e.getMessage() + " " + e.getCause());
	}
	
}





public static void editarServicioR(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException {
	String idServicio = req.getParameter("id");
	BeanServicio ser = new BeanServicio();
	//Servicio ser = new Servicio();
	List<ServicioDet>servicioDetalles = new ArrayList<ServicioDet>();
	Cliente origen = new Cliente();
	Cliente destino = new Cliente();
	ClienteDAO cD = null;
	ServicioDetalleDAO sdD = null;
	ServicioDAO lD = null;
	Connection cnn_Servicios = null;
	
	
	try {
		cnn_Servicios = Conex.getConnection(false);
		sdD = new ServicioDetalleDAO(cnn_Servicios);
		lD = new ServicioDAO(cnn_Servicios);
		cD = new ClienteDAO(cnn_Servicios);
	} catch (SQLException e) {
		log.error("Error al abrir conexion de la clase de servicios." + e.getMessage() + " - " + e.getCause());
		sdD = new ServicioDetalleDAO();
		lD = new ServicioDAO();
		cD = new ClienteDAO();
	}
			
			
	try {
//	
		ser.setIdServicio(idServicio);
	
		ser = (BeanServicio) lD.cargarClase(idServicio, usuarioLogin);
		
		origen.setIdCliente(ser.getIdclienteremite());
		
		destino.setIdCliente(ser.getIdclientedestino());
		
		origen=(Cliente) cD.CargarClase(origen, usuarioLogin);
		destino=(Cliente) cD.CargarClase(destino, usuarioLogin);
		
		servicioDetalles = sdD.ListarPorServicio(ser, usuarioLogin);
		
		mostrarServicioEnEditR(req, resp, usuarioLogin, ser, servicioDetalles,origen,destino);	
	
	} catch (SQLException e) {
		log.error("Error al intentar mostrar el servicio en edicion: " + e.getMessage() + " " + e.getCause());
		
	}finally {
		Conex.close(cnn_Servicios);
	}
			
}


private static void mostrarServicioEnEditC(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
		BeanServicio ser, List<ServicioDet> servicioDetalles, Cliente origen, Cliente destino) {
	List<Cliente>Clientes = new ArrayList<Cliente>();
	
  	HttpSession session = req.getSession();
	session.setAttribute("usuariologin", usuarioLogin);
	req.setAttribute("servicioCabecera", ser);
	
	String jsonListaDetalle = Tools.JsonCadena(servicioDetalles);
	
	String comillasDobles = 
	jsonListaDetalle = jsonListaDetalle.replace("\"", "'");
	
	req.setAttribute("listaServDet", servicioDetalles);
	req.setAttribute("tipoABM", "C");
	req.setAttribute("attribOrigen", origen);
	req.setAttribute("attribDestino", destino);
	req.setAttribute("idUbicacionOrigen",origen.getUsuario().getUbicacion().getIdUbicacion());
	req.setAttribute("idUbicacionDestino", destino.getUsuario().getUbicacion().getIdUbicacion());
	
	try {
		req.getRequestDispatcher("verservice.jsp").forward(req, resp);
	} catch (ServletException | IOException e) {
		log.error("Error al intentar mostrar la lista de servicio " 
				+ e.getMessage() + " " + e.getCause());
	}
	
	
	
}


private static void mostrarServicioEnEdit(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
		BeanServicio ser, List<ServicioDet> servicioDetalles, Cliente origen, Cliente destino, String parametro) {
	List<Cliente>Clientes = new ArrayList<Cliente>();
	
  	HttpSession session = req.getSession();
	session.setAttribute("usuariologin", usuarioLogin);
	req.setAttribute("servicioCabecera", ser);
	
	String jsonListaDetalle = Tools.JsonCadena(servicioDetalles);
	
	String comillasDobles = 
	jsonListaDetalle = jsonListaDetalle.replace("\"", "'");
	
	req.setAttribute("listaServDet", jsonListaDetalle);
	req.setAttribute("tipoABM", parametro);
	req.setAttribute("attribOrigen", origen);
	req.setAttribute("attribDestino", destino);
	//req.setAttribute("idUbicacionOrigen",origen.getUsuario().getUbicacion().getIdUbicacion());
	req.setAttribute("idUbicacionDestino", destino.getUsuario().getUbicacion().getIdUbicacion());
	session.setAttribute("ocultarDto", ServicioConfiguracion.dondeSeMuestra(Colecciones.DESCUENTO,usuarioLogin)=="TO"?"NO":"SI");
	session.setAttribute("ocultarSeguro", ServicioConfiguracion.dondeSeMuestra(Colecciones.SEGURO, usuarioLogin)=="TO"?"NO":"SI");
	session.setAttribute("ocultarIva",  ServicioConfiguracion.dondeSeMuestra(Colecciones.IVA, usuarioLogin)=="TO"?"NO":"SI");
	
	
	session.setAttribute("ocultarDtoD", ServicioConfiguracion.dondeSeMuestra(Colecciones.DESCUENTO,usuarioLogin)=="DE"?"NO":"SI");
	session.setAttribute("ocultarSeguroD", ServicioConfiguracion.dondeSeMuestra(Colecciones.SEGURO, usuarioLogin)=="DE"?"NO":"SI");
	session.setAttribute("ocultarIvaD",  ServicioConfiguracion.dondeSeMuestra(Colecciones.IVA, usuarioLogin)=="TO"?"DE":"SI");
	req.setAttribute("ocultarDtoDe", ServicioConfiguracion.dondeSeMuestra(Colecciones.DESCUENTO,usuarioLogin)=="DE"?"NO":"SI");
	
	try {
		req.getRequestDispatcher("nuevoservice.jsp").forward(req, resp);
	} catch (ServletException | IOException e) {
		log.error("Error al intentar mostrar la lista de servicio " 
				+ e.getMessage() + " " + e.getCause());
	}
	
	
	
	
}

//esta tal vez le falta el cierre

public static boolean  CambiarEnEjecucion(String idServicio, Usuario usuarioLogin, Connection cnn)throws SQLException {
	ServicioDAO sD = new ServicioDAO(cnn);
	boolean retorno = false;
	
		try {
			retorno=sD.cambiarEstado(idServicio, "P");
		} catch (SQLException e) {
			retorno=false;
			log.error("No se grabo el cambio de estado del servicio");
		}
	
	return (retorno);
}


//private static Servicio AsignarDatosSer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, Servicio serNew) {
//    Cliente origen = new Cliente();
//    Cliente destino = new Cliente();
//    ClienteDAO cliD = new ClienteDAO();
//	
//    serNew.setIdServicio(req.getParameter("idServicio"));
//    
//    // Convertir campos numéricos de String a double o int
//    try {
//        double alicDescuento = Double.parseDouble(req.getParameter("txtDescuentoPantalla"));
//        serNew.setAlicDescuento(alicDescuento);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    
//    try {
//        double alicIva = Double.parseDouble(req.getParameter("txtIvaPantalla"));
//        serNew.setAlicIva(alicIva);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    
//    try {
//        double alicSeguro = Double.parseDouble(req.getParameter("txtSeguroPantalla"));
//        serNew.setAlicSeguro(alicSeguro);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    
//    try {
//        int cantidadBultos = Integer.parseInt(req.getParameter("txtTotalBultos"));
//        serNew.setCantidadBultos(cantidadBultos);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    
//    // Continuar con el resto de los campos
//    serNew.setDestino(destino);
//    serNew.setEmpresa(usuarioLogin.getEmpresa());
//    serNew.setEstadoCobro(req.getParameter("estadoCobro"));
//    serNew.setEstadoDespacho(req.getParameter("estadoDespacho"));
//    try {
//    	Date fech =Date.parse(req.getParameter("fechaSolicitud"));
//    	
//    } catch(NumberFormatException e) {
//    	
//    }
//    serNew.setFechasolicitud(req.getParameter("fechaSolicitud"));
//    
//    try {
//        double mdes = Double.parseDouble(req.getParameter("txtMontoDescuentoPantalla"));
//        serNew.setMontoDescuento(mdes);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    try {
//        double miva = Double.parseDouble(req.getParameter("txtMontoIvaPantalla"));
//        serNew.setMontoIva(miva);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    try {
//        double mseg = Double.parseDouble(req.getParameter("txtMontoSeguroPantalla"));
//        serNew.setMontoSeguro(mseg);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    try {
//        double mser = Double.parseDouble(req.getParameter("txtTotalServicio"));
//        serNew.setMontoServicio(mser);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    try {
//        double mtot = Double.parseDouble(req.getParameter("txtTotalCobrar"));
//        serNew.setMontoTotal(mtot);
//    } catch (NumberFormatException e) {
//        // Manejar excepción si el valor no es un número válido
//    }
//    
//    serNew.setNota(req.getParameter("nota"));
//    serNew.setNroservicio(req.getParameter("nroServicio"));
//    serNew.setOrigen(origen);
//    serNew.setUser(usuarioLogin);
//	
//    String ch = req.getParameter("chkSeFracciona");
//    serNew.setSeFracciona(ch != null && ch.equals("1"));
//	
//    return serNew;
//}


public static void editarServicioDet (HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
    ServicioDet detalle = new ServicioDet();
    ServicioDet detalleNew = new ServicioDet();
    ServicioDetalleDAO detDao = new ServicioDetalleDAO();
    

}

@SuppressWarnings("unchecked")
public static void nuevoServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	
	List<Cliente>Clientes = new ArrayList<Cliente>();
	ClienteDAO cDAO = new ClienteDAO();
	
	//Clientes=(List<Cliente>) cDAO.Listar(usuarioLogin);
	
	HttpSession session = req.getSession();
	session.setAttribute("usuario", usuarioLogin);
	session.setAttribute("clientes", Clientes);
	
	
	req.setAttribute("idUbicacionUsuario", usuarioLogin.getUbicacion().getIdUbicacion());
	req.setAttribute("tipoABM", "A");
	session.setAttribute("ocultarDto", ServicioConfiguracion.dondeSeMuestra(Colecciones.DESCUENTO,usuarioLogin)=="TO"?"NO":"SI");
	session.setAttribute("ocultarSeguro", ServicioConfiguracion.dondeSeMuestra(Colecciones.SEGURO, usuarioLogin)=="TO"?"NO":"SI");
	session.setAttribute("ocultarIva",  ServicioConfiguracion.dondeSeMuestra(Colecciones.IVA, usuarioLogin)=="TO"?"NO":"SI");
	
	
	session.setAttribute("ocultarDtoD", ServicioConfiguracion.dondeSeMuestra(Colecciones.DESCUENTO,usuarioLogin)=="DE"?"NO":"SI");
	session.setAttribute("ocultarSeguroD", ServicioConfiguracion.dondeSeMuestra(Colecciones.SEGURO, usuarioLogin)=="DE"?"NO":"SI");
	session.setAttribute("ocultarIvaD",  ServicioConfiguracion.dondeSeMuestra(Colecciones.IVA, usuarioLogin)=="TO"?"NO":"SI");
	req.setAttribute("ocultarDtoDe", ServicioConfiguracion.dondeSeMuestra(Colecciones.DESCUENTO,usuarioLogin)=="DE"?"NO":"SI");
	
	try {
		req.getRequestDispatcher("nuevoservice.jsp").forward(req, resp);
		
	} catch (ServletException | IOException e) {
		log.error("Error al intentar mostrar la lista de servicio " 
				+ e.getMessage() + " " + e.getCause());
	}
	
	
}

//esta
public static void borrarServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idser) {
    Servicio servicio = new Servicio();
    ServicioDAO servDao = new ServicioDAO();
    BultoDAO bultoDao = new BultoDAO(); 
    ServicioDetalleDAO ServicioDetalleDao = new ServicioDetalleDAO();
    Connection cnn = null;
    
    try {
       
        cnn = Conex.getConnection(true);
        servDao.setConnTrans(cnn);
        bultoDao.setConnTrans(cnn); 
        ServicioDetalleDao.setConnTrans(cnn);
        
        servicio.setIdServicio(idser);
        
        bultoDao.BorrarBultosPorIdServicio(idser, usuarioLogin);
        ServicioDetalleDao.BorrarDatos(servicio, usuarioLogin);
        if (servDao.BorrarDatos(servicio, usuarioLogin)) {
            cnn.commit();
            mostrarListaServicio(req, resp, usuarioLogin);
        } else {
            cnn.rollback();
            mostrarListaServicio(req, resp, usuarioLogin);
        }
    } catch (SQLException e) {
        try {
            if (cnn != null) {
                cnn.rollback(); 
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        e.printStackTrace();
        mostrarListaServicio(req, resp, usuarioLogin);
        log.error("Error al borrar servicio: " + e.getMessage(), e);
    } finally {
        if (cnn != null) {
            Conex.close(cnn);
        }
    }
}


//esta
public static void verificarBultosAntesBorrarSer(HttpServletRequest req, HttpServletResponse resp, Usuario usuario, String idServicio) throws ServletException, IOException {
    List<Bulto> listaBultos = null;
	ServicioDAO servDao = new ServicioDAO();

	try {
		listaBultos = (List<Bulto>) servDao.ListarBultosAntesBorrar(usuario, idServicio);
	    log.debug(listaBultos);

	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	Tools.JsonGenerator(resp, listaBultos);
	
}
public static void cargarListaServiciosPendientes(HttpServletRequest req, HttpServletResponse resp,
	String userId) throws IOException, SQLException {
	
	Usuario user = new Usuario();
	UsuarioDAO uD = new UsuarioDAO();
	
	user.setIdUsuario(userId);
	user = uD.CargarClase(user);
	
	
	ServicioDAO sD = new ServicioDAO();
	List<BeanServicioListaPendiente> servicios = new ArrayList<BeanServicioListaPendiente>();
	
//	
try {
		servicios = (List<BeanServicioListaPendiente>) sD.ListarPendientes(user,"P");
		
		Tools.JsonGenerator(resp, servicios);
		
	} catch (SQLException e) {
		log.error("Error al generar la lista de servicios " + e.getMessage() + " " + e.getCause());
		
	}
		
	}
	
public static void CargarListaServiciosCamino(HttpServletRequest req, HttpServletResponse resp,
		String userId) throws SQLException {
		
		Usuario user = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		user.setIdUsuario(userId);
		user = uD.CargarClase(user);
		
		
		ServicioDAO sD = new ServicioDAO();
		//List<BeanServicioListaPendiente> servicios = new ArrayList<BeanServicioListaPendiente>();
		List<ServicioDAO.BeanBultosConEstado> servicios = new ArrayList<ServicioDAO.BeanBultosConEstado>(); 
		
		servicios = (List<ServicioDAO.BeanBultosConEstado>) sD.ListarDespachandoseEnCamino(user, ESTADO_SERVICIO.EnCamino.getNombreCampo());
			
		try {
			Tools.JsonGenerator(resp, servicios);
		} catch (IOException e) {
			try {
				resp.sendError(resp.SC_FORBIDDEN, "No pudo armarse el Json de Servicios en Camino.");
				log.error("Error al intentar armar el Json de Servicios en Camino " + e.getMessage() + " - " + e.getCause());
			} catch (IOException e1) {
				log.error("Error al enviar mensaje de error de generacion de Json de Servicios en Camino " + e1.getMessage() + " - " + e1.getCause());
			}
		}
			
	
			
}

@SuppressWarnings("static-access")
public static void CargarListaServiciosEnDespacho(HttpServletRequest req, HttpServletResponse resp, String userId) throws SQLException {
	Usuario user = new Usuario();
	UsuarioDAO  uD = new UsuarioDAO();
	user.setIdUsuario(userId);
	
	user = uD.CargarClase(user);
	
	ServicioDAO sD = new ServicioDAO();
	List<ServicioDAO.BeanBultosConEstado> servicios = new ArrayList<ServicioDAO.BeanBultosConEstado>();
	
	servicios = (List<ServicioDAO.BeanBultosConEstado>) sD.ListarDespachandoseEnCamino(user, ESTADO_SERVICIO.Despachandose.getNombreCampo());
	
	try {
		Tools.JsonGenerator(resp, servicios);
	} catch (IOException e) {
		try {
			resp.sendError(resp.SC_FORBIDDEN, "No pudo armarse el Json de Servicios en Despacho.");
			log.error("Error al intentar armar el Json de Servicios en Despacho " + e.getMessage() + " - " + e.getCause());
		} catch (IOException e1) {
			log.error("Error al enviar mensaje de error de generacion de Json de Servicios en Despacho " + e1.getMessage() + " - " + e1.getCause());
		}
	}
	
	
}

@SuppressWarnings("static-access")
public static void CargarListaServiciosPendientes(HttpServletRequest req, HttpServletResponse resp, String userId) throws SQLException {
	Usuario user = new Usuario();
	UsuarioDAO  uD = new UsuarioDAO();
	user.setIdUsuario(userId);
	
	user = uD.CargarClase(user);
	
	ServicioDAO sD = new ServicioDAO();
	List<ServicioDAO.BeanBultosConEstado> servicios = new ArrayList<ServicioDAO.BeanBultosConEstado>();
	
	servicios = (List<ServicioDAO.BeanBultosConEstado>) sD.ListarDespachandoseEnCamino(user, ESTADO_SERVICIO.Pendiente.getNombreCampo());
	
	try {
		Tools.JsonGenerator(resp, servicios);
	} catch (IOException e) {
		try {
			resp.sendError(resp.SC_FORBIDDEN, "No pudo armarse el Json de Servicios Pendientes.");
			log.error("Error al intentar armar el Json de Servicios Pendientes " + e.getMessage() + " - " + e.getCause());
		} catch (IOException e1) {
			log.error("Error al enviar mensaje de error de generacion de Json de Servicios Pendientes " + e1.getMessage() + " - " + e1.getCause());
		}
	}
	
	
}

@SuppressWarnings("static-access")
public static void CargarListaServiciosRealizados(HttpServletRequest req, HttpServletResponse resp, String userId) throws SQLException {
	Usuario user = new Usuario();
	UsuarioDAO  uD = new UsuarioDAO();
	user.setIdUsuario(userId);
	
	user = uD.CargarClase(user);
	
	ServicioDAO sD = new ServicioDAO();
	List<ServicioDAO.BeanBultosConEstado> servicios = new ArrayList<ServicioDAO.BeanBultosConEstado>();
	
	servicios = (List<ServicioDAO.BeanBultosConEstado>) sD.ListarDespachandoseEnCamino(user, ESTADO_SERVICIO.Realizado.getNombreCampo());
	
	try {
		Tools.JsonGenerator(resp, servicios);
	} catch (IOException e) {
		try {
			resp.sendError(resp.SC_FORBIDDEN, "No pudo armarse el Json de Servicios Realizados.");
			log.error("Error al intentar armar el Json de Servicios Realizados " + e.getMessage() + " - " + e.getCause());
		} catch (IOException e1) {
			log.error("Error al enviar mensaje de error de generacion de Json de Servicios Realizados " + e1.getMessage() + " - " + e1.getCause());
		}
	}
	
	
}






	@SuppressWarnings("static-access")
	public static void cargarListaServiciosRealizados(HttpServletRequest req, HttpServletResponse resp,
		String userId) throws SQLException {
		
		Usuario user = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		user.setIdUsuario(userId);
		user = uD.CargarClase(user);
		
		
		ServicioDAO sD = new ServicioDAO();
		List<BeanServicioListaPendiente> servicios = new ArrayList<BeanServicioListaPendiente>();
		
		servicios = (List<BeanServicioListaPendiente>) sD.ListarPendientes(user,"R");
	
		try {
			Tools.JsonGenerator(resp, servicios);
		} catch (IOException e) {
			try {
				resp.sendError(resp.SC_FORBIDDEN, "No pudo armarse el Json de Servicios Realizados");
				log.error("Error al intentar armar el Json de Servicios Realizados " + e.getMessage() + " - " + e.getCause());
			} catch (IOException e1) {
				log.error("Error al enviar mensaje de error de generacion de Json de Servicios Realizados " + e1.getMessage() + " - " + e1.getCause());
			}
			
		}
			
		
			
	}

public static BeanServicio cargarClase(String idServicio, Usuario usuarioLogin) throws SQLException {
	BeanServicio retorno = new BeanServicio();
	ServicioDAO sD = new ServicioDAO();
	
	retorno = sD.cargarClase(idServicio, usuarioLogin);
	
	return retorno;
}

public static List<Bulto> TraerBultos(String idServicio, Usuario usuarioLogin) throws SQLException {
    BultoDAO bultoDAO = new BultoDAO();
    return ((BultoDAO) bultoDAO).CargarBultosPorIdServicio(idServicio, usuarioLogin);
}


public static class auxIdServDet {
    private String idServDet;
    private boolean existeEnBase;
    
    public auxIdServDet() {}
    
    public auxIdServDet(String idServDet, boolean existeEnBase) {
        this.idServDet = idServDet;
        this.existeEnBase = existeEnBase;
    }

	public String getIdServDet() {
		return idServDet;
	}

	public void setIdServDet(String idServDet) {
		this.idServDet = idServDet;
	}

	public boolean isExisteEnBase() {
		return existeEnBase;
	}

	public void setExisteEnBase(boolean existeEnBase) {
		this.existeEnBase = existeEnBase;
	}

    
   
}


}


	
