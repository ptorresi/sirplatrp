package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import colecciones.Colecciones;
import database.BultoDAO;
import database.ClienteDAO;
import database.Conex;
import database.MovilesDAO;
import database.OrdenCargaDetDAO;
import database.UbicacionDAO;
import entities.Bulto;
import entities.Cliente;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanBultosEstado;
import entities.beans.BeanBultosRecepcion;
import entities.beans.BeanConsultaBultos;
import tools.Tools;

public class ServicioEntregas implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioEntregas.class);

	
	public ServicioEntregas() {
		
	}

	public static void mostrarListaEntregas(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuarioLogin);
	    List<BeanBultosEstado> bultos = null;
		try {
			bultos = listarBultosEstado(usuarioLogin);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try {
	        req.setAttribute("bultos", bultos);
			req.getRequestDispatcher("entrega.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de entregas " 
					+ e.getMessage() + " " + e.getCause());
		}
		
	}
	
	public static List<BeanBultosEstado> listarBultosEstado(Usuario usuarioLogin) {
	    BultoDAO bultoDAO = new BultoDAO();
	    String idEmpresa = usuarioLogin.getEmpresa().getIdEmpresa();
	    List<BeanBultosEstado> bultos = bultoDAO.ListarBultosEstado(usuarioLogin, idEmpresa);

	    // Loguear la salida
	    if (bultos != null) {
	        for (BeanBultosEstado bulto : bultos) {
	            log.info("Bulto: " + bulto.toString());
	        }
	    } else {
	        log.error("La lista de bultos es nula.");
	    }

	    return bultos;
	}
	
	// "COLON 2124 - LOMAS DEL MIRADOR - BUENOS AIRES -!@ LOMAS DEL MILLON "

	public static void altaEntrega(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, SQLException {
	    HttpSession session = req.getSession();
	    session.setAttribute("usuariologin", usuarioLogin);
	    OrdenCargaDetDAO oDetDAO = new OrdenCargaDetDAO();
	    BultoDAO bd = new BultoDAO();
	    Bulto bulto = null;
	    
	    String id = "";
        String persona = "";
        String tipoDoc = "";
        String dni = "";
        String obs = "";
        String tipoEntrega = "";
	    
	    
	    
	    // Leer el cuerpo de la solicitud
	    StringBuilder requestBody = new StringBuilder();
	    try (BufferedReader reader = req.getReader()) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            requestBody.append(line);
	        }
	    }

	    // El cuerpo de la solicitud está en requestBody.toString()
	    String datosEnCuerpo = requestBody.toString();

	    // Puedes procesar los datos según sea necesario
	    System.out.println("Datos recibidos: " + datosEnCuerpo);

	    // Deserializar el JSON como un array
	    Gson gson = new Gson();
	    JsonArray jsonArray = gson.fromJson(datosEnCuerpo, JsonArray.class);

	    // Procesar cada elemento del array
	    for (JsonElement jsonElement : jsonArray) {
	        JsonObject jsonDatos = jsonElement.getAsJsonObject();

	        bulto = new Bulto();
	        bulto.setIdbultos(jsonDatos.get("idbulto").getAsString());
	        try {
		        bulto=(Bulto) bd.CargarClase(bulto, usuarioLogin);
		        
		        // Obtener los valores específicos que necesitas
		        id = bulto.getIdordencargadet();
		        persona = jsonDatos.get("recibio").getAsString();
		        tipoDoc = jsonDatos.get("tipoDni").getAsString();
		        dni = jsonDatos.get("documento").getAsString();
		        obs = "";
		        tipoEntrega = Colecciones.TIPO_ENTREGA_INDIVIDUAL;  // Reemplaza esto con el valor correcto
	
		     // Llamar a la función SeEntrego con los valores obtenidos
		        oDetDAO.SeEntrego(id, persona, tipoDoc, dni, obs, tipoEntrega);
		        
		        
	        }catch (SQLException ex){
	        	log.error("no se pudo cargar la clase del bulto: " + ex.getMessage() + ex.getCause());
	        }
	       
	        
	    }
	}

	public static void buscarBultos(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String tipoBusqueda, String valorBusqueda) {
	    List<BeanConsultaBultos> listaBultos = null;
	    BultoDAO bDAO = new BultoDAO();

	    try {
	        listaBultos = bDAO.ListarBultosPorEstado(usuarioLogin, tipoBusqueda, valorBusqueda);

	        Tools.JsonGenerator(resp, listaBultos);

	    } catch (Exception e) {
	        log.error("Error al buscar bultos: " + e.getMessage(), e);

	}

	}

}
