package web;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Map;

import database.Conex;
import org.apache.log4j.Logger;

@WebServlet("/ConnectionMonitorServlet")
public class ConnectionMonitorServlet extends HttpServlet {

    private static final Logger log = Logger.getLogger(ConnectionMonitorServlet.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            Map<String, Integer> stats = Conex.getDataSourceStats();

            out.println("<html><body>");
            out.println("<h1>Monitor de Conexiones</h1>");
            out.println("<p>Conexiones activas: " + stats.get("numActive") + "</p>");
            out.println("<p>Conexiones inactivas: " + stats.get("numIdle") + "</p>");
            out.println("<p>Conexiones máximas: " + stats.get("maxTotal") + "</p>");
            out.println("</body></html>");
        } catch (SQLException e) {
            out.println("<html><body>");
            out.println("<h1>Error al obtener estadísticas</h1>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("</body></html>");
            log.error("Error al obtener estadísticas del DataSource", e);
        }

    }

}
