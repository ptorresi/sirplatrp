package web;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import com.google.gson.Gson;

import colecciones.Colecciones;
import database.ClienteDAO;
import database.Conex;
import database.UsuarioDAO;
import entities.Cliente;
import entities.DataTableResponse;
import entities.Empresa;
import entities.Ubicacion;
import entities.Usuario;
import entities.beans.BeanCliente;

@WebServlet("/servletClientesForDatatable")
public class servletClientesForDatatable extends HttpServlet implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static Integer recordsFiltered=0;

	private static final Logger log = Logger.getLogger(servletClientesForDatatable.class);
	
	public servletClientesForDatatable() {
		
	}
	
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int draw = Integer.parseInt(req.getParameter("draw")); 
		int start = Integer.parseInt(req.getParameter("start"));
		int length = Integer.parseInt(req.getParameter("length"));
		String searchValue = req.getParameter("search[value]");
        String sortColumn = req.getParameter("order[0][column]");
        String sortDirection = req.getParameter("order[0][dir]");
        
        String idEmpresaFilter = "0002";
        
        ClienteDAO cD = new ClienteDAO();
        
	
        // Realizo la lógica para obtener los clientes desde la base de datos
        List<BeanCliente> clientes = cD.ListaClientesServerSide(start, length, idEmpresaFilter, searchValue, sortColumn, sortDirection);
        
     // Obtengo el total de registros antes y después de aplicar los filtros de búsqueda
        int recordsTotal = obtenerTotalClientes(searchValue);
         
        
        // Construye la respuesta JSON para el DataTable
        DataTableResponse<BeanCliente> dataTableResponse = new DataTableResponse<>();
        dataTableResponse.setDraw(draw);
        dataTableResponse.setRecordsTotal(recordsTotal);
        dataTableResponse.setRecordsFiltered(recordsFiltered);
        dataTableResponse.setData(clientes);
       

        // Convierte la respuesta a formato JSON
        Gson gson = new Gson();
        String json = gson.toJson(dataTableResponse);

        // Configura la respuesta HTTP
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // Envía la respuesta JSON al cliente
        PrintWriter out = resp.getWriter();
        out.print(json);
    }

	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doPost(req, resp);
	}
	
//	private List<Cliente> obtenerClientes(int start, int length, String idEmpresa, String searchValue, String sortColumn,
//	        String sortDirection) {
//	    List<Cliente> clientes = new ArrayList<>();
//	    Usuario usu = new Usuario();
//        Empresa emp = new Empresa();
//        Ubicacion ubi = new Ubicacion();
//        ClienteDAO cD = new ClienteDAO();
//        Cliente cliente = null;
//        
//        ResultSet resultSet = cD.ListaClientesServerSide(start, length, idEmpresa, searchValue, sortColumn, sortDirection);
//	          
//        try {
//			while (resultSet.next()) {
//			    
//				usu.setUserName(resultSet.getString(Colecciones.Clientes.USUARIO));
//			    usu.getEmpresa().setIdEmpresa(resultSet.getString(Colecciones.Clientes.EMPRESA));
//			    usu.getUbicacion().setIdUbicacion(resultSet.getString(Colecciones.Clientes.UBICACION));
//			    
//			    cliente = new Cliente();
//			    
//			    cliente.setIdCliente(resultSet.getString("idCliente"));
//			    cliente.setNombre(resultSet.getString("Nombre"));
//			    cliente.setApellido(resultSet.getString("Apellido"));
//			    cliente.setTelefono(resultSet.getString("Telefono"));
//			    cliente.setEmail(resultSet.getString("Email"));
//			    cliente.setCalle(resultSet.getString("Calle"));
//			    cliente.setNumero(resultSet.getString("Numero"));
//			    cliente.setPiso(resultSet.getString("Piso"));
//			    cliente.setDto(resultSet.getString("Dto"));
//			    cliente.setCodPost(resultSet.getString("CodPost"));
//			    cliente.setLocalidad(resultSet.getString("Localidad"));
//			    cliente.setProvincia(resultSet.getString("Provincia"));
//			    cliente.setPais(resultSet.getString("Pais"));
//			    cliente.setCondicionIva(resultSet.getString("CondicionIva"));
//			    cliente.setDocumento(resultSet.getString("Documento"));
//			    cliente.setNombreFantasia(resultSet.getString("NombreFantasia"));
//			    cliente.setTipoDoc(resultSet.getString("TipoDoc"));
//			    cliente.setUsuario(usu);
////	                    cliente.setUsuario().setIdEmpresa(resultSet.getString("id_empresa"));
////	                    cliente.setUsuario().setIdUbicacion(resultSet.getString("id_Ubicacion"));
////	                    cliente.setUsuario().setUserName(resultSet.getString("userName"));
//			    cliente.setTipoCliente(resultSet.getString("tipoCliente"));
//			    clientes.add(cliente);
//			}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	      
//
//	    return clientes;
//	}
	
	private int obtenerTotalClientes(String idEmpresa) {
	    int totalClientes = 0;

	    try (Connection connection = Conex.getConnection(false)) {
	        // Llamada al procedimiento almacenado
	        try (CallableStatement statement = connection.prepareCall("{CALL ObtenerTotalClientes(?, ?)}")) {
	            statement.setString(1, idEmpresa);
	            statement.registerOutParameter(2, Types.INTEGER);

	            statement.execute();
	            totalClientes = statement.getInt(2);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return totalClientes;
	}
	
}
