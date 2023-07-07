package tools;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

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
	
	public static java.sql.Date FechaHoy(){
		long millis = System.currentTimeMillis();
		java.sql.Date diaDeHoy = new java.sql.Date(millis);
		return diaDeHoy;
	}
	
	public static Integer MesActual() {
		int mes;
		
		LocalDate dia = LocalDate.now();
		mes = dia.getMonthValue();
		
		return mes;
	}
	
	public static String TresLetrasNombreMesActual() {
		LocalDate dia = LocalDate.now();
        int mes = dia.getMonthValue();
        String nombreMes = dia.getMonth().getDisplayName(TextStyle.SHORT, Locale.getDefault());
        String tresLetrasMes = nombreMes.substring(0, 3);
        
        return tresLetrasMes.toUpperCase();
	}
	
	public static void JsonGenerator (HttpServletResponse res, Object fuente) throws IOException {
		Gson gson=new Gson();
		String fuenteJson = gson.toJson(fuente);
		PrintWriter print;
		
		print=res.getWriter();
		
		res.setContentType("application/json");
		res.setCharacterEncoding("UTF-8");
		print.write(fuenteJson);
		print.close();
		
		//[{"idConfiguracion":"0001","nombreConfiguracion":"NUEVOSERVICIO","valorConfigurable":"@M-@7-@U","descripcion":"Mascara de la numeracion del servicio","codigoConfiguracion":5.0,"idEmpresa":"0001","idUbicacion":"0001","codUbicacion":"BUE"}]
	}
	
	@SuppressWarnings("unchecked")
	public static <T> T JsonReciber(HttpServletRequest req, Class<T> destino) throws IOException {
	    String jsonCadena = "";
	    BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()));
	    jsonCadena = reader.readLine();
		return new Gson().fromJson(jsonCadena, destino);
	}

	public static <T> JsonObject JsonReciber(HttpServletRequest req, HttpServletResponse res) throws IOException {
		BufferedReader reader = req.getReader();
		JsonObject jsonObject = (JsonObject) new Gson().fromJson(reader, JsonObject.class);
		
		return jsonObject;
	}
}