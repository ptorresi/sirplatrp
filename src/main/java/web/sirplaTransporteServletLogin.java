package web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import database.UsuarioDAO;
import entities.Usuario;


@WebServlet("/sirplaTransporteServletLogin")
public class sirplaTransporteServletLogin extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	private static final Logger logger = LogManager.getLogger(sirplaTransporteServletLogin.class);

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
		
		logger.debug("Validando Usuario");
	
		if (accion != null) {
			if(accion.equals("validar")) {
				Usuario usuarioLogin = new Usuario();
				UsuarioDAO uD = new UsuarioDAO();
				try {
					usuarioLogin =uD.PermitirAcceso(userName, password, empresa);
					if(usuarioLogin!=null) {
						inicioCorrecto(req,res,usuarioLogin);
						
					}else {
						inicioIncorrecto(req,res);
					}
				} catch (SQLException e) {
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
		
		
	}
	
	
}
