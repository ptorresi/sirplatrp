package servicios;

import java.io.IOException;
import java.io.Serializable;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import database.ClienteDAO;
import entities.Cliente;
import entities.Usuario;


public class ServicioCliente implements Serializable {

	
	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioCliente.class);

	public ServicioCliente() {
		
	}
	
	public static void mostrarListaCliente (HttpServletRequest req, HttpServletResponse res, Usuario usuario){
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuario);
	    req.setAttribute("listaclientes", cargarListaClientes(usuario));
			
		try {
			req.getRequestDispatcher("clientes.jsp").forward(req, res);
		} catch (ServletException | IOException e) {
			// TODO Auto-generated catch block
			log.error("Error al intentar mostrar la lista de clientes "
					+ e.getMessage() + " - " + e.getCause());
		}
			
				
		
	}
	
	
	
	@SuppressWarnings("unchecked")
	private static List<Cliente> cargarListaClientes(Usuario usuarioLogin) {
		ClienteDAO cD = new ClienteDAO();
		return (List<Cliente>) cD.Listar(usuarioLogin);
	}

}
