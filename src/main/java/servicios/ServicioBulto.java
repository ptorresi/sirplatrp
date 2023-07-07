package servicios;

import java.io.Serializable;
import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import database.BultoDAO;
import entities.Bulto;
import entities.Usuario;

public class ServicioBulto implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioBulto.class);

	
	public ServicioBulto() {
		
	
	}
	
	public static boolean agregarBulto(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, Bulto bulto) throws SQLException {
	
		BultoDAO bDAO = new BultoDAO();
		Bulto bu = bulto;
		return bDAO.AgregarDatos(bu, usuarioLogin);
	}
	
}
