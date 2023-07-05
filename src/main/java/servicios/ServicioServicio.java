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
	        
	        servicio.setAlicSeguro(bServicio.getAlicSeguro());
	        servicio.setMontoSeguro(bServicio.getMontoSeguro());
	        servicio.setAlicIva(bServicio.getAlicIva());
	        servicio.setMontoIva(bServicio.getMontoIva());
	        servicio.setAlicDescuento(bServicio.getAlicDescuento());
	        servicio.setMontoDescuento(bServicio.getMontoDescuento());
	        
	        
	        //abrir transaccion
	        try {
				Connection cnn = Conex.getConnection(true);
				
				//guardar los datos de cabecera
				
				//servicio = sDAO.altaservicio(servicio);
				
				// devuelve el id_cabecera
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        
	        
	        
	        //for
	        //recorrer el detalle de servicio
	        // y generas un objeto detalle, le asignas el id Servicio
	        // y lo grabas
	        
	        
	        //Grabar los bultos
	        //grabas un registro por cada bulto
	        	//for   a 3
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
	
