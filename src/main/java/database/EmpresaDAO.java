package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import colecciones.Colecciones;
import entities.Empresa;
import entities.Usuario;

public class EmpresaDAO {

	private Connection connTrans;

	public EmpresaDAO(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public Connection getConnTrans() {
		return connTrans;
	}

	public void setConnTrans(Connection connTrans) {
		this.connTrans = connTrans;
	}

	public EmpresaDAO() {
		// TODO Auto-generated constructor stub
	}
	
	
	private static final String SQL_BASE = "SELECT * FROM " + Colecciones.Empresas.NOMBRE_TABLA;
    
    private static final String SQL_CARGAR_CLASE = SQL_BASE + " WHERE " + Colecciones.Empresas.ID + " = ?";
    
    private static final String SQL_CARGAR_CLASE_BY_CODIGO = SQL_BASE + " WHERE " + Colecciones.Empresas.CODIGO + " = ?";
    
    private static final String SQL_CARGAR_CLASE_BY_EMPRESA = SQL_BASE + " WHERE " + Colecciones.Empresas.NOMBRE + " = ?";

    
    public Empresa cargarClase(String valor, String nombreCampoBusqueda) {
    	Empresa retorno = new Empresa();
    	Connection cnn = null;
    	PreparedStatement ps=null;
    	ResultSet rs = null;
    	
    	try{
	        cnn=this.connTrans!=null ? connTrans:Conex.getConnection(false);
	    	switch(nombreCampoBusqueda) {
	    		case Colecciones.Empresas.ID:
	    			ps=cnn.prepareStatement(SQL_CARGAR_CLASE);
	    		break;
	    		case Colecciones.Empresas.NOMBRE:
	    			ps=cnn.prepareStatement(SQL_CARGAR_CLASE_BY_EMPRESA);
	    		break;
	    		case Colecciones.Empresas.CODIGO:
	    			ps=cnn.prepareStatement(SQL_CARGAR_CLASE_BY_CODIGO);
	    		break;
	    		default:
	    			ps=cnn.prepareStatement(SQL_CARGAR_CLASE);	
	    	}
	    	ps.setString(1, valor);
	    	rs=ps.executeQuery();
	    	while(rs.next()) {
	    		CargarDatosClase(retorno,rs);
	    	}
    	
            
        } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
            Conex.close(rs);
            Conex.close(ps);
            if(connTrans == null){
                Conex.close(cnn);
            }
        }
             
        return retorno;
    	
    	
    	
    }

	private void CargarDatosClase(Empresa retorno, ResultSet rs) throws SQLException {
		retorno.setIdEmpresa(rs.getString(Colecciones.Empresas.ID));
		retorno.setNombre(rs.getString(Colecciones.Empresas.NOMBRE));
		retorno.setIdentificador(rs.getString(Colecciones.Empresas.CODIGO));
		retorno.setDomicilio(rs.getString(Colecciones.Empresas.DOMICILIO));
		retorno.setTelefono(rs.getString(Colecciones.Empresas.TELEFONO));
		retorno.setLocalidad(rs.getString(Colecciones.Empresas.LOCALIDAD));
		retorno.setCodpos(rs.getString(Colecciones.Empresas.CODIGO_POSTAL));
		retorno.setProvincia(rs.getString(Colecciones.Empresas.PROVINCIA));
		retorno.setPais(rs.getString(Colecciones.Empresas.PAIS));
		retorno.setRazonsocial(rs.getString(Colecciones.Empresas.RAZON_SOCIAL));
		retorno.setTelefono(rs.getString(Colecciones.Empresas.TELEFONO));
		retorno.setEmail(rs.getString(Colecciones.Empresas.EMAIL));
		retorno.setWebsite(rs.getString(Colecciones.Empresas.SITIO_WEB));
		
		
	}
    
}
