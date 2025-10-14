package servicios;


import java.io.IOException;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.beust.jcommander.internal.Nullable;
import database.*;
import entities.beans.BeanConfiguracion;
import org.apache.log4j.Logger;


import com.google.gson.*;

import colecciones.Colecciones;
import colecciones.Colecciones.ESTADO_SERVICIO;
import entities.*;
import entities.beans.BeanBultosServicio;
import entities.beans.BeanServicio;
import entities.beans.BeanServicioListaPendiente;
import tools.Tools;



public class ServicioServicio implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioServicio.class);
	static Gson gson = new GsonBuilder().setPrettyPrinting().create();


	public ServicioServicio() {
		
	}

	public static void mostrarListaServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {

		Empresa empresa = new Empresa();
		EmpresaDAO eD = new EmpresaDAO();

		empresa = usuarioLogin.getEmpresa();

//		empresa.setIdEmpresa(usuario.getEmpresa().getIdEmpresa());
//		empresa=eD.cargarClase(empresa.getIdEmpresa(), Colecciones.Empresas.ID);

		BeanConfiguracion bConfig = new BeanConfiguracion();
		ConfiguracionDAO cDAO = new ConfiguracionDAO();

		try {
			bConfig=cDAO.CargarBeanConfiguracion(usuarioLogin);
		} catch (SQLException e) {
			bConfig.setMostrarDescuento("TO");
			bConfig.setMostrarIva("TO");
			bConfig.setMostrarSeguro("TO");
		}

		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuarioLogin);
		session.setAttribute("empresaUsuario", empresa );
		session.setAttribute("ubicacionUsuario", usuarioLogin.getUbicacion());
		session.setAttribute("beanConfiguracion", bConfig);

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

	    JsonObject jServicio;
	    Servicio servicio = new Servicio();

	    Cliente origen = new Cliente();
	    Cliente destino = new Cliente();
	    ClienteDAO cliD = new ClienteDAO();
	    Bulto bulto ;
	    BultoDAO bD ;
	    ServicioDetalleDAO sDetDAO = null;
	    Connection cnn = null;
		List<ServicioDet> listaAuxDeGrupoCabecera = new ArrayList<ServicioDet>();


	    
	    try {

	        jServicio = Tools.JsonReciber(req, resp);
	        JsonObject cabeceraServicio = jServicio.getAsJsonObject("servicio");
	        JsonArray detalleServicio = jServicio.getAsJsonArray("servicioDet");
	        
	        
	        log.info("=====JSON DE ALTA DE SERVICIO=====");
	        log.debug(cabeceraServicio.toString());
	       

	        cnn =  Conex.getConnection(true);

			log.info("Se asignan los datos de Origen y Destino a la cabecera del servicio");
			AsignarClientes (cabeceraServicio, origen, destino, servicio, usuarioLogin);
			log.debug("Origen: " + origen.toString());
			log.debug("Destino: " + destino.toString());

			log.info("Se asignan los datos de la cabecera del servicio");
			cargarDatosCabecera(servicio, cabeceraServicio, usuarioLogin);
			log.debug("Servicio: " + servicio.toString());

		    String codUbi = servicio.getCodigoRecorrido();
		    String[] auxCod = codUbi.split("-");
		    String nuevoNroServicio = ServicioConfiguracion.nuevoNumeroServicio(usuarioLogin.getEmpresa(), auxCod[0] );
			servicio.setNroservicio(nuevoNroServicio);
			log.info("Pidiendo nuevo nro de servicio");
			log.debug("numero de Servicio: " + nuevoNroServicio );
		        
		    ServicioDAO sDAO= new ServicioDAO(cnn);

			log.info("Se guardan los datos del servicio en la base de datos");
			servicio = (Servicio) sDAO.AgregarDatos(servicio, usuarioLogin);
			log.debug("Servicio: " + servicio.toString());
			// Obtener el ID de la cabecera del servicio
			String idCabeceraServicio = servicio.getIdServicio();

			log.info("Comienza la Iteracion por el Json del detalle del servicio");
			procesarDetalles (detalleServicio, servicio, cnn, usuarioLogin, sDetDAO);
	 	    // Cerrar transacción
	      	 cnn.commit();
	  		 log.info("Transaccion de ALTA DE SERVICIO realizada con éxito");

	    } catch(SQLException e) { 
	    	log.error("***ERROR*** Error al generar el servicio " + e.getMessage() + " " + e.getCause());
		    try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("***ERROR*** Error al hacer rollback de una transaccion" );
			}
	        
	    } catch (IOException e) {
	        log.error("***ERROR*** Error de transaccion en el alta de servicio: " + e.getMessage() + " " + e.getCause());
	        try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("***ERROR*** Error al hacer rollback de una transaccion" );
				
			}
	        
	    } catch(Exception e) {
	    	log.error("***ERROR*** Error desconocido al generar el alta del servicio: " + Tools.stackTraceToString(e));
	    	try {
				cnn.rollback();
			} catch (SQLException e1) {
				log.error("***ERROR*** Error al hacer rollback de una transaccion" );
				
			}
	    }finally {
	    	Conex.close(cnn);
	    }
	    
	}

	private static void procesarDetalles(JsonArray detalleServicio, Servicio servicio, Connection cnn,
										 Usuario usuarioLogin, ServicioDetalleDAO sDetDAO) throws SQLException {

		Integer AuxLinea = 0;
		double valorDeclaradoUnitario ;
		double pesoUnitario ;
		double volumenUnitario ;
		double valorUnitario ;
		double valorSeguroUnitario;
		List<ServicioDet>listaAuxDeGrupoCabecera = new ArrayList<ServicioDet>();



			for (JsonElement detalleElement : detalleServicio) {
				JsonObject detalleObj = detalleElement.getAsJsonObject();
				log.debug("Linea de detalle a procesar: " + detalleObj.toString());

				AuxLinea++;
				ServicioDet detalle = new ServicioDet();
				try {
					asignarDatosDetalles(detalle, detalleObj, servicio, AuxLinea);
					log.debug("Detalle: " + detalle.toString());
				} catch (IOException e) {
					log.error("***ERROR*** Error al asignar los datos del detalle: " + e.getMessage() + " " + e.getCause());
					throw new RuntimeException("Error al asignar los datos del detalle: " + e.getMessage() + " " + e.getCause());

				}

				sDetDAO = new ServicioDetalleDAO(cnn);

				log.info("Se guardan los datos del detalle del servicio en la base de datos");
				try {
					detalle = (ServicioDet) sDetDAO.AgregarDatos(detalle, usuarioLogin);
				} catch (SQLException e) {
					log.error("***ERROR*** Error al guardar los datos del detalle del servicio: " + e.getMessage() + " " + e.getCause());
					throw new RuntimeException("Error al guardar los datos del detalle del servicio: " + e.getMessage() + " " + e.getCause());
				}



				//esto se ejecuta unicamente con los registros que no son principales
				// o sea no son cabecera de grupo.
				if (!detalle.getPrincipalengrupo()) {
					log.info("Si el registro no es principal del grupo ");
					//Si el idGrupo es vacio es un detalle individual
					if (detalle.getIdGrupo() == null || detalle.getIdGrupo().isEmpty() || detalle.getIdGrupo().equals("0")) {
						log.info("y si no tiene numero de idGrupo, entonces es un detalle individual");

						if (detalle.getMontoPorBulto() == 1) {
							log.info("Los montos que tiene el detalle son por bulto");
							valorDeclaradoUnitario = detalle.getValorDeclarado();
							pesoUnitario = detalle.getPeso();
							volumenUnitario = detalle.getVolumen();
							valorUnitario = detalle.getMontoTotal();
							valorSeguroUnitario = detalle.getMontoSeguro();

						} else {
							log.info("Los montos que tiene el detalle no son por bulto, son generales a todos");
							valorDeclaradoUnitario = detalle.getValorDeclarado() / detalle.getCantbultos();
							pesoUnitario = detalle.getPeso() / detalle.getCantbultos();
							volumenUnitario = detalle.getVolumen() / detalle.getCantbultos();
							valorUnitario = detalle.getMontoTotal() / detalle.getCantbultos();
							valorSeguroUnitario = detalle.getMontoSeguro() / detalle.getCantbultos();

						}
						log.debug("Valor declarado unitario: " + valorDeclaradoUnitario);
						log.debug("Peso unitario: " + pesoUnitario);
						log.debug("Volumen unitario: " + volumenUnitario);
						log.debug("Valor unitario: " + valorUnitario);
						log.debug("Valor seguro unitario: " + valorSeguroUnitario);

					} else {
						log.info("y si tiene idGrupo, es un detalle agrupado");
						ServicioDet auxDet = new ServicioDet();
						auxDet = ServicioDetalleDAO.buscarServicioDetPorIdGrupo((ArrayList<ServicioDet>) listaAuxDeGrupoCabecera, detalle.getIdGrupo());
						log.debug("Cabecera del grupo de detalle encontrada: " + auxDet.toString());

						valorDeclaradoUnitario = auxDet.getValorDeclarado() / auxDet.getCantbultos();
						pesoUnitario = auxDet.getPeso() / auxDet.getCantbultos();
						volumenUnitario = auxDet.getVolumen() / auxDet.getCantbultos();
						valorUnitario = auxDet.getMontoTotal() / auxDet.getCantbultos();
						valorSeguroUnitario = auxDet.getMontoSeguro() / auxDet.getCantbultos();

					}
					try {
						generarBultos(cnn, detalle, servicio, usuarioLogin, valorDeclaradoUnitario, pesoUnitario, volumenUnitario, valorUnitario, valorSeguroUnitario);
					} catch (SQLException e) {
						log.error("Error al generar los bultos del detalle: " + e.getMessage() + " " + e.getCause());
						throw new RuntimeException("Error al generar los bultos del detalle: " + e.getMessage() + " " + e.getCause());
					}
				} else {
					//Aqui guardo los detalles que son cabecera de grupo.
					listaAuxDeGrupoCabecera.add(detalle);
				}
			}



	}

	private static void generarBultos(Connection cnn, ServicioDet detalle, Servicio servicio, Usuario usuarioLogin,
									  double valorDeclaradoUnitario, double pesoUnitario, double volumenUnitario,
									  double valorUnitario, double valorSeguroUnitario) throws SQLException {
		Bulto bulto;
		BultoDAO bD = new BultoDAO(cnn);

		for (int i = 1; i <= detalle.getCantbultos(); i++) {

			bulto = new Bulto();
			bD = new BultoDAO(cnn);
			bulto.setIdempresa(usuarioLogin.getEmpresa().getIdEmpresa());
			bulto.setIdservdet(detalle.getIdServDet());
			bulto.setIdservicio(servicio.getIdServicio());
			bulto.setIdubicacion(usuarioLogin.getUbicacion().getIdUbicacion());
			bulto.setEstadodespacho(Colecciones.ESTADO_DESPACHO_PENDIENTE);
			bulto.setValordeclarado(valorDeclaradoUnitario);
			bulto.setPeso(pesoUnitario);
			bulto.setVolumen(volumenUnitario);
			bulto.setPrecioenvio(valorUnitario);
			bulto.setMontoseguro(valorSeguroUnitario);

			String numeroBulto = servicio.getNroservicio() + "-" + detalle.getLineaDetalle() + "-" + i;
			bulto.setIdbultos(numeroBulto);
			try {
				bD.AgregarDatos(bulto, usuarioLogin);
			} catch (SQLException e) {
				log.error("***ERROR*** Error al guardar los datos del bulto: " + e.getMessage() + " " + e.getCause());
				throw new SQLException("Error al guardar los datos del bulto: " + e.getMessage() + " " + e.getCause());
			}
			log.debug("Bulto guardado: " + bulto.toString());
		}
		log.info("Se han generado " + detalle.getCantbultos() + " bultos para el detalle ");
	}


	/**
	 * Asigna datos detallados al objeto Serviciodet desde una instancia de JSONOBJECT y SERVICIO.
	 *
	 * @param Detalle el objeto Serviciodet para poblar con datos
	 * @param detalleobj El JsonObject que contiene los datos detallados que se asignarán
	 * @param Servicio La instancia de servicio que proporciona datos adicionales para el objeto ServiceDet
	 * @param auxlinea Un entero que representa el detalle de la línea auxiliar
	 * @throws ioException si se produce un error durante la asignación de datos
	 */
	private static void asignarDatosDetalles(ServicioDet detalle, JsonObject detalleObj, Servicio servicio, Integer auxLinea) throws IOException {
		try {
			detalle.setIdServicio(servicio.getIdServicio());
			detalle.setLineaDetalle((String.valueOf(auxLinea)));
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
			detalle.setIdListaPeso(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_PESO) != null && !detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_PESO).isJsonNull() ?
					detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_PESO).getAsString() : "");

			detalle.setIdListaVol(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN) != null && !detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN).isJsonNull() ?
					detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN).getAsString() : "");

			detalle.setIdListaValor(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR) != null && !detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR).isJsonNull() ?
					detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR).getAsString() : "");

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
			detalle.setMontoPorBulto(!detalleObj.get(Colecciones.servicioDet.MONTO_POR_BULTO).getAsBoolean() ? 0:1);

		} catch (Exception e) {
			log.error("***ERROR*** Error al asignar los datos del detalle del servicio: " + Tools.stackTraceToString(e));
			throw new IOException("Error al asignar los datos del detalle del servicio: " + e.getMessage() + " " + e.getCause());
		}
	}

	/**
	 * Este método complementa los datos del encabezado de un objeto {@code Servicio} con valores
	 * Desde un {@code jsonObject} mientras lo asocia con el usuario iniciado.
	 *
	 * @param Servicio El objeto {@code Servicio} se actualizará con los datos del encabezado.
	 * @param CabeceraServicio The {@code jsonObject} que contiene la información del encabezado
	 * del servicio que se cargará en el {@code Servicio}.
	 * @param usuariologin El objeto {@code usuario} que representa al usuario iniciado,
	 * Solía asociar el servicio con un usuario y su empresa.
	 */
	private static void cargarDatosCabecera(Servicio servicio, JsonObject cabeceraServicio, Usuario usuarioLogin) throws IOException {
		log.info("Cargando datos restantes de la cabecera del servicio");
		try {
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
		} catch (Exception e) {
			log.error("***ERROR*** Error al asignar los datos del encabezado del servicio: " + e.getMessage() + " " + e.getCause());
			throw new IOException("Error al asignar los datos del encabezado del servicio: " + e.getMessage() + " " + e.getCause());
		}

	}

	/**
	 * Asigna información del cliente a las entidades de origen y destino en función de los datos del encabezado del servicio.
	 * Este método procesa la información del cliente del remitente (Origen) y asigna sus datos
	 * manualmente o obteniendo desde la base de datos, dependiendo de los parámetros proporcionados en el encabezado del servicio.
	 *
	 * @param CabeceraServicio El objeto JSON que contiene los detalles del encabezado del servicio.
	 * @param Origen La entidad del cliente de origen a la que se asignarán los detalles del remitente.
	 * @param Destino La entidad del cliente de destino (actualmente no se usa en esta implementación).
	 * @param Servicio El objeto de servicio asociado con la asignación del cliente.
	 * @param usuariologin El usuario realiza la operación, requerida para las interacciones de la base de datos.
	 * @throws sqlexception si se produce algún error SQL durante la operación de la base de datos.
	 */
	private static void AsignarClientes(JsonObject cabeceraServicio, Cliente origen, Cliente destino,
										Servicio servicio, Usuario usuarioLogin) throws SQLException {

		ClienteDAO cliD = new ClienteDAO();

		if(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString().equals("n/a") ||
				cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).isJsonNull() || cabeceraServicio.get(
				Colecciones.servicio.IDCLIENTEREMITE).getAsString().isEmpty()
		){

			log.info("Cargando datos del origen cuando el origen es manual");
			origen.setIdCliente("-");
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
		servicio.setDestino(destino);

	}


	/**
	 * Maneja el proceso de edición de un servicio en el sistema. Este método actualiza los detalles del servicio
	 * Basado en la entrada JSON recibida, incluidas las modificaciones al encabezado del servicio, los detalles del servicio,
	 * y parcelas asociadas. Funciona dentro de un contexto transaccional para garantizar la integridad de los datos.
	 *
	 * @param req El objeto httpservletRequest que contiene los datos de solicitud.
	 * @param resp el objeto httpservletResponse utilizado para enviar respuestas al cliente.
	 * @param usuariologin El objeto USUARIO que representa al usuario iniciado actualmente que realiza la operación.
	 * @throws Exception Si ocurre algún error durante el proceso de actualización del servicio.
	 */
	public static void edicionServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
	    BeanServicio bServicio = new BeanServicio();
	    JsonObject jServicio = new JsonObject();
	    Servicio servicioJS = new Servicio();
	    Servicio servicioDB = new Servicio();
	    ServicioDet detalleDB = null;
	    ServicioDet detalleJS = null;
	    Configuracion config = new Configuracion();
	    Cliente origen = new Cliente();
	    Cliente destino = new Cliente();
		Connection cnn = null;
		List<ServicioDet>detalles = null;

		//Se traducen todos los Json Recibidos
		jServicio = Tools.JsonReciber(req, resp);
		JsonObject cabeceraServicio = jServicio.getAsJsonObject("servicio");
		JsonArray detalleServicio = jServicio.getAsJsonArray("servicioDet");
		JsonArray bultos = jServicio.getAsJsonArray("bultos");

		log.info("============COMIENZA LA MODIFICACION DEL SERVICIO=============");

		//Abro la conexion transaccional
		log.info("-Abriendo la conexion transaccional a la base de datos para la modificacion del servicio-");
		cnn = Conex.getConnection(true);
		try {
			log.debug("Cabecera del Servicio: " + cabeceraServicio.toString());
			modifcarCabeceraDeServicio(cnn, cabeceraServicio, origen, destino, servicioDB, servicioJS, usuarioLogin);

			log.debug("Detalle del Servicio: " + gson.toJson(detalleServicio));
			detalles = modificarDetalleDeServicio(cnn, detalleServicio, cabeceraServicio.get(Colecciones.servicio.ID).getAsString(), usuarioLogin);

			log.debug("Bultos involucrados: " + gson.toJson(bultos));
			modificarBultos(cnn, cabeceraServicio.get(Colecciones.bultos.ID_SERVICIO).getAsString(), detalles, bultos, usuarioLogin);

			log.info("============SE TERMINA LA MODIFICACION DEL SERVICIO=============");
			cnn.commit();

		} catch (SQLException e) {
			log.error("Error al modificar el servicio: " + e.getMessage() + " " + e.getCause());
			cnn.rollback();
			throw e;
		} catch (IOException e) {
			log.error("Error al tratar de obtener el detalle del servicio: " + e.getMessage() + " " + e.getCause());
			cnn.rollback();
			throw e;
		} catch (Exception e) {
			log.error("Error desconocido al modificar el servicio: " + e.getMessage() + " " + e.getCause());
			cnn.rollback();
			throw e;
		}finally {
			Conex.close(cnn);
		}
	}

	private static void modificarBultos(Connection cnn, String idServicio, List<ServicioDet> detalles, JsonArray bultos, Usuario usuarioLogin) throws SQLException {
		log.info("-Comienzo a procesar los bultos-");
		BultoDAO bD = new BultoDAO(cnn);
		List<Bulto>bultosJS = null;
		List<Bulto>bultosDB = null;
		List<Bulto>bultosActuales = null;

		log.info("-Convierto el vector el Json de bultos-");
		bultosJS = new ArrayList<Bulto>();
		bultosJS = cargarListaBultosConJson(bultos);

		log.info("-Busco los datos de los bultos existentes-");
		bultosDB = new ArrayList<Bulto>();
		bultosDB = bD.CargarBultosPorIdServicio(idServicio, usuarioLogin);

		log.info("-Inicializo array en blanco-");
		bultosActuales =new ArrayList<Bulto>();

		log.info("-Comienzo el apareo entre los dos vectores-");
		actualizoBultosEnListas(bultosJS, bultosDB, bultosActuales, idServicio, detalles);

		log.info("-Se procede a eliminar todos los bultos-");
		limpiarBultosPorIdServ(cnn, idServicio, usuarioLogin);

		log.info("-Se regeneran los bultos-");
		regenerarBultos(cnn, bultosActuales, usuarioLogin);


	}

	private static void regenerarBultos(Connection cnn, List<Bulto> bultosActuales, Usuario usuarioLogin) throws SQLException {
		BultoDAO bD = new BultoDAO(cnn);
		try {
			for (Bulto bultoAux : bultosActuales) {
				bD.AgregarDatos(bultoAux, usuarioLogin);
			}
		} catch (SQLException e) {
			log.error("Error al regenerar los bultos: " + e.getMessage() + " " + e.getCause());
			throw e;
		}
	}

	/**
     *
     */
    private static void limpiarBultosPorIdServ(Connection cnn, String idServicio, Usuario usuarioLogin) throws SQLException {
		BultoDAO bD = new BultoDAO(cnn);
		try {
			bD.BorrarBultosPorIdServicio(idServicio, usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al borrar los bultos del servicio: " + e.getMessage() + " " + e.getCause());
			throw e;
		}
	}

	/**
	 * Actualiza los bultos en las listas correspondientes comparando los datos del JSON con los de la base de datos
	 *
	 * @param bultosJS Lista de bultos provenientes del JSON, puede ser nula
	 * @param bultosDB Lista de bultos de la base de datos, puede ser nula
	 * @param bultosActuales Lista donde se almacenarán los bultos actualizados
	 * @param idServicio ID del servicio que se está procesando
	 * @param detalles Lista de detalles del servicio
	 */
	private static void actualizoBultosEnListas(List<Bulto> bultosJS, List<Bulto> bultosDB, List<Bulto> bultosActuales,
												String idServicio, List<ServicioDet> detalles) {
		log.info("-Comienzo de la comparación de los bultos del servicio-");
		List<ServicioDet> detallesAux = new ArrayList<ServicioDet>();

		// Validación de parámetros para evitar NullPointerException
		if (bultosJS == null) {
			bultosJS = new ArrayList<>();
			log.info("-No hay bultos en el JSON-");
		}

		if (bultosDB == null) {
			bultosDB = new ArrayList<>();
			log.info("-No hay bultos en la base de datos-");
		}

		if (detalles == null || detalles.isEmpty()) {
			log.info("-No hay detalles de servicio para procesar-");
			return;
		}

		// Creamos copias para poder modificarlas durante la iteración
		List<Bulto> bultosJSCopy = new ArrayList<>(bultosJS);
		List<Bulto> bultosDBCopy = new ArrayList<>(bultosDB);

		// Iteramos sobre los detalles del servicio
		for (ServicioDet detalleServicio : detalles) {
			log.info("-Procesando detalle de servicio con ID: " + detalleServicio.getIdServDet() + "-");
			boolean detalleEncontrado = false;
			//Si ServicioDet es cabecera de grupo no deberiamos generar bultos
			if(detalleServicio.getPrincipalengrupo()){
				continue;
			}
			// Iteramos sobre los bultos del JSON
			Iterator<Bulto> iteradorJS = bultosJSCopy.iterator();
			while (iteradorJS.hasNext()) {
				Bulto bultoJS = iteradorJS.next();

				if(detalleServicio.getPrincipalengrupo()){
					log.info("-Se guardan los valores del detalle principal del servicio en el grupo-");
					detallesAux.add(detalleServicio);
				}

				// Verificamos si el bulto pertenece al detalle actual
				if (detalleServicio.getIdServDet().equals(bultoJS.getIdservdet())) {
					log.info("-Encontrado bulto en JSON para detalle ID: " + bultoJS.getIdservdet() + "-");
					detalleEncontrado = true;
					boolean bultoEncontrado = false;

					// Buscamos si este bulto ya existe en la base de datos
					Iterator<Bulto> iteradorDB = bultosDBCopy.iterator();
					while (iteradorDB.hasNext()) {
						Bulto bultoDB = iteradorDB.next();

						if (bultoJS.getIdbultos() != null && bultoJS.getIdbultos().equals(bultoDB.getIdbultos())) {
							log.info("-Coinciden los ID de Bultos: " + bultoJS.getIdbultos() + "-");

							// Actualizar bulto existente
							Bulto bultoActual = new Bulto();
							asignarValoresBultos(bultoActual, bultoJS);
							// Le paso null porque necesito que la actualizacion de valores se haga siempre.
							cargarCamposValoresDeBultos(bultoJS, null, bultoActual, detalleServicio,detallesAux);
							bultosActuales.add(bultoActual);

							bultoEncontrado = true;
							iteradorDB.remove();
							iteradorJS.remove();
							break;
						}
					}

					// Si el bulto no existe en la BD pero sí en el JSON, es un bulto nuevo
					if (!bultoEncontrado) {
						log.info("-Bulto nuevo encontrado en JSON-");
						Bulto bultoActual = new Bulto();
						asignarValoresBultos(bultoActual, bultoJS);
						cargarCamposValoresDeBultos(bultoJS, null, bultoActual, detalleServicio, detallesAux);
						bultoActual.setIdservdet(detalleServicio.getIdServDet());
						bultosActuales.add(bultoActual);

						log.debug("-Bulto nuevo agregado: " + bultoActual.toString() + "-");
						iteradorJS.remove();
					}
				}
			}

			// Si no se encontró ningún bulto para este detalle pero es un detalle válido
			if (!detalleEncontrado) {
				log.info("-No se encontraron bultos en el JSON para el detalle ID: " + detalleServicio.getIdServDet() + "-");
				// Aquí no deberíamos intentar crear un bulto ya que no tenemos información
				// del JSON y bultoJS podría ser null en este punto
			}
		}

		// Procesamos los bultos restantes del JSON que no se asociaron a ningún detalle
		for (Bulto bultoRestante : bultosJSCopy) {
			log.info("-Procesando bulto restante del JSON con ID: " +
					(bultoRestante.getIdbultos() != null ? bultoRestante.getIdbultos() : "nuevo") + "-");

			// Extraer el número de línea del ID del bulto
			if (bultoRestante.getIdbultos() != null) {
				try {
					// Parsear el ID del bulto que tiene formato "MES-NUMSERVICIO-NUMDETALLE-ORDEN"
					String[] partesId = bultoRestante.getIdbultos().split("-");
					if (partesId.length >= 3) {
						// El número de detalle está en la posición 2 (índice basado en 0)
						String numeroLinea = partesId[partesId.length - 2];
						//int numLineaInt = Integer.parseInt(numeroLinea)

						// Buscar el detalle con el mismo número de línea
						boolean detalleEncontrado = false;
						for (ServicioDet detalle : detalles) {
							// Comparamos con el campo LineaDetalle del ServicioDet
							if (detalle.getLineaDetalle().equals(numeroLinea)) {
								log.info("-Encontrado detalle correspondiente con línea: " + numeroLinea + "-");

								Bulto bultoActual = new Bulto();
								asignarValoresBultos(bultoActual, bultoRestante);
								cargarCamposValoresDeBultos(bultoRestante, null, bultoActual, detalle, detallesAux);
								bultoActual.setIdservdet(detalle.getIdServDet());
								bultosActuales.add(bultoActual);

								log.debug("-Bulto restante agregado: " + bultoActual.toString() + "-");
								detalleEncontrado = true;
								break;
							}
						}

						if (!detalleEncontrado) {
							log.warn("-No se encontró detalle con número de línea: " + numeroLinea + "-");
						}
					} else {
						log.warn("-No se pudo parsear correctamente el ID del bulto: " + bultoRestante.getIdbultos() + "-");
					}
				} catch (NumberFormatException e) {
					log.error("-Error al parsear el número de línea del ID de bulto: " + bultoRestante.getIdbultos() + "-", e);
				} catch (Exception e) {
					log.error("-Error al procesar el bulto con ID: " + bultoRestante.getIdbultos() + "-", e);
				}
			} else {
				log.warn("-No se puede procesar un bulto sin ID-");
			}
		}

		log.info("-Finalizada actualización de bultos. Total de bultos actualizados: " + bultosActuales.size() + "-");
	}


private static void cargarCamposValoresDeBultos(Bulto bultoJS, @Nullable Bulto bultoDB, Bulto bultoActual, ServicioDet detalleServicio, List<ServicioDet>auxList) {
	log.info("-Se verifica si el valor declarado son distintos");
	Double valorDecla = 0D;
	Double pesoBulto = 0D;
	Double volumenBulto = 0D;
	Double precioEnvioBulto = 0D;
	Double montoSeguroBulto = 0D;

	if(detalleServicio.getIdGrupo()!=null && !detalleServicio.getIdGrupo().isEmpty() && !detalleServicio.getIdGrupo().equals("0")){
		log.info("-Se verifica que el registro pertenezca a un grupo-");
		ServicioDet detalleAux = new ServicioDet();
		detalleAux = ServicioDetalleDAO.buscarServicioDetPorIdGrupo((ArrayList<ServicioDet>) auxList,detalleServicio.getIdGrupo());

		valorDecla = detalleAux.getValorDeclarado()/detalleAux.getCantbultos();
		pesoBulto = detalleAux.getPeso()/(detalleAux.getCantbultos()*detalleAux.getVolumen());
		volumenBulto = detalleAux.getVolumen()/(detalleAux.getCantbultos()*detalleAux.getVolumen());
		precioEnvioBulto = detalleAux.getPrecioEnvio()/(detalleAux.getCantbultos()*detalleAux.getVolumen());
		montoSeguroBulto = detalleAux.getMontoSeguro()/(detalleAux.getCantbultos()*detalleAux.getVolumen());

		log.debug("-Valor declarado: " + valorDecla + "-");
		log.debug("-Peso bulto: " + pesoBulto + "-");
		log.debug("-Volumen bulto: " + volumenBulto + "-");
		log.debug("-Precio envio bulto: " + precioEnvioBulto + "-");
		log.debug("-Monto seguro bulto: " + montoSeguroBulto + "-");

	} else {
		log.info("-El registro no pertenece a un grupo-");
		if(detalleServicio.getMontoPorBulto()==1){
			log.info("-Los valores se aplican a todos los bultos del detalle en forma individual-");
			valorDecla = detalleServicio.getValorDeclarado();
			pesoBulto = detalleServicio.getPeso();
			volumenBulto = detalleServicio.getVolumen();
			precioEnvioBulto = detalleServicio.getPrecioEnvio();
			montoSeguroBulto = detalleServicio.getMontoSeguro();

		} else {
			log.info("-Los valores se aplican en forma general a todos los bultos del detalle-");
			valorDecla = detalleServicio.getValorDeclarado()/detalleServicio.getCantbultos();
			pesoBulto = detalleServicio.getPeso()/(detalleServicio.getCantbultos()*detalleServicio.getVolumen());
			volumenBulto = detalleServicio.getVolumen()/(detalleServicio.getCantbultos()*detalleServicio.getVolumen());
			precioEnvioBulto = detalleServicio.getPrecioEnvio()/(detalleServicio.getCantbultos()*detalleServicio.getVolumen());
			montoSeguroBulto = detalleServicio.getMontoSeguro()/(detalleServicio.getCantbultos()*detalleServicio.getVolumen());
		}
	}

		bultoActual.setValordeclarado(valorDecla);
		bultoActual.setPeso(pesoBulto);
		bultoActual.setVolumen(volumenBulto);
		bultoActual.setPrecioenvio(precioEnvioBulto);
		bultoActual.setMontoseguro(montoSeguroBulto);

}

private static void asignarValoresBultos(Bulto bultoActual, Bulto bultoJS) {
		bultoActual.setIdbultos(bultoJS.getIdbultos());
		bultoActual.setIdservicio(bultoJS.getIdservicio());
		bultoActual.setIdservdet(bultoJS.getIdservdet());
		bultoActual.setIdordencarga(bultoJS.getIdordencarga());
		bultoActual.setIdordencargadet(bultoJS.getIdordencargadet());
		bultoActual.setIdempresa(bultoJS.getIdempresa());
		bultoActual.setIdubicacion(bultoJS.getIdubicacion());
		bultoActual.setNrocomprobante(bultoJS.getNrocomprobante());
		bultoActual.setEstadodespacho(bultoJS.getEstadodespacho());
		bultoActual.setValordeclarado(bultoJS.getValordeclarado());
		bultoActual.setPeso(bultoJS.getPeso());
		bultoActual.setVolumen(bultoJS.getVolumen());
		bultoActual.setPrecioenvio(bultoJS.getPrecioenvio());
		bultoActual.setMontoseguro(bultoJS.getMontoseguro());

	}

	/**
	 * Procesa una matriz JSON que contiene datos Bulto y los convierte en una lista de objetos Bulto.
	 *
	 * @param bultos a jsonarray que representa una colección de bultos, donde cada elemento contiene
	 * Campos de datos correspondientes a las propiedades de un objeto Bulto.
	 * @return una lista de objetos Bulto creados a partir de la matriz JSON proporcionada.
	 */
	private static List<Bulto> cargarListaBultosConJson(JsonArray jsonBultos) {
		List<Bulto> retorno = new ArrayList<Bulto>();
		for (JsonElement element : jsonBultos) {
			JsonObject detObj = element.getAsJsonObject();
			Bulto bultoJS = new Bulto();

			if (detObj.has(Colecciones.bultos.ID)) {
				bultoJS.setIdbultos(detObj.get(Colecciones.bultos.ID).getAsString());
			}
			if (detObj.has(Colecciones.bultos.ID_SERVICIO)) {
				bultoJS.setIdservicio(detObj.get(Colecciones.bultos.ID_SERVICIO).getAsString());
			}
			if(detObj.has(Colecciones.bultos.ID_SERVDET)){
				bultoJS.setIdservdet(detObj.get(Colecciones.bultos.ID_SERVDET).getAsString());
			}
			if(detObj.has(Colecciones.bultos.ID_ORDEN_CARGA)){
				bultoJS.setIdordencarga(detObj.get(Colecciones.bultos.ID_ORDEN_CARGA).getAsString());
			}
			if(detObj.has(Colecciones.bultos.ID_ORDEN_CARGA_DET)){
				bultoJS.setIdordencargadet(detObj.get(Colecciones.bultos.ID_ORDEN_CARGA_DET).getAsString());
			}
			if(detObj.has(Colecciones.bultos.ID_EMPRESA)){
				bultoJS.setIdempresa(detObj.get(Colecciones.bultos.ID_EMPRESA).getAsString());
			}
			if (detObj.has(Colecciones.bultos.ID_UBICACION)) {
				bultoJS.setIdubicacion(detObj.get(Colecciones.bultos.ID_UBICACION).getAsString());
			}
			if(detObj.has(Colecciones.bultos.NRO_COMPROBANTE)){
				bultoJS.setNrocomprobante(detObj.get(Colecciones.bultos.NRO_COMPROBANTE).getAsString());
			}
			if(detObj.has(Colecciones.bultos.ESTADO)){
				bultoJS.setEstadodespacho(detObj.get(Colecciones.bultos.ESTADO).getAsString());
			}
			if(detObj.has(Colecciones.bultos.VALOR_DECLARADO)){
				bultoJS.setValordeclarado(detObj.get(Colecciones.bultos.VALOR_DECLARADO).getAsDouble());
			}
			if (detObj.has(Colecciones.bultos.PESO)){
				bultoJS.setPeso(detObj.get(Colecciones.bultos.PESO).getAsDouble());
			}
			if (detObj.has(Colecciones.bultos.VOLUMEN)){
				bultoJS.setVolumen(detObj.get(Colecciones.bultos.VOLUMEN).getAsDouble());
			}
			if (detObj.has(Colecciones.bultos.PRECIO_ENVIO)){
				bultoJS.setPrecioenvio(detObj.get(Colecciones.bultos.PRECIO_ENVIO).getAsDouble());
			}
			if(detObj.has(Colecciones.bultos.MONTO_SEGURO)){
				bultoJS.setMontoseguro(detObj.get(Colecciones.bultos.MONTO_SEGURO).getAsDouble());
			}

			log.info("-Se genero registro del Array de bultos del Json-");
			log.debug("bulto: " + bultoJS.toString());
			retorno.add(bultoJS);
		}
		return retorno;
	}

	/**
	 * Cuenta cuántos bultos tienen un idServicioDetalle específico
	 * @param bultos El JsonArray que contiene los bultos
	 * @param idServicioDetalle El ID del servicio detalle a buscar
	 * @return El número de bultos que coinciden con el criterio
	 */
	public static int contarBultosConServicioDetalle(JsonArray bultos, String idServicioDetalle) {
		int contador = 0;

		for (int i = 0; i < bultos.size(); i++) {
			JsonObject bulto = bultos.get(i).getAsJsonObject();
			if (bulto.has("idServicioDetalle") &&
					idServicioDetalle.equals(bulto.get("idServicioDetalle").getAsString())) {
				contador++;
			}
		}

		return contador;
	}




	/**
	 * Modifica el detalle de un servicio existente en la base de datos, teniendo en cuenta
	 * los nuevos datos proporcionados en formato JSON y los datos previamente almacenados.
	 * Realiza la actualización eliminando los detalles actuales y generando los nuevos detalles
	 * con las modificaciones aplicadas.
	 *
	 * @param cnn La conexión a la base de datos.
	 * @param detalleServicio Un objeto JsonArray que contiene los nuevos datos del detalle del servicio.
	 * @param idServicio El identificador único del servicio al cual se aplicarán los cambios.
	 * @param usuarioLogin El usuario que está realizando la modificación en el detalle del servicio.
	 * @return Una lista de objetos ServicioDet que representa los detalles actuales del servicio después de las modificaciones.
	 * @throws SQLException Si ocurre un error al interactuar con la base de datos.
	 */
	private static List<ServicioDet> modificarDetalleDeServicio(Connection cnn, JsonArray detalleServicio, String idServicio, Usuario usuarioLogin) throws SQLException {
		ServicioDetalleDAO sDetDAO = null;
		Servicio servicio = new Servicio();


		sDetDAO = new ServicioDetalleDAO(cnn);
		servicio.setIdServicio(idServicio);

		log.info("---Comienzo Modificacion del Detalle del Servicio---");

		log.info("-Defino un array de detalle de servicio para los datos del Json-");
		List<ServicioDet> DetallesJS = new ArrayList<ServicioDet>();
		DetallesJS = cargarListaDetalleConJson( detalleServicio);
		log.debug("Detalles del servicio: " + gson.toJson(DetallesJS));

		log.info("-Defino un array de detalle de servicio para los datos de la base de datos-");
		List<ServicioDet> DetallesDB = new ArrayList<ServicioDet>();
		DetallesDB = sDetDAO.ListarPorIdServicio(servicio.getIdServicio(),usuarioLogin);
		log.debug("Detalles de servicio de la base de datos: " + gson.toJson(DetallesDB));

		log.info("-Defino un array vacio de detalles para volcar diferencias-");
		List<ServicioDet> DetallesActuales = new ArrayList<ServicioDet>();
		actualizoDetallesEnListas(DetallesJS, DetallesDB, DetallesActuales, idServicio);

		log.info("-Se eliminan todos los detalles del Servicio");
		limpiarDetalles(cnn, servicio, usuarioLogin);
		
		log.info("-Se vuelven a generar los detalles respetando lo que existia y agregando las nuevas modificaciones-");
		generarDetalles(cnn, DetallesActuales, usuarioLogin	);

		return DetallesActuales;

	}

	/**
	 * Genera y agrega detalles del servicio a la base de datos basada en la lista proporcionada de detalles actuales.
	 * Itera a través de la lista de detalles actuales, pobla cada objeto de detalle con los datos relevantes,
	 * y lo agrega a la base de datos utilizando el objeto de acceso a datos proporcionado.
	 *
	 * @param cnn La conexión de la base de datos utilizada para guardar los detalles
	 * @param detallaSActuales La lista de los detalles del servicio actuales que se procesarán y se agregará a la base de datos
	 * @param usuariologin El usuario realiza la operación utilizada para el seguimiento de contexto y base de datos
	 */
	private static void generarDetalles(Connection cnn, List<ServicioDet> detallesActuales, Usuario usuarioLogin	) {
		ServicioDet detalle = null;
		ServicioDetalleDAO sDetDAO = new ServicioDetalleDAO(cnn);

		log.info("-Se generan los detalles del servicio-");
		log.info("-Recorro la lista de detalles actuales y agrego cada uno a la base de datos-");
		try {
			for (ServicioDet det : detallesActuales) {

				detalle = new ServicioDet();

				log.debug("Detalle: " + det.toString());

				detalle.setIdServicio(det.getIdServicio());
				detalle.setIdServDet(det.getIdServDet());
				detalle.setLineaDetalle(det.getLineaDetalle());
				detalle.setCantidad(det.getCantidad());
				detalle.setReferencia(det.getReferencia());
				detalle.setDescripcionenvio(det.getDescripcionenvio());
				detalle.setValorDeclarado(det.getValorDeclarado());
				detalle.setPeso(det.getPeso());
				detalle.setLargo(det.getLargo());
				detalle.setAncho(det.getAncho());
				detalle.setAlto(det.getAlto());
				detalle.setVolumen(det.getVolumen());
				detalle.setIdListaPrecio(det.getIdListaPrecio());
				detalle.setPrecioEnvio(det.getPrecioEnvio());
				detalle.setPorcentajeSeguro(det.getPorcentajeSeguro());
				detalle.setMontoSeguro(det.getMontoSeguro());
				detalle.setPorcentajeDto(det.getPorcentajeDto());
				detalle.setMontoDescuento(det.getMontoDescuento());
				detalle.setMontoTotal(det.getMontoTotal());
				detalle.setSeDespacho(det.getSeDespacho());
				detalle.setSeCobro(det.getSeCobro());
				detalle.setEmpresa(det.getEmpresa());
				detalle.setIdListaPeso(det.getIdListaPeso());
				detalle.setIdListaVol(det.getIdListaVol());
				detalle.setIdListaValor(det.getIdListaValor());
				detalle.setPrecioPeso(det.getPrecioPeso());
				detalle.setPrecioVol(det.getPrecioVol());
				detalle.setPrecioValor(det.getPrecioValor());
				detalle.setCantbultos(det.getCantbultos());
				detalle.setPreciomanual(det.getPreciomanual());
				detalle.setPorcentajeiva(det.getPorcentajeiva());
				detalle.setMontoiva(det.getMontoiva());
				detalle.setEsFragil(det.getEsFragil());
				detalle.setMontoCadete(det.getMontoCadete());
				detalle.setTipocadete(det.getTipocadete());
				detalle.setPrecioFormula(det.getPrecioFormula());
				detalle.setIdListaFormula(det.getIdListaFormula());
				detalle.setIdClienteRemite(det.getIdClienteRemite());
				detalle.setNombreClienteRemite(det.getNombreClienteRemite());
				detalle.setIdGrupo(det.getIdGrupo());
				detalle.setPrincipalengrupo(det.getPrincipalengrupo());
				detalle.setMontoembalaje(det.getMontoembalaje());
				detalle.setNroComprobante(det.getNroComprobante());
				detalle.setMontoPorBulto(det.getMontoPorBulto());

				try {
					sDetDAO.AgregarDatosSinId(detalle, usuarioLogin);
				} catch (SQLException e) {
					log.error("Error al agregar los detalles del servicio: " + e.getMessage());
					throw new RuntimeException(e);
				}


			}
		} catch (Exception e) {
			log.error("Error al agregar los detalles del servicio: " + e.getMessage());
		}

	}

/**
	 * Limpia los detalles asociados con un servicio específico eliminando los datos relacionados.
	 *
	 * @param cnn La conexión de la base de datos se utilizará para la operación
	 * @param idservicio El identificador del servicio cuyos detalles deben eliminarse
	 * @param usuariologin El usuario realiza la operación, utilizada para el registro o la autorización
	 * @throws sqlexception si ocurre un error de acceso a la base de datos
	 */
	private static void limpiarDetalles(Connection cnn, Servicio servicio, Usuario usuarioLogin) throws SQLException {
		ServicioDetalleDAO sDetDAO = new ServicioDetalleDAO(cnn);

		try {
			sDetDAO.BorrarDatos(servicio, usuarioLogin);
		}catch(SQLException e) {
			log.error("Error al borrar los detalles del servicio: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

/**
	 * Actualiza los detalles de un servicio comparando los detalles de la lista JSON proporcionada, Lista de bases de datos,
	 * y una lista de detalles actual. Identifica discrepancias entre las listas, conserva los detalles actualizados o nuevos,
	 * y elimina los registros procesados de las listas de entrada.
	 *
	 * @param Detlessjs Lista de detalles del servicio originados por la entrada JSON.
	 * @param DetlessDB Lista de detalles del servicio recuperados de la base de datos.
	 * @Param DetleLesActuales List en la que se recopilan los detalles de servicio actualizados o retenidos.
	 * @param Idservicio Identificador para el servicio cuyos detalles se están actualizando.
	 * @throws sqlexception si se produce un error de acceso a la base de datos durante la ejecución.
	 */
	private static void actualizoDetallesEnListas(List<ServicioDet> detallesJS, List<ServicioDet> detallesDB, List<ServicioDet> detallesActuales, String idServicio) throws SQLException {
		log.info("-Comienzo de la comparacion de los detalles del servicio-");
		log.info("-Recorro la lista de detalles del JSON para comparar con los de la base de datos-");


		 Integer lineaDetalle = 0;

		Iterator<ServicioDet> iteradorJS = detallesJS.iterator();
		while (iteradorJS.hasNext()) {
			ServicioDet detalleJS = iteradorJS.next();
			boolean encontrado = false;

			Iterator<ServicioDet> iteradorDB = detallesDB.iterator();
			while(iteradorDB.hasNext()){
				ServicioDet detalleDB = iteradorDB.next();
				log.info("-Recorro la lista de detalles de la base de datos-");
				if(detalleJS.getIdServDet().equals(detalleDB.getIdServDet())){
					log.debug("Se encontro un detalle con id: " + detalleJS.getIdServDet());

					encontrado = true;

					log.info("-Se compara el detalle del servicio con el detalle de la base de datos-");
					log.debug("El detalle del servicio: " + gson.toJson(detalleJS.toString()));
					log.debug("El detalle de la base de datos: " + gson.toJson(detalleDB.toString()));
					if(!detalleJS.equals(detalleDB)){
						log.info("-Se encontraron diferencias en los datos del detalle del servicio-");
						log.info("-Se guardan los detalles del Json, porque son los actuales-");
						detallesActuales.add(detalleJS);
						log.debug("Detalles actuales: " + gson.toJson(detallesActuales));
						log.info("-Se guardan los detalles de la base de datos, porque son los actuales-");
						log.info("-Se borran los registros de las dos listas-");
						iteradorDB.remove();
						iteradorJS.remove();

						break;

					} else {
						log.info("-No hay diferencias en los datos del detalle del servicio-");
						log.info("-Se guarda el registro de la base de datos, porque no hay diferencias-");

						detallesActuales.add(detalleDB);

						log.info("-Se borran los registros de las dos listas-");
						iteradorDB.remove();
						iteradorJS.remove();
						break;
					}
				}
			}
			if (!encontrado) {
				log.info("-No se encontro el detalle del servicio en la base de datos-");
				log.info("-Se guarda el detalle del servicio en la base de datos-");
				log.info("-Se le asigna un nuevo idServDet y se pasa al array de detalles actuales-");
				log.debug("El detalle del servicio: " + gson.toJson(detalleJS.toString()));

				detalleJS.setIdServDet(Tools.newId());
				detalleJS.setIdServicio(idServicio);
				if(lineaDetalle == 0){
					lineaDetalle = Integer.parseInt(
							ServicioDetalleDAO.obtenerUltimoLineaDetallePorIdServicio(idServicio)  );


				}
				lineaDetalle++;
				detalleJS.setLineaDetalle(String.valueOf( lineaDetalle ));

				detallesActuales.add(detalleJS);
				iteradorJS.remove();
			}
		}

	}

/**
	 * Convierte un JSONArray que contiene detalles del servicio en una lista de objetos de servicio.
	 * Cada jsonObject dentro de JSONArray se asigna a un objeto de servicio correspondiente
	 * Con sus propiedades pobladas en función de los atributos JSON proporcionados.
	 *
	 * @param DetleLeservicio El JSONArray que contiene los detalles del servicio que se convertirán.
	 * Cada elemento debe ser un JsonObject que represente un detalle de servicio.
	 * @return una lista de objetos de servicio de servicio con los datos extraídos y mapeados de
	 * La entrada JSONArray.
	 */
	private static List<ServicioDet> cargarListaDetalleConJson( JsonArray detalleServicio) {
		List<ServicioDet> retorno = new ArrayList<ServicioDet>();
		for (JsonElement element : detalleServicio) {
			JsonObject detObj = element.getAsJsonObject();
			ServicioDet detalleJS = new ServicioDet();

			if (detObj.has("idServDet")) {
				detalleJS.setIdServDet(detObj.get("idServDet").getAsString());
			}
			if (detObj.has("idServicio")) {
				detalleJS.setIdServicio(detObj.get("idServicio").getAsString());
			}
			if (detObj.has("lineaDetalle")) {
				detalleJS.setLineaDetalle(detObj.get("lineaDetalle").getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.CANTIDAD)) {
				detalleJS.setCantidad(detObj.get(Colecciones.servicioDet.CANTIDAD).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.REFERENCIA)) {
				detalleJS.setReferencia(detObj.get(Colecciones.servicioDet.REFERENCIA).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.DESCRIPCIONENVIO)) {
				detalleJS.setDescripcionenvio(detObj.get(Colecciones.servicioDet.DESCRIPCIONENVIO).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.VALORDECLARADO)) {
				detalleJS.setValorDeclarado(detObj.get(Colecciones.servicioDet.VALORDECLARADO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.PESO)) {
				detalleJS.setPeso(detObj.get(Colecciones.servicioDet.PESO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.LARGO)) {
				detalleJS.setLargo(detObj.get(Colecciones.servicioDet.LARGO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.ANCHO)) {
				detalleJS.setAncho(detObj.get(Colecciones.servicioDet.ANCHO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.ALTO)) {
				detalleJS.setAlto(detObj.get(Colecciones.servicioDet.ALTO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.VOLUMEN)) {
				detalleJS.setVolumen(detObj.get(Colecciones.servicioDet.VOLUMEN).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.IDLISTAPRECIO)) {
				detalleJS.setIdListaPrecio(detObj.get(Colecciones.servicioDet.IDLISTAPRECIO).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.PRECIOENVIO)) {
				detalleJS.setPrecioEnvio(detObj.get(Colecciones.servicioDet.PRECIOENVIO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.PORCENTAJESEGURO)) {
				detalleJS.setPorcentajeSeguro(detObj.get(Colecciones.servicioDet.PORCENTAJESEGURO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.MONTOSEGURO)) {
				detalleJS.setMontoSeguro(detObj.get(Colecciones.servicioDet.MONTOSEGURO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.PORCENTAJEDTO)) {
				detalleJS.setPorcentajeDto(detObj.get(Colecciones.servicioDet.PORCENTAJEDTO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.MONTODESCUENTO)) {
				detalleJS.setMontoDescuento(detObj.get(Colecciones.servicioDet.MONTODESCUENTO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.MONTOIVA)) {
				detalleJS.setMontoiva(detObj.get(Colecciones.servicioDet.MONTOIVA).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.PORCENTAJEIVA)) {
				detalleJS.setPorcentajeiva(detObj.get(Colecciones.servicioDet.PORCENTAJEIVA).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.MONTOMANUAL)) {
				detalleJS.setPreciomanual(detObj.get(Colecciones.servicioDet.MONTOMANUAL).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.MONTOTOTAL)) {
				detalleJS.setMontoTotal(detObj.get(Colecciones.servicioDet.MONTOTOTAL).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.SEDESPACHO)) {
				detalleJS.setSeDespacho(detObj.get(Colecciones.servicioDet.SEDESPACHO).getAsBoolean());
			}
			if (detObj.has(Colecciones.servicioDet.SECOBRO)) {
				detalleJS.setSeCobro(detObj.get(Colecciones.servicioDet.SECOBRO).getAsBoolean());
			}
			if (detObj.has("empresa")) {
				Empresa empresa = new Empresa();
				EmpresaDAO eDao = new EmpresaDAO();
				String idEmpresa = "";

				if(detObj.get("empresa").isJsonObject()) {
					if(detObj.get("empresa").getAsJsonObject().has("idEmpresa")) {

						log.debug("Empresa: " + detObj.get("empresa").getAsJsonObject().get("idEmpresa").getAsString());
						idEmpresa = detObj.get("empresa").getAsJsonObject().get("idEmpresa").getAsString();

					}
				} else {
					idEmpresa = detObj.get("empresa").getAsString();
					detalleJS.setEmpresa(empresa);
				}
				empresa=eDao.cargarClase(idEmpresa,Colecciones.Empresas.ID);

				detalleJS.setEmpresa(empresa);
			};

			if (detObj.has(Colecciones.servicioDet.ID_LISTA_POR_PESO)) {
				detalleJS.setIdListaPeso(detObj.get(Colecciones.servicioDet.IDLISTAPRECIO).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN)) {
				detalleJS.setIdListaVol(detObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.ID_LISTA_POR_VALOR)) {
				detalleJS.setIdListaValor(detObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.PRECIO_POR_PESO)) {
				detalleJS.setPrecioPeso(detObj.get(Colecciones.servicioDet.PRECIO_POR_PESO).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.PRECIO_POR_VOLUMEN)) {
				detalleJS.setPrecioVol(detObj.get(Colecciones.servicioDet.PRECIO_POR_VOLUMEN).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.PRECIO_POR_VALOR)) {
				detalleJS.setPrecioValor(detObj.get(Colecciones.servicioDet.PRECIO_POR_VALOR).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.CANTIDAD_BULTOS)) {
				detalleJS.setCantbultos(detObj.get(Colecciones.servicioDet.CANTIDAD_BULTOS).getAsInt());
			}
			if (detObj.has(Colecciones.servicioDet.ES_FRAGIL)) {
				detalleJS.setEsFragil(detObj.get(Colecciones.servicioDet.ES_FRAGIL).getAsInt());
			}
			if (detObj.has(Colecciones.servicioDet.MONTO_CADETERIA)) {
				detalleJS.setMontoCadete(detObj.get(Colecciones.servicioDet.MONTO_CADETERIA).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.TIPO_CADETERIA)) {
				detalleJS.setTipocadete(detObj.get(Colecciones.servicioDet.TIPO_CADETERIA).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.PRECIO_POR_FORMULA)) {
				detalleJS.setPrecioFormula(detObj.get(Colecciones.servicioDet.PRECIO_POR_FORMULA).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.ID_LISTA_POR_FORMULA)) {
				detalleJS.setIdListaFormula(detObj.get(Colecciones.servicioDet.IDLISTAPRECIO).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.ID_ORIGEN)) {
				detalleJS.setIdClienteRemite(detObj.get(Colecciones.servicioDet.ID_ORIGEN).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.ORIGEN)) {
				detalleJS.setNombreClienteRemite(detObj.get(Colecciones.servicioDet.ORIGEN).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.ID_GRUPO)) {
				detalleJS.setIdGrupo(detObj.get(Colecciones.servicioDet.ID_GRUPO).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.ES_PRINCIPAL)) {
				detalleJS.setPrincipalengrupo(detObj.get(Colecciones.servicioDet.ES_PRINCIPAL).getAsBoolean());
			}
			if (detObj.has(Colecciones.servicioDet.MONTOEMBALAJE)) {
				detalleJS.setMontoembalaje(detObj.get(Colecciones.servicioDet.MONTOEMBALAJE).getAsDouble());
			}
			if (detObj.has(Colecciones.servicioDet.NRO_COMPROBANTE)) {
				detalleJS.setNroComprobante(detObj.get(Colecciones.servicioDet.NRO_COMPROBANTE).getAsString());
			}
			if (detObj.has(Colecciones.servicioDet.MONTO_POR_BULTO)) {
				detalleJS.setMontoPorBulto(detObj.get(Colecciones.servicioDet.MONTO_POR_BULTO).getAsInt());

			}
			log.info("-Se genero registro del Array de servicio detalle de Json-");
			log.debug("Detalle del servicio: " + detalleJS.toString());
			retorno.add(detalleJS);
		}
		return retorno;
	}


	/**
	 *Modifica la información del encabezado del servicio comparando los detalles del servicio actuales almacenados en la base de datos
	 * Con los detalles proporcionados en un objeto JSON. Si hay diferencias, actualiza el encabezado del servicio en la base de datos.
	 *
	 * @param cnn La conexión de la base de datos se utilizará para obtener y actualizar los detalles del servicio.
	 * @param CabeceraServicio Un JSONObject que contiene los nuevos datos del encabezado de servicio que se compararán y se actualizarán potencialmente en la base de datos.
	 * @param Origen El objeto Cliente que representa la información de origen del servicio.
	 * @param Destino El objeto Cliente que representa la información de destino del servicio.
	 * @param ServICioDB El objeto Servicio que representa los datos del servicio obtenidos de la base de datos.
	 * @param ServicioJS El objeto Servicio que representa los datos del servicio proporcionados en el objeto JSON.
	 * @param usuariologin El objeto Usuario que representa al usuario que realiza la operación.
	 * @throws Exception Si ocurre un error durante la comparación o actualización de los datos del servicio,
	 * o si hay problemas con las operaciones de la base de datos.
	 */
	private static void modifcarCabeceraDeServicio(Connection cnn, JsonObject cabeceraServicio, Cliente origen,
												   Cliente destino, Servicio servicioDB, Servicio servicioJS, Usuario usuarioLogin) throws Exception {
		ServicioDAO sDAO = null;
		
		try {

			log.info("---Comienzo con la comparacion de cabeceras---");
			sDAO = new ServicioDAO(cnn);

			log.info("-Cargo el id del servicio-");
			servicioJS.setIdServicio(cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
			log.debug("Id del servicio: " + servicioJS.getIdServicio());

			log.info("-Cargo el objeto servicio que esta grabado en el database-");
			servicioDB.setIdServicio(servicioJS.getIdServicio());
			servicioDB = (Servicio) sDAO.CargarClase(servicioDB, usuarioLogin);

			log.debug("Servicio cargado: " + gson.toJson(servicioDB));
		}catch(SQLException e) {
			log.error("Error al cargar el servicio desde la base de datos: " + e.getMessage() + " " + e.getCause());
			cnn.rollback();

		}
		try {
			log.info("-Cargo el origen del servicio-");
			CargarOrigen(origen, cabeceraServicio, usuarioLogin);
			log.debug("Origen del servicio: " + gson.toJson(origen));

			log.info("-Cargo el destino del servicio-");
			CargarDestino(destino, cabeceraServicio, usuarioLogin);
			log.debug("Destino del servicio: " + gson.toJson(destino));

			log.info("-Cargo el objeto servicio con los datos del Json-");
			CargarCabeceraServicioDesdeJson(servicioJS, cabeceraServicio, usuarioLogin);

			log.info("-Ahora tenemos dos objetos de servicio cabecera cargado");
			log.info("-Se compara la cabecera del servicio-");
			log.info("-y si los dos son iguales se ignora la modificacion-");
			log.info("-si no se actualiza la cabecera del servicio con los datos del Json-");
		} catch (Exception e) {
			log.error("Error al cargar los datos del servicio desde el Json: " + e.getMessage() + " " + e.getCause());
		}

		try {
			log.info("-Se compara los datos del servicio-");
			log.debug("Servicio DB: " + servicioDB);
			log.debug("Servicio JS: " + servicioJS);

			if (!servicioDB.equals(servicioJS)) {
				log.info("Los datos del servicio no son iguales, se actualizan los datos del servicio");

				if(sDAO.ModificarDatos(servicioJS, usuarioLogin)){
					log.info("-Cabecera del Servicio Modificada-");
				};
			}else {
				log.info("Los datos del servicio son iguales, no se actualizan los datos del servicio");
			}
		}catch(SQLException e) {
			log.error("Error al modificar los datos del servicio desde el Json: " + e.getMessage() + " " + e.getCause());
			cnn.rollback();

		}


	}

/**
	 * Carga los datos del cliente de destino desde el encabezado de servicio dado y actualiza el objeto del cliente de destino.
	 *
	 * @Param Destino El objeto de cliente de destino se poblará con datos.
	 * @param CabeceraServicio El encabezado de servicio del que se extraerán los datos del cliente de destino.
	 * @param usuariologin El usuario realiza la operación, utilizada para el contexto durante la carga de datos.
	 * @throws sqlexception si se produce un error de acceso a la base de datos durante la operación.
	 */
	private static void CargarDestino(Cliente destino, JsonObject cabeceraServicio, Usuario usuarioLogin) throws SQLException {
		ClienteDAO destinoDAO = new ClienteDAO();
		destino.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEDESTINO).getAsString());
	    destino=(Cliente) destinoDAO.CargarClase(destino, usuarioLogin);

	}

	/**
	 * Este método carga la información del cliente en el objeto 'Origen` proporcionado basado en el encabezado de servicio proporcionado.
	 * Si la ID del cliente está presente en el encabezado del servicio, obtiene y carga los datos del cliente utilizando el 'ClientedAO'.
	 * De lo contrario, inicializa al cliente con la información básica disponible del encabezado del servicio.
	 *
	 * @param Origen El objeto del cliente se completará con los datos obtenidos del encabezado del servicio o la base de datos.
	 * @param CabeceraServicio El objeto JSON que contiene los datos del encabezado del servicio, incluidos los detalles del cliente.
	 * @param usuariologin El usuario actualmente inició sesión, utilizado para recuperar la información del cliente de la base de datos.
	 * @throws Exception lanza una excepción si se produce un error al obtener datos del cliente de la base de datos.
	 */
	private static void CargarOrigen(Cliente origen, JsonObject cabeceraServicio, Usuario usuarioLogin) throws Exception {
		ClienteDAO cliD = new ClienteDAO();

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
	}

/**
	 * Popula el objeto Servicio proporcionado con datos de un objeto JSON determinado e información del usuario.
	 *
	 * @param Serviciojs El objeto Servicio se poblará con los detalles del objeto JSON.
	 * @param CabeceraServicio Un jsonobject que contiene los datos para llenar el objeto Servicio.
	 * Incluye campos como Nroservicio, Sefracciona, Estadodespacho, Mono_Total, entre otros.
	 * @param usuariologin El USUARIO registrado que proporciona información adicional como la compañía asociada con el servicio.
	 */
	private static void CargarCabeceraServicioDesdeJson(Servicio servicioJS, JsonObject cabeceraServicio, Usuario usuarioLogin) {
		servicioJS.setNroservicio(cabeceraServicio.get(Colecciones.servicio.NROSERVICIO).getAsString());
		servicioJS.setSeFracciona(cabeceraServicio.get(Colecciones.servicio.SEFRACCIONA).getAsBoolean());
		servicioJS.setEsMudanza(cabeceraServicio.get(Colecciones.servicio.ES_MUDANZA).getAsBoolean());
		servicioJS.setEstadoDespacho(cabeceraServicio.get(Colecciones.servicio.ESTADODESPACHO).getAsString());
		servicioJS.setEstadoCobro(cabeceraServicio.get(Colecciones.servicio.ESTADOCOBRO).getAsString());
	    servicioJS.setNota(cabeceraServicio.get(Colecciones.servicio.NOTA).getAsString());
	    servicioJS.setEmpresa(usuarioLogin.getEmpresa());
	    servicioJS.setUser(usuarioLogin);
	    servicioJS.setAlicDescuento(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_DESCUENTO).getAsDouble());
	    servicioJS.setMontoDescuento(cabeceraServicio.get(Colecciones.servicio.MONTO_DESCUENTO).getAsDouble());
	    servicioJS.setAlicIva(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_IVA).getAsDouble());
	    servicioJS.setMontoIva(cabeceraServicio.get(Colecciones.servicio.MONTO_IVA).getAsDouble());
	    servicioJS.setAlicSeguro(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_SEGURO).getAsDouble());
	    servicioJS.setMontoSeguro(cabeceraServicio.get(Colecciones.servicio.MONTO_SEGURO).getAsDouble());
	    servicioJS.setMontoServicio(cabeceraServicio.get(Colecciones.servicio.MONTO_SERVICIO).getAsDouble());
	    servicioJS.setCantidadBultos(cabeceraServicio.get(Colecciones.servicio.CANTIDAD_BULTOS).getAsInt());
	    servicioJS.setMontoTotal(cabeceraServicio.get(Colecciones.servicio.MONTO_TOTAL).getAsDouble());
	    servicioJS.setCodigoRecorrido(cabeceraServicio.get(Colecciones.servicio.CODIGO_RECORRIDO).getAsString());
	    servicioJS.setIdServicio(cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
//
	}


//	/**
//	 * Funcion que guarda los datos modificados del servicio
//	 * @param req request del servlet
//	 * @param resp response del servlet
//	 * @param usuarioLogin usuario que esta conectado a la base de datos
//	 * @throws Exception
//	 * @throws SQLException
//	 */
//	@SuppressWarnings("null")
//	public static void edicionServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
//	    BeanServicio bServicio = new BeanServicio();
//	    JsonObject jServicio = new JsonObject();
//	    Servicio servicio = new Servicio();
//	    Servicio servicioAnterior = new Servicio();
//	    ServicioDet detalleAnterior = null;
//	    ServicioDet detalle = null;
//	    Configuracion config = new Configuracion();
//	    Cliente origen = new Cliente();
//	    Cliente destino = new Cliente();
//	    Cliente origenAnterior = new Cliente();
//	    Cliente destinoAnterior=new Cliente();
//	    ClienteDAO cliD = new ClienteDAO();
//	    Bulto bulto = null;
//	    BultoDAO bD = null;
//	    ServicioDAO sDAO = null;
//	    ServicioDetalleDAO sDetDAO = null;
//	    Connection cnn = null;
//	    String idServDetAux = "";
//	    Boolean auxExisteEnBase = false, auxEsEditable = false;
//
//
//
//	    // traducir todos los json recibidos
//
//	    try {
//
//	        jServicio = Tools.JsonReciber(req, resp);
//	        JsonObject cabeceraServicio = jServicio.getAsJsonObject("servicio");
//	        JsonArray detalleServicio = jServicio.getAsJsonArray("servicioDet");
//	        JsonArray bultos = jServicio.getAsJsonArray("bultos");
//
//			log.info("============COMIENZA LA MODIFICACION DEL SERVICIO=============");
//
//	        log.debug("Bultos involucrados: " + bultos.toString());
//	        log.debug("Cabecera del Servicio: " + cabeceraServicio.toString());
//	        log.debug("Detalle del Servicio: " + detalleServicio.toString());
//
//	        // Abrir la conexion transaccionalmente.
//	        cnn =  Conex.getConnection(true);
//
//		    log.info("...Primero se comparan las cabeceras del servicio...");
//
//	        sDAO = new ServicioDAO(cnn);
//
//	        bD = new BultoDAO(cnn);
//
//	        //Cargo el id de Servicio
//			log.info("Cargo el id del servicio ");
//			log.debug("Id del servicio: " + cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
//
//	        servicio.setIdServicio(cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
//	        servicioAnterior.setIdServicio(servicio.getIdServicio());
//			//Carga el objeto servicio que esta grabado en el database
//
//			log.info("...Cargando el objeto servicio de la base de datos...");
//	        servicioAnterior=(Servicio) sDAO.CargarClase(servicioAnterior, usuarioLogin);
//
//
//
//			if(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString()!=null
//					&& !cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString().equals("")) {
//				origen.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString());
//				origen=(Cliente) cliD.CargarClase(origen, usuarioLogin);
//
//			}else{
//				origen.setIdCliente("");
//				origen.setNombre(cabeceraServicio.get(Colecciones.servicio.NOMBRECLIENTEREMITE).getAsString());
//				origen.setApellido(cabeceraServicio.get(Colecciones.servicio.APELLIDOCLIENTEREMITE).getAsString());
//				origen.setTelefono(cabeceraServicio.get(Colecciones.servicio.TELEFONOCLIENTEREMITE).getAsString());
//				origen.setCalle(""); origen.setNumero(""); origen.setPiso(""); origen.setDto("");
//				origen.setCodPost(""); origen.setLocalidad(""); origen.setProvincia(""); origen.setPais("");
//				origen.setTipoDoc(""); origen.setDocumento(""); origen.setEmail(""); origen.setBarrio("");
//			}
//			servicio.setOrigen(origen);
//
//			destino.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEDESTINO).getAsString());
//	        destino=(Cliente) cliD.CargarClase(destino, usuarioLogin);
//			servicio.setDestino(destino);
//
//			log.info("...Cargando el objeto servicio de la pantalla...");
//			//Cargo el resto de los datos de la cabecera
//			servicio.setNroservicio(cabeceraServicio.get(Colecciones.servicio.NROSERVICIO).getAsString());
//			servicio.setSeFracciona(cabeceraServicio.get(Colecciones.servicio.SEFRACCIONA).getAsBoolean());
//			servicio.setEsMudanza(cabeceraServicio.get(Colecciones.servicio.ES_MUDANZA).getAsBoolean());
//	        servicio.setEstadoDespacho(cabeceraServicio.get(Colecciones.servicio.ESTADODESPACHO).getAsString());
//			servicio.setEstadoCobro(cabeceraServicio.get(Colecciones.servicio.ESTADOCOBRO).getAsString());
//	        servicio.setNota(cabeceraServicio.get(Colecciones.servicio.NOTA).getAsString());
//	        servicio.setEmpresa(usuarioLogin.getEmpresa());
//	        servicio.setUser(usuarioLogin);
//	        servicio.setAlicDescuento(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_DESCUENTO).getAsDouble());
//	        servicio.setMontoDescuento(cabeceraServicio.get(Colecciones.servicio.MONTO_DESCUENTO).getAsDouble());
//	        servicio.setAlicIva(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_IVA).getAsDouble());
//	        servicio.setMontoIva(cabeceraServicio.get(Colecciones.servicio.MONTO_IVA).getAsDouble());
//	        servicio.setAlicSeguro(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_SEGURO).getAsDouble());
//	        servicio.setMontoSeguro(cabeceraServicio.get(Colecciones.servicio.MONTO_SEGURO).getAsDouble());
//	        servicio.setMontoServicio(cabeceraServicio.get(Colecciones.servicio.MONTO_SERVICIO).getAsDouble());
//	        servicio.setCantidadBultos(cabeceraServicio.get(Colecciones.servicio.CANTIDAD_BULTOS).getAsInt());
//	        servicio.setMontoTotal(cabeceraServicio.get(Colecciones.servicio.MONTO_TOTAL).getAsDouble());
//	        servicio.setCodigoRecorrido(cabeceraServicio.get(Colecciones.servicio.CODIGO_RECORRIDO).getAsString());
//	        servicio.setIdServicio(cabeceraServicio.get(Colecciones.servicio.ID).getAsString());
//
//	        //Si hubo cambio en la cabecera del servicio, guardo la nueva cabecera
//			log.debug("Servicio Nuevo: " + servicio.toString() );
//			log.debug("Servicio guardado: " + servicioAnterior.toString());
//
//	        if(!servicio.equals(servicioAnterior)) {
//				log.info("...Si hay diferencias entre los objetos cabecera, hubo una modificacion de datos entonces" +
//						"hay que actualizar en la base de datos... ");
//	        	sDAO.ModificarDatos(servicio, usuarioLogin);
//	        }
//
//	        // Cargar un array auxiliar con los idServDet de la base de datos. (hacerlo)
//			log.info("...ahora se carga un vector auxiliar con los idServDet de la base de datos...");
//	        List<auxIdServDet> detAux = new ArrayList<auxIdServDet>();
//
//	        sDetDAO = new ServicioDetalleDAO(cnn);
//	        detAux= sDetDAO.ListarUnicamenteIdServDet(req,resp,usuarioLogin,servicio.getIdServicio());
//
//	        log.debug("Vector auxiliar con los idServDet de la base de datos: " + detAux.toString());
//
//	        Integer auxLinea = 0;
//		    log.info("...ahora se comparan los detalles del servicio...");
//			log.debug("...comienzo a recorrer el array detalleServicio...");
//	        for (JsonElement detalleElement : detalleServicio) {
//	        	JsonObject detalleObj = detalleElement.getAsJsonObject();
//	        	log.debug("Detalle del servicio: " + detalleObj.toString());
//
//		    log.info("...valido idservdet del array recibido contra array auxiliar, si existe marcamos en el arrayAuxiliar...");
//	        	String idServDeJson = detalleObj.get("idServDet").getAsString();
//
//	        	for (auxIdServDet aux : detAux) {
//	        		detalleAnterior = new ServicioDet();
//					log.debug("IdServDet del detalle del servicio: " + aux.getIdServDet());
//					log.debug("IdServDet del detalle recibido: " + idServDeJson);
//					if(aux.getIdServDet().equals(idServDeJson)) {
//						aux.setExisteEnBase(true);
//						auxExisteEnBase = true;
//
//			        	log.info("...valido si el detalle del servicio es modificable...");
//						auxEsEditable = sDetDAO.EsEditableElDetalleDelServicio(req, resp, idServDeJson, usuarioLogin);
//						log.debug("...el detalle del servicio es modificable: " + auxEsEditable);
//
//						log.info("...Este paso se ignora si el registro es una cabecera de grupo...");
//						log.debug("...Es cabecera de grupo: " + detalleObj.get(Colecciones.servicioDet.ES_PRINCIPAL).getAsBoolean());
//						if(!detalleObj.get(Colecciones.servicioDet.ES_PRINCIPAL).getAsBoolean()) {
//							if(auxEsEditable) {
//				        		 log.info("...si no es princiapal actualizamos los datos del detalle del servicio...");
//								 log.debug("...se carga el id del detalle que viene en el json: " + idServDeJson);
//				        		detalleAnterior.setIdServDet(idServDeJson);
//								detalleAnterior = (ServicioDet) sDetDAO.CargarClase(detalleAnterior, usuarioLogin);
//								log.debug("...se carga el detalle del servicio: " + detalleAnterior.toString());
//								auxLinea = Integer.parseInt(detalleAnterior.getLineaDetalle());
//								log.debug("...en auxlinea se guarda la linea del detalle anterior: " + auxLinea);
//							}
//				        	break;
//
//						} else {
//							log.info("...Aqui esta ejecutando lo correspondiente a la cabecera del grupo...");
//							detalleAnterior.setIdServDet(idServDeJson);
//			        		detalleAnterior = (ServicioDet) sDetDAO.CargarClase(detalleAnterior, usuarioLogin);
//			        		auxLinea = Integer.parseInt(detalleAnterior.getLineaDetalle());
//			        		break;
//						}
//			        }
//				}
//
//
//
//	        	//Carga de clase con datos de pantalla
//
//		        detalle = new ServicioDet();
//
//		        //preguntar si es principal y dar de alta segun corresponda.
//		        cargarClaseConDatosPantalla(detalle, detalleObj, servicio);
//
//		        detalle.setLineaDetalle((String.valueOf(auxLinea)));
//		        detalle.setIdServDet(idServDeJson);
//
//
//
//
//		    // Comparamos objetos y si son distintos modificamos con clase de pantalla.
//    	        log.debug("detalleAnterior: " + detalleAnterior.toString());
//    	        log.debug("----detalle----: " + detalle.toString());
//
//    	        if(!detalleAnterior.equals(detalle)) {
//					log.info("..el detalle del servicio es distinto al detalle anterior cargado de la base de datos..");
//
//    	        	if(detalleAnterior.getIdServDet()==null) {
//    	        		log.info("...si el id del detalle anterior esta nulo, entonces se agrega el detalle al servicio...");
//    	        		detalle=(ServicioDet) sDetDAO.AgregarDatos(detalle, usuarioLogin);
//						log.debug("...se agrego el detalle del servicio: " + detalle.toString());
//
//    	        		log.info("...si el detalle no es una cabecera de grupo, entonces se agregan los bultos correspondientes... ");
//    	        		if (!detalleObj.get("principalengrupo").getAsBoolean()) {
//							log.debug("Agregando los bultos del detalle del servicio: " + detalle.toString());
//    	        	        AgregarBulto(cnn, usuarioLogin, bultos,detalle);
//    	        	    } else {
//							log.info("No se agregan los bultos del detalle del servicio, ya que es una cabecera de grupo...");
//    	        	        log.debug("El detalle es principal en grupo, no se agregan bultos para idServDet: " + detalle.getIdServDet());
//    	        	    }
//
//    	        	}else {
//
//
//
//    	        		//Cuando es una modificacion y todos los bultos del detalle del servicio estan en estado Pendiente
//    	        		//puedo preguntar si se modifico la cantidad de bultos y eliminar y generarlos de nuevo.
//    	        		//Pero si los bultos estan en estado Despachandose, ya no se puede tocar la cantidad de bultos, solamente se puede
//    	        		//Tocar los precios, por tal motivo deberia actualizar solamente el servdet.
//    	        		//Ahora si yo tengo bultos de ese detalle en estado En Camino o Realizado ya no puedo modificar nada.
//    	    	        log.info("Validando cantidad de bultos por estado para realizar la modificacion del detalle del servicio");
//						log.debug("Bultos Pendientes: " + detalleObj.get("campoP").getAsInt());
//						log.debug("Bultos Despachandose: " + detalleObj.get("campoD").getAsInt());
//						log.debug("Bultos En Camino: " + detalleObj.get("campoC").getAsInt());
//						log.debug("Bultos Realizado: " + detalleObj.get("campoR").getAsInt());
//    	    	        if(detalleObj.get("campoD").getAsInt()==0 && detalleObj.get("campoC").getAsInt()==0 && detalleObj.get("campoR").getAsInt()==0 ) {
//    	    	        	sDetDAO.ModificarDatos(detalle, usuarioLogin);
//    	    	        	boolean rehacerBultos = false;
//							if(detalleAnterior.getCantbultos() != detalle.getCantbultos()) {
//								rehacerBultos = true;
//								log.info("Cambio la cantidad de bultos del detalle del servicio, se regeneran los bultos para idServDet: " + detalle.getIdServDet());
//								log.debug("Antiguo cantidad de bultos: " + detalleAnterior.getCantbultos() + " - Nueva cantidad de bultos: " + detalle.getCantbultos());
//							}
//							if((detalleAnterior.getMontoTotal() != detalle.getMontoTotal()) && !rehacerBultos) {
//								rehacerBultos = true;
//								log.info("Cambio el monto total del detalle del servicio, se regeneran los bultos para idServDet: " + detalle.getIdServDet());
//								log.debug("Antiguo monto total: " + detalleAnterior.getMontoTotal() + " - Nuevo monto total: " + detalle.getMontoTotal());
//							}
//							if((detalleAnterior.getMontoSeguro()!= detalle.getMontoSeguro())&& !rehacerBultos) {
//								rehacerBultos = true;
//								log.info("Cambio el monto seguro del detalle del servicio, se regeneran los bultos para idServDet: " + detalle.getIdServDet());
//								log.debug("Antiguo monto seguro: " + detalleAnterior.getMontoSeguro() + " - Nuevo monto seguro: " + detalle.getMontoSeguro());
//							}
//							if((detalleAnterior.getValorDeclarado()!= detalle.getValorDeclarado()) && !rehacerBultos) {
//								rehacerBultos = true;
//								log.info("Cambio el valor declarado del detalle del servicio, se regeneran los bultos para idServDet: " + detalle.getIdServDet());
//								log.debug("Antiguo valor declarado: " + detalleAnterior.getValorDeclarado() + " - Nuevo valor declarado: " + detalle.getValorDeclarado());
//							}
//							if((detalleAnterior.getPeso()!= detalle.getPeso()) && !rehacerBultos) {
//								rehacerBultos = true;
//								log.info("Cambio el peso del detalle del servicio, se regeneran los bultos para idServDet: " + detalle.getIdServDet());
//								log.debug("Antiguo peso: " + detalleAnterior.getPeso() + " - Nuevo peso: " + detalle.getPeso());
//							}
//							if((detalleAnterior.getVolumen()!=detalle.getVolumen())&& !rehacerBultos) {
//								rehacerBultos = true;
//								log.info("Cambio el volumen del detalle del servicio, se regeneran los bultos para idServDet: " + detalle.getIdServDet());
//								log.debug("Antiguo volumen: " + detalleAnterior.getVolumen() + " - Nuevo volumen: " + detalle.getVolumen());
//							}
//
//							if(rehacerBultos) {
//								log.info("Se borran los bulto por idServDet: " + idServDeJson);
//								bD.BorrarBultosPorIdServDet(idServDeJson, usuarioLogin);
//								if (!detalleObj.get("principalengrupo").getAsBoolean()) {
//									log.debug("Se agregan los nuevos bultos: " + bultos.toString());
//									AgregarBulto(cnn, usuarioLogin, bultos, detalle);
//								} else {
//									log.debug("El detalle es principal en grupo, no se agregan bultos para idServDet: " + detalle.getIdServDet());
//									log.trace("Se ignora el proceso de regeneracion de bultos para el detalle con idServDet: " + detalle.toString());
//								}
//							}
//
//
//
//    	    	        } else {
//    	    	        	if(detalleObj.get("campoD").getAsInt()> 0 && detalleObj.get("campoC").getAsInt()==0 && detalleObj.get("campoR").getAsInt()==0 ) {
//    	    	        		sDetDAO.ModificarDatos(detalle, usuarioLogin);
//    	    	        	}
//    	    	        }
//
//    	        	}
//
//    	        }
//
//		    // cuando finalizo de recorrer todo el array de servdet
//	        }
//		    // elimino los servdet del array auxiliar que no estan marcados, ya que serian los servdet borrados. (hacerlo)
//		    log.info("Eliminando los servdet del array auxiliar que no estan marcados.");
//	        for (auxIdServDet aux : detAux) {
//	        	ServicioDet aBorrar = new ServicioDet();
//	        	if(!aux.isExisteEnBase()) {
//	        		aBorrar.setIdServDet(aux.getIdServDet());
//					log.debug("IdServDet a borrar: " + aBorrar.getIdServDet());
//	        		if(sDetDAO.BorrarDatos(aBorrar, usuarioLogin)) {
//	        			bD.BorrarBultosPorIdServDet(aux.getIdServDet(), usuarioLogin);
//	        		}
//	        	}
//	        }
//
//		    // doy de alta el array de bultos.
//
//	        log.info("Modificacion realizada con exito");
//	        cnn.commit();
//
//	 } catch(Exception e) {
//	    	log.error("Error al modificar el servicio " + e.getMessage() + " " + e.getCause());
//		    try {
//				cnn.rollback();
//			} catch (SQLException e1) {
//				log.error("Error al hacer rollback de una transaccion" );
//
//			}
//
//	    }finally {
//	    	Conex.close(cnn);
//	    }
//
//
//	}
//
	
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

	private static void AgregarBulto (Connection cnn, Usuario usuarioLogin, JsonArray Bultos, Object...param) throws SQLException {
		BultoDAO bD = new BultoDAO(cnn);
		
		String idServDet = "";
		String idServDetAux = "";
		ServicioDet detalle = null;

		for (int i = 0; i < param.length; i++) {
			switch(i) {
			case 0:
				try {
					log.debug("Parametros a dar de alta: " + param[i].toString());
					detalle = (ServicioDet) param[i];
					log.debug("Detalle convertido correctamente: " + detalle.toString());
				}catch(Exception e){
					log.error("Error al convertir el detalle a dar de alta: " + e.getMessage(), e);
				}
				break;
			case 1:
				idServDetAux= (String) param[i];
				break;


			}
		}

		log.info("Armo un map con la cantidad de bultos que hay por detalle de servicio");
		Map<String, Integer> cantPorIdServDet = Tools.contarRegistrosPorValor(Colecciones.bultos.ID_SERVDET, String.valueOf(Bultos));
		log.debug("Mapa con la cantidad de bultos por idServDet: " + cantPorIdServDet.toString());

		log.info("---Comienzo a recorrer el Json de Bultos para recrearlos en la base de datos---");
		for (JsonElement detalleElementBultos : Bultos) {
			 JsonObject detalleBultos = detalleElementBultos.getAsJsonObject();
			 	log.info("Se rearman los bultos porque se actualizo el detalle del servicio ");
			 	log.debug("idSerDet a reconstruir: " + detalle.getIdServDet());
			 	log.debug("id ServDet del jSon : " + detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString());
				log.trace("json de bultos recibido: " + detalleBultos.toString());

				double cantBultos = cantPorIdServDet.get(detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString());
				log.debug("Cantidad de bultos: " + cantBultos);

				double valorDeclaradoUnitario = detalle.getValorDeclarado()/cantBultos;
				log.debug("Valor declarado unitario: " + valorDeclaradoUnitario + " - Valor declarado: " + detalle.getValorDeclarado());

				double pesoUnitario = detalle.getPeso() / cantBultos;
				log.debug("Peso unitario: " + pesoUnitario + " - Peso declarado: " + detalle.getPeso());

				double volumenUnitario = detalle.getVolumen()/cantBultos;
				log.debug("Volumen unitario: " + volumenUnitario + " - Volumen declarado: "	+ detalle.getVolumen());

				double precioEnvioUnitario = detalle.getPrecioEnvio()/cantBultos;
				log.debug("Precio envio unitario: " + precioEnvioUnitario + " - Precio envio: " + detalle.getPrecioEnvio());

				double montoSeguroUnitario = detalle.getMontoSeguro()/cantBultos;
				log.debug("Monto seguro unitario: " + montoSeguroUnitario + " - Monto seguro: " + detalle.getMontoSeguro());

			 if(detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString().equals(detalle.getIdServDet())) {
				 
				 Bulto bultoAGuardar = new Bulto();
				 bultoAGuardar.setIdbultos(detalleBultos.get(Colecciones.bultos.ID).getAsString());
				 bultoAGuardar.setIdempresa(usuarioLogin.getEmpresa().getIdEmpresa());
 	             bultoAGuardar.setIdservdet(detalle.getIdServDet());
 	             bultoAGuardar.setIdservicio(detalleBultos.get(Colecciones.bultos.ID_SERVICIO).getAsString());
 	             bultoAGuardar.setIdubicacion(usuarioLogin.getUbicacion().getIdUbicacion());
 	         	 bultoAGuardar.setEstadodespacho("P");
 	             bultoAGuardar.setIdordencarga("");
 	             bultoAGuardar.setIdordencargadet("");
 	             bultoAGuardar.setNrocomprobante("");
				 bultoAGuardar.setValordeclarado(valorDeclaradoUnitario);
				 bultoAGuardar.setPeso(pesoUnitario);
				 bultoAGuardar.setVolumen(volumenUnitario);
				 bultoAGuardar.setPrecioenvio(precioEnvioUnitario);
				 bultoAGuardar.setMontoseguro(montoSeguroUnitario);

 	        	 bD.AgregarDatos(bultoAGuardar, usuarioLogin);

			 } else {
				 if(detalleBultos.get(Colecciones.bultos.ID_SERVDET).getAsString().equals(idServDetAux)) {
					 Bulto bultoAGuardar = new Bulto();
					 
					 bultoAGuardar.setIdbultos(detalleBultos.get(Colecciones.bultos.ID).getAsString());
					 bultoAGuardar.setIdempresa(usuarioLogin.getEmpresa().getIdEmpresa());
	 	             bultoAGuardar.setIdservdet(detalle.getIdServDet());
	 	             bultoAGuardar.setIdservicio(detalleBultos.get(Colecciones.bultos.ID_SERVICIO).getAsString());
	 	             bultoAGuardar.setIdubicacion(usuarioLogin.getUbicacion().getIdUbicacion());
	 	         	 bultoAGuardar.setEstadodespacho("P");
	 	             bultoAGuardar.setIdordencarga("");
	 	             bultoAGuardar.setIdordencargadet("");
	 	             bultoAGuardar.setNrocomprobante("");
					 bultoAGuardar.setValordeclarado(valorDeclaradoUnitario);
					 bultoAGuardar.setPeso(pesoUnitario);
					 bultoAGuardar.setVolumen(volumenUnitario);
					 bultoAGuardar.setPrecioenvio(precioEnvioUnitario);
					 bultoAGuardar.setMontoseguro(montoSeguroUnitario);

	 	        	 bD.AgregarDatos(bultoAGuardar, usuarioLogin);
				 }
			 }
		}
	}
	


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

		if(ser.getIdclienteremite() == null || ser.getIdclienteremite().equals("")
				|| ser.getIdclienteremite().equals("-")) {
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


	
