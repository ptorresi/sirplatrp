package servicios;

import java.io.IOException;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import database.ChoferDAO;
import entities.Chofer;
import entities.Usuario;
import tools.Tools;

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
	
	
	public static void agregarChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws IOException, ServletException, SQLException {
		//Defino objeto chofer
		Chofer chofer = new Chofer();
		
		//1 - Cargo los datos del formulario
		chofer = AsignarDatosChoferes(req, resp, usuarioLogin);
		//2 - Valido que el cliente cargado no exista
		
		if (ExisteChofer(req,resp,chofer)) { //Valida si el chofer esta repetido
				CargarListaChoferConError(req,resp); //muestro la lista de choferes con error
		}else {
				if( GuardarChofer(req,resp,chofer, usuarioLogin)){ //Guarda los datos del chofer
					mostrarListaChofer(req,resp, usuarioLogin);		//Muestra la lista con datos nuevos
				}
				
		}
				
					
					
				
			
		
	}
	
	private static void mostrarListaChofer(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
			HttpSession session = req.getSession();
			session.setAttribute("usuariologin", usuarioLogin);
		    req.setAttribute("listachoferes", cargarListaChoferes(usuarioLogin));
				
			try {
				req.getRequestDispatcher("choferes.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				
				log.error("Error al intentar mostrar la lista de clientes "
						+ e.getMessage() + " - " + e.getCause());
			}
				
					
			
		}
		


	

	private static void CargarListaChoferConError(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		
	}

	
	


	private static boolean GuardarChofer(HttpServletRequest req, HttpServletResponse resp, Chofer chofer, Usuario usuario) throws SQLException {
		boolean retorno = false;							//Inicializo Valor de Retorno
		ChoferDAO cDAO = new ChoferDAO();					//Inicializo el DAO de chofer
		Chofer chof = null;									//Inicializo Objeto Auxiliar
        
       
    	chof=(Chofer) (cDAO.AgregarDatos((Object) chofer, usuario));
    	
    	if(chof!=null) {
    		if(! chof.getIdChoferes().equals("")){
            	retorno=true;
            }
    	}
        
      
		
		return retorno;
	}


private static Chofer AsignarDatosChoferes (HttpServletRequest request, HttpServletResponse response, Usuario userLogin) {
	Chofer chof = new Chofer ();
		
		chof.setNombre(request.getParameter("txtNombre")); 
		chof.setApellido(request.getParameter("txtApellido")); 
		chof.setCalle(request.getParameter("txtCalle")); 
		chof.setNumero(request.getParameter("txtNumero")); 
		chof.setPiso(request.getParameter("txtPiso")); 
		chof.setDto(request.getParameter("txtDto"));
		chof.setLocalidad(request.getParameter("txtLocalidad")); 
		chof.setCodPost(request.getParameter("txtCodPost")); 
		chof.setProvincia(request.getParameter("txtProvincia")); 
		chof.setPais(request.getParameter("txtPais")); 
		chof.setTelefono(request.getParameter("txtTelefono")); 
		chof.setEmail(request.getParameter("txtMail")); 
		chof.setNroRegistro(request.getParameter("txtNroRegistro")); 
		chof.setCategoria(request.getParameter("txtCategoria")); 
		chof.setVencimiento(Tools.DarFormatoFecha(request.getParameter("txtVencimiento"))); 
		
		
		chof.setIdUbicacion(userLogin.getUbicacion().getIdUbicacion()); 
		chof.setUserName(userLogin.getUserName()); 
		chof.setIdEmpresa(userLogin.getEmpresa().getIdEmpresa()); 
		
		
		
	return chof;
}
private static boolean ExisteChofer(HttpServletRequest request, HttpServletResponse response, Chofer chofer) throws ServletException, IOException, SQLException {
	boolean existeChofer = false;				//Valor de Retorno de la funcion, devuelve verdadero si el chofer existe
	Chofer chofAux = new Chofer();				//Objeto chofer auxiliar
	ChoferDAO CD = new ChoferDAO();				//Objeto DAO de Chofer - maneja las conexiones a la base de datos.
	Usuario usuarioLogin = new Usuario();		//Objeto Usuario Logineado
	
	usuarioLogin = ServicioLogin.usuarioLogineado(request, response);	//Cargo el usuario logineado
	
	chofAux = CD.CargarClase(chofer.getNombre(), chofer.getApellido(), chofer.getNroRegistro(), usuarioLogin);
	if (chofAux!=null) {
		if(!chofAux.getIdChofer().equals("")) {
			existeChofer = true;
		}
	}
	
	return existeChofer;
}

}