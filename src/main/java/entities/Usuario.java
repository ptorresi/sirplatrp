package entities;

import java.io.Serializable;
import java.util.Objects;

public class Usuario implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String idUsuario;
	private String apellido;
	private String email;
	private Empresa empresa;
	private Ubicacion ubicacion;
	private String nombre;
	private String pass;
	private Integer tipoPermiso;
	private String userName;
	
	
	public Usuario(String idUsuario, String apellido, String email, Empresa empresa, Ubicacion ubicacion, String nombre,
			String pass, Integer tipoPersmiso, String userName) {
		this.idUsuario = idUsuario;
		this.apellido = apellido;
		this.email = email;
		this.empresa = empresa;
		this.ubicacion = ubicacion;
		this.nombre = nombre;
		this.pass = pass;
		this.tipoPermiso = tipoPersmiso;
		this.userName = userName;
	}


	public Usuario(String apellido, String email, Empresa empresa, Ubicacion ubicacion, String nombre, String pass,
			Integer tipoPersmiso, String userName) {
		this.apellido = apellido;
		this.email = email;
		this.empresa = empresa;
		this.ubicacion = ubicacion;
		this.nombre = nombre;
		this.pass = pass;
		this.tipoPermiso = tipoPersmiso;
		this.userName = userName;
	}


	public Usuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}


	public Usuario() {
	}


	public String getIdUsuario() {
		return idUsuario;
	}


	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}


	public String getApellido() {
		return apellido;
	}


	public void setApellido(String apellido) {
		this.apellido = apellido;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Empresa getEmpresa() {
		return empresa;
	}


	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}


	public Ubicacion getUbicacion() {
		return ubicacion;
	}


	public void setUbicacion(Ubicacion ubicacion) {
		this.ubicacion = ubicacion;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getPass() {
		return pass;
	}


	public void setPass(String pass) {
		this.pass = pass;
	}


	public Integer getTipoPersmiso() {
		return tipoPermiso;
	}


	public void setTipoPersmiso(Integer tipoPersmiso) {
		this.tipoPermiso = tipoPersmiso;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	@Override
	public int hashCode() {
		return Objects.hash(apellido, email, empresa, idUsuario, nombre, pass, tipoPermiso, ubicacion, userName);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(apellido, other.apellido) && Objects.equals(email, other.email)
				&& Objects.equals(empresa, other.empresa) && Objects.equals(idUsuario, other.idUsuario)
				&& Objects.equals(nombre, other.nombre) && Objects.equals(pass, other.pass)
				&& Objects.equals(tipoPermiso, other.tipoPermiso) && Objects.equals(ubicacion, other.ubicacion)
				&& Objects.equals(userName, other.userName);
	}


	@Override
	public String toString() {
		return "Usuario [idUsuario=" + idUsuario + ", apellido=" + apellido + ", email=" + email + ", empresa="
				+ empresa + ", ubicacion=" + ubicacion + ", nombre=" + nombre + ", pass=" + pass + ", tipoPersmiso="
				+ tipoPermiso + ", userName=" + userName + "]";
	}
	
	
			  
	

}
