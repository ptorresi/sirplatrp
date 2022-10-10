package tools;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

public class Tools {
	public static String newId() {
		return UUID.randomUUID().toString();
	}
	
	public static java.sql.Date DarFormatoFecha (String fecha)  {
		java.util.Date fechaAux;
		java.sql.Date fechaRetorno = null;
		try {
			if(fecha!="") {
				fechaAux = new SimpleDateFormat("yyyy-MM-dd").parse(fecha);
				fechaRetorno = new java.sql.Date(fechaAux.getTime());
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return fechaRetorno;
		
	}
	
	public static Date DiaDeHoy() {
		long millis = System.currentTimeMillis();
		Date diaDeHoy=new Date(millis);
		return diaDeHoy;
	
	}
}
