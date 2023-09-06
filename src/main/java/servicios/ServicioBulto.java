package servicios;

import java.io.Serializable;
import java.sql.Connection;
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
	
	
	//FUNCION QUE ACTUALIZA LOS ID DE DESPACHO Y DESPACHODET EN LA TABLA DE BULTOS
	public static boolean agregarBultoADespacho(String idDespacho, String idDespachoDet, String idBulto, Usuario usuarioLogin, Connection cnn) throws SQLException {
		boolean retorno = false;
		Bulto bult = new Bulto();
		BultoDAO bD = new BultoDAO();
		if(cnn!=null) {
			bD.setConnTrans(cnn);
		}	
		
		
		bult.setIdbultos(idBulto);
		bult=(Bulto) bD.CargarClase(bult, usuarioLogin);
		
		bult.setIdordencarga(idDespacho);
		bult.setIdordencargadet(idDespachoDet);
		
		if(bD.ModificarDatos(bult, usuarioLogin)) {
			retorno=true;
			log.debug("Se actualizaron los id de despacho y despachodet en bultos");
		}
		
		return retorno;
	}
}
