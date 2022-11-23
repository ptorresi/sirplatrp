package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import colecciones.Colecciones;
import database.ClienteDAO;
import database.UsuarioDAO;
import database.ChoferDAO;
import entities.Chofer;
import entities.Cliente;
import entities.Usuario;

public class ServicioChofer implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioChofer.class);

	
public ServicioChofer() {
		
	}
	
	public static void mostrarListaChoferes(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuarioLogin", usuarioLogin);
		req.setAttribute("listaChoferes", cargarListaChoferes(usuarioLogin));
		
		try {
			req.getRequestDispatcher("choferes.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar l a lista de Choferes " 
					+ e.getMessage() + " " + e.getCause());
		}
	}




	@SuppressWarnings("unchecked")
	private static Object cargarListaChoferes(Usuario usuarioLogin) {
		ChoferDAO chD = new ChoferDAO();
		List<Chofer> choferes = new ArrayList<Chofer>();
		
		try {
			choferes = (List<Chofer>) chD.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Choferes " + e.getMessage() + " " + e.getCause());
			
		}
		
		
		return choferes;
	}
	
	
	public static void agregarCliente(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		//Defino objeto chofer
		Chofer chofer = new Chofer();
		//Recupero el chofer logineado
		Usuario usuarioLogin = null;
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		//1 - Cargo los datos del formulario
		chofer = AsignarDatosChofer(req, resp);
		//2 - Valido que el cliente cargado no exista
		
				try {
					if (ExisteChofer(req,resp,chofer)) {
						CargarListaChoferConError(req,resp);
					}else {
						if( GuardarChofer(req,resp,chofer, usuarioLogin)){
							mostrarListaChofer(req,resp, usuarioLogin);
						}
						
					}
				} catch (ServletException | IOException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		
	}
	
	private static void mostrarListaChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}

	private static boolean GuardarChofer(HttpServletRequest req, HttpServletResponse resp, Chofer chofer,
			Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		return false;
	}

	private static void CargarListaChoferConError(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		
	}

	private static boolean ExisteChofer(HttpServletRequest req, HttpServletResponse resp, Chofer chofer) {
		// TODO Auto-generated method stub
		return false;
	}

	private static Chofer AsignarDatosChofer(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		return null;
	}

	@SuppressWarnings("unused")
	private static boolean GuardarCliente(HttpServletRequest req, HttpServletResponse resp, Chofer chofer, Usuario usuario) {
		boolean retorno = false;
		ChoferDAO cDAO = new ChoferDAO();
		Chofer chof = null;
        
        try {
        	chof=(Chofer) (cDAO.AgregarDatos((Object) chof, usuario));
            if(! chof.getIdChofer().equals(null)) {
            	retorno=true;
            }
        } catch (SQLException ex) {
            //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
        	log.error("Error al intentar guardar un chofer " + ex.getMessage() + " " + ex.getCause());
        
        }
        
		
		return retorno;
	}
}
}}
private static Chofer AsignarDatosChoferes (HttpServletRequest request, HttpServletResponse response) {
	Chofer chof = new Chofer ();
		
		chof.setNombre(request.getParameter("txtNombre")); 
		chof.setApellido(request.getParameter("txtApellido")); 
		chof.setCalle(request.getParameter("txtCalle")); 
		chof.setNumero(request.getParameter("txtNum")); 
		chof.setPiso(request.getParameter("txtPiso")); 
		chof.setDto(request.getParameter("txtDepto"));
		chof.setLocalidad(request.getParameter("txtLocalidad")); 
		chof.setCodPost(request.getParameter("txtCodigoPostal")); 
		chof.setProvincia(request.getParameter("txtProvincia")); 
		chof.setPais(request.getParameter("txtPais")); 
		chof.setTelefono(request.getParameter("txtTelefono")); 
		chof.setEmail(request.getParameter("txtMail")); 
		chof.setNroRegistro(request.getParameter("txtNroRegistro")); 
		chof.setCategoria(request.getParameter("txtCategoria")); 
		chof.setVencimiento(request.getParameter("txtVencimiento")); 
		chof.setIdUbicacion(request.getParameter("txtIdUbic")); 
		chof.setUserName(request.getParameter("txtUsername")); 
		chof.setIdEmpresa(request.getParameter("txtIdEmpresa")); 
		
		
		
		if(request.getParameter("tdp").equals("USERNAME")) {
			chof.setNombreFantasia(request.getParameter("txtNombre"));
		}
		
	return chof;
}
private static boolean ExisteChofer1(HttpServletRequest request, HttpServletResponse response, Chofer chofer) throws ServletException, IOException, SQLException {
	boolean existeChofer = false;
	Chofer chofAux = new Chofer();
	ChoferDAO CD = new ChoferDAO();
	Usuario usuarioLogin = new Usuario();
	
	usuarioLogin = ServicioLogin.usuarioLogineado(request, response);
	
	chofAux = CD.CargarClase(chofer.getTipoDoc(), chofer.getDocumento(), usuarioLogin);
	if (chofAux!=null) {
		if(!chofAux.getIdChofer().isEmpty()) {
			existeChofer = true;
		}
	}
	
	return existeChofer;
}

}