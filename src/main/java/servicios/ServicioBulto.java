package servicios;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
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
	public static boolean agregarBultoADespacho(String idDespacho, String idDespachoDet, String idBulto, Connection cnn) throws SQLException {
		boolean retorno = false;
		
		BultoDAO bD = new BultoDAO();
		bD.setConnTrans(cnn);
		if(bD.ModificarDatos(idBulto, idDespacho, idDespachoDet)) {
			log.info("se actualizo el id de despacho y despachodet en bultos");
			if(idDespacho.isBlank() || idDespacho.isEmpty()) {
				cambiarEstadoBultoEnServicio(idBulto,Colecciones.ESTADO_SERVICIO.Pendiente , cnn);
				log.info("Se cambio el estado del bulto a pendiente");
			} else {
				cambiarEstadoBultoEnServicio(idBulto,Colecciones.ESTADO_SERVICIO.Despachandose , cnn);
				log.info("Se cambio el estado del bulto a despachando");
			}
			
			retorno=true;
			log.debug("Se actualizaron los id de despacho y despachodet en bultos");
		}
		
		return retorno;
	}

	/**
	 * FUNCION QUE BORRA EL DATO DEL DESPACHO EN LA TABLA DE BULTO
	 * 
	 */
	public static boolean quitarBultoDeDespacho(String idBulto, Connection cnn, Usuario usuarioLogin) throws SQLException {
		
		return ServicioBulto.agregarBultoADespacho("","",idBulto,cnn);
		
		
	}
	
	public static boolean cambiarEstadoBultoEnServicio(String idBulto, Colecciones.ESTADO_SERVICIO estado, Connection cnn) {
		boolean retorno = false;
		BultoDAO bD = new BultoDAO(cnn);
		
		retorno = bD.ModificarDatos(idBulto, estado);
		
		
		return retorno;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<Bulto> bultosDeDespacho(String idDespacho, Usuario usuarioLogin) throws SQLException {
		List<Bulto> bultos = new ArrayList<Bulto>();
		BultoDAO bD = new BultoDAO();
		Bulto bulto = new Bulto();
		
		try {
			bultos=(List<Bulto>) bD.Listar(idDespacho, usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar el array de Bultos " + e.getMessage() + " " + e.getCause());
			bultos=null;
			throw new SQLException("Error al generar el array de Bultos");
		}
		
		return bultos;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<Bulto> bultosDeDespacho(String idDespacho, Usuario usuarioLogin, Connection cnn) throws SQLException {
		List<Bulto> bultos = new ArrayList<Bulto>();
		BultoDAO bD = new BultoDAO(cnn);
		Bulto bulto = new Bulto();
		
		try {
			bultos=(List<Bulto>) bD.Listar(idDespacho, usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar el array de Bultos " + e.getMessage() + " " + e.getCause());
			bultos=null;
			throw new SQLException("Error al generar el array de Bultos");
		}
		
		return bultos;
	}

	public static boolean existenBultosPendientesEnServicio(String idServicio, String idServicioDet, Connection cnn,
			Usuario usuarioLogin) {
		
		boolean retorno = false;
		BultoDAO bD = new BultoDAO();
		
		if(bD.contarPorDetalleNoEntregado(idServicioDet)>0 && bD.contarPorServicioNoEntregado(idServicio)>0) {
			retorno = true;
			
		}
		
		return retorno;
		
	}
	
	 
}
