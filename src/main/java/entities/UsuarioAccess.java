package entities;

import java.io.Serializable;
import java.util.Objects;

public class UsuarioAccess implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idUsuario;
	private String nombre;
	private String apellido;
	private String userName;
	private String passWord;
	private String database;
	private String userDataBase;
	private String passDataBase;
	
	
	
	public UsuarioAccess(String idUsuario, String userName) {
		this.idUsuario = idUsuario;
		this.userName = userName;
	}

	
	public UsuarioAccess(String userName, String passWord, String database) {
		this.userName = userName;
		this.passWord = passWord;
		this.database = database;
	}





	public UsuarioAccess() {	
		
	}



	public String getIdUsuario() {
		return idUsuario;
	}



	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getApellido() {
		return apellido;
	}



	public void setApellido(String apellido) {
		this.apellido = apellido;
	}



	public String getUserName() {
		return userName;
	}



	public void setUserName(String userName) {
		this.userName = userName;
	}



	public String getPassWord() {
		return passWord;
	}



	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}



	public String getDatabase() {
		return database;
	}



	public void setDatabase(String database) {
		this.database = database;
	}



	public String getUserDataBase() {
		return userDataBase;
	}



	public void setUserDataBase(String userDataBase) {
		this.userDataBase = userDataBase;
	}



	public String getPassDataBase() {
		return passDataBase;
	}



	public void setPassDataBase(String passDataBase) {
		this.passDataBase = passDataBase;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	@Override
	public int hashCode() {
		return Objects.hash(apellido, database, idUsuario, nombre, userName);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsuarioAccess other = (UsuarioAccess) obj;
		return Objects.equals(apellido, other.apellido) && Objects.equals(database, other.database)
				&& Objects.equals(idUsuario, other.idUsuario) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(userName, other.userName);
	}


	
	

}
