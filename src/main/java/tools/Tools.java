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
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mysql.cj.log.Log;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.IOException;


public class Tools {
	/**
	 * Funcion que retorna un nuevo Id Universal
	 * 
	 */
	public static String newId() {
		return UUID.randomUUID().toString();
	}
	
	/**
	 * Funcion que formatea una cadena de fecha en el formato yyyy-MM-dd
	 * @param fecha String en formato fecha
	 * @return retorna un sql Date en formato para guardar en las tablas de sql
	 */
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
	
	
	
	public static java.sql.Date FormatearFecha(String fecha) throws ParseException {
		
		SimpleDateFormat formatoEntrada = new SimpleDateFormat("dd-MM-yyyy");
		Date fechaDate=formatoEntrada.parse(fecha);
		SimpleDateFormat formatoSalida = new SimpleDateFormat("yyyy-MM-dd");
		String fechaSalida = formatoSalida.format(fechaDate);
		
		
		
		return java.sql.Date.valueOf((fechaSalida));
		
		
	}
	
	
	/**
	 * Funcion que retorna el dia de hoy en tipo java.util.date
	 * 
	 */
	public static Date DiaDeHoy() {
		long millis = System.currentTimeMillis();
		Date diaDeHoy=new Date(millis);
		return diaDeHoy;
	
	}
	
	/**
	 * Funcion que retorna el dia de hoy en formato java.sql.date
	 * 
	 */
	public static java.sql.Date FechaHoy(){
		long millis = System.currentTimeMillis();
		java.sql.Date diaDeHoy = new java.sql.Date(millis);
		return diaDeHoy;
	}
	
	/**
	 * Funcion que retorna la fecha de Hoy en formato caracter dd/MM/yyyy 
	 * 
	 */
	public static String FechaDeHoy() {
		 // Crear un objeto java.sql.Date utilizando los milisegundos actuales
	     Date fechaHoy = FechaHoy();

	     // Formatear la fecha como una cadena de texto
	     String formatoFecha = "dd-MM-yyyy"; // El formato que desees, por ejemplo: "dd/MM/yyyy"
	     SimpleDateFormat sdf = new SimpleDateFormat(formatoFecha);
	     String fechaHoyString = sdf.format(fechaHoy);
	     
	     return fechaHoyString;
	}
	
	/**
	 * Funcion que retorna el numero de mes actual
	 * 
	 */
	public static Integer MesActual() {
		int mes;
		
		LocalDate dia = LocalDate.now();
		mes = dia.getMonthValue();
		
		return mes;
	}
	
	/**
	 * Funcion que retorna las 3 letras del mes acutal
	 * 
	 */
	public static String TresLetrasNombreMesActual() {
		LocalDate dia = LocalDate.now();
        int mes = dia.getMonthValue();
        String nombreMes = dia.getMonth().getDisplayName(TextStyle.SHORT, Locale.getDefault());
        String tresLetrasMes = nombreMes.substring(0, 3);
        
        return tresLetrasMes.toUpperCase();
	}
	
	/**
	 * Funcion que genera un json
	 * @param res es el response del servlet
	 * @param fuente es lo que se transformara en json
	 * @throws IOException
	 */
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
	
	/**
	 * Funcion que encaja el json recibido en un objeto previamente existente
	 * @param <T> clase destino del json recibido. Esta clase existe con anterioridad y
	 * suele ser identica al json
	 * @param req request solicitado
	 * @param destino clase que recibira los datos del json
	 * @return la clase con los datos cargados del json.
	 * @throws IOException
	 */
	@SuppressWarnings("unchecked")
	public static <T> T JsonReciber(HttpServletRequest req, Class<T> destino) throws IOException {
	    String jsonCadena = "";
	    BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()));
	    jsonCadena = reader.readLine();
		return new Gson().fromJson(jsonCadena, destino);
	}
	
	/**
	 * Funcion que genera un jsonObject 
	 * @param <T> El objeto que genera la clase
	 * @param req Request del servicio
	 * @param res response del servicio
	 * @return retorna un objeto jsonObject
	 * @throws IOException
	 */
	public static <T> JsonObject JsonReciber(HttpServletRequest req, HttpServletResponse res) throws IOException {
		BufferedReader reader = req.getReader();
		JsonObject jsonObject = (JsonObject) new Gson().fromJson(reader, JsonObject.class);
		
		return jsonObject;
	}
	
	public static String JsonCadena(Object fuente) {
		Gson gson=new Gson();
		String fuenteJson = gson.toJson(fuente);
		return fuenteJson.toString();
	}
	
	
	
	
}