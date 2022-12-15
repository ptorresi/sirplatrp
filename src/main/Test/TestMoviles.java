import java.sql.SQLException;

import database.ClienteDAO;
import database.UsuarioDAO;
import entities.Cliente;
import entities.Movil;
import entities.Usuario;

public class TestMoviles {

	public static void main(String[] args) {

		Movil movil = new Movil();
		Usuario usu = new Usuario();
		UsuarioDAO ud = new UsuarioDAO();
		MovilDAO cD = new MovilDAO();
		
		
		usu.setIdUsuario("1");
		try {
			usu = ud.CargarClase(usu);
			System.out.println("Usuario conectado = " + usu.toString());
		} catch (SQLException e) {
			System.out.println("Error al cargar usuario");
		}
		
		movil.setIdEmpresa("134546de-51d1-43ef-98f6-7e2133599d4d");
		try {
			movil = (Movil) cD.CargarClase(movil,usu);
			
			
			
			
			System.out.println("Movil = " + movil.toString());
		} catch (SQLException e) {
			System.out.println("Error al Cargar Movil");
		}
		
		
		movil.setMarca("FIAT");
		movil.setModelo("SIENA");
		movil.setPatente("AA538SM");
				try {
					if(cD.ModificarDatos(movil,usu )) {
						System.out.println("Movil Modificado: " + movil.toString());
					}
				} catch (SQLException e) {
					System.out.println("Error " + e.getMessage());
				}
			
		
		
				
				
		
		
		
		

	}

}
