package web;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.Conex;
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
		
		
		try {
			
			
			//Aqui defino el nombre del reporte
			InputStream reportStream = getServletContext().getResourceAsStream("/WEB-INF/reports/<nombreReporte>.jasper");
			
			//Aqui abro la conexion para el reporte
			Connection cnn=Conex.getConnection(false);
			
			//lleno el reporte con datos
			JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, new HashMap<>(), cnn);
		
			//Exportar el reporte a pdf
			byte[] pdf = JasperExportManager.exportReportToPdf(jasperPrint);
			
			//Configurar la respuesta HTTP
			response.setContentType("application/pdf");
			response.setContentLength(pdf.length);
			response.getOutputStream().write(pdf);
		
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
		
	}

}
