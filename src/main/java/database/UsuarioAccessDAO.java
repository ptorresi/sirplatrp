package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entities.UsuarioAccess;
import tools.Tools;





public class UsuarioAccessDAO extends FuncionesConex {

	public UsuarioAccessDAO() {
		
	}
	
	private Connection connTrans;

	public UsuarioAccessDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	//==============================================
	
	private static final String SQL_BASE = "SELECT * FROM UsuarioAccess ";
    
    private static final String SQL_CARGAR_CLASE = SQL_BASE + " WHERE UsuarioAccess.idUsuarioAccess = ? ";
    
    private static final String SQL_BY_UsuarioAccess_PWS_DB = SQL_BASE + " WHERE " + 
    	"userName = ? AND passWord = ? AND database = ?";
    
    
    private static final String SQL_CARGAR_CLASE_BY_ID = SQL_BASE + " WHERE " +
    		"idUsuarioAccess = ? ";
    
    private static final String SQL_INSERT = 
          "INSERT INTO UsuarioAccess ( "
            + "idUsuarioAccess, nombre, apellido, userName, passWord, database, userDataBase, passDataBase) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
    public static final String SQL_EDIT = "UPDATE UsuarioAccess SET " 
            + "nombre = ? , "
            + "apellido = ? , "
            + "userName = ? , "
            + "passWord = ? , "
            + "database = ? , "
            + "userDataBAse = ? , "
            + "passDataBase = ? "
            + "WHERE idUsuarioAccess = ? ";
        
        
     public static final String SQL_DELETE = "DELETE FROM UsuarioAccess " + 
                "WHERE UsuarioAccess.idUsuarioAccess = ?";

	@Override
	public Object AgregarDatos(Object o) throws SQLException {
		UsuarioAccess retorno = new UsuarioAccess();            //Defino el retorno
        Connection cnn = null;
        PreparedStatement ps = null;
        UsuarioAccess usu = (UsuarioAccess) o;
        int registrosAfectados = 0;
        String id="";
        
        try {
            //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_INSERT);
            
            id = Tools.newId();
            
            ps.setString(1, id);
            ps.setString(2,usu.getNombre()); 
            ps.setString(3, usu.getApellido());
            ps.setString(4,  usu.getUserName());
            ps.setString(5, usu.getPassWord());
            ps.setString(6, usu.getDatabase()); 
            ps.setString(7, usu.getUserDataBase()); 
            ps.setString(8, usu.getPassDataBase());
            
            
            registrosAfectados=ps.executeUpdate();
            if(registrosAfectados>0){
            	retorno = usu;
                retorno.setIdUsuario(id);
            }
            
        } finally {
            Conex.close(ps);
            //Si no existe una conexion transaccional entonces cierro la conexion actual
            if(connTrans == null){
                Conex.close(cnn);
            }
        }
            
        return (Object)retorno;
	}

	@Override
	public boolean ModificarDatos(Object o) throws SQLException {
		boolean retorno = false;
        Connection cnn = null;
        PreparedStatement ps = null;
        int registrosAfectados = 0;
        UsuarioAccess usu = (UsuarioAccess) o;
        
         try {
            //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_EDIT);
            
            
            ps.setString(1, usu.getNombre()); 
            ps.setString(2, usu.getApellido());
            ps.setString(3, usu.getUserName());
            ps.setString(4, usu.getPassWord());
            ps.setString(5, usu.getDatabase()); 
            ps.setString(6, usu.getUserDataBase()); 
            ps.setString(7, usu.getPassDataBase());            
            ps.setString(8, usu.getIdUsuario());
            
            registrosAfectados=ps.executeUpdate();
            
            if(registrosAfectados > 0){
                retorno=true;
            }
            
            
         }finally{
             Conex.close(ps);
             //Si no existe una conexion transaccional entonces cierro la conexion actual
            if(connTrans == null){
                Conex.close(cnn);
            }
         }
        
        return retorno;
	}

	@Override
	public boolean BorrarDatos(Object o) throws SQLException {
		boolean retorno = false;
        Connection cnn = null;
        PreparedStatement ps = null;
        int registrosAfectados = 0;
        UsuarioAccess usu = (UsuarioAccess) o;
        
        try {
            //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_DELETE);
            
            ps.setString(1, usu.getIdUsuario());
            
            registrosAfectados=ps.executeUpdate();
            
            if(registrosAfectados > 0){
                retorno=true;
            }
        }finally{
            Conex.close(ps);
            if(connTrans == null){
                Conex.close(cnn);
            }
        }
       
        return retorno;
	}

	@Override
	public Object CargarClase(Object o) throws SQLException {
		Connection cnn = null;
        PreparedStatement ps = null;
        java.sql.ResultSet rs = null;
        UsuarioAccess u = (UsuarioAccess) o;
        UsuarioAccess retorno = new UsuarioAccess();
        try{
        //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_CARGAR_CLASE);
            ps.setString(1, u.getIdUsuario());
            rs=ps.executeQuery();
            while(rs.next()){
                CargarDatosClase(retorno, rs);
            }
            
            
        }finally{
            Conex.close(rs);
            Conex.close(ps);
            if(connTrans == null){
                Conex.close(cnn);
            }
        }
             
        return (Object) retorno;
	}

	@Override
	public List<?> Listar() throws SQLException {
		List<UsuarioAccess> listaUsuarioAccesss = new ArrayList<>();
        Connection cnn = null;
        PreparedStatement ps = null;
        java.sql.ResultSet rs = null;
        UsuarioAccess usu = null;
        
        try{
        //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_BASE);
            rs=ps.executeQuery();
            while(rs.next()){
                usu = new UsuarioAccess();
                CargarDatosClase(usu,rs);
                listaUsuarioAccesss.add(usu);
            }
        } finally{
            Conex.close(rs);
            Conex.close(ps);
            if(connTrans == null){
                Conex.close(cnn);
            }
        }
        return listaUsuarioAccesss;
	}

	
	public UsuarioAccess CargarClase(String userName, String password, String dataBase) throws SQLException {
		Connection cnn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        UsuarioAccess retorno = new UsuarioAccess();
        try{
        //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_BY_UsuarioAccess_PWS_DB);
            ps.setString(1, userName);
            ps.setString(2, password);
            ps.setString(3, dataBase);
            rs=ps.executeQuery();
            while(rs.next()){
                CargarDatosClase(retorno, rs);
            }
            
            
        }finally{
            Conex.close(rs);
            Conex.close(ps);
            if(connTrans == null){
                Conex.close(cnn);
            }
        }
             
        return retorno;
	}
		
	
	
	 private void CargarDatosClase (UsuarioAccess u, java.sql.ResultSet r) throws SQLException {
	        u.setNombre(r.getString("nombre")); 
	        u.setApellido(r.getString("apellido"));  
	        u.setUserName(r.getString("userName"));
	        u.setPassWord(r.getString("password"));
	        u.setDatabase(r.getString("dataBase"));
	        u.setUserDataBase(r.getString("userDataBase"));
	        u.setPassDataBase(r.getString("passDataBase"));
	         	            
	    }
	
        
    //============================================    

}
