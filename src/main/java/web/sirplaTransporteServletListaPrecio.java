package web;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import com.google.gson.Gson;

import colecciones.*;
import database.*;
import entities.*;
import entities.beans.*;
import servicios.*;
import tools.Tools;

@WebServlet("/sirplaTransporteServletListaPrecio")
public class sirplaTransporteServletListaPrecio extends HttpServlet implements Serializable{

	private static final long serialVersionUID = 1L;

	private static final Logger log = Logger.getLogger(sirplaTransporteServletListaPrecio.class);

	@SuppressWarnings("static-access")
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String accion = req.getParameter("accion");
		String usuarioId = req.getParameter("usuario");
		
		Usuario usuarioLogin = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		usuarioLogin.setIdUsuario(usuarioId);
		
		try {
			usuarioLogin = uD.CargarClase(usuarioLogin);
			log.info("Se cargo la clase usuario: " + usuarioLogin.toString());
			
		} catch (SQLException e) {
			log.error("Error al cargar la clase de usuarios" + e.getMessage() + " " + e.getCause());
		}
		
		
		if (accion != null) {
			switch(accion) {
			case "LISTASPRECIOS":
				try {
					ServicioListaPrecio.generarListadoListas(req,resp,usuarioLogin);
				} catch (Exception e) {
					log.error("Error al retornar el json con el listado de Listas de precios - " + e.getMessage() + " - " + e.getCause());
				}
				break;
			case "LISTASPRECIOSFORMULA":
				try {
					ServicioListaPrecio.generarListasFormula(req,resp,usuarioLogin);
				} catch (Exception e) {
					log.error("Error al retornar el json con el listado de Listas de precios conf formula- " + e.getMessage() + " - " + e.getCause());
				}
				break;
				
				
			case "LISTARLISTAPRECIO":
				ServicioListaPrecio.mostrarListaPrecio(req, resp, usuarioLogin);
				break;
			case "LISTARDETALLES":
				String idListaPrecio = req.getParameter("idListaPrecio");

				ServicioListaPrecio.mostrarListaDetalle(req,resp,idListaPrecio, usuarioLogin);
				break;
			case"BORRARLISTA":

				String idListaPrecioo= req.getParameter("id");
				//	String idListaPrecioo = req.getParameter("idListaPrecio");
				String usuarioLista = req.getParameter("usuario");	
				int resultado = ServicioListaPrecio.borrarListaPrecio(req, resp,
						usuarioLogin, idListaPrecioo);

				//ServicioListaPrecio.mostrarListaPrecio(req, resp, usuarioLogin);
				
				Tools.JsonGenerator(resp, resultado );
				
				
				log.debug("por aca pasa");
				break;
			case "BORRARLISTAPRECIODET":

				String idListaDet=req.getParameter("id");
				Gson gson= new Gson();	
				String valor="";	

				List<ListaPrecioDetalle> detalles = new ArrayList<ListaPrecioDetalle>();
				detalles=ServicioListaPrecio.borrarListaPrecioDet(req, resp, usuarioLogin, idListaDet);


				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				valor = gson.toJson(detalles);
				PrintWriter printWriter = resp.getWriter();
				printWriter.write(valor);
				printWriter.close();

				break;

			case "LISTASACLONAR":
				List<BeanCampoSelect>listasDisponibles = new ArrayList<BeanCampoSelect>();

				listasDisponibles=ServicioListaPrecio.ListarListasDisponiblesAClonar(req,resp,usuarioLogin);
				Gson gsonClonar=new Gson();	
				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				String valorClonar = gsonClonar.toJson(listasDisponibles);
				PrintWriter printWriterClonar=resp.getWriter();
				printWriterClonar.write(valorClonar);
				printWriterClonar.close();	
				break;

			case "TIENEDETALLES":
				List<ListaPrecioDetalle> listDet = new ArrayList<ListaPrecioDetalle>();
				ListaPrecioDetalleDAO lpdD = new ListaPrecioDetalleDAO();
				Boolean tieneDetalle = false;

				String idListaOriginal = req.getParameter("idLista");

				try {
					listDet = lpdD.ListarPorCabecera(idListaOriginal);
					if (listDet.size()>0) {
						tieneDetalle=true;
					}
				} catch (SQLException e) {
					tieneDetalle=false;
				}
				Gson gsonConsultar=new Gson();	
				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				String valorConsultar = gsonConsultar.toJson(tieneDetalle);
				PrintWriter printWriterConsultar=resp.getWriter();
				printWriterConsultar.write(valorConsultar);
				printWriterConsultar.close();	


				break;
				
			case "PRECIOACTIVO":
				
				String strValor = req.getParameter("val");
				Double valorRef = Double.parseDouble(strValor);
				String valorMagnitud = req.getParameter("mgn");
				String idEmp = req.getParameter("iEm");
				Boolean esFrg = req.getParameter("frg").equals("1")?true:false;
				
				
				
				List<BeanPrecio>precios = new ArrayList<BeanPrecio>();
				ListaPrecioDAO lpD = new ListaPrecioDAO();
				
				precios = lpD.preciosDisponibles(idEmp, true, valorRef, valorMagnitud, esFrg);
				
				Gson gsonPrecioActivo=new Gson();	
				resp.setContentType("application/json");
				resp.setCharacterEncoding("UTF-8");
				String jsonPrecioActivo = gsonPrecioActivo.toJson(precios);
				PrintWriter printWriterPrecioActivo=resp.getWriter();
				printWriterPrecioActivo.write(jsonPrecioActivo);
				printWriterPrecioActivo.close();
				
				break;
				
			case "SELECTDETAIL":
				String idDetalleLista = req.getParameter("idDetail");
				try {
					ServicioListaPrecio.RetornarLista(req,resp, idDetalleLista, usuarioLogin);
				} catch (Exception e) {
					log.error("Error al cargar los datos de la lista de precio " + e.getMessage() + " " + e.getCause());
				}
			
			
			}}
		
	}


	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Usuario usuarioLogin = new Usuario();
		
		try {
			usuarioLogin = ServicioLogin.usuarioLogineado(req, resp);
			log.info("Se cargo el usuario logineado " + usuarioLogin.toString());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("Error al intentar cargar el usuario logienado");
			e.printStackTrace();
		}
		
		String accion = req.getParameter("accion");
		
		log.debug(accion);
		
		
		if(accion!=null) {
			switch(accion) {
			case("ALTALISTAPRECIO"):
				try {
					ServicioListaPrecio.agregarListaPrecio(req, resp, usuarioLogin);
				} catch (IOException | ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			break;
			
			case("ALTALISTAPRECIOFORMULA"):
				try {
					log.debug(req);
					ServicioListaPrecio.agregarListaPrecioFormula(req, resp, usuarioLogin);
				} catch (Exception e) {
					log.error("Error al generar la lista de Detalle." + e.getMessage() + e.getCause());
				}
			break;
			
			case("ALTALISTAPRECIODETALLE"):
				try {
					ServicioListaPrecio.agregarListaPrecioDetalle(req, resp, usuarioLogin);
				} catch (Exception e) {
					log.error("Error al generar la lista de Detalle." + e.getMessage() + e.getCause());
				}
			break;
//			case"BORRARLISTA":
//				try {
//					String idListaPrecioo = req.getParameter("id");
//				//	String idListaPrecioo = req.getParameter("idListaPrecio");
//					String usuarioLista = req.getParameter("usuario");
//					ServicioListaPrecio.borrarListaPrecio(req, resp, usuarioLogin, idListaPrecioo);
//				} catch (Exception e) {
//					log.error("Error al generar la lista de Detalle." + e.getMessage() + e.getCause());
//				}
//				break;
			
			case"BORRARDETALLE":
				try {
					String idListaPrecio = req.getParameter("id");
					ServicioListaPrecio.borrarListaPrecioDet(req, resp, usuarioLogin, idListaPrecio);
				} catch (Exception e) {
				log.error("Error al generar la lista de Detalle." + e.getMessage() + e.getCause());
				}
				break;
			case("EDITARLISTAPRECIO"):
				try {
					
					ServicioListaPrecio.editarListaPrecio(req, resp, usuarioLogin);
				} catch (Exception e) {
					e.printStackTrace();
				}
				break;
			case("EDITARLISTAPRECIODETALLE"):
				try {
					
					String valor;
					
					List<ListaPrecioDetalle> listaActualizada=ServicioListaPrecio.editarListaPrecioDet(req, resp, usuarioLogin);
					
//					valorRetorno=ServicioListaPrecio.actualizacionGeneralPrecio(req, resp, usuarioLogin,idListaPrecio,tipoActualizacion,montoActualizacion);
//					
//					
					
					Gson gsonActualizarDetalles = new Gson();					
					resp.setContentType("application/json");
					resp.setCharacterEncoding("UTF-8");
					if (listaActualizada!=null) {
						valor = gsonActualizarDetalles.toJson(listaActualizada);
					}else {
						String valorRetorno = "false";
						valor = gsonActualizarDetalles.toJson(valorRetorno);
					}
	    			PrintWriter printWriter = resp.getWriter();
					printWriter.write(valor);
					printWriter.close();	
					
					
					
				} catch (Exception e) {
					log.error("Error al generar la modificacion de lista de precio" + e.getMessage() + e.getCause());
				}
				break;
				
			case("EDITARLISTAPRECIODETALLEF"):
				try {
					
					String valor;
					
					List<ListaPrecioDetalle> listaActualizada=ServicioListaPrecio.editarListaPrecioDetF(req, resp, usuarioLogin);
					
//					valorRetorno=ServicioListaPrecio.actualizacionGeneralPrecio(req, resp, usuarioLogin,idListaPrecio,tipoActualizacion,montoActualizacion);
//					
//					
					
					Gson gsonActualizarDetalles = new Gson();					
					resp.setContentType("application/json");
					resp.setCharacterEncoding("UTF-8");
					if (listaActualizada!=null) {
						valor = gsonActualizarDetalles.toJson(listaActualizada);
					}else {
						String valorRetorno = "false";
						valor = gsonActualizarDetalles.toJson(valorRetorno);
					}
	    			PrintWriter printWriter = resp.getWriter();
					printWriter.write(valor);
					printWriter.close();	
					
					
					
				} catch (Exception e) {
					log.error("Error al generar la modificacion de lista de precio" + e.getMessage() + e.getCause());
				}
				break;
				
			case "CLONARLISTAPRECIO":
				String idListaPrecioOriginal = req.getParameter("selectListaPrecio");
				
				String idListaPrecioClonada = req.getParameter("idListaClonada");
				
				boolean resultado = false;
				
				resultado=ServicioListaPrecio.clonarListaDetalle( req,resp, idListaPrecioOriginal, idListaPrecioClonada, usuarioLogin);
				
				if(resultado) {
					ServicioListaPrecio.mostrarListaPrecio(req, resp, usuarioLogin);
				}
			
			break;
			case"ACTUALIZARLISTAPRECIO":
            	try {
            		
            		String jsonActualizacion = "";
            		BufferedReader brActualizacion = new BufferedReader(new InputStreamReader(req.getInputStream()));
                		if(brActualizacion!=null) {
                			jsonActualizacion = brActualizacion.readLine();
                			
                			ParametroActualizacion paramAct = new Gson().fromJson(jsonActualizacion, ParametroActualizacion.class);
                			
	    					String idListaPrecio = paramAct.id;
	    					String tipoActualizacion = paramAct.t;
	    					Double montoActualizacion = Double.parseDouble(paramAct.v);
	    					Boolean valorRetorno;
	    					//Recibis el valor del option (si es % o es monto)
	    					valorRetorno=ServicioListaPrecio.actualizacionGeneralPrecio(req, resp, usuarioLogin,idListaPrecio,tipoActualizacion,montoActualizacion);
	    					
	    					
	    					Gson gsonActualizarPrecio = new Gson();
	    					
	    					resp.setContentType("application/json");
	    					resp.setCharacterEncoding("UTF-8");
	    					String valor = gsonActualizarPrecio.toJson(valorRetorno);
	    	    			PrintWriter printWriter = resp.getWriter();
	    					printWriter.write(valor);
	    					printWriter.close();	
                		}
    				
                	} catch (Exception e) {
    					e.printStackTrace();
    				}
            	
			break;
			case "FORMULAPRECIO":
				
				try {
					Double precioByFormula = ServicioListaPrecio.CalcularPrecioPorFormula(req,resp, usuarioLogin);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					log.error("Error al calcular el precio por formula " + e.getMessage() + " - " + e.getCause());
				}
				
				
			break;
			
			default:
			}
			
		}
		
		
	}
	
	

	private void CargarDatosDesdeJson(ListaPrecio l, ParametroAlta p) {
		Usuario u = new Usuario();
		UsuarioDAO uD = new UsuarioDAO();
		
		Empresa e = new Empresa();
		EmpresaDAO eD = new EmpresaDAO();
		
		Ubicacion ub = new Ubicacion();
		UbicacionDAO ubD = new UbicacionDAO();
		
		
		try {
			u.setIdUsuario(p.getIdUsuario());
			u=uD.CargarClase(u);
			e=eD.cargarClase(u.getEmpresa().getIdEmpresa(), Colecciones.Empresas.ID);
			
			ub=ubD.CargarClase(u.getUbicacion().getIdUbicacion(), e.getIdEmpresa());
			
			l.setIdListaPrecio(p.getIdListaPrecio());
			l.setNombreLista(p.getNombreLista());
			l.setEstado(p.getEstado());
			l.setFechaCreacion(Tools.DarFormatoFecha(p.getFechaCreacion()));
			l.setUsuario(u);
			l.setEmpresa(e);
			l.setUbicacion(ub);
			
			
		} catch (SQLException e1) {
			log.error("Error al pasar los datos desde el json al objeto lista cabecera" + e1.getMessage() + e1.getCause());
			l=null;
		}
		
				
	}



	public class ParametroActualizacion implements Serializable {
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;
		
		private String id;
		private String t;
		private String v;
		
		public ParametroActualizacion() {
		}
		public ParametroActualizacion(String id, String t, String v) {
			this.id = id;
			this.t = t;
			this.v = v;
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getT() {
			return t;
		}
		public void setT(String t) {
			this.t = t;
		}
		public String getV() {
			return v;
		}
		public void setV(String v) {
			this.v = v;
		}
		@Override
		public String toString() {
			return "ParametroActualizacion [id=" + id + ", t=" + t + ", v=" + v + "]";
		}
		
		 
		
	}
	
	public class ParametroAlta implements Serializable {
		
		private static final long serialVersionUID = 1L;
	
		private String idListaPrecio;
		private String nombreLista;
		private String fechaCreacion;
		private Boolean estado;
		private String idUsuario;
		
		public ParametroAlta() {
		}

		public String getIdListaPrecio() {
			return idListaPrecio;
		}

		public void setIdListaPrecio(String idListaPrecio) {
			this.idListaPrecio = idListaPrecio;
		}

		public String getNombreLista() {
			return nombreLista;
		}

		public void setNombreLista(String nombreLista) {
			this.nombreLista = nombreLista;
		}

		public String getFechaCreacion() {
			return fechaCreacion;
		}

		public void setFechaCreacion(String fechaCreacion) {
			this.fechaCreacion = fechaCreacion;
		}

		public Boolean getEstado() {
			return estado;
		}

		public void setEstado(Boolean estado) {
			this.estado = estado;
		}

		public String getIdUsuario() {
			return idUsuario;
		}

		public void setIdUsuario(String idUsuario) {
			this.idUsuario = idUsuario;
		}

		@Override
		public String toString() {
			return "ParametroAlta [idListaPrecio=" + idListaPrecio + ", nombreLista=" + nombreLista + ", fechaCreacion="
					+ fechaCreacion + ", estado=" + estado + ", idUsuario=" + idUsuario + "]";
		}
		
		
		
	}
}

	
	





