package tools;

import org.apache.logging.log4j.*;

import colecciones.TipoLog;

public class ToolsLog {

	private static Logger log = LogManager.getLogger(ToolsLog.class);
	

	@SuppressWarnings("rawtypes")
	public static void registrarInfo(Class clase, TipoLog tipo, String mensaje)
	{
	 log = LogManager.getLogger(clase);
	 
	 switch (tipo) 
	 {
	  case DEBUG:
	   log.debug(mensaje);
	   break;
	  case ERROR:
	   log.error(mensaje);
	   break;
	  case FATAL:
	   log.fatal(mensaje);
	   break;
	  case INFO:
	   log.info(mensaje);
	   break;
	  case WARNING:
	   log.warn(mensaje);
	 }
	}
	
	
	public ToolsLog() {
		// TODO Auto-generated constructor stub
	}

}
