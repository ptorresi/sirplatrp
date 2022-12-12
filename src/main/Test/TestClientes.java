import java.sql.SQLException;

import database.ClienteDAO;
import database.UsuarioDAO;
import entities.Cliente;
import entities.Usuario;

public class TestClientes {

	public static void main(String[] args) {

		Cliente cliente = new Cliente();
		Usuario usu = new Usuario();
		UsuarioDAO ud = new UsuarioDAO();
		ClienteDAO cD = new ClienteDAO();
		
		
		usu.setIdUsuario("1");
		try {
			usu = ud.CargarClase(usu);
			System.out.println("Usuario conectado = " + usu.toString());
		} catch (SQLException e) {
			System.out.println("Error al cargar usuario");
		}
		
		cliente.setIdCliente("134546de-58d1-43ef-98f6-7e2133599d4d");
		try {
			cliente = (Cliente) cD.CargarClase(cliente,usu);
			
			
			
			
			System.out.println("Cliente = " + cliente.toString());
		} catch (SQLException e) {
			System.out.println("Error al Cargar Cliente");
		}
		
		
		cliente.setTelefono("1559758893");
		cliente.setEmail("pmtorresi@gmail.com");
		cliente.setCodPost("1450");
				try {
					if(cD.ModificarDatos(cliente,usu )) {
						System.out.println("Cliente Modificado: " + cliente.toString());
					}
				} catch (SQLException e) {
					System.out.println("Error " + e.getMessage());
				}
			
		
		
				
				
		
		
		
		

	}

}
