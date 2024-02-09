package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;
import javax.xml.registry.infomodel.User;

import org.apache.commons.dbcp2.BasicDataSource;



public class Conex {
	
	//CONEXION DESARROLLO
   
//	private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/transportedesarrollo?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//    private static final String JDBC_USER = "frontend";
//    private static final String JDBC_PASSWORD = "front123";
//    
	
	//CONEXION SERVIDOR
	
	private static final String JDBC_URL = "jdbc:mysql://168.181.184.162:3306/sirplatransporte?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String JDBC_USER = "frontend";
    private static final String JDBC_PASSWORD = "front123";
    
    private static BasicDataSource dataSource;
	
  //DEFINO EL POOL DE CONEXIONES DEL MYSQL
    public static void inicializarPool(){
    	if (dataSource == null) {
	        BasicDataSource ds=new BasicDataSource();
	        
	        ds.setUrl(JDBC_URL);
	        ds.setUsername(JDBC_USER);
	        ds.setPassword(JDBC_PASSWORD);
	        //ds.setInitialSize(50);
	        ds.setMaxTotal(200);
	        dataSource= ds;
    	}
               
    }
    
//    public static DataSource getDataSource(UsuarioAccess user) {
//    	BasicDataSource ds = new BasicDataSource();
//    	
//    	ds.setUrl( JDBC_URL1+user.getDatabase()+JDBC_URL2);
//    	//ds.setUsername(user.getUserDataBase());
//    	//ds.setPassword(user.getPassDataBase());
//        ds.setUsername(JDBC_USER);
//        ds.setPassword(JDBC_PASSWORD);
//        ds.setInitialSize(0);
//    
//        return ds;
//    }
    
    //OBTENGO LA CONEXION
    public static Connection getConnection(Boolean esTransaccion) throws SQLException {
        Connection c = null;
        c = dataSource.getConnection();
        if (esTransaccion) {
            if (c.getAutoCommit() == true) {
                c.setAutoCommit(false);

            }
        }
        return c;
    }
    
      
    
    //Cierro el resultset
    public static void close(ResultSet rs){
        try {
            rs.close();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }

    }
    
    //Cierro el statement
    public static void close(PreparedStatement ps){
        try {
            ps.close();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
    }
    
    //Cierro la conexion
    public static void close(Connection cnn){
        try {
            cnn.close();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
    }
	
	
	
	
	
	
	
	
}
