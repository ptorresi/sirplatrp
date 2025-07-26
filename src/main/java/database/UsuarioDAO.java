package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import colecciones.Colecciones;
import entities.Empresa;
import entities.Ubicacion;
import entities.Usuario;

import tools.Tools;
import web.sirplaTransporteServletLogin;





public class UsuarioDAO  {

	private static final Logger log = Logger.getLogger(UsuarioDAO.class);

	public UsuarioDAO() {
		
	}
	
	private Connection connTrans;

	public UsuarioDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	//==============================================
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.Usuarios.NOMBRE_TABLA;
    
    private static final String SQL_CARGAR_CLASE = SQL_BASE + " WHERE " + Colecciones.Usuarios.ID + " = ?";
    
    private static final String SQL_BY_UsuarioAccess_DB = SQL_BASE + " WHERE " + Colecciones.Usuarios.USERNAME + " = ? AND "
    		+ Colecciones.Usuarios.EMPRESA + " = ? ";
    
    private static final String SQL_BY_UsuarioAccess_Pws_DB = SQL_BASE + " WHERE " + Colecciones.Usuarios.USERNAME + " = ? AND "
    		+ Colecciones.Usuarios.EMPRESA + " = ? AND " + Colecciones.Usuarios.CONTRASENIA + " = ? ";
    
    
    private static final String SQL_INSERT = "";
         
            
    public static final String SQL_EDIT = "";
        
        
     public static final String SQL_DELETE = "";

	
	public Object AgregarDatos(Object o) throws SQLException {
//		Usuario retorno = new Usuario();            //Defino el retorno
//        Connection cnn = null;
//        PreparedStatement ps = null;
//        Usuario usu = (Usuario) o;
//        int registrosAfectados = 0;
//        String id="";
//        
//        try {
//            //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
//            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//            ps=cnn.prepareCall(SQL_INSERT);
//            
//            id = Tools.newId();
//            
//            ps.setString(1, id);
//            ps.setString(2,usu.getNombre()); 
//            ps.setString(3, usu.getApellido());
//            ps.setString(4,  usu.getUserName());
//            ps.setString(5, usu.getPassWord());
//            ps.setString(6, usu.getDatabase()); 
//            ps.setString(7, usu.getUserDataBase()); 
//            ps.setString(8, usu.getPassDataBase());
//            
//            
//            registrosAfectados=ps.executeUpdate();
//            if(registrosAfectados>0){
//            	retorno = usu;
//                retorno.setIdUsuario(id);
//            }
//            
//        } finally {
//            Conex.close(ps);
//            //Si no existe una conexion transaccional entonces cierro la conexion actual
//            if(connTrans == null){
//                Conex.close(cnn);
//            }
//        }
            
        return false;
	}

	
	public boolean ModificarDatos(Object o) throws SQLException {
		boolean retorno = false;
//        Connection cnn = null;
//        PreparedStatement ps = null;
//        int registrosAfectados = 0;
//        UsuarioAccess usu = (UsuarioAccess) o;
//        
//         try {
//            //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
//            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//            ps=cnn.prepareCall(SQL_EDIT);
//            
//            
//            ps.setString(1, usu.getNombre()); 
//            ps.setString(2, usu.getApellido());
//            ps.setString(3, usu.getUserName());
//            ps.setString(4, usu.getPassWord());
//            ps.setString(5, usu.getDatabase()); 
//            ps.setString(6, usu.getUserDataBase()); 
//            ps.setString(7, usu.getPassDataBase());            
//            ps.setString(8, usu.getIdUsuario());
//            
//            registrosAfectados=ps.executeUpdate();
//            
//            if(registrosAfectados > 0){
//                retorno=true;
//            }
//            
//            
//         }finally{
//             Conex.close(ps);
//             //Si no existe una conexion transaccional entonces cierro la conexion actual
//            if(connTrans == null){
//                Conex.close(cnn);
//            }
//         }
        
        return retorno;
	}

	
	public boolean BorrarDatos(Object o) throws SQLException {
		boolean retorno = false;
//        Connection cnn = null;
//        PreparedStatement ps = null;
//        int registrosAfectados = 0;
//        UsuarioAccess usu = (UsuarioAccess) o;
//        
//        try {
//            //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
//            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
//            ps=cnn.prepareCall(SQL_DELETE);
//            
//            ps.setString(1, usu.getIdUsuario());
//            
//            registrosAfectados=ps.executeUpdate();
//            
//            if(registrosAfectados > 0){
//                retorno=true;
//            }
//        }finally{
//            Conex.close(ps);
//            if(connTrans == null){
//                Conex.close(cnn);
//            }
//        }
       
        return retorno;
	}

	public Usuario CargarClase(String userName, String idEmpresa) throws SQLException {
		Connection cnn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Usuario usuario = new Usuario();
		try {
			cnn=this.connTrans!=null? connTrans:Conex.getConnection(false);
			ps=cnn.prepareStatement(SQL_BY_UsuarioAccess_DB);
			ps.setString(1, userName);
			ps.setString(2, idEmpresa);
			rs=ps.executeQuery();
			while(rs.next()) {
				CargarDatosClase(usuario, rs,false, cnn);
			}
		}finally {
		
			Conex.close(rs);
            Conex.close(ps);
            if(connTrans == null){
                Conex.close(cnn);
            }
		}
		
		
		return usuario;
	}
	
	
	
	 public Usuario CargarClase(Usuario o) throws SQLException {
		Connection cnn = null;
        PreparedStatement ps = null;
        java.sql.ResultSet rs = null;
        Usuario u = (Usuario) o;
        Usuario retorno = new Usuario();
        try{
        //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_CARGAR_CLASE);
            ps.setString(1, u.getIdUsuario());
            rs=ps.executeQuery();
            while(rs.next()){
                CargarDatosClase(retorno, rs, false, cnn);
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

	public List<Usuario> Listar() throws SQLException {
		List<Usuario> listaUsuarioAccesss = new ArrayList<>();
        Connection cnn = null;
        PreparedStatement ps = null;
        java.sql.ResultSet rs = null;
        Usuario usu = null;
        
        try{
        //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
            ps=cnn.prepareCall(SQL_BASE);
            rs=ps.executeQuery();
            while(rs.next()){
                usu = new Usuario();
                CargarDatosClase(usu,rs,false, cnn);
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

	
	public Usuario PermitirAcceso(String userName, String password, String dataBase) throws SQLException {
		
		Connection cnn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Usuario usuario = new Usuario();
        try{
        //Si existe una conexion transaccional uso esa conexion sino llama a una conexion comun
            cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);

            if(cnn==null) {
                log.error("No se pudo obtener la conexion para el usuario: " + userName + " y la base de datos: " + dataBase);
                return new Usuario();
            }

            ps=cnn.prepareCall(SQL_BY_UsuarioAccess_Pws_DB);
            ps.setString(1, userName);
            ps.setString(2, dataBase);
            ps.setString(3, password);
            rs=ps.executeQuery();
            while(rs.next()){
                CargarDatosClase(usuario, rs, true, cnn);
            }
            
        }catch(SQLException e) {
        	log.error("Error al intentar cargar la clase de usuario" + e.getErrorCode() + " " + e.getMessage() + e.getCause());

            return new Usuario();
        }finally{
            if (rs != null) try { rs.close(); } catch (SQLException e) { log.error(e); }
            if (ps != null) try { ps.close(); } catch (SQLException e) { log.error(e); }

            if(connTrans == null){
                Conex.close(cnn);
            }
        }
             
        return usuario;
	}
		
	
	
	 private void CargarDatosClase (Usuario u, java.sql.ResultSet r, boolean muestroPws, Connection cnn) throws SQLException {
	        Empresa empresa = new Empresa();
	        EmpresaDAO eD = new EmpresaDAO(cnn);
		 
	       Ubicacion ubicacion = new Ubicacion();
	       UbicacionDAO uD = new UbicacionDAO(cnn);
	        
	       String idUbicacion = r.getString(Colecciones.Usuarios.UBICACION);
	       String idEmpresa = r.getString(Colecciones.Usuarios.EMPRESA);
	       log.debug("Codigo Ubicacion: "+ idUbicacion);
	       
	       
	        empresa = eD.cargarClase(idEmpresa,Colecciones.Empresas.ID);
	        ubicacion = uD.CargarClase(idUbicacion, idEmpresa);
	        
		 	u.setNombre(r.getString(Colecciones.Usuarios.NOMBRE)); 
	        u.setApellido(r.getString(Colecciones.Usuarios.APELLIDO));  	        	        
	        u.setEmail(r.getString(Colecciones.Usuarios.EMAIL));
	        u.setIdUsuario(r.getString(Colecciones.Usuarios.ID));
	        u.setEmpresa(empresa);
	        
	        u.setUbicacion(ubicacion);
	        u.setTipoPermiso(r.getInt(Colecciones.Usuarios.PERMISO));
	        u.setUserName(r.getString(Colecciones.Usuarios.USERNAME));
	        
	        
	        u.setPass((muestroPws == true ? r.getString(Colecciones.Usuarios.CONTRASENIA): "nd"));
	 
	 }
	
	
        
    //============================================    

}
