package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.bcel.generic.IF_ACMPEQ;
import org.apache.log4j.Logger;


import com.google.gson.*;


import colecciones.Colecciones;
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
	
	public static void altaNuevoServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	    BeanServicio bServicio = new BeanServicio();
	    JsonObject jServicio = new JsonObject();
	    Servicio servicio = new Servicio();
	    Configuracion config = new Configuracion();
	    Cliente origen = new Cliente();
	    Cliente destino = new Cliente();
	    ClienteDAO cliD = new ClienteDAO();
	    ServicioDAO sDAO = new ServicioDAO();
	    ServicioDetalleDAO sDetDAO = new ServicioDetalleDAO();
	    
	    try {
	      
	        jServicio = Tools.JsonReciber(req, resp);
	        JsonObject cabeceraServicio = jServicio.getAsJsonObject("servicio");
	        JsonArray detalleServicio = jServicio.getAsJsonArray("servicioDet");
	        
	        
	        
	        log.debug(cabeceraServicio.toString());
	        log.debug(detalleServicio.toString());
	        
	        //Pedir numero de servicio
	        
	        String numeroServicio=ServicioConfiguracion.nuevoNumeroServicio(usuarioLogin);
	        //String fecha =
	        //Aqui hay que armar los datos de servicio cabecera
	        servicio.setAlicDescuento(sDAO.);
	        //servicio.setNroservicio(numeroServicio);
	       
	        origen.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEREMITE).getAsString());
	        try {
				origen=(Cliente) cliD.CargarClase(origen, usuarioLogin);
			} catch (SQLException e) {
				destino.setNombre("N/D");
				log.error("Error al cargar lo datos del remitente" + e.getMessage()+ " " + e.getCause());
			}
	        
	        servicio.setOrigen(origen);
	        
	        
	        destino.setIdCliente(cabeceraServicio.get(Colecciones.servicio.IDCLIENTEDESTINO).getAsString());
	        try {
	        	destino=(Cliente) cliD.CargarClase(origen, usuarioLogin);
			} catch (SQLException e) {
				origen.setNombre("N/D");
				log.error("Error al cargar lo datos del remitente" + e.getMessage()+ " " + e.getCause());
			}
	        
	        servicio.setDestino(destino);
	        //..
	       // servicio.setFechasolicitud((Date) Tools.DiaDeHoy());
	        servicio.setNroservicio(numeroServicio);
	        servicio.setMontoTotal(cabeceraServicio.get(Colecciones.servicio.MONTO_TOTAL).getAsDouble());
	        
	        //..
	        
	        servicio.setAlicSeguro(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_SEGURO).getAsDouble());
	        servicio.setMontoSeguro(cabeceraServicio.get(Colecciones.servicio.MONTO_SEGURO).getAsDouble());
	        servicio.setAlicIva(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_IVA).getAsDouble());
	        servicio.setMontoIva(cabeceraServicio.get(Colecciones.servicio.MONTO_IVA).getAsDouble());
	        servicio.setAlicDescuento(cabeceraServicio.get(Colecciones.servicio.PORCENTAJE_DESCUENTO).getAsDouble());
	        servicio.setMontoDescuento(cabeceraServicio.get(Colecciones.servicio.MONTO_DESCUENTO).getAsDouble());
	        servicio.setCantidadBultos(cabeceraServicio.get(Colecciones.servicio.CANTIDAD_BULTOS).getAsInt());
	        servicio.setNota(cabeceraServicio.get(Colecciones.servicio.NOTA).getAsString());
	        servicio.setEstadoCobro(cabeceraServicio.get(Colecciones.servicio.ESTADOCOBRO).getAsString());
	        servicio.setEstadoDespacho(cabeceraServicio.get(Colecciones.servicio.ESTADODESPACHO).getAsString());
	        servicio.setSeFracciona(cabeceraServicio.get(Colecciones.servicio.SEFRACCIONA).getAsBoolean());
	        
	        //abrir transaccion
	        try {
	        	Connection cnn = null;
	        	cnn = Conex.getConnection(true);
	        	sDAO.setConnTrans(cnn);
				//guardar los datos de cabecera
				
	        	
	        	 servicio = (Servicio) sDAO.AgregarDatos(servicio, usuarioLogin);

	        	    // Obtener el ID de la cabecera del servicio
	        	    String idCabeceraServicio = servicio.getIdServicio();

	        	    for (JsonElement detalleElement : detalleServicio) {
	        	        JsonObject detalleObj = detalleElement.getAsJsonObject();

	        	        ServicioDet detalle = new ServicioDet();
		        	    String idServDet = detalle.getIdServDet();

	        	        // Asignar valores al objeto Detalle
	        	        detalle.setIdServicio(idCabeceraServicio);
	        	        detalle.setAlto(detalleObj.get(Colecciones.servicioDet.ALTO).getAsDouble());
	        	        detalle.setAncho(detalleObj.get(Colecciones.servicioDet.ANCHO).getAsDouble());
	        	        detalle.setCantidad(detalleObj.get(Colecciones.servicioDet.CANTIDAD).getAsDouble());
	        	        detalle.setDescripcionenvio(detalleObj.get(Colecciones.servicioDet.DESCRIPCIONENVIO).getAsString());
	        	        //aca iria empresa, no sabria como ponerla
	        	        detalle.setEmpresa(servicio.getEmpresa());
	        	        detalle.setIdListaPeso(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_PESO).getAsString());
	        	        detalle.setIdListaValor(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VALOR).getAsString());
	        	        detalle.setIdListaVol(detalleObj.get(Colecciones.servicioDet.ID_LISTA_POR_VOLUMEN).getAsString());
	        	        detalle.setIdServDet(idServDet);
	        	        detalle.setLargo(detalleObj.get(Colecciones.servicioDet.LARGO).getAsDouble());
	        	        detalle.setLineaDetalle(detalleObj.get(Colecciones.servicioDet.LINEADETALLE).getAsString());
	        	        detalle.setMontoDescuento(detalleObj.get(Colecciones.servicioDet.MONTODESCUENTO).getAsDouble());
	        	        detalle.setMontoSeguro(detalleObj.get(Colecciones.servicioDet.MONTOSEGURO).getAsDouble());
	        	        detalle.setMontoTotal(detalleObj.get(Colecciones.servicioDet.MONTOTOTAL).getAsDouble());
	        	        detalle.setPeso(detalleObj.get(Colecciones.servicioDet.PESO).getAsDouble());
	        	        detalle.setPorcentajeDto(detalleObj.get(Colecciones.servicioDet.PORCENTAJEDTO).getAsDouble());
	        	        detalle.setPorcentajeSeguro(detalleObj.get(Colecciones.servicioDet.PORCENTAJESEGURO).getAsDouble());
	        	        detalle.setPrecioEnvio(detalleObj.get(Colecciones.servicioDet.PRECIOENVIO).getAsDouble());
	        	        detalle.setPrecioPeso(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_PESO).getAsDouble());
	        	        detalle.setPrecioValor(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_VALOR).getAsDouble());
	        	        detalle.setPrecioVol(detalleObj.get(Colecciones.servicioDet.PRECIO_POR_VOLUMEN).getAsDouble());
	        	        detalle.setReferencia(detalleObj.get(Colecciones.servicioDet.REFERENCIA).getAsString());
	        	        detalle.setSeCobro(detalleObj.get(Colecciones.servicioDet.SECOBRO).getAsBoolean());
	        	        detalle.setSeDespacho(detalleObj.get(Colecciones.servicioDet.SEDESPACHO).getAsBoolean());
	        	        detalle.setValorDeclarado(detalleObj.get(Colecciones.servicioDet.VALORDECLARADO).getAsDouble());
	        	        detalle.setVolumen(detalleObj.get(Colecciones.servicioDet.VOLUMEN).getAsDouble());
	        	        

	        	        
	        	        // Agregar el detalle a la base de datos
	        	        sDetDAO.AgregarDatos(detalle, usuarioLogin);
	        	        
	        	        for (int i = 1; i <= servicio.setCantidadBultos(); i++) {
	        	            String numeroBulto = numeroServicio + " - " + i;

	        	            
	        	            sDAO.AgregarBulto(servicio.getNroservicio(), numeroBulto, usuarioLogin);
	        	        }
	        	    }

	        	    // Cerrar transacción
	        	    cnn.commit();
	        	    log.debug("Transacción completada con éxito");				
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
			}
	        
	        
	        
	      
	        // y generas un objeto detalle, le asignas el id Servicio
	        
	        
	        
	        //Grabar los bultos
	        //grabas un registro por cada bulto con uun buble for
	        	//for   
	        	//	numero de servicio + " - " + i del for
	        
	        	//cierra for de bulto
	        //cierra for de detalle
	        
	        //commit transaccion
	        
	        
	        
	    } catch (IOException e) {
	        e.printStackTrace();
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







@SuppressWarnings("unchecked")
public static void nuevoServicio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	
	List<Cliente>Clientes = new ArrayList<Cliente>();
	ClienteDAO cDAO = new ClienteDAO();
	
	//Clientes=(List<Cliente>) cDAO.Listar(usuarioLogin);
	
	HttpSession session = req.getSession();
	session.setAttribute("usuario", usuarioLogin);
	session.setAttribute("clientes", Clientes);
	
	try {
		req.getRequestDispatcher("nuevoservice.jsp").forward(req, resp);
	} catch (ServletException | IOException e) {
		log.error("Error al intentar mostrar la lista de servicio " 
				+ e.getMessage() + " " + e.getCause());
	}
	
	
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
	
}
	
