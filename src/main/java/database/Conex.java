package database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;


import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;


public class Conex {
	
	private static final Logger log = Logger.getLogger(Conex.class);
	//CONEXION DESARROLLO
   
//	private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/transportedesarrollo?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//    private static final String JDBC_USER = "frontend";
//    private static final String JDBC_PASSWORD = "front123";
//    
	
//
//	private static final String JDBC_URL = "jdbc:mysql://168.181.184.162:3306/transportedesarrollo?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//	private static final String JDBC_USER = "frontend";
//    private static final String JDBC_PASSWORD = "front123";
//
//
    
    
    
	//CONEXION SERVIDOR
//	
//	private static final String JDBC_URL = "jdbc:mysql://168.181.184.162:3306/sirplatransporte?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//    private static final String JDBC_USER = "frontend";
//    private static final String JDBC_PASSWORD = "front123";
    
    private static String host;
    private static String puerto;
    private static String dataBase;
    private static String userName;
    private static String pws;
    private static boolean esCliente=false;
    
    public Conex() {

    }
    
    public static String getHost() {
		return host;
	}


	public static void setHost(String host) {
		Conex.host = host;
	}


	public static String getPuerto() {
		return puerto;
	}


	public static void setPuerto(String puerto) {
		Conex.puerto = puerto;
	}


	public static String getDataBase() {
		return dataBase;
	}


	public static void setDataBase(String dataBase) {
		Conex.dataBase = dataBase;
	}


	public static String getUserName() {
		return userName;
	}


	public static void setUserName(String userName) {
		Conex.userName = userName;
	}


	public static String getPws() {
		return pws;
	}


	public static void setPws(String pws) {
		Conex.pws = pws;
	}

    
/**
 * INICIO DE CONECCION DE USUARIOS --NO BORRAR--	
 */
	
	
    //Este thread se utiliza para la conexion con una base de usuarios comun
	//que da acceso a otras bases de datos
//    private static final ThreadLocal<Connection> userConnection = new ThreadLocal<>();
	
    //Este datasource se utiliza para conexion a la base de datos de Usuarios comun
//    private static BasicDataSource dataSource = new BasicDataSource();
    
    //Esta funcion retorna la conexion a la base de datos de usuario
//    public static Connection getConnectionAccess(boolean esTransaccional) throws SQLException {
//    	Connection cnn = null;
//    	userConnection.set(pasarDatosConexionAccess().getConnection());
//    	cnn = userConnection.get();
//	    	if(esTransaccional) {
//	    		try {
//	    			
//	    			cnn.setAutoCommit(false);
//				} catch (SQLException e) {
//					log.error("Error al establacer la conexion en transaccional " + e.getCause());
//					
//				}
//	    	}
//    	
//        return cnn;
//    }
    
    //Esta funcion inicializa el set de conexion de la tabla usuario general
//    private static BasicDataSource pasarDatosConexionAccess() {
//    	log.debug(JDBC_URL);
//    	
//    	dataSource.setUrl(JDBC_URL);
//        dataSource.setUsername(JDBC_USER);
//        dataSource.setPassword(JDBC_PASSWORD);
//        dataSource.setMinIdle(5);
//        dataSource.setMaxIdle(50);
//        dataSource.setMaxOpenPreparedStatements(250);
//        
//        return dataSource;
//    }
//    
    
/**
 *  FIN DE LA CONFIGURACION DE CONEXION A LA BASE CENTRALIZADA DE USUARIOS    
 */
    
	
/**
 *  INICIO CONFIGURACION CONEXION COMUN O LA QUE ACCEDE A LA BASE DE DATOS QUE IDENTI
 *  FICA LA BASE DE ACCESO DE USUARIOS	
 */
	
	// thread de la conexion
	private static final ThreadLocal<Connection> customerConnection = new ThreadLocal<>();

	//DataSource de la conexion normal
	private static BasicDataSource dataSourceCliente = null;


	private static synchronized BasicDataSource getDataSource() throws SQLException {
		if(dataSourceCliente == null){
			try{
				Properties prop = cargarPropiedades();

				dataSourceCliente = new BasicDataSource();
				//Configurar el dataSource
				dataSourceCliente.setUrl("jdbc:mysql://" + Conex.getHost() + ":" + Conex.getPuerto() + "/"
						+ Conex.getDataBase() + "?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true");
				dataSourceCliente.setUsername(Conex.getUserName());
				dataSourceCliente.setPassword(Conex.getPws());

				//Configuracion Basica
				dataSourceCliente.setMinIdle(5);
				dataSourceCliente.setMaxIdle(50);
				dataSourceCliente.setMaxOpenPreparedStatements(250);
				// Configurar límite máximo de conexiones
				dataSourceCliente.setMaxTotal(100); // Ajustar según necesidades

				//Configuracion de la limpieza Automatica
				boolean removeAbandoned = Boolean.parseBoolean(prop.getProperty("db.removeAbandonedEnabled", "true"));
				int removeAbandonedTimeout = Integer.parseInt(prop.getProperty("db.removeAbandonedTimeout", "300"));
				boolean logAbandoned = Boolean.parseBoolean(prop.getProperty("db.logAbandoned", "true"));
				long timeBetweenEvictionRuns = Long.parseLong(prop.getProperty("db.timeBetweenEvictionRunsMillis", "300000"));

				// Configuración de validación de conexiones
				boolean testOnBorrow = Boolean.parseBoolean(prop.getProperty("db.testOnBorrow", "true"));
				boolean testOnReturn = Boolean.parseBoolean(prop.getProperty("db.testOnReturn", "false"));
				boolean testWhileIdle = Boolean.parseBoolean(prop.getProperty("db.testWhileIdle", "true"));
				String validationQuery = prop.getProperty("db.validationQuery", "SELECT 1");
				int validationQueryTimeout = Integer.parseInt(prop.getProperty("db.validationQueryTimeout", "5"));


				//Ampliar la ocnfiguracion
				dataSourceCliente.setRemoveAbandonedOnBorrow(removeAbandoned);
				dataSourceCliente.setRemoveAbandonedOnMaintenance(removeAbandoned);
				dataSourceCliente.setRemoveAbandonedTimeout(removeAbandonedTimeout);
				dataSourceCliente.setLogAbandoned(logAbandoned);
				dataSourceCliente.setTimeBetweenEvictionRunsMillis(timeBetweenEvictionRuns);

				// Aplicar configuración de validación
				dataSourceCliente.setTestOnBorrow(testOnBorrow);
				dataSourceCliente.setTestOnReturn(testOnReturn);
				dataSourceCliente.setTestWhileIdle(testWhileIdle);
				dataSourceCliente.setValidationQuery(validationQuery);
				dataSourceCliente.setValidationQueryTimeout(validationQueryTimeout);

				// Registrar en los logs que se ha configurado correctamente
				log.info("Pool de conexiones configurado con los siguientes parámetros:");
				log.info("  - Limpieza de abandonadas: " + removeAbandoned);
				log.info("  - Timeout de abandono: " + removeAbandonedTimeout + " segundos");
				log.info("  - Intervalo de limpieza: " + timeBetweenEvictionRuns + " ms");
				log.info("  - Test al obtener conexión: " + testOnBorrow);
				log.info("  - Consulta de validación: " + validationQuery);


			} catch (Exception e) {
				log.error("Error al intentar configurar el pool de conexiones " + e.getCause());
				throw new SQLException("Error al intentar configurar el pool de conexiones " + e);
			}

		}

		return dataSourceCliente;
	}

/**
	 * Recupera una conexión de base de datos, opcionalmente iniciando una transacción si se especifica.
	 *
	 * Este método configura e inicializa una conexión a la base de datos utilizando el
	 * Propiedades definidas en el archivo de configuración 'Database.Properties'. Si el
	 * Parámetro 'Estransaccional' se establece en True, la conexión se establecerá en el modo de transacción.
	 *
//	 * @param estransaccional Una bandera booleana que indica si la conexión debe ser transaccional
	 * (verdadero) o no transaccional (falso).
	 * @return un objeto {@link Connection} que representa la conexión de la base de datos.
//	 * @throws sqlexception si se produce un error al establecer la conexión.
	 */
	public static Connection getConnection(boolean esTransaccional) throws SQLException {
		Connection cnn = null;


		try {
			//Cargar propiedades solo si es necesario (primera vez)
			if(dataSourceCliente == null){
				Properties prop = cargarPropiedades();
				Conex.setHost(prop.getProperty("db.host"));
				Conex.setPuerto(prop.getProperty("db.port"));
				Conex.setDataBase(prop.getProperty("db.source") );
				Conex.setUserName(prop.getProperty("db.username"));
				Conex.setPws(prop.getProperty("db.password") );
			}
			//
			log.trace("host " + Conex.getHost());
			log.trace("puerto " + Conex.getPuerto());
			log.trace("dataBase " + Conex.getDataBase());
			log.trace("userName " + Conex.getUserName());

			cnn = getDataSource().getConnection();
			customerConnection.set(cnn);

			if (esTransaccional && cnn.getAutoCommit()) {
				cnn.setAutoCommit(false);
				log.trace("Abro Transaccion");
			}
		} catch (Exception  e)	{
			log.error("Error al intentar abrir la conexion a la base de datos " + esTransaccional + " " + e.getMessage() +
						" - " + e.getCause() );

		}
//
		return cnn;
	}

	private static Properties cargarPropiedades() throws IOException {
		Properties prop = new Properties();
		try (InputStream inputStream = Conex.class.getClassLoader()
				.getResourceAsStream("database.properties")) {
			if (inputStream == null) {
				log.error("No se encuentra database.properties");
				throw new IOException("No se encuentra database.properties");
			}
			prop.load(inputStream);
			return prop;
		}


	}


	private static BasicDataSource pasarDatosConexion() throws SQLException {
    	BasicDataSource dataSourceCliente = new BasicDataSource();
//    	log.debug("jdbc:mysql://" + Conex.getHost() + ":" + Conex.getPuerto() + "/" + Conex.getDataBase() + "?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true");
    	
    	dataSourceCliente.setUrl("jdbc:mysql://" + Conex.getHost() + ":" + Conex.getPuerto() + "/" + Conex.getDataBase() + "?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true");
        dataSourceCliente.setUsername(Conex.getUserName());
        dataSourceCliente.setPassword(Conex.getPws());

        dataSourceCliente.setMinIdle(5);
        dataSourceCliente.setMaxIdle(50);
        dataSourceCliente.setMaxOpenPreparedStatements(250);
        
        return dataSourceCliente;
        
		
	}

	/**
	 * FIN DE AL CONFIGURACION DE LA CONEXION COMUN
	 */
	

      
    
    //Cierro el resultset
    public static void close(ResultSet rs){
    	if(rs != null) {
	        try {
	            rs.close();
	        } catch (SQLException ex) {
	        	log.error("Error al intentar cerrar el recordset " + ex.getCause());
	        }
    	}
    }
    
    //Cierro el statement
    public static void close(PreparedStatement ps){
       if(ps != null) {
	    	try {
	            ps.close();
	        } catch (SQLException ex) {
	        	log.error("Error al intentar cerrar el statement " + ex.getCause());
	        }
       }
    }
    
    //Cierro la conexion
    public static void close(Connection cnn){
        if(cnn != null) {
	    	try {
	    		if(cnn.getAutoCommit()==false) {
	    			cnn.setAutoCommit(true);
			}

			log.trace("cierro Conexion " + cnn);
	            cnn.close();
	            
	        } catch (SQLException ex) {
	        	log.error("Error al cerrar la conexion a la base de datos " + ex.getCause());
	        } finally {
	        	log.trace("libero Conexion");
	        	customerConnection.remove();
	        }
        }

	
	
	
	
	}

/**
	 * Recupera estadísticas sobre el grupo de conexión de fuente de datos, incluido el número
	 * de conexiones activas e inactivas, así como las conexiones totales máximas permitidas.
	 *
	 * @return Un mapa que contiene las siguientes estadísticas:
	 * - "Numactive": el número actual de conexiones activas.
	 * - "Numidle": el número actual de conexiones inactivas.
	 * - "Maxtotal": el número máximo de conexiones totales permitidas en el grupo.
	 * @throws sqlexception si se produce un error al acceder a la fuente de datos.
	 */
	public static Map<String, Integer> getDataSourceStats() throws SQLException {
		BasicDataSource ds = getDataSource();
		Map<String, Integer> stats = new HashMap<>();

		stats.put("numActive", ds.getNumActive());
		stats.put("numIdle", ds.getNumIdle());
		stats.put("maxTotal", ds.getMaxTotal());

		return stats;

	}
}
