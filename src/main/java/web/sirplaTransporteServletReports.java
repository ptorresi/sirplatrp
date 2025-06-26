package web;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import colecciones.Colecciones;
import database.Conex;
import database.EmpresaDAO;
import database.ServicioDAO;
import database.UsuarioDAO;
import entities.Empresa;
import entities.Servicio;
import entities.Usuario;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;
import org.apache.log4j.Logger;

/**
 * Servlet implementation class sirplaTransporteServletReports
 */
@WebServlet(description = "Servlet Concentrador de Reportes", urlPatterns = { "/sirplaTransporteServletReports" })
public class sirplaTransporteServletReports extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(sirplaTransporteServletReports.class);


	/**
	 * METODO PARA DIAGNOSTICO DE REPORTES
	 */
	private void diagnosticarRecursos( Class<?> clase){
		try{

			Field ReportBasePath = clase.getDeclaredField("REPORT_BASE_PATH");
			Field PdfContentType = clase.getDeclaredField("PDF_CONTENT_TYPE");
			Field ImageUrlBase = clase.getDeclaredField("IMAGE_URL_BASE");
			Field MainReportName = clase.getDeclaredField("MAIN_REPORT_NAME");
			Field DetailReportName = clase.getDeclaredField("DETAIL_REPORT_NAME");


			//Verificar acceso a reportes
			String reportPath = getServletContext().getRealPath((String)ReportBasePath.get(null));
			log.info("Ruta de Reporte: " + reportPath);


			InputStream mainReport = getServletContext().getResourceAsStream(
					(String) ReportBasePath.get(null) + (String) MainReportName.get(null));
			log.info("Reporte principal disponible: " + (mainReport != null));
			if(mainReport != null) mainReport.close();

			InputStream detailReport = getServletContext().getResourceAsStream(
					(String) ReportBasePath.get(null) + (String) DetailReportName.get(null) );
			log.info("Reporte detalle disponible: " + (detailReport != null));
			if(detailReport != null) detailReport.close();

			//Verificar conexion a DB
			Connection conn = Conex.getConnection(false);
			log.info("Conexion DB disponible: " + (conn != null));
			if (conn != null) conn.close();

			//Informacion del sistema
			log.info("java.io.tmpdir: " + System.getProperty("java.io.tmpdir"));
			log.info("user.dir: " + System.getProperty("user.dir"));



		} catch (Exception e) {
			log.error("Error en diagnostico: " + e.getMessage(), e);
		}
	}





	/**
     * @see HttpServlet#HttpServlet()
     */
    public sirplaTransporteServletReports() {
        super();
        // TODO Auto-generated constructor stub
    }



	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String tipoReporte = request.getParameter("R");
		String idEmpresa = request.getParameter("ie");
		
		if (tipoReporte!=null) {
			
			if(tipoReporte.equals("0001")) {

				String idOrdenTransporte = request.getParameter("iot");
				
				try {
					imprimirCartaPorte(idEmpresa, idOrdenTransporte, response);
				} catch (SQLException e) {
					log.error("Error al generar los datos en el reporte de carta porte" + e.getMessage() + " " + e.getCause());

				} catch (JRException e) {
					log.error("Error en el reporte de carta porte" + e.getMessage() + " " + e.getCause());

				} catch (IOException e) {
					log.error("Error en la salida del reporte de carta porte" + e.getMessage() + " " + e.getCause());
				}
			
			}
			if(tipoReporte.equals("0002")) {
				String idServicio = request.getParameter("iser");
				String idUsuario = request.getParameter("iue");

                try {
                    imprimirGuiaCarga(idEmpresa,idServicio,idUsuario,response);
                } catch (SQLException e) {
					log.error("Error al generar los datos en el reporte de guia de carga" + e.getMessage() + " " + e.getCause());
                } catch (IOException e) {
                    log.error("Error en la salida del reporte de guia de carga" + e.getMessage() + " " + e.getCause());
                } catch (JRException e) {
                    log.error("Error en el reporte de guia de carga" + e.getMessage() + " " + e.getCause());
                }
            }

			if(tipoReporte.equals("0003")) {
				String idServicio = request.getParameter("iser");
				String idUsuario = request.getParameter("iue");

				try{
					imprimirEtiquetas(idEmpresa,idServicio,idUsuario,response);

				} catch (SQLException e) {
					log.error("Error al generar los datos en el reporte de etiquetas" + e.getMessage() + " " + e.getCause());
				} catch (IOException e) {
					log.error("Error en la salida del reporte de etiquetas" + e.getMessage() + " " + e.getCause());
				} catch(JRException e) {
					log.error("Error en el reporte de etiquetas" + e.getMessage() + " " + e.getCause());
				}
				
			}

		}

	}
	
	
	private void imprimirCartaPorte(String idEmpresa, String idOrdenTranporte, HttpServletResponse response)
			throws SQLException, JRException, IOException {
	//Aqui defino el nombre del reporte
		
			String reportPath = "/WEB-INF/reports/CartaPorte.jasper";
			String reportDir = new File(reportPath).getParent();
			String imagePath = "https://sirpla.com/wp/wp-content/uploads/2019/06/" + idEmpresa + ".png";
			
			InputStream reportStream = getServletContext().getResourceAsStream(reportPath);

			//Aqui abro la conexion para el reporte
			Connection cnn=Conex.getConnection(false);

			Map<String, Object> parametros = new HashMap<>();
			parametros.put("codigoOC", idOrdenTranporte);
			parametros.put("paramIdEmpresa", idEmpresa);
			parametros.put("imagePath", imagePath);

			//lleno el reporte con datos
			JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, parametros, cnn);
		
			//Exportar el reporte a pdf
			byte[] pdf = JasperExportManager.exportReportToPdf(jasperPrint);
			
			//Configurar la respuesta HTTP
			response.setHeader("Content-Disposition", "inline; filename=CartaPorte.pdf");
			response.setContentType("application/pdf");
			response.setContentLength(pdf.length);
			response.getOutputStream().write(pdf);
		
	}

	//================================= IMPRESION GUIA DE CARGA============================================

	private static final class ReportGuiaCargaConstants {
		static final String PDF_CONTENT_TYPE = "application/pdf";
		static final String IMAGE_URL_BASE = "https://sirpla.com/wp/wp-content/uploads/2019/06/";
		static final String REPORT_BASE_PATH = "/WEB-INF/reports/";
		static final String MAIN_REPORT_NAME = "guiaCarga.jasper";
		static final String DETAIL_REPORT_NAME =  "guiaCargaDetail.jasper";
	}


	private final EmpresaDAO empresaDAO = new EmpresaDAO();
	private final UsuarioDAO usuarioDAO = new UsuarioDAO();

	private void imprimirGuiaCarga(String idEmpresa, String idServicio, String idUsuario,
								   HttpServletResponse response) throws SQLException, JRException, IOException {

		// metodo para diagnosticar recursos
		diagnosticarRecursos(ReportGuiaCargaConstants.class);


		String reportPath = validaryObtenerRutaReporte();

		try(InputStream reportStream = obtenerYValidarStreamReporte();
			Connection conexion = obtenerYValidarConexion()) {

			Empresa empresa = obtenerYValidarEmpresa(idEmpresa);
			Usuario usuario = obtenerYValidarUsuario(idUsuario);
			Map<String, Object> parametros = crearParametrosReporte(idEmpresa, idServicio,
					usuario.getUserName(), empresa, reportPath);

			byte[] pdfBytes = generarPDF(reportStream, parametros, conexion);
			enviarRespuesta(response, pdfBytes, "GuiaCarga.pdf");

		}
	}

	private InputStream obtenerYValidarStreamReporte() throws IOException {
		InputStream reportStream = getServletContext().getResourceAsStream(ReportGuiaCargaConstants.REPORT_BASE_PATH
				+ ReportGuiaCargaConstants.MAIN_REPORT_NAME);

		if (reportStream==null) {
			String message = "No se encontro el reporte de guia de carga " + ReportGuiaCargaConstants.MAIN_REPORT_NAME;
			log.error(message);
			throw new IOException(message);
		}
		return reportStream;
	}

	private String validaryObtenerRutaReporte() throws IOException {
		String reportPath = getServletContext().getRealPath(ReportGuiaCargaConstants.REPORT_BASE_PATH);

		if(reportPath==null) {
			String message = "No se pudo resolver la ruta del directorio de reportes";
			log.error(message);
			throw new IOException(message);
		}
		return reportPath.endsWith(File.separator) ? reportPath : reportPath + File.separator;
	}

	private Connection obtenerYValidarConexion() throws SQLException {
		Connection conexion = Conex.getConnection(false);
		if (conexion == null) {
			String message ="No se pudo establecer la conexión a la base de datos";
			log.error(message);
			throw new SQLException(message);
		}
		return conexion;

	}
	private Empresa obtenerYValidarEmpresa(String idEmpresa) throws SQLException {
		Empresa empresa = empresaDAO.cargarClase(idEmpresa, Colecciones.Empresas.ID);
		if(empresa==null){
			String message = "No se encontro la empresa con ID: " + idEmpresa;
			log.error(message);
			throw new SQLException(message);
		}
		return empresa;
	}

	private Usuario obtenerYValidarUsuario(String idUsuario) throws SQLException {
		Usuario usuario = new Usuario();
		usuario.setIdUsuario(idUsuario);
		usuario = usuarioDAO.CargarClase(usuario);
		if(usuario.getUserName()==null){
			String message = "No se encontro el usuario con ID: " + idUsuario;
			log.error(message);
			throw new SQLException(message);
		}
		return usuario;
	}

	private Map<String, Object> crearParametrosReporte(String idEmpresa, String idServicio,
													   String idUsuario, Empresa empresa, String reportPath)
			throws IOException, JRException {

		Map<String, Object> parametros = new HashMap<>();

		parametros.put("idEmpresa", idEmpresa);
		parametros.put("idServicio", idServicio);
		parametros.put("userid", idUsuario);
		parametros.put("imagePath", ReportGuiaCargaConstants.IMAGE_URL_BASE + idEmpresa + ".png");
		parametros.put("nombreEmpresa", empresa.getNombre());
		parametros.put("DomicilioEmpresa", empresa.getDomicilio());
		parametros.put("CiudadEmpresa", empresa.getLocalidad());

		//SOLUCION ROBUSTA: Cargar el subreporte como InputStream

		InputStream subreportStream = getServletContext().getResourceAsStream(
				ReportGuiaCargaConstants.REPORT_BASE_PATH + ReportGuiaCargaConstants.DETAIL_REPORT_NAME);

		if(subreportStream==null) {
			throw new IOException("No se encontro el reporte: " + ReportGuiaCargaConstants.DETAIL_REPORT_NAME);
		}

		try{
			JasperReport subreport = (JasperReport) JRLoader.loadObject(subreportStream);
			parametros.put("SUBREPORT", subreport);
			log.debug("Subreporte cargado exitosamente");
		} finally {
			subreportStream.close();
		}

//		String subreportPath = reportPath + ReportGuiaCargaConstants.DETAIL_REPORT_NAME;
//		parametros.put("SUBREPORT_DIR", reportPath);
//		parametros.put("subreportPath", subreportPath);
//
//		log.debug("Parametros del reporte: " + parametros);
//		log.debug("Ruta del reporte: " + reportPath + ReportGuiaCargaConstants.MAIN_REPORT_NAME);
//		log.debug("Ruta del subreporte: " + subreportPath);
		log.debug("Parametros del reporte: " + parametros);
		return parametros;


	}

	private byte[] generarPDF(InputStream reportStream, Map<String, Object> parametros,
							  Connection conexion) throws JRException {
		log.debug("Iniciando generación del reporte con subreportes");

		Connection conex=conexion;


		//Verificar que los recursos esten disponibles
		log.debug("InputStream del reporte: " + (reportStream != null ? "OK" : "null"));
		log.debug("Conexion DB: " + (conex != null? "OK": "NULL"));

		try {
			JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, parametros, conexion);

			if (jasperPrint == null) {
				throw new JRException("Error al generar el reporte: resultado nulo");
			}

			log.debug("JasperPrint generado exitosamente. Paginas: " + jasperPrint.getPages().size());

			//Verificar que el reporte tenga contenido
			if(jasperPrint.getPages().isEmpty()){
				log.warn("El reporte no tiene paginas - posiblemente sin datos");
			}

			byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
			log.debug("PDF generado exitosamente - Tamaño: " + pdfBytes.length + " bytes");

			return pdfBytes;

		} catch (JRException e) {
			log.error("Error al generar el PDF: " + e.getMessage(), e);
			throw e;
        }

	}

	private void enviarRespuesta(HttpServletResponse response, byte[] pdfBytes, String nombreArchivo) throws IOException {

		//Limpiar cualquier contenido previo
		response.reset();

		//Configurar headers especificos para pdf
		response.setContentType(ReportGuiaCargaConstants.PDF_CONTENT_TYPE);
		response.setContentLength(pdfBytes.length);

		//Para mostrar en linea (en el navegador)
		response.setHeader("Content-Disposition", "inline; filename=\"" + nombreArchivo + "\"");

		//Headers adicionales para evitar problemas de cache
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setDateHeader("Expires", 0);

		//Escribir el pdf al response
		try(ServletOutputStream out = response.getOutputStream()) {
			out.write(pdfBytes);
			out.flush();
		}

		log.debug("Pdf - enviado exitosamente. Tamaño: " + pdfBytes.length + " bytes");
	}




	//=======================IMPRESION DE ETIQUETAS================================

	private static final class ReportEtiquetasConstants {
		static final String PDF_CONTENT_TYPE = "application/pdf";
		static final String IMAGE_URL_BASE = "https://sirpla.com/wp/wp-content/uploads/2019/06/";
		static final String REPORT_BASE_PATH = "/WEB-INF/reports/";
		static final String MAIN_REPORT_NAME = "etiquetasBultos.jasper";
		static final String DETAIL_REPORT_NAME =  "etiquetasRecepcion.jasper";
	}


	private void imprimirEtiquetas(String idEmpresa, String idServicio, String idUsuario,
								   HttpServletResponse response) throws SQLException, JRException, IOException {

		//Metodo para diagnosticar recursos
		diagnosticarRecursos(ReportEtiquetasConstants.class);

		String reportEtiquetasPath = validaryObtenerRutaReporteEtiquetas();

		try(InputStream reportEtiquetasStream = obtenerYValidarStreamReporteEtiquetas();
			Connection conexion = obtenerYValidarConexion()) {

			Servicio servicio = obtenerYValidarServicio(idServicio, idUsuario);
			Empresa empresa = obtenerYValidarEmpresa(idEmpresa);
			Usuario usuario = obtenerYValidarUsuario(idUsuario);
			Map<String, Object> parametros = crearParametrosReporteEtiquetas(empresa.getNombre(), idServicio,
					reportEtiquetasPath);

			byte[] pdfBytes = generarPDF(reportEtiquetasStream, parametros, conexion);
			enviarRespuestaEtiquetas(response, pdfBytes, "Etiquetas" + servicio.getNroservicio() + ".pdf");

		}

	}




	private Servicio obtenerYValidarServicio(String idServicio, String idUsuario) throws SQLException {
		Servicio servicio = new Servicio();
		ServicioDAO servicioDAO = new ServicioDAO();
		Usuario usuario = new Usuario();
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		usuario.setIdUsuario(idUsuario);
		usuario = usuarioDAO.CargarClase(usuario);

		if(usuario.getUserName()==null){
			String message = "No se encontro el usuario con ID: " + idUsuario;
			log.error(message);
			throw new SQLException(message);
		}

		servicio.setIdServicio(idServicio);

		servicio = (Servicio) servicioDAO.CargarClase(servicio, usuario);

		if(servicio.getNroservicio()==null){
			String message = "No se encontro el servicio con ID: " + idServicio;
			log.error(message);
			throw new SQLException(message);
		}
		return servicio;
	}


	private String validaryObtenerRutaReporteEtiquetas() throws IOException {
		String reportPath = getServletContext().getRealPath(ReportEtiquetasConstants.REPORT_BASE_PATH);

		if(reportPath==null) {
			String message = "No se pudo resolver la ruta del directorio de reportes";
			log.error(message);
			throw new IOException(message);
		}
		return reportPath.endsWith(File.separator) ? reportPath : reportPath + File.separator;
	}

	private InputStream obtenerYValidarStreamReporteEtiquetas() throws IOException {

		InputStream reportStream = getServletContext().getResourceAsStream(ReportEtiquetasConstants.REPORT_BASE_PATH
				+ ReportEtiquetasConstants.MAIN_REPORT_NAME);

		if (reportStream==null) {
			String message = "No se encontro el reporte de Etiquetas " + ReportEtiquetasConstants.MAIN_REPORT_NAME;
			log.error(message);
			throw new IOException(message);
		}
		return reportStream;
	}

	private Map<String, Object> crearParametrosReporteEtiquetas(String nombreEmpresa, String idServicio,
																String reportEtiquetasPath) {

		Map<String, Object> parametros = new HashMap<>();

		parametros.put("nombreempresa", nombreEmpresa);
		parametros.put("idservicio", idServicio);

		String subreportPath = reportEtiquetasPath + ReportGuiaCargaConstants.DETAIL_REPORT_NAME;
		parametros.put(ReportGuiaCargaConstants.DETAIL_REPORT_NAME, reportEtiquetasPath);
		parametros.put("subreportPath", subreportPath);

		log.debug("Parametros del reporte: " + parametros);
		log.debug("Ruta del reporte: " + reportEtiquetasPath + ReportGuiaCargaConstants.MAIN_REPORT_NAME);
		log.debug("Ruta del subreporte: " + subreportPath);

		return parametros;

	}

	private void enviarRespuestaEtiquetas(HttpServletResponse response, byte[] pdfBytes, String nombreArchivo) throws IOException {
		response.setHeader("Content-Disposition", "inline; filename=" + nombreArchivo);
		response.setContentType(ReportEtiquetasConstants.PDF_CONTENT_TYPE);
		response.setContentLength(pdfBytes.length);
		response.getOutputStream().write(pdfBytes);
	}
}
