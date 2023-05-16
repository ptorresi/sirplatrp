package servicios;

import java.io.Serializable;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import database.ConfiguracionDAO;
import entities.Configuracion;
import entities.Usuario;
import tools.Tools;
import web.sirplaTransporteServletClientes;

public class ServicioConfiguracion implements Serializable {
/**
 * La configuracion de mascara se guarda de la siguiente forma:
 * 
 * 		- tres grupos que pueden ir en cualquier orden y 
 * 			dependiendo del codigo es lo que hacien
 * 
 * 		- Los codigos estan separados con "-" (guion medio)
 * 
 * 		- Los codigos que tienen una @(arroba) delante equivalen
 * 			a otra cosa.
 * 
 * 		- Los codigos que no tienen @(arroba) delante van
 * 			como estan escritos.
 * 
 * 		La lista de codigos es la siguiente:
 * 
 * 		@M : Equivale a tres caracteres referentes al mes actual
 * 
 * 		@U : Equivale al codigo de ubicacion del usuario.
 * 
 * 		@5 (numero) : Equivale a la cantidad de digitos que tendra
 * 				numero del documento.
 */
	
	
	
	private static final Logger log = Logger.getLogger(ServicioConfiguracion.class);
	
	private static Configuracion retornarConfiguracionActiva(String nombreConfig, Usuario u) {
		Configuracion config = new Configuracion();
		ConfiguracionDAO cD = new ConfiguracionDAO();
		
		config.setNombreConfiguracion(nombreConfig);
		
		try {
			config = (Configuracion) cD.CargarClaseByNombreEmpUbi(config, u);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error("No se pudo cargar la clase de configuracion: " + e.getMessage() + " - " + e.getCause());
		}
		
		
		return config;
	}
	
	
	public static String nuevoNumeroServicio(Usuario u) {
		Configuracion config = new Configuracion();
		String nuevoNumero="";
		String valorAComponer="";
		config = retornarConfiguracionActiva(Colecciones.NUEVO_DESPACHO, u);
		
		String[] valoresConfig = config.getValorConfigurable().split("-");
		
		for(int i=0; i<3; i++) {
		
			if(valoresConfig[i].substring(1, 1) == "@") {
				switch(valoresConfig[i]) {
				case "@M":
					//Aqui compone el codigo del mes
					valorAComponer = codigoMes();
					break;
				case "@U":
					valorAComponer = codigoUbicacion(u);
					break;
				case "":
					valorAComponer = "";
					break;
				default:
					valorAComponer = numeroDocumento(valoresConfig[i], config.getCodigoConfiguracion());
					
				}
			}else {
				valorAComponer += valoresConfig[i];
			}
			
			if(i>0) {
				nuevoNumero = nuevoNumero + "-" + valorAComponer;
			}else {
				nuevoNumero = nuevoNumero +  valorAComponer;
			}
			
		}
	
		return nuevoNumero;
	}


	private static String numeroDocumento(String valor, Double nro) {
		String nroCadena = "";
		String nroString = "";
		
		//elimino el caracter @
		nroString = valor.replace("@", "");
		
		//verifico si el resultado es un nro.
		if (nroString.matches("\\d+")) {
			String formatoString = "";
			Integer resultante = Integer.parseInt(nroString);
			if(resultante < 10) {
				formatoString = "%0" + nroString + "d";
			} else {
				formatoString = "%" + nroString + "d";
			}
			
			nro ++;
			nroCadena = String.format(formatoString, nro);
		} else {
			nroCadena = String.valueOf(nro);
		}
		
		return nroCadena;
	}


	private static String codigoMes() {
		String mes = Tools.TresLetrasNombreMesActual();
		return mes;
	}
	
	private static String codigoUbicacion(Usuario u) {
		
		return u.getUbicacion().getCodUbicacion();
		
	}
	
}
