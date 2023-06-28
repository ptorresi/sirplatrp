package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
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

import com.google.gson.Gson;

import database.BultoDAO;
import database.ClienteDAO;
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
	    Servicio servicio = new Servicio();
	    Configuracion config = new Configuracion();
	    Cliente origen = new Cliente();
	    Cliente destino = new Cliente();
	    ClienteDAO cliD = new ClienteDAO();
	    
	    try {
	      
	        bServicio = Tools.JsonReciber(req, BeanServicio.class);
	        
	        log.debug(bServicio.toString());
	        
	        //Pedir numero de servicio
	        
	        String numeroServicio=ServicioConfiguracion.nuevoNumeroServicio(usuarioLogin);
	       
	        //Aqui hay que armar los datos de servicio cabecera
	        
	        servicio.setNroservicio(numeroServicio);
	       
	        origen.setIdCliente(bServicio.getIdclienteremite());
	        try {
				origen=(Cliente) cliD.CargarClase(origen, usuarioLogin);
			} catch (SQLException e) {
				origen.setNombre("N/D");
				log.error("Error al cargar lo datos del remitente" + e.getMessage()+ " " + e.getCause());
			}
	        
	        servicio.setOrigen(origen);
	        
	        
	        
	        servicio.setDestino(destino);
	        //..
	        //..
	        servicio.setAlicSeguro(bServicio.getAlicSeguro());
	        
	        //armar los datos de servicio detalle
	        
	        List<ServicioDet>detalles = new ArrayList<ServicioDet>();
	        ServicioDet detalle = new ServicioDet();
	        
	        
//	        for(int i = 0; i < bServicio.getDetalle().length; i++) {
//	            bServicio.getDetalle().getPeso();
//	        }
//	        
	    
//	    import com.google.gson.Gson;
//
//	    public class Main {
//	        public static void main(String[] args) {
//	            String json = "[\"elemento1\",\"elemento2\",\"elemento3\"]";
//
//	            Gson gson = new Gson();
//	            String[] array = gson.fromJson(json, String[].class);
//
//	            for (String elemento : array) {
//	                System.out.println(elemento);
//	            }
//	        }
//	    }


	    
	        
	        
	        
	        
	        //abrir transaccion
	        
	        //guardar los datos de cabecera
	        
	        //recorrer el detalle
	        
	        //Grabar los bultos
	        
	        //grabar datos detalle.
	        
	        //cerrar transaccion
	        
	        
	        
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}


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
	
