import java.sql.SQLException;

import database.ClienteDAO;
import database.UsuarioDAO;
import entities.Cliente;
import entities.Usuario;

public class TestUbicaciones {

	public static void main(String[] args) {

		Ubicacion ubicacion = new Ubicacion();
		Usuario usu = new Usuario();
		UsuarioDAO ud = new UsuarioDAO();
		UbicacionDAO cD = new UbicacionDAO();
		
		
		usu.setIdUsuario("1");
		try {
			usu = ud.CargarClase(usu);
			System.out.println("Usuario conectado = " + usu.toString());
		} catch (SQLException e) {
			System.out.println("Error al cargar usuario");
		}
		
		cliente.setIdUbicacion("134546de-58d1-43ef-98f6-7e2133599d4d");
		try {
			ubicacion = (Ubicacion) cD.CargarClase(ubicacion,usu);
			
			
			
			
			System.out.println("Ubicacion = " + ubicacion.toString());
		} catch (SQLException e) {
			System.out.println("Error al Cargar Ubicacion");
		}
		
		
		ubicacion.setTelefono("1559758893");
		ubicacion.setEmail("pmtorresi@gmail.com");
		ubicacion.setCodPost("1450");
				try {
					if(cD.ModificarDatos(cliente,usu )) {
						System.out.println("Cliente Modificado: " + cliente.toString());
					}
				} catch (SQLException e) {
					System.out.println("Error " + e.getMessage());
				}
			
		
		
				
				
		
		
		
		

	}

}
