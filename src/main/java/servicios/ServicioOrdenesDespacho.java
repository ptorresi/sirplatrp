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

import colecciones.Colecciones;
import colecciones.Colecciones.OrdenCarga;
import database.BultoDAO;
import database.ConfiguracionDAO;
import database.OrdenCargaDAO;
import database.ServicioDAO;
import entities.*;
import entities.beans.BeanBultosDespacho;
import entities.beans.BeanServicio;
import tools.Tools;

public class ServicioOrdenesDespacho implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger log= Logger.getLogger(ServicioOrdenesDespacho.class);
	

	public ServicioOrdenesDespacho() {
		
	}
	
	
	public static void listarOrdenesPendientes(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		OrdenCargaDAO ocD = new OrdenCargaDAO();
		List<entities.OrdenCarga> ordenesCarga = new ArrayList<entities.OrdenCarga>();
		
		ordenesCarga=ocD.Listar(usuarioLogin, "P");
		
		HttpSession session = req.getSession();
		session.setAttribute("listaOrdenes", ordenesCarga);
		
		try {
			req.getRequestDispatcher("despacho.jsp").forward(req,resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de Envios Pendientes " + e.getMessage() + " " + e.getCause());
		}
	}

	public static void listarOrdenesEnTransito(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}

	public static void listarOrdenesRealizadas(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		// TODO Auto-generated method stub
		
	}


	public static void abrirNuevaOrden(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		
		String nroDespacho = ServicioConfiguracion.nuevoNumeroDespacho(usuarioLogin);
		String fechaHoy=Tools.FechaDeHoy();
		String tipoABM = "A";
		
		HttpSession session = req.getSession();
		//Aqui tengo que pasarle el numero nuevo y la fecha
			
			try {
				req.setAttribute("nuevoDespachoTipoABM", tipoABM);
				req.setAttribute("nroDespacho", nroDespacho);
				req.setAttribute("fechaHoy",fechaHoy);
				req.getRequestDispatcher("nuevodespacho.jsp").forward(req, resp);
			} catch (ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
	}


	public static void listarBultosPendientes(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		BultoDAO bD = new BultoDAO();
		bultos=bD.ListarBultosSinDespachar(usuarioLogin);
		try {
			Tools.JsonGenerator(resp, bultos);
		} catch (IOException e) {
			log.error("Error al generar el listado de bultos pendientes" + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
	}


	public static void ListarServiciosPendientes(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		List<BeanServicio> servicios = new ArrayList<BeanServicio>();
		ServicioDAO sD = new ServicioDAO();
		try {
			servicios=sD.Listar(usuarioLogin, "P");
			Tools.JsonGenerator(resp, servicios);
		} catch (SQLException e) {
			log.error("Error al generar el listado de Servicios " + e.getMessage() + " " + e.getCause());
		} catch (IOException e) {
			log.error("Error de IO al generar el listado de Servicios " + e.getMessage() + " " + e.getCause());
			
		}
		
	}


	public static void agregarBultosPorServicio(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		String idServ = req.getParameter("idServ");
		List<BeanBultosDespacho> bultos = new ArrayList<BeanBultosDespacho>();
		BultoDAO bD = new BultoDAO();
		bultos=bD.ListarBultosSinDespachar(usuarioLogin, idServ);
		try {
			Tools.JsonGenerator(resp, bultos);
		} catch (IOException e) {
			log.error("Error al generar el listado de bultos pendientes" + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
		
	}

}
