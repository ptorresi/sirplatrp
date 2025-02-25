package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.log4j.Logger;



public class Conex {
	
	private static final Logger log = Logger.getLogger(Conex.class);
	//CONEXION DESARROLLO
   
//	private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/transportedesarrollo?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//    private static final String JDBC_USER = "frontend";
//    private static final String JDBC_PASSWORD = "front123";
//    
	
    
	private static final String JDBC_URL = "jdbc:mysql://168.181.184.162:3306/transportedesarrollo?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
	private static final String JDBC_USER = "frontend";
    private static final String JDBC_PASSWORD = "front123";
    
    
    
    
    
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
	private static final BasicDataSource dataSourceCliente = new BasicDataSource();
	

	public static Connection getConnection(boolean esTransaccional) throws SQLException {
		Connection cnn = null;
		
		
		//Si en algun momento las bases de datos se separan esto hay que sacarlo
    	//Conex.setHost("127.0.0.1");
    	Conex.setHost("168.181.184.162");
    	Conex.setPuerto("3306");
    	Conex.setDataBase("transportedesarrollo");
    	Conex.setUserName(JDBC_USER);
    	Conex.setPws(JDBC_PASSWORD);
    	//
		
    	
    	
    	
    	
    	
    	
		customerConnection.set(pasarDatosConexion().getConnection());
		cnn=customerConnection.get();
		log.debug("Abro conexion " + cnn);
		if(esTransaccional) {
			if(cnn.getAutoCommit()== true) {
				cnn.setAutoCommit(false);
				log.debug("Abro Transaccion");
			}
		}
		
//		StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
//
//        // Imprimir información del caller
//        if (stackTrace.length > 2) {
//            // stackTrace[0] es Thread.currentThread().getStackTrace()
//            // stackTrace[1] es este método (conectar)
//            // stackTrace[2] es el método que llamó a este método
//            StackTraceElement caller = stackTrace[2];
//            System.out.println("Método llamado desde: ");
//            System.out.println("Clase: " + caller.getClassName());
//            System.out.println("Método: " + caller.getMethodName());
//            System.out.println("Línea: " + caller.getLineNumber());
//        } else {
//            System.out.println("No se pudo determinar el caller.");
//        }
		
		
		return cnn;
	}
	
	
	private static BasicDataSource pasarDatosConexion() throws SQLException {
    	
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
	
	
	//TODO : CONEXION AUXILIAR PARA JSON DE ENTRADAS
	
	
    
    //OBTENGO LA CONEXION
//    public static Connection getConnection(Boolean esTransaccion) throws SQLException {
//        Connection c = null;
//        c = dataSource.getConnection();
//        if (esTransaccion) {
//            if (c.getAutoCommit() == true) {
//                c.setAutoCommit(false);
//
//            }
//        }
//        return c;
//    }
    
      
    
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
	    		
	    		
	    		
	    		
	    		
	    		
	    		log.debug("cierro Conexion " + cnn);
	            cnn.close();
	            
	        } catch (SQLException ex) {
	        	log.error("Error al cerrar la conexion a la base de datos " + ex.getCause());
	        } finally {
	        	log.debug("libero Conexion");
	        	customerConnection.remove();
	        }
        }
        
//        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
//
//        // Imprimir información del caller
//        if (stackTrace.length > 2) {
//            // stackTrace[0] es Thread.currentThread().getStackTrace()
//            // stackTrace[1] es este método (conectar)
//            // stackTrace[2] es el método que llamó a este método
//            StackTraceElement caller = stackTrace[2];
//            System.out.println("Método llamado desde: ");
//            System.out.println("Clase: " + caller.getClassName());
//            System.out.println("Método: " + caller.getMethodName());
//            System.out.println("Línea: " + caller.getLineNumber());
//        } else {
//            System.out.println("No se pudo determinar el caller.");
//        }
        
        
        
    }
	
	
		
//  //DEFINO EL POOL DE CONEXIONES DEL MYSQL
//    public static void inicializarPool(){
//    	if (dataSource == null) {
//	        BasicDataSource ds=new BasicDataSource();
//	        
//	        ds.setUrl(JDBC_URL);
//	        ds.setUsername(JDBC_USER);
//	        ds.setPassword(JDBC_PASSWORD);
//	        //ds.setInitialSize(50);
//	        ds.setMaxTotal(200);
//	        dataSource= ds;
//    	}
//               
//    }
	
	
	
	
	
}
