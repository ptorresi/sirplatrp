package web;

import java.io.IOException;
import java.sql.SQLException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import database.Conex;
import database.UsuarioDAO;
import entities.Usuario;
import servicios.ServicioLogin;


@WebServlet("/sirplaTransporteServletLogin")
public class sirplaTransporteServletLogin extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getLogger(sirplaTransporteServletLogin.class);

	public sirplaTransporteServletLogin() {
	  super();
	}
	
	protected void doDelete(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
    	
    }

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
	}
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		String accion = req.getParameter("accion");
		String userName = req.getParameter("username");
		String password = req.getParameter("password");
		String empresa = req.getParameter("empresas");
		
		log.debug("Validando Usuarios");
		
		//Conex.inicializarPool();
		
		if (accion != null) {
			if(accion.equals("validar")) {
				Usuario usuarioLogin = new Usuario();
				UsuarioDAO uD = new UsuarioDAO();
				try {
					log.debug("Se carga la clase de usuario con el username, el password y la empresa");
					usuarioLogin =uD.PermitirAcceso(userName, password, empresa);
					if(usuarioLogin.getIdUsuario()!=null) {
						log.debug("Si el usuario existe es un inicio correcto");
						inicioCorrecto(req,res,usuarioLogin);
						
					}else {
						log.debug("Si el usuario no existe es un inicio incorrecto");
						inicioIncorrecto(req,res);
					}
				} catch (SQLException e) {
					log.error("Error al cargar el usuario en el login");
					inicioIncorrecto(req,res);
				}
			}
		}
	}

	private void inicioIncorrecto(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		 HttpSession session = req.getSession();
	     req.setAttribute("tieneerror", "si");
	     req.setAttribute("mensajeerror", "Verifique los datos ingresados");
	     req.getRequestDispatcher("index.jsp").forward(req, res);
	}

	private void inicioCorrecto(HttpServletRequest req, HttpServletResponse res, Usuario usuarioLogin) throws ServletException, IOException {
		ServicioLogin.iniciarPrograma(req, res, usuarioLogin);
		
	}
	
	
}
