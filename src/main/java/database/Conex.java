package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;
import javax.xml.registry.infomodel.User;

import org.apache.commons.dbcp2.BasicDataSource;

import entities.UsuarioAccess;

public class Conex {
	
	//CONEXIONES LOCALES
    private static final String JDBC_URL_ACCESS = "jdbc:mysql://localhost:3306/sirpla-transporte-access?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String JDBC_USER_ACCESS = "sirpla";
    private static final String JDBC_PASSWORD_ACCESS = "Sirpla%7012";
    
    private static final String JDBC_URL1 = "jdbc:mysql://localhost:3306/";
    private static final String JDBC_URL2 = "?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String JDBC_USER = "sirpla";
    private static final String JDBC_PASSWORD = "Sirpla%7012";
    
    
	
	//CONEXION SERVIDOR
	
//	private static final String JDBC_URL = "jdbc:mysql://66.97.37.2:3306/sirpla_chklst?useSSL=false&useTimeZone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//    private static final String JDBC_USER = "usereva";
//    private static final String JDBC_PASSWORD = "uxeq2022";
	
  //DEFINO EL POOL DE CONEXIONES DEL MYSQL
    public static DataSource getDataSource(){
        BasicDataSource ds=new BasicDataSource();
        
        ds.setUrl(JDBC_URL_ACCESS);
        ds.setUsername(JDBC_USER);
        ds.setPassword(JDBC_PASSWORD);
        ds.setInitialSize(0);
        
        return ds;
               
    }
    
    public static DataSource getDataSource(UsuarioAccess user) {
    	BasicDataSource ds = new BasicDataSource();
    	
    	ds.setUrl( JDBC_URL1+user.getDatabase()+JDBC_URL2);
    	//ds.setUsername(user.getUserDataBase());
    	//ds.setPassword(user.getPassDataBase());
        ds.setUsername(JDBC_USER);
        ds.setPassword(JDBC_PASSWORD);
        ds.setInitialSize(0);
    
        return ds;
    }
    
    //OBTENGO LA CONEXION
    public static Connection getConnection(Boolean esTransaccion) throws SQLException {
        Connection c = null;
        c = getDataSource().getConnection();
        if (esTransaccion) {
            if (c.getAutoCommit() == true) {
                c.setAutoCommit(false);

            }
        }
        return c;
    }
    
  //OBTENGO LA CONEXION DE ACCESO
    public static Connection getConnection(Boolean esTransaccion, UsuarioAccess user) throws SQLException {
        Connection c = null;
        c = getDataSource(user).getConnection();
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
