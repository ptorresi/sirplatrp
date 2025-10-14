package servicios;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import database.ClienteDAO;
import database.UsuarioDAO;
import entities.Cliente;
import entities.Usuario;
import web.sirplaTransporteServletLogin;

public class ServicioLogin {

	private static final Logger log = Logger.getLogger(ServicioLogin.class);
	public ServicioLogin() {

	}

	public static void iniciarPrograma (HttpServletRequest req, HttpServletResponse res, Usuario usuarioLogin) {
		
		
		if(usuarioLogin.getTipoPermiso()==Colecciones.TIPOPERMISO_ADMINISTRADOR) {
			//ServicioCliente.mostrarListaClienteServerSide(req, res, usuarioLogin);
			ServicioServicio.mostrarListaServicio(req,res,usuarioLogin);
		}
		if(usuarioLogin.getTipoPermiso()==Colecciones.TIPOPERMISO_SUPERUSUARIO) {
			//ServicioCliente.mostrarListaClienteServerSide(req, res, usuarioLogin);
			//ServicioCliente.mostrarListaClienteServerSide(req, res, usuarioLogin);
			ServicioServicio.mostrarListaServicio(req,res,usuarioLogin);
		}
		if(usuarioLogin.getTipoPermiso()==Colecciones.TIPOPERMISO_USUARIO) {
			//ServicioCliente.mostrarListaClienteServerSide(req, res, usuarioLogin);
			//ServicioCliente.mostrarListaClienteServerSide(req, res, usuarioLogin);
			ServicioServicio.mostrarListaServicio(req,res,usuarioLogin);

		}
		
	}

	
	public static Usuario usuarioLogineado(HttpServletRequest req, HttpServletResponse res) throws SQLException {
		
		Usuario usuarioLogin = (Usuario) req.getSession().getAttribute("usuariologin");
		UsuarioDAO uD = new UsuarioDAO();
		
		usuarioLogin.setIdUsuario(usuarioLogin.getIdUsuario());
		
		usuarioLogin = uD.CargarClase(usuarioLogin);
		log.info("Se cargo la clase usuario: " + usuarioLogin.toString());
		
		return usuarioLogin;
	}
	
}
