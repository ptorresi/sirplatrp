package servicios;

import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.bcel.generic.IF_ACMPEQ;
import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mysql.cj.log.Log;

import colecciones.Colecciones;
import database.ClienteDAO;
import database.Conex;
import database.MovilesDAO;
import database.ListaPrecioDAO;
import database.ListaPrecioDetalleDAO;
import database.UbicacionDAO;
import entities.Cliente;
import entities.ListaPrecio;
import entities.ListaPrecioDetalle;
import entities.Movil;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCamion;
import entities.beans.BeanCampoSelect;
import entities.beans.BeanPrecio;
import tools.Tools;
import web.sirplaTransporteServletListaPrecio.ParametroActualizacion;
import org.apache.commons.jexl3.*;






public class ServicioListaPrecio implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(ServicioListaPrecio.class);

	
	public ServicioListaPrecio() {
		
	}

	public static void mostrarListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuarioLogin);
		//req.setAttribute("listaPrecios", cargarListaPrecio(usuarioLogin)) ;
		
		session.setAttribute("ocultarSeguroLP", ServicioConfiguracion.dondeSeMuestra(Colecciones.SEGURO, usuarioLogin)=="LP"?"NO":"SI");
		session.setAttribute("ocultarIvaLP",  ServicioConfiguracion.dondeSeMuestra(Colecciones.IVA, usuarioLogin)=="LP"?"NO":"SI");
		
		try {
			req.getRequestDispatcher("listaPrecio.jsp").forward(req, resp);
		} catch (ServletException | IOException e) {
			log.error("Error al intentar mostrar la lista de Lista de Precios"
					+ e.getMessage() + " " + e.getCause());
		}
	}

	@SuppressWarnings("unchecked")
	private static Object cargarListaPrecio(Usuario usuarioLogin) {
		ListaPrecioDAO listaprecio = new ListaPrecioDAO();
		List<ListaPrecio> precios = new ArrayList<ListaPrecio>();
		
		try {
			precios = (List<ListaPrecio>) listaprecio.Listar(usuarioLogin);
		} catch (SQLException e) {
			log.error("Error al generar la lista de Precio " + e.getMessage() + " " + e.getCause());
			
		}
		return precios;
	}



public static void agregarListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario user) throws IOException, ParseException {
	//Defino objeto Lista de Precio
		ListaPrecio listaPrecio = new ListaPrecio();
		//Recupero el chofer logineado
		Usuario usuarioLogin = user;
		
		//1 - Cargo los datos del formulario
		AsignarDatosListaPrecio(req, resp, usuarioLogin, listaPrecio);
		//2 - Valido que el cliente cargado no exista
	
		try {
			if (ExisteListaPrecio(req, resp, listaPrecio)) {
				CargarListaPrecioConError(req, resp, "La lista de precios ya existe. Por favor verifique los datos.");
			} else {
				if (GuardarLista(req, resp, listaPrecio, user)) {
					mostrarListaPrecio(req, resp, user);
				}
			}
		} catch (SQLException e) {
//				// TODO Auto-generated catch block
			e.printStackTrace();
			log.error(e);
		}

	
	
		
			
}
	


private static boolean ExisteListaPrecio(HttpServletRequest req, HttpServletResponse resp, ListaPrecio lp) throws SQLException {
	boolean existeMovil = false;
	ListaPrecio listaPrecio = new ListaPrecio();
	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
	Usuario usuarioLogin = new Usuario();
	
	usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
	
	listaPrecio = (ListaPrecio) listaprecio.CargarClase(lp, usuarioLogin);
	
	
	if (listaPrecio!=null) {
		if (listaPrecio.getIdListaPrecio()!="VACIO") {	
			if(!listaPrecio.getIdListaPrecio().isEmpty()) {
				existeMovil = true;
			}
		}
	}
	
	return existeMovil;
}





public static void CargarListaPrecioConError(HttpServletRequest req, HttpServletResponse resp, String errorMsg) {
	HttpSession session = req.getSession();
	
	
	req.setAttribute("tieneerror", "si");
	req.setAttribute("mensajeerror", errorMsg);
	ListaPrecio listaPrecio = new ListaPrecio();
	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
	try {		
		List<ListaPrecio> moviles = new ArrayList<ListaPrecio>();
		moviles = (List<ListaPrecio>) listaprecio.Listar(ServicioLogin.usuarioLogineado(req, resp));
		
		req.setAttribute("listaPrecio", moviles);
		
		req.getRequestDispatcher("listaPrecio.jsp").forward(req, resp);
	} catch (ServletException | IOException | SQLException e) {
		log.error("Error al intentar mostrar error en la lista de precio " + e.getMessage() + " " + e.getCause());
		
		
	}
}







@SuppressWarnings("unused")
private static boolean GuardarLista(HttpServletRequest req, HttpServletResponse resp, ListaPrecio l, Usuario usuario) {
	boolean retorno = false;
	ListaPrecioDAO listaprecio = new ListaPrecioDAO();
	ListaPrecio listaPrecio = new ListaPrecio();
    
    try {
    	listaPrecio=(ListaPrecio) (listaprecio.AgregarDatos((Object) l, usuario));
        if(! listaPrecio.getIdListaPrecio().equals(null)) {
        	retorno=true;
        }
    } catch (SQLException ex) {
        //throw new SQLException("Se ha producido un error al intentar grabar los datos del usuario",ex);
    	log.error("Error al intentar guardar un camion " + ex.getMessage() + " " + ex.getCause());
    
    }
    
	
	return retorno;
}

//TODO Arreglar este alta
private static ListaPrecio AsignarDatosListaPrecio (HttpServletRequest request, HttpServletResponse response,Usuario login, ListaPrecio li) throws ParseException {
	
	log.debug(request.getParameter("txtFechaCreacion"));
	//cam.setIdListaPrecio (login.getUbicacion().getIdUbicacion());
	li.setIdListaPrecio(request.getParameter("idListaPrecio"));
	li.setUsuario(login); 
	li.setEmpresa (login.getEmpresa()); 
	li.setNombreLista(request.getParameter("txtNombreLista"));
	log.debug(Tools.DarFormatoFecha(request.getParameter("txtFechaCreacion")));
	li.setFechaCreacion(Tools.DarFormatoFecha(request.getParameter("txtFechaCreacion")));
	li.setUbicacion(login.getUbicacion());
	li.setCodListaPrecio(request.getParameter("txtCodLista"));
	
	
	
	String ch = request.getParameter("valorOperativa");
	String sirveFormula = request.getParameter("valorSirveCalculo");
	String esFormula= request.getParameter("valorEsFormula");
	
	
	
	if(ch.equals("1")) {
		li.setEstado(true);
	}else {
		li.setEstado(false);
	}
	
	if(sirveFormula.equals("1")){
		li.setSirveCalculo(true);
	}
	else {
		li.setSirveCalculo(false);
	}
	
	if(esFormula.equals("1")) {
		li.setEsformula(true);
	}
	else {
		li.setEsformula(false);
	}
	
	//li.setSirveCalculo(sirveFormula.equals("1")?true:false);
	
	
	
	//li.setEsformula(esFormula.equals("1")?true:false);
	
	
	return li;
	

}

private static boolean ExisteCamion(HttpServletRequest request, HttpServletResponse response, ListaPrecio movil) throws ServletException, IOException, SQLException {
boolean existeCamion = false;
ListaPrecio cam = new ListaPrecio();
ListaPrecioDAO listaprecio = new ListaPrecioDAO();
Usuario usuarioLogin = new Usuario();

usuarioLogin = ServicioLogin.usuarioLogineado(request, response);

cam = (ListaPrecio) listaprecio.CargarClase( movil , usuarioLogin);  
if (cam!=null) {
	if(!cam.getIdListaPrecio().equals("")) {
		existeCamion = true;
	}
}



return existeCamion;
}

public static void agregarListaPrecioDetalle(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception, Exception {
	
	String jsonDetalle = "";
	ListaPrecioDetalle detalle = new ListaPrecioDetalle();
	ListaPrecioDetalleDAO dD = new ListaPrecioDetalleDAO();
	
	BufferedReader brDetalle = new BufferedReader(new InputStreamReader(req.getInputStream()));
	if(brDetalle!=null) {
		jsonDetalle = brDetalle.readLine();
		detalle = new Gson().fromJson(jsonDetalle, ListaPrecioDetalle.class);
		
		log.info("Parametro Json recibido" + detalle.toString());
	
		detalle = (ListaPrecioDetalle) dD.AgregarDatos(detalle, usuarioLogin);
		
		if(detalle.getIdListaPrecioDet()!=null || (!detalle.getIdListaPrecioDet().isEmpty())){
			
			generarJsonListaDetalle(req,resp,usuarioLogin,detalle.getIdListaPrecio());
			
//			Gson gsonDetalle = new Gson();
//			String strDetalle = gsonDetalle.toJson(detalle);
//			
//			PrintWriter printWriter;
//			printWriter = resp.getWriter();
//			resp.setContentType("application/json");
//			resp.setCharacterEncoding("UTF-8");
//			printWriter.write(strDetalle);
//			printWriter.close();
		}
		
	}
	
	
	
	
//	
//	ListaPrecioDetalle Detalle = new ListaPrecioDetalle();
//		
//		Usuario usuarioInto = new Usuario();
//		usuarioInto=usuarioLogin;
//		
//		
//		AsignarDatosListaPrecioDetalle(req, resp, usuarioLogin, Detalle);
//		
//		
//		try {
//					if (ExisteListaPrecioDet(req,resp,Detalle)) {
//						CargarListaPrecioConError(req,resp);
//					}else {
//						if( GuardarListaPrecioDet(req,resp,Detalle, usuarioLogin)){
//							mostrarListaPrecioDet(req, resp, usuarioLogin, Detalle.getIdListaPrecio());
//						}
//					}
//			} catch (SQLException e) {
////						// TODO Auto-generated catch block
//						e.printStackTrace();
//						log.error(e);
//			}
//				
				
	
}



private static void mostrarListaPrecioDet(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin, String idListaPrecio) throws Exception, IOException {
	HttpSession session = req.getSession();
	
	session.setAttribute("usuario", usuarioLogin);
	req.setAttribute("listaPrecios", cargarListaPrecio(usuarioLogin)) ;
	req.setAttribute("pablo", cargarListaPrecioDet(usuarioLogin, idListaPrecio));
	
	
	req.getRequestDispatcher("listaPrecio.jsp").forward(req, resp);
	
//		log.error("Error al intentar mostrar la lista de camiones " 
//				+ e.getMessage() + " " + e.getCause());
//	
	
}

private static Object cargarListaPrecioDet(Usuario usuarioLogin, String idListaPrecio) throws SQLException {
	List<ListaPrecioDetalle> retorno = new ArrayList<ListaPrecioDetalle>();
	ListaPrecioDetalleDAO lpD = new ListaPrecioDetalleDAO();
	ListaPrecioDetalle detalle = new ListaPrecioDetalle();
	
	retorno = lpD.ListarPorCabecera(idListaPrecio);	
	
	return retorno;
}

private static boolean GuardarListaPrecioDet(HttpServletRequest req, HttpServletResponse resp,
		ListaPrecioDetalle listaPrecioDet, Usuario usuarioLogin) {
		boolean retorno = false;
		ListaPrecioDetalleDAO detD = new ListaPrecioDetalleDAO();
		ListaPrecioDetalle detalle = new ListaPrecioDetalle();
		
		try {
			detalle = (ListaPrecioDetalle) detD.AgregarDatos(listaPrecioDet, usuarioLogin);
			if(!detalle.getIdListaPrecioDet().equals(null)) {
				retorno = true;
			}
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			log.error("Error al intentar grabar un detalle de la lista de precios." + e.getMessage() + e.getCause());
		}
			
		
		return retorno;
		
		
		

}

private static boolean ExisteListaPrecioDet(HttpServletRequest req, HttpServletResponse resp,
		ListaPrecioDetalle listaPrecioDet) throws SQLException {
	boolean existeListaPrecioDet = false;
	ListaPrecioDetalle detalle=new ListaPrecioDetalle();
	ListaPrecioDetalleDAO lpdD = new ListaPrecioDetalleDAO();
	Usuario usuarioLogin = new Usuario();
	
	usuarioLogin=ServicioLogin.usuarioLogineado(req, resp);
	detalle = (ListaPrecioDetalle) lpdD.CargarClase(listaPrecioDet, usuarioLogin);
			
	if(detalle!=null) {
		if(detalle.getIdListaPrecioDet()!=null) {
			if(!detalle.getIdListaPrecioDet().isEmpty()) {
				existeListaPrecioDet = true;
			}
		}
	}
	
	
	return existeListaPrecioDet;
	
}

private static ListaPrecioDetalle AsignarDatosListaPrecioDetalle(HttpServletRequest req, HttpServletResponse resp,
		Usuario usuarioLogin, ListaPrecioDetalle listaPrecioDet) {
	
	listaPrecioDet.setIdListaPrecio(req.getParameter("idListaPrecioModalDet"));
	listaPrecioDet.setLimitemin(Double.parseDouble(req.getParameter("txtLimiteMinimo")));
	listaPrecioDet.setLimitemax(Double.parseDouble(req.getParameter("txtLimiteMax")));
	listaPrecioDet.setTipomagnitud(req.getParameter("magnitud"));
	listaPrecioDet.setPrecio(Double.parseDouble(req.getParameter("txtPrecio")));
	
	if(req.getParameter("chkEsFragil")!=null) {
		listaPrecioDet.setEsfragil(true);
	}else {
		listaPrecioDet.setEsfragil(false);
	}
	//listaPrecioDet.setEsfragil(Boolean.parseBoolean(req.getParameter("chkEsFragil")));
	listaPrecioDet.setImpuesto1(Double.parseDouble(req.getParameter("txtImpuesto1")));
	listaPrecioDet.setImpuesto2(Double.parseDouble(req.getParameter("txtImpuesto2")));
	//listaPrecioDet.setPrecioTotal(Double.parseDouble(req.getParameter("txtPrecioFinal")));
	log.info("Precio final:" + req.getParameter("precioFinalOculto"));
	listaPrecioDet.setPrecioTotal(Double.parseDouble(req.getParameter("precioFinalOculto")));
	
	log.info("Se genero el registro de lista de precio detalle" + listaPrecioDet.toString());
	//nueva linea
	return listaPrecioDet;
}

public static void mostrarListaDetalle(HttpServletRequest req, HttpServletResponse resp, String idListaPrecio,
		Usuario usuarioLogin) {
	try {
		//mostrarListaPrecioDet(req,resp,usuarioLogin, idListaPrecio);
		generarJsonListaDetalle(req, resp, usuarioLogin, idListaPrecio);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}

private static void generarJsonListaDetalle(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
		String idListaPrecio) {
	
	List<ListaPrecioDetalle> Detalles = new ArrayList<ListaPrecioDetalle>();
	ListaPrecioDetalleDAO lpdD = new ListaPrecioDetalleDAO();
	
	try {
		Detalles = lpdD.ListarPorCabecera(idListaPrecio);

		Gson gson = new Gson();
		String detalleJson = gson.toJson(Detalles);
		
		PrintWriter printWriter;
		printWriter = resp.getWriter();  //Inicializo un objeto Writer
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		printWriter.write(detalleJson);
		printWriter.close();
	
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
}

public static void editarListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws ParseException {
	ListaPrecio lista = new ListaPrecio();
	ListaPrecio listaNew = new ListaPrecio();
	ListaPrecioDAO lD = new ListaPrecioDAO();
	try {
		//1 - Cargo los datos del formulario
		listaNew = AsignarDatosListaPrecio(req, resp, usuarioLogin, listaNew);
		//2 - Valido que  no exista
		lista.setIdListaPrecio(listaNew.getIdListaPrecio());
		
		lista = (ListaPrecio) lD.CargarClase(lista, usuarioLogin);
	    
		listaNew.setEmpresa(lista.getEmpresa());
		listaNew.setUsuario(lista.getUsuario());
		listaNew.setUbicacion(lista.getUbicacion());
		
		
		if (!lista.equals(listaNew)) {
	    	if (lD.ModificarDatos(listaNew, usuarioLogin)){
	    		mostrarListaPrecio(req, resp,usuarioLogin);	
	    	}else {
	    		CargarListaPrecioConError(req,resp, "Error al modificar la lista de Precio.");
	    	}
	    } else {
	    	mostrarListaPrecio(req, resp,usuarioLogin);	
	    }

	} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				log.error(e);
	}
			
			
}


/**
 * Funcion que realiza la modificacion de un detalle de la lista de precio
 * @param req request
 * @param resp response
 * @param usuarioLogin usuario que esta logineado en el sistema en el momento
 * @return retorna la lista de detalles de la lista de precio
 */
public static List<ListaPrecioDetalle> editarListaPrecioDet(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
	ListaPrecioDetalle detalle = new ListaPrecioDetalle();
	ListaPrecioDetalle listaNew = new ListaPrecioDetalle();
	ListaPrecioDetalleDAO dD = new ListaPrecioDetalleDAO();
	List<ListaPrecioDetalle>retorno = new ArrayList<ListaPrecioDetalle>();
	parametroEditDetalle lpd = null;
	
	
	String jsonEditDet = "";
	
	try {
			BufferedReader br = new BufferedReader(new InputStreamReader(req.getInputStream()));
			if(br != null) {
				jsonEditDet = br.readLine();
				lpd = new Gson().fromJson(jsonEditDet, parametroEditDetalle.class);
				
				log.info("detalle antes de editar:" + lpd.toString());
				
				listaNew.setIdListaPrecioDet(lpd.getIdListaPrecioDet());
				listaNew.setIdListaPrecio(lpd.getIdListaPrecio());
				listaNew.setLimitemin(lpd.getLimitemin());
				listaNew.setLimitemax(lpd.getLimitemax());
				listaNew.setTipomagnitud(lpd.getTipomagnitud());
				listaNew.setPrecio(lpd.getPrecio());
				listaNew.setEsfragil(lpd.getEsfragil());
				listaNew.setImpuesto1(lpd.getImpuesto1());
				listaNew.setImpuesto2(lpd.getImpuesto2());
				listaNew.setPrecioTotal(lpd.getPrecioTotal());
				listaNew.setFormula(lpd.getFormula());
				//2 - Cargo el objeto con los datos antiguos
				detalle.setIdListaPrecioDet(listaNew.getIdListaPrecioDet());		
				detalle = (ListaPrecioDetalle) dD.CargarClase(detalle, usuarioLogin);
					   
				if (!detalle.equals(listaNew)) {
			    	if (dD.ModificarDatos(listaNew, usuarioLogin)){
			    		//hay q pasar id lista en la clase de mostrarListaDet
			    		retorno = dD.ListarPorCabecera(listaNew.getIdListaPrecio());
			    		try {
							//mostrarListaPrecioDet(req, resp,usuarioLogin,detalle.getIdListaPrecio());
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
							CargarListaPrecioConError(req,resp, "Error al modificar la lista de Precio.");
							retorno=null;
						}	
			    	}else {
			    		CargarListaPrecioConError(req,resp, "Error al modificar la lista de Precio.");
			    		retorno=null;
			    	}
			    }
				
			}

	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			log.error(e);
			CargarListaPrecioConError(req,resp, "Error al modificar la lista de Precio.");
			retorno = null;
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			log.error(e1);
			CargarListaPrecioConError(req,resp, "Error al modificar la lista de Precio.");
			retorno = null;
		}
			
		return retorno;	
}



public static void editarListaPrecioDetF(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) {
    ListaPrecioDetalle listaNew = new ListaPrecioDetalle();
    ListaPrecioDetalleDAO dD = new ListaPrecioDetalleDAO();
    List<ListaPrecioDetalle> retorno = new ArrayList<>();

    try {
        // Obtener parámetros del request
        String formula = req.getParameter("txtFormula");
        String idLista = req.getParameter("idListaPrecioo");
        String idListaPrecioDet = req.getParameter("idListaPrecioDet");

        // Crear un nuevo objeto ListaPrecioDetalle con los parámetros recibidos
        listaNew.setIdListaPrecioDet(idListaPrecioDet);
        listaNew.setIdListaPrecio(idLista);
        listaNew.setLimitemin((double) 1);
        listaNew.setLimitemax((double) 12);
        listaNew.setTipomagnitud("2");
        listaNew.setPrecio((double) 1111);
        listaNew.setEsfragil(true);
        listaNew.setImpuesto1((double) 10);
        listaNew.setImpuesto2((double) 19);
        listaNew.setPrecioTotal((double) 400);
        listaNew.setFormula(formula);

        // Cargar el objeto detalle con los datos actuales del ID
        ListaPrecioDetalle detalle = new ListaPrecioDetalle();
        detalle.setIdListaPrecioDet(listaNew.getIdListaPrecioDet());
        detalle = (ListaPrecioDetalle) dD.CargarClase(detalle, usuarioLogin);

        // Comparar si hay cambios entre detalle y listaNew
        if (!detalle.equals(listaNew)) {
            if (dD.ModificarDatos(listaNew, usuarioLogin)) {
            	mostrarListaPrecio(req,resp,usuarioLogin);
            	// Lógica adicional después de la modificación exitosa
            } 
        }

    } catch (SQLException e) {
        e.printStackTrace();
        log.error(e);
        CargarListaPrecioConError(req, resp, "Error al modificar la lista de Precio.");
        retorno = null;
    }

}

public static void actualizarPrecioDet(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,String idListaPrecio) {
	
	ListaPrecioDetalle detalle = new ListaPrecioDetalle();
	ListaPrecioDetalle listaNew = new ListaPrecioDetalle();
	ListaPrecioDetalleDAO dD = new ListaPrecioDetalleDAO();
	List<ListaPrecioDetalle> detalleAActualizar = new ArrayList<ListaPrecioDetalle>();
	try {
		detalleAActualizar = dD.ListarPorCabecera(idListaPrecio);
	} catch (SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
	
			
}

/**
 * Funcion que borra toda la lista de precio (cabecera + detalle completo)
 * @param req
 * @param resp
 * @param usuarioLogin = Usuario Conectado
 * @param idListaPrecio = id LIsta de precio cabecera
 */
public static int borrarListaPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,String idListaPrecio) {
	
	int sePuedeBorrar = 0;
	
	ListaPrecio listaprecio = new ListaPrecio();
	
	ListaPrecioDAO listaPrecioDao = new ListaPrecioDAO();
	ListaPrecioDetalleDAO ldpD = new ListaPrecioDetalleDAO();
	Connection cnn = null;
	try {
		cnn = Conex.getConnection(true);
		listaPrecioDao.setConnTrans(cnn);
		ldpD.setConnTrans(cnn);
		listaprecio.setIdListaPrecio(idListaPrecio);
		
		sePuedeBorrar = listaPrecioDao.SePuedeBorrar(idListaPrecio);
		
		switch(sePuedeBorrar) {
		case 0:
			if(listaPrecioDao.BorrarDatos(listaprecio, usuarioLogin)) {
				if(ldpD.BorrarDatosByCabecera(listaprecio.getIdListaPrecio(), usuarioLogin)){
			
					cnn.commit();
					log.info("Se borro la lista de Precios: " + idListaPrecio);
				}else {
					cnn.rollback();
				}
				
			}
			else {
				cnn.rollback();
				//mostrarListaPrecio(req,resp,usuarioLogin);
			}
			break;
		case -1:
			break;
		default:
		}
		
		
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		
		log.error("Error al borrar toda la lista de precio" + e.getCause());
	} finally {
		Conex.close(cnn);
	}
	
	return sePuedeBorrar;
	
}

public static List<ListaPrecioDetalle> borrarListaPrecioDet(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,String idListaPrecioDet) {
	// TODO Auto-generated method stub
	List<ListaPrecioDetalle>retorno = new ArrayList<ListaPrecioDetalle>();
	ListaPrecioDetalle detalle = new ListaPrecioDetalle();
	ListaPrecioDetalleDAO dD = new ListaPrecioDetalleDAO();
//	Gson gson=new Gson();
	
	try {
		detalle.setIdListaPrecioDet(idListaPrecioDet);
	
		detalle=(ListaPrecioDetalle) dD.CargarClase(detalle, usuarioLogin);
	
		String idListaPrecio = detalle.getIdListaPrecio();
		
		if(dD.BorrarDatos(detalle, usuarioLogin)){
				retorno = dD.ListarPorCabecera(idListaPrecio);
		} else {
			retorno = null;
		}
			
	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			log.error("Error al generar la baja del detalle de la lista de precio");
			retorno = null;
		}
		
	return retorno;
}

public static Boolean clonarListaDetalle(HttpServletRequest req, HttpServletResponse resp, String idListaPrecioOriginal, String idListaPrecioClonada, Usuario usuarioLogin) {
	// 0 - HACEMOS VARIABLE RETORNO BOOLEANA EN FALSO
	Boolean retorno = false;

	//1 - DEFINIR ARRAYLIST DE DETALLES DE LISTA

	List<ListaPrecioDetalle> detalles = new ArrayList<ListaPrecioDetalle>();
	ListaPrecioDetalleDAO lpdD = new ListaPrecioDetalleDAO();
	ListaPrecioDetalle ld = new ListaPrecioDetalle();
	
	try {
		detalles = lpdD.ListarPorCabecera(idListaPrecioOriginal);
	
		for (ListaPrecioDetalle det : detalles) {
			det.setIdListaPrecio(idListaPrecioClonada);
			ld=(ListaPrecioDetalle) lpdD.AgregarDatos(det, usuarioLogin);
				
		}
		retorno=true;
		
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		retorno = false;
	}
	
	
	
	return retorno;
}

/**
 * Funcion que retorna un arraylist con las listas de precio que estan disponibles para clonar
 *  (aquellas que tienen detalles)
 * @param req
 * @param resp
 * @param usuarioLogin El usuario conectado
 * @return List de ListaPrecio
 */
public static List<BeanCampoSelect> ListarListasDisponiblesAClonar(HttpServletRequest req, HttpServletResponse resp,
		Usuario usuarioLogin) {
	
	
	List<BeanCampoSelect> listas = new ArrayList<BeanCampoSelect>();
	ListaPrecioDAO lpD = new ListaPrecioDAO();
	
	listas=lpD.listasParaClonar(usuarioLogin);
	
	
	
	// TODO Auto-generated method stub
	return listas;
}

public static Boolean actualizacionGeneralPrecio(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin,
		String idListaPrecio, String tipoActualizacion, Double montoActualizacion) throws SQLException {
	Connection cnn = null;
	Boolean retorno = false;
	List<ListaPrecioDetalle>detalles = new ArrayList<ListaPrecioDetalle>();
	ListaPrecioDetalleDAO lpdD = new ListaPrecioDetalleDAO();
	Double precio, iva, seguro, precioFinal, aux, aux2;
	//Cargo Lista Detalles
	detalles = lpdD.ListarPorCabecera(idListaPrecio);
	
	cnn = Conex.getConnection(true);
	lpdD.setConnTrans(cnn);
	
	for (ListaPrecioDetalle det : detalles) {
		precio = det.getPrecio();
		switch(tipoActualizacion) {
		case "M":
			precio += montoActualizacion;
			break;
		case "P":
			precio = precio *(1 + (montoActualizacion/100));
			break;
		}
		iva = det.getImpuesto1();
		seguro = det.getImpuesto2();
		
		aux = iva>0?precio*(1+(iva/100)):precio;  // 1000 * 1.21
		aux2 = seguro>0?precio*(seguro/100):0;    // 1000 * 0.15
		
		precioFinal = aux + aux2;
		
		det.setPrecio(precio);
		det.setPrecioTotal(precioFinal);
		
		retorno= lpdD.ModificarDatos(det, usuarioLogin);
		
		if(!retorno) {
			break;
		}
	
	}
	
	if (retorno) {
		cnn.commit();
	} else {
		cnn.rollback();
	}
		
	
	// TODO Auto-generated method stub
	return retorno;
}




public class parametroEditDetalle implements Serializable {
private static final long serialVersionUID = 1L;
	
	private String idListaPrecioDet;
	private String idListaPrecio;
	private Double limitemin;
	private Double limitemax;
	private String tipomagnitud;
	private Double precio;
	private Boolean esfragil;
	private Double impuesto1;
	private Double impuesto2;
	private Double precioTotal;
	private String formula;

	public parametroEditDetalle() {
	
	}

	public String getIdListaPrecioDet() {
		return idListaPrecioDet;
	}

	public void setIdListaPrecioDet(String idListaPrecioDet) {
		this.idListaPrecioDet = idListaPrecioDet;
	}

	public String getIdListaPrecio() {
		return idListaPrecio;
	}

	public void setIdListaPrecio(String idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}

	public Double getLimitemin() {
		return limitemin;
	}

	public void setLimitemin(Double limitemin) {
		this.limitemin = limitemin;
	}

	public Double getLimitemax() {
		return limitemax;
	}

	public void setLimitemax(Double limitemax) {
		this.limitemax = limitemax;
	}

	public String getTipomagnitud() {
		return tipomagnitud;
	}

	public void setTipomagnitud(String tipomagnitud) {
		this.tipomagnitud = tipomagnitud;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Boolean getEsfragil() {
		return esfragil;
	}

	public void setEsfragil(Boolean esfragil) {
		this.esfragil = esfragil;
	}

	public Double getImpuesto1() {
		return impuesto1;
	}

	public void setImpuesto1(Double impuesto1) {
		this.impuesto1 = impuesto1;
	}

	public Double getImpuesto2() {
		return impuesto2;
	}

	public void setImpuesto2(Double impuesto2) {
		this.impuesto2 = impuesto2;
	}

	public Double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}
	
	  public String getFormula() {
	        return formula;
	    }

	    public void setFormula(String formula) {
	        this.formula = formula;
	    }

	@Override
	 public String toString() {
        return "parametroEditDetalle [idListaPrecioDet=" + idListaPrecioDet + ", idListaPrecio=" + idListaPrecio
                + ", limitemin=" + limitemin + ", limitemax=" + limitemax + ", tipomagnitud=" + tipomagnitud
                + ", precio=" + precio + ", esfragil=" + esfragil + ", impuesto1=" + impuesto1 + ", impuesto2="
                + impuesto2 + ", precioTotal=" + precioTotal + ", formula=" + formula + "]";
    }
	
	
	

}




public static void RetornarLista(HttpServletRequest req, HttpServletResponse resp, String idLista,
		Usuario usuarioLogin) throws Exception {
	
	ListaPrecio lp=new ListaPrecio();
	ListaPrecioDAO lpD = new ListaPrecioDAO();
	
	lp.setIdListaPrecio(idLista);
	
	
	lp=(ListaPrecio) lpD.CargarClase(lp, usuarioLogin);
	log.debug("Lista de Precio Cargado: " + lp.toString());
	
	Tools.JsonGenerator(resp, lp);
}

@SuppressWarnings("unchecked")
public static void generarListadoListas(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
	List<ListaPrecio> listas = new ArrayList<ListaPrecio>();
	ListaPrecioDAO lpD = new ListaPrecioDAO();
	
	listas = (List<ListaPrecio>) lpD.Listar(usuarioLogin);
	log.debug("Listas de Precios:" + listas.toString());
	
	Tools.JsonGenerator(resp, listas);
}

@SuppressWarnings("unchecked")
public static void generarListasFormula(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws Exception {
	List<ListaPrecio> listas = new ArrayList<ListaPrecio>();
	ListaPrecioDAO lpD = new ListaPrecioDAO();
	
	listas = (List<ListaPrecio>) lpD.ListarConFormula(usuarioLogin);
	log.debug("Listas de Precios:" + listas.toString());
	
	Tools.JsonGenerator(resp, listas);
}

public static Double CalcularPrecioPorFormula(HttpServletRequest req, HttpServletResponse resp, Usuario usuarioLogin) throws SQLException, IOException {
	
	//System.out.println(req.getParameter("idListaPrecio"));
	
	
	JsonObject datoPrecio = Tools.JsonReciber(req, resp);
	
	log.debug("datoPrecio = " + datoPrecio.toString());
	
	Double retorno = 0d;
	String idListaPrecioOriginal = datoPrecio.get("idListaPrecio").getAsString();
	//String sesFragil = req.getParameter("esFra");
	String peso = datoPrecio.get("peso").getAsString();
	String volumen = datoPrecio.get("volumen").getAsString();
	String valor = datoPrecio.get("valor").getAsString();
	String codigoRecorrido = datoPrecio.get("codigoRecorrido").getAsString();

	
	
	/**
	 *cargar clase para obtener la formula a resolver
	 *
	 *
	 *procesar la formula
	 *
	 *
	 *
	 *
	 * @peso @* @Buscar(peso ,tablax) @+ @volumen @* @BUSCAR(volumen,tablay) @+ @seguro @+ @cadete @+ @comisionista
	 * 
	 * split(formula, "@")
	 * 
	 * servdet.peso-C   si el texto en el vector finaliza con "-C" es un campo en tabla
	 *				siwtch por signo
	 * => numero
	 *
	 *  *
	 *
	 * BUSCAR(servdet.peso-C,tablax) si las 6 letras son "BUSCAR" => split (posVector, "(")
	 * 		Buscar
	 * 		servdet.peso-C,tablax   => split(posicion1, ",") => servdet.peso-C => proceso el valor
	 * 															tablax		   => buscas valor en tablax
	 * => numero
	 * 
	 *  +
	 *  
	 * 
	 * 35
	 * *
	 * 1200
	 * +			
	 * 150
	 * *
	 * 500
	 * + 
	 * 
	 * var 35*1200+150*500...
	 * 
	 * mem *
	 * 
	 * cont 1
	 * 
	 */
	ListaPrecioDetalle listaPrecioDetalle = new ListaPrecioDetalle();
	ListaPrecioDetalleDAO lD = new ListaPrecioDetalleDAO();
	List<ListaPrecioDetalle> detalles = new ArrayList<ListaPrecioDetalle>();
	String formula="";
	ArrayList<String> formulaEnString;
	
	detalles = lD.ListarPorCabecera(idListaPrecioOriginal);
	
	for (ListaPrecioDetalle item : detalles) {
		formula = item.getFormula();
	}
	
	 formulaEnString= procesarFormula(formula, usuarioLogin, false, peso, volumen, valor, codigoRecorrido);
	
	 retorno = resolverFormula(formulaEnString);
	 
	 
	return retorno;
}

private static boolean esPeso(String valor) {
	return "PESO".equalsIgnoreCase(valor.trim());
}

private static boolean esVolumen(String valor) {
	return "VOLUMEN".equalsIgnoreCase(valor.trim());
}

private static boolean esValor(String valor) {
	return "VALOR".equalsIgnoreCase(valor.trim());
}

/**
 * Procesa una fórmula dada analizando sus componentes y calculando valores derivados
 * Basado en los parámetros proporcionados. Evalúa palabras clave específicas como "peso", "volumen",
 * "Valor", junto con operaciones o valores numéricos, y agrega resultados apropiados o derivados
 * Precios a la lista devuelta.
 *
// * @param fórmula La fórmula en formato de cadena, que contiene palabras clave u operaciones para ser procesadas.
// * @param usuariologin El objeto de usuario registrado, utilizado para el contexto en la recuperación de datos relacionados con los precios.
// * @param esfragil Un booleano que indica si el elemento que se procesa es frágil.
// * @param Cantidades Matriz de cuerdas de longitud variable que representan valores o identificadores numéricos
 * Utilizado en la fórmula (por ejemplo, peso, volumen, valor, código).
 * @return una lista de matrices que contiene componentes individuales de la fórmula procesada, incluida
 * Resultados calculados o palabras clave resueltas, en orden secuencial.
 */
private static ArrayList<String> procesarFormula(String formula, Usuario usuarioLogin, boolean esFragil, String... cantidades) {
	ArrayList<String> retorno = new ArrayList<String>() ;
	String[] formulaBase = formula.split("@"); //Obtengo la formula en vertical
	String[] tablaCampo;
	Double peso = Double.parseDouble(cantidades[0]);
	Double volumen = Double.parseDouble(cantidades[1]);
	Double valor = Double.parseDouble(cantidades[2]);
	String codigoRecorrido = cantidades[3];
	
	
	for (String item : formulaBase) {
		if(!item.equals("")) {
			boolean yaEncontre = false;
			
			String auxItem = item.toString().trim();
			
			if(esPeso(auxItem)) {
				retorno.add(peso.toString());
				yaEncontre = true;
			} else if (esVolumen(auxItem)) {
				retorno.add(volumen.toString());
				yaEncontre = true;
			} else if (esValor(auxItem)) {
				retorno.add(valor.toString());
				yaEncontre = true;
			}
			

		
			
		// pregunto si es signo
			if ((item.trim().equals("+")||item.trim().equals("-")||item.trim().equals("*")||item.trim().equals("/")
					||item.trim().equals("(")||item.trim().equals(")") )
					&& (yaEncontre==false)) {
				retorno.add(item);
				yaEncontre=true;
			}
			
		// pregunto si es numerico
			 boolean esNumerico = item.trim().matches("-?\\d+(\\.\\d+)?");
			if(esNumerico && yaEncontre==false) {
				retorno.add(item);
				yaEncontre=true;
			}
		
		// preguntar si es buscar
			
			if (yaEncontre==false) {
				if(item.trim().length()>=6) {
					if((item.trim().substring(0, 6).toUpperCase()).equals("BUSCAR")) {
						String auxBusq = item.trim().substring(7);
			
						auxBusq = auxBusq.trim().substring(0, auxBusq.length()-1);
						String[] busquedaLimpia = auxBusq.split(",");
						
						ListaPrecioDAO lpD = new ListaPrecioDAO();
						BeanPrecio beamPrecio = new BeanPrecio();
						
						switch (busquedaLimpia[0].toUpperCase().trim()) {
							case "PESO":
								beamPrecio = lpD.precioEnListaDeCalculo(usuarioLogin.getEmpresa().getIdEmpresa(),
										 peso, Colecciones.PESO.toString(), esFragil, busquedaLimpia[1].trim());
								
								break;
								
							case "VOLUMEN":
								beamPrecio = lpD.precioEnListaDeCalculo(usuarioLogin.getEmpresa().getIdEmpresa(),
										 volumen, Colecciones.VOLUMEN.toString(), esFragil, busquedaLimpia[1].trim());
								break;
								
							case "VALOR":
								beamPrecio = lpD.precioEnListaDeCalculo(usuarioLogin.getEmpresa().getIdEmpresa(),
										 valor, Colecciones.VALOR.toString(), esFragil, busquedaLimpia[1].trim());

								break;
								
							case "CODIGORECORRIDO":
								beamPrecio = lpD.precioEnListaDeCalculoPorDescripcion(usuarioLogin.getEmpresa().getIdEmpresa(),
										codigoRecorrido, busquedaLimpia[1].trim());
						
								break;
							default:
								beamPrecio = lpD.precioEnListaDeCalculoPorDescripcion(usuarioLogin.getEmpresa().getIdEmpresa(),
										busquedaLimpia[0].toUpperCase().trim(), busquedaLimpia[1].trim());
						}	
						

						
						retorno.add(Double.toString(beamPrecio.getPrecioTotal()));
						yaEncontre=true;
					}
				}
			}
		}
	}	
	
	
	log.debug(retorno.toString());
	
	return retorno;
}


/**
 * Resuelve una fórmula matemática representada como una lista de cuerdas.
 * Concatena los elementos de la fórmula, evalúa la expresión resultante y calcula un resultado numérico.
 *
 //* @param FormulaAntring Una lista de cadenas que representan los componentes de la fórmula a resolver.
 * Cada componente podría ser un número, operador o variable para formar una expresión matemática válida.
 * @return El resultado de la fórmula evaluada como un doble. Devuelve 1.0 si se produce un error durante la evaluación.
 */
private static Double resolverFormula(ArrayList<String> formulaEnString) {
	Double retorno=0d;
	
	StringBuilder formula = new StringBuilder();
	for (String item : formulaEnString) {
		formula.append(item);
	}
	
	String expresion = formula.toString();
	
	try {
		JexlEngine jexl = new JexlBuilder().create();
		JexlContext context = new MapContext();
		
		JexlExpression e = jexl.createExpression(expresion);
		Object result = e.evaluate(context);
		
		retorno = Double.parseDouble(result.toString());
		log.debug(expresion);
		log.debug(result);
	
	} catch (JexlException ex) {
		log.error("Error al intentar resolver la expresion obtenida de la formula " + ex.getMessage() + " - " + ex.getCause());
		return 1d;
	}
	
	
	
	return retorno;
}



}





