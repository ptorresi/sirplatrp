package web;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.Conex;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

/**
 * Servlet implementation class sirplaTransporteServletReports
 */
@WebServlet(description = "Servlet Concentrador de Reportes", urlPatterns = { "/sirplaTransporteServletReports" })
public class sirplaTransporteServletReports extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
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
		
		if (tipoReporte!=null) {
			
			if(tipoReporte.equals("0001")) {
				String idEmpresa = request.getParameter("ie");
				String idOrdenTransporte = request.getParameter("iot");
				
				try {
					imprimirCartaPorte(idEmpresa, idOrdenTransporte, response);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (JRException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			}
		
		
		}
		
		
		
		
		
		
	}
	
	
	private void imprimirCartaPorte(String idEmpresa, String idOrdenTranporte, HttpServletResponse response) throws SQLException, JRException, IOException {

			
		
			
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

}
