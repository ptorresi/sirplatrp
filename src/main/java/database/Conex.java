package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;
import javax.xml.registry.infomodel.User;

import org.apache.commons.dbcp2.BasicDataSource;
import org.jfree.util.Log;



public class Conex {
	
	//CONEXION DESARROLLO
   
	private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/transportedesarrollo?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String JDBC_USER = "frontend";
    private static final String JDBC_PASSWORD = "front123";
    
	
    
	//CONEXION SERVIDOR
//	
//	private static final String JDBC_URL = "jdbc:mysql://168.181.184.162:3306/sirplatransporte?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//    private static final String JDBC_USER = "frontend";
//    private static final String JDBC_PASSWORD = "front123";
    
    private static BasicDataSource dataSource = new BasicDataSource();
    private static final ThreadLocal<Connection> transporteConnection = new ThreadLocal<>();
	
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
    

    
    //OBTENGO LA CONEXION
    public static Connection getConnection(Boolean esTransaccion) throws SQLException {
        Connection cnn = null;
        transporteConnection.set(pasarDatosConexion().getConnection());
        cnn = transporteConnection.get();
        if (esTransaccion) {
            cnn.setAutoCommit(false);
        }
        return cnn;
    }
    
      
    private static BasicDataSource pasarDatosConexion() {
    	dataSource.setUrl(JDBC_URL);
        dataSource.setUsername(JDBC_USER);
        dataSource.setPassword(JDBC_PASSWORD);
        dataSource.setMinIdle(5);
        dataSource.setMaxIdle(150);
        dataSource.setMaxOpenPreparedStatements(250);
        
        return dataSource;
    }
    
    
    //Cierro el resultset
    public static void close(ResultSet rs){
    	if(rs!=null) {
	        try {
	            rs.close();
	        } catch (SQLException ex) {
	            ex.printStackTrace(System.out);
	        }
    	}
    }
    
    //Cierro el statement
    public static void close(PreparedStatement ps){
    	if(ps!=null) {
	        try {
	            ps.close();
	        } catch (SQLException ex) {
	            ex.printStackTrace(System.out);
	        }
    	}
    }
    
    //Cierro la conexion
    public static void close(Connection cnn){
       if(cnn!=null) {
    	  
    		   try {
    			   if(cnn.getAutoCommit()==false) {
    				   cnn.setAutoCommit(true);
    			   }
    			   cnn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				Log.error("Error al intentar cerrar la conexion a la base de datos" + e.getCause() + e.getErrorCode() + " " + e.getMessage());
			} finally {
				transporteConnection.remove();
			}
    	   
       }
    }
	
	
	
	
	
	
	
	
}
