package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.*;

import org.apache.log4j.Logger;

import com.google.gson.Gson;

import colecciones.Colecciones;
import database.Conex;
import database.ConfiguracionDAO;
import database.UbicacionDAO;
import database.UsuarioDAO;
import entities.Cliente;
import entities.Configuracion;
import entities.Empresa;
import entities.Ubicacion;
import entities.Usuario;
import tools.Tools;


public class ServicioConfiguracion implements Serializable {
/**
 * La configuracion de mascara se guarda de la siguiente forma:
 * 
 * 		- tres grupos que pueden ir en cualquier orden y 
 * 			dependiendo del codigo es lo que hacien
 * 
 * 		- Los codigos estan separados con "-" (guion medio)
 * 
 * 		- Los codigos que tienen una @(arroba) delante equivalen
 * 			a otra cosa.
 * 
 * 		- Los codigos que no tienen @(arroba) delante van
 * 			como estan escritos.
 * 
 * 		La lista de codigos es la siguiente:
 * 
 * 		@M : Equivale a tres caracteres referentes al mes actual
 * 
 * 		@U : Equivale al codigo de ubicacion del usuario.
 * 
 * 		@5 (numero) : Equivale a la cantidad de digitos que tendra
 * 				numero del documento.
 */
	
	
	
	private static final Logger log = Logger.getLogger(ServicioConfiguracion.class);
	
	private static Configuracion retornarConfiguracionActiva(String nombreConfig, Usuario u) {
		Configuracion config = new Configuracion();
		ConfiguracionDAO cD = new ConfiguracionDAO();
		
		config.setNombreConfiguracion(nombreConfig);
		
		try {
			config = (Configuracion) cD.CargarClaseByNombreEmpUbi(config, u);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("No se pudo cargar la clase de configuracion: " + e.getMessage() + " - " + e.getCause());
		}
		
		
		return config;
	}
	
	private static Configuracion retornarConfiguracionActivaConCnn(String nombreConfig, Usuario u) {
	    Configuracion config = new Configuracion();
	    ConfiguracionDAO cD = new ConfiguracionDAO();
	    Connection cnn = null;

	    try {
	        // Se obtiene la conexión
	        cnn = Conex.getConnection(true);
	        config.setNombreConfiguracion(nombreConfig);
	        
	        // Se pasa la conexión a CargarClaseByNombreEmpUbiConCNN
	        config = (Configuracion) cD.CargarClaseByNombreEmpUbiConCNN(config, u, cnn);
	        
	    } catch (SQLException e) {
	        log.error("No se pudo cargar la clase de configuración: " + e.getMessage() + " - " + e.getCause());
	    } finally {
	        // Se asegura el cierre de la conexión
	        Conex.close(cnn);
	    }

	    return config;
	}


	
	
	private static Configuracion retornarConfiguracionActiva(String nombreConfig, Empresa empresa, String codUbicacion) {
		Configuracion config = new Configuracion();
		ConfiguracionDAO cD = new ConfiguracionDAO();
		
		config.setNombreConfiguracion(nombreConfig);
		
		try {
			config = (Configuracion) cD.CargarClaseByNombreEmpUbi(config, empresa, codUbicacion);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("No se pudo cargar la clase de configuracion: " + e.getMessage() + " - " + e.getCause());
		}
		
		
		return config;
	}
	
	public static void incrementarSemilla(String nombreConfig, Usuario u) throws SQLException {
		Configuracion c = new Configuracion();
		ConfiguracionDAO cD= new ConfiguracionDAO();
		c = retornarConfiguracionActiva(nombreConfig, u);
		int sumador = c.getCodigoConfiguracion();
		sumador++;
		c.setCodigoConfiguracion(sumador);
		cD.ModificarDatos(c, u);
		
		
	}
	
	public static void incrementarSemilla(String nombreConfig, Empresa empresa, String codUbicacion) throws SQLException {
		Configuracion c = new Configuracion();
		ConfiguracionDAO cD= new ConfiguracionDAO();
		c = retornarConfiguracionActiva(nombreConfig, empresa, codUbicacion);
		int sumador = c.getCodigoConfiguracion();
		sumador++;
		c.setCodigoConfiguracion(sumador);
		cD.ModificarDatos(c, null);
		
		
	}
	
	public static String nuevoNumeroDespacho(Usuario u) {
		Configuracion config = new Configuracion();
		String nuevoNumero="";
		String valorAComponer="";
		//probar nueva funcion con conexion
		config = retornarConfiguracionActivaConCnn(Colecciones.NUEVO_DESPACHO, u);
		
		String[] valoresConfig = config.getValorConfigurable().split("-");
		
		for(int i=0; i<3; i++) {
		
			if(valoresConfig[i].substring(0,1).equals("@") ) {
				switch(valoresConfig[i]) {
				case "@M":
					//Aqui compone el codigo del mes
					valorAComponer = codigoMes();
					break;
				case "@U":
					valorAComponer = codigoUbicacion(u);
					break;
				case "":
					valorAComponer = "";
					break;
				default:
					valorAComponer = numeroDocumento(valoresConfig[i], config.getCodigoConfiguracion());
					
				}
			}else {
				valorAComponer += valoresConfig[i];
			}
			
			if(i>0) {
				nuevoNumero = nuevoNumero + "-" + valorAComponer;
			}else {
				nuevoNumero = nuevoNumero +  valorAComponer;
			}
			
		}
		try {
			
			incrementarSemilla(Colecciones.NUEVO_DESPACHO, u);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al actualizar el componente numerico del codigo del documento " + e.getMessage() + " " + e.getCause());
		}
		return nuevoNumero;
	}
	
	
	public static String nuevoNumeroServicio(Empresa empresa, String codUbicacion) {
		Configuracion config = new Configuracion();
		String nuevoNumero = "";
		String valorAComponer = "";
		config = retornarConfiguracionActiva(Colecciones.NUEVO_SERVICIO, empresa, codUbicacion);
		
		String[] valoresConfig = config.getValorConfigurable().split("-");
		
		for(int i=0; i<3; i++) {
		
			if(valoresConfig[i].substring(0,1).equals("@") ) {
				switch(valoresConfig[i]) {
				case "@M":
					//Aqui compone el codigo del mes
					valorAComponer = codigoMes();
					break;
				case "@U":
					valorAComponer = codUbicacion;
					break;
				case "":
					valorAComponer = "";
					break;
				default:
					valorAComponer = numeroDocumento(valoresConfig[i], config.getCodigoConfiguracion());
					
				}
			}else {
				valorAComponer += valoresConfig[i];
			}
			
			if(i>0) {
				nuevoNumero = nuevoNumero + "-" + valorAComponer;
			}else {
				nuevoNumero = nuevoNumero +  valorAComponer;
			}
			
		}
		try {
			incrementarSemilla(Colecciones.NUEVO_SERVICIO, empresa, codUbicacion);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al actualizar el componente numerico del codigo del documento " + e.getMessage() + " " + e.getCause());
		}
		return nuevoNumero;
		
	}
	
	public static String nuevoNumeroServicio(Usuario u) {
		Configuracion config = new Configuracion();
		String nuevoNumero="";
		String valorAComponer="";
		config = retornarConfiguracionActiva(Colecciones.NUEVO_SERVICIO, u);
		
		String[] valoresConfig = config.getValorConfigurable().split("-");
		
		for(int i=0; i<3; i++) {
		
			if(valoresConfig[i].substring(0,1).equals("@") ) {
				switch(valoresConfig[i]) {
				case "@M":
					//Aqui compone el codigo del mes
					valorAComponer = codigoMes();
					break;
				case "@U":
					valorAComponer = codigoUbicacion(u);
					break;
				case "":
					valorAComponer = "";
					break;
				default:
					valorAComponer = numeroDocumento(valoresConfig[i], config.getCodigoConfiguracion());
					
				}
			}else {
				valorAComponer += valoresConfig[i];
			}
			
			if(i>0) {
				nuevoNumero = nuevoNumero + "-" + valorAComponer;
			}else {
				nuevoNumero = nuevoNumero +  valorAComponer;
			}
			
		}
		try {
			incrementarSemilla(Colecciones.NUEVO_SERVICIO, u);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al actualizar el componente numerico del codigo del documento " + e.getMessage() + " " + e.getCause());
		}
		return nuevoNumero;
	}


	private static String numeroDocumento(String valor, Integer nro) {
		String nroCadena = "";
		String nroString = "";
		
		//elimino el caracter @
		nroString = valor.replace("@", "");
		
		//verifico si el resultado es un nro.
		if (nroString.matches("\\d+")) {
			String formatoString = "";
			Integer resultante = Integer.parseInt(nroString);
			if(resultante < 10) {
				formatoString = "%0" + nroString + "d";
			} else {
				formatoString = "%" + nroString + "d";
			}
			
			nro ++;
			
			nroCadena = String.format(formatoString, nro);
		} else {
			nroCadena = String.valueOf(nro);
		}
		
		
		
		return nroCadena;
	}


	private static String codigoMes() {
		String mes = Tools.TresLetrasNombreMesActual();
		return mes;
	}
	
	private static String codigoUbicacion(Usuario u) {
		
		return u.getUbicacion().getCodUbicacion();
		
	}

	@SuppressWarnings("unchecked")
	public static void cargarListaConfiguracionConError(HttpServletRequest req, HttpServletResponse res, String msg) {
		HttpSession session = req.getSession();
		
		req.setAttribute("tieneError", "si");
		req.setAttribute("mensajeError", msg);
		Configuracion conf = new Configuracion();
		ConfiguracionDAO confDAO = new ConfiguracionDAO();
		
		try {		
			List<Configuracion> configuraciones = new ArrayList<Configuracion>();
			configuraciones = (List<Configuracion>) confDAO.Listar(ServicioLogin.usuarioLogineado(req, res));
			
			req.setAttribute("listaConfiguraciones", configuraciones);
			
			req.getRequestDispatcher("clientes.jsp").forward(req, res);
		} catch (ServletException | IOException | SQLException e) {
			log.error("Error al intentar mostrar el error en la lista de configuraciones " + e.getMessage() + " " + e.getCause());
			
			
		}
		
	}
	
	//FUNCION QUE LLAMA A LA PANTALLA DE LA LISTA DE CONFIGURACION
	public static void mostrarListaConfiguracion(HttpServletRequest req, HttpServletResponse res, Usuario usuario) {
		
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuario);
		
		try {
			
		
			req.getRequestDispatcher("configuracion.jsp").forward(req, res);
		} catch (ServletException e) {
			log.error("Error al intentar mostrar la lista de configuraciones "
					+ e.getMessage() + " - " + e.getCause());
			
		} catch (IOException e) {
			log.error("Error al intentar mostrar la lista de configuraciones "
					+ e.getMessage() + " - " + e.getCause());
		
		}
		
	}
	
	//LLAMA A LA LISTA CON ERROR
	public static void mostrarListaConfiguracionConError(HttpServletRequest req, HttpServletResponse res, Usuario usuario, String msg) {
		
		HttpSession session = req.getSession();
		session.setAttribute("usuariologin", usuario);
		
		req.setAttribute("tieneerror", "si");
		req.setAttribute("mensajeerror", msg);
		
		try {
			
			req.getRequestDispatcher("configuracion.jsp").forward(req, res);
		} catch (ServletException e) {
			log.error("Error al intentar mostrar la lista de configuraciones "
					+ e.getMessage() + " - " + e.getCause());
			
		} catch (IOException e) {
			log.error("Error al intentar mostrar la lista de configuraciones "
					+ e.getMessage() + " - " + e.getCause());
		
		}
		
	}
	
	
	@SuppressWarnings("unchecked")
	public static void armarListaConfiguracion(HttpServletRequest req, HttpServletResponse res, Usuario usr) {
		List<Configuracion> configuraciones = new ArrayList<Configuracion>();
		ConfiguracionDAO cD = new ConfiguracionDAO();
		
		try {
			
			configuraciones=(List<Configuracion>) cD.ListarFiltrandoDocumentos(usr, "XXIV");
			
			if(configuraciones!=null) {
				Tools.JsonGenerator(res, configuraciones);
				log.debug("Lista de Configuraciones: " + configuraciones.toString());
				
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al generar el json para la lista de configuraciones " + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		} catch (IOException e) {
			log.error("Error al generar el json para la lista de configuraciones " + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
		
		log.info("Se genero el Json con la lista de configuraciones");
		
	}
	
	public static void agregarConfiguracion(HttpServletRequest req, HttpServletResponse res, Usuario usuarioLogin) throws IOException, SQLException {
		Configuracion config = new Configuracion();
		ConfiguracionDAO cfgD = new ConfiguracionDAO();
		
		Ubicacion ubi = new Ubicacion();
		UbicacionDAO uD = new UbicacionDAO();
		
		
		config.setCodigoConfiguracion( Integer.parseInt(req.getParameter("txtModalConfiguracionSemilla")));
		config.setCodUbicacion(req.getParameter("cmbModConfUbicacion"));		
		config.setNombreConfiguracion(req.getParameter("cmbModConfComprobante"));
		
		switch(req.getParameter("cmbModConfComprobante")) {
		case "NUEVOSERVICIO":
			config.setDescripcion("Mascara de Numeracion del servicio");
			
			break;
		case "ORDENDESPACHO":
			config.setDescripcion("Mascara de Numeracion del despacho");
			
			break;
		}
		config.setIdEmpresa(usuarioLogin.getEmpresa().getIdEmpresa());
		
		ubi=uD.CargarClaseByCodigo(req.getParameter("cmbModConfUbicacion"), usuarioLogin.getEmpresa().getIdEmpresa());
		config.setIdUbicacion(ubi.getIdUbicacion());
		
		config.setValorConfigurable(req.getParameter("modConfValorConfigurable"));
		log.debug(req.getParameter("modConfValorConfigurable"));
		
		//cfgD.AgregarDatos(config, usuarioLogin);
		config = (Configuracion) cfgD.AgregarDatos(config, usuarioLogin);
		
		if(!config.getIdConfiguracion().equals("")) {
			
		}
	}
	
	
	public static void editarConfig(HttpServletRequest req, HttpServletResponse resp, String idConfiguracion, Usuario usuariologin) throws SQLException {
		req.setAttribute("tipoABM", "M");

		Configuracion config = new Configuracion();
		//Configuracion configNew = new Configuracion();

		ConfiguracionDAO cfgD = new ConfiguracionDAO();
		config.setIdConfiguracion(idConfiguracion);
		
		config = (Configuracion) cfgD.CargarClase(config, usuariologin);
		
		try {
			Tools.JsonGenerator(resp, config);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
//		if (!config.equals(configNew)) {
//			cfgD.ModificarDatos(configNew, usuariologin);
//			mostrarListaConfiguracion(req, resp, usuariologin);
//		}
//		resp.setContentType("application/json");
//		resp.setCharacterEncoding("UTF-8");

	}
	public static void editConfig(HttpServletRequest req, HttpServletResponse resp, Usuario usuariologin) throws SQLException {
		
		Configuracion config = new Configuracion();
		Configuracion configNew = new Configuracion();
		
		ConfiguracionDAO cfgD = new ConfiguracionDAO();
		
		Ubicacion ubi = new Ubicacion();
		UbicacionDAO uD = new UbicacionDAO();
		
		config.setIdConfiguracion(req.getParameter("idConfiguracion"));
		config = (Configuracion) cfgD.CargarClase(config, usuariologin);
		
		configNew.setCodigoConfiguracion( Integer.parseInt(req.getParameter("txtModalConfiguracionSemilla")));
		configNew.setCodUbicacion(req.getParameter("cmbModConfUbicacion"));		
		configNew.setNombreConfiguracion(req.getParameter("cmbModConfComprobante"));
		
		switch(req.getParameter("cmbModConfComprobante")) {
		case "NUEVOSERVICIO":
			configNew.setDescripcion("Mascara de Numeracion del servicio");
			
			break;
		case "ORDENDESPACHO":
			configNew.setDescripcion("Mascara de Numeracion del despacho");
			
			break;
		}
		configNew.setIdEmpresa(usuariologin.getEmpresa().getIdEmpresa());
		
		ubi=uD.CargarClaseByCodigo(req.getParameter("cmbModConfUbicacion"), usuariologin.getEmpresa().getIdEmpresa());
		configNew.setIdUbicacion(ubi.getIdUbicacion());
		
		configNew.setValorConfigurable(req.getParameter("modConfValorConfigurable"));
		log.debug(req.getParameter("modConfValorConfigurable"));
		
		//cfgD.AgregarDatos(config, usuarioLogin);
		
		if(!config.getIdConfiguracion().equals("")) {
			
		}
		

		configNew.setIdConfiguracion(config.getIdConfiguracion());
		
		//config.setIdConfiguracion(idConfiguracion);
		
		
		
		if (!config.equals(configNew)) {
			cfgD.ModificarDatos(configNew, usuariologin);
//			mostrarListaConfiguracion(req, resp, usuariologin);
		}

	}

	

	public static void configurarMuestraIva(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		String selectIva = req.getParameter("tsi");
		dondeMuestro(selectIva,"MUESTROIVA",usuarioLogin);
		
	}

//	public static void configurarMuestraDto(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
//		String selectDescuento = req.getParameter("tipoSelectDto");)
//		dondeMuestro(selectDescuento,"MUESTRODTO",usuarioLogin);
//	}

	public static void configurarMuestraSeguro(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		String selectSeguro = req.getParameter("tss");
		dondeMuestro(selectSeguro,"MUESTROSEGURO", usuarioLogin);
	}
	
	public static void configarMuestraDescuento(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		String selectDescuento = req.getParameter("tsd");
		dondeMuestro(selectDescuento,"MUESTRODTO",usuarioLogin);
	}

	
	private static void dondeMuestro(String paramLugar, String paramTipoDato, Usuario usuarioLogin) {
		Configuracion conf = new Configuracion();
		ConfiguracionDAO cD = new ConfiguracionDAO();
		
		
		conf.setNombreConfiguracion(paramTipoDato);
		conf.setIdEmpresa(usuarioLogin.getEmpresa().getIdEmpresa());
		conf.setIdUbicacion("XXIV");
		conf.setCodigoConfiguracion(1);
		conf.setCodUbicacion("XXIV");
		
		
		switch(paramTipoDato) {
		case "MUESTROIVA":
			conf.setDescripcion("Pantalla donde se permite cargar el IVA");
			break;
		case "MUESTRODTO":
			conf.setDescripcion("Pantalla donde se permite cargar el Descuento");
			break;
		case "MUESTROSEGURO":
			conf.setDescripcion("Pantalla donde se permite cargar el Seguro");
		break;
		
		}
		
		try {
			conf=(Configuracion) cD.CargarClase(conf,usuarioLogin.getEmpresa().getIdEmpresa(),"XXIV");
			
			if(conf.getIdConfiguracion()== null) {
				conf.setValorConfigurable(paramLugar);
				//Aqui gener un nuevo registro de esa configuracion
				cD.AgregarDatos(conf, usuarioLogin);
			}else {
				conf.setValorConfigurable(paramLugar);
				//Aqui actualizo el registro de esa configuracion
				cD.ModificarDatos(conf, usuarioLogin);
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public static void retornarNuevoNumeroDespacho(HttpServletRequest req, HttpServletResponse resp,
			Usuario usuarioLogin) {
		String nroDespacho = nuevoNumeroDespacho(usuarioLogin);
		try {
			Tools.JsonGenerator(resp, nroDespacho);
		} catch (IOException e) {
			
			log.error("Error al retornar el nuevo numero de despacho " + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
		
	}

	public static void retornarNuevaFecha(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		String nuevaFecha = Tools.FechaDeHoy();
		
		try {
			Tools.JsonGenerator(resp, nuevaFecha);
		} catch (IOException e) {
			log.error("Error al retornar una nueva fecha " + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}
		
	}
	
	public static String dondeSeMuestra(String tipo, Usuario usuario) {
		String retorno="";
		Configuracion conf = new Configuracion();
		ConfiguracionDAO cD = new ConfiguracionDAO();
		
		switch(tipo) {
		case Colecciones.DESCUENTO:
			conf.setNombreConfiguracion("MUESTRODTO");
			break;
		case Colecciones.IVA:
			conf.setNombreConfiguracion("MUESTROIVA");
			break;
		case Colecciones.SEGURO:
			conf.setNombreConfiguracion("MUESTROSEGURO");
			break;
		}
		conf.setCodUbicacion("XXIV");
		conf.setIdEmpresa(usuario.getEmpresa().getIdEmpresa());
		
		try {
			conf=cD.CargarClase(conf, conf.getIdEmpresa(), conf.getIdUbicacion());
			retorno = conf.getValorConfigurable();
		
		} catch (SQLException e) {
			retorno="ERROR";
			e.printStackTrace();
		}
		
		return retorno;
	}


	public static void armarListaConfiguracionTalonario(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		List<Configuracion> Talonarios = new ArrayList<Configuracion>();
		ConfiguracionDAO cD = new ConfiguracionDAO();

		try {

			Talonarios=(List<Configuracion>) cD.ListarFiltrandoDocumentos(usuarioLogin, "TALONARIOS");

			if(Talonarios!=null) {
				Tools.JsonGenerator(resp, Talonarios);
				log.debug("Lista de talonarios: " + Talonarios.toString());

			}


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al generar el json para la lista de configuraciones " + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		} catch (IOException e) {
			log.error("Error al generar el json para la lista de configuraciones " + e.getMessage() + " " + e.getCause());
			e.printStackTrace();
		}

		log.info("Se genero el Json con la lista de talonarios");

	}


}
