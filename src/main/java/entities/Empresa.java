package entities;

import java.io.Serializable;
import java.util.Objects;

public class Empresa implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idEmpresa;
	private String nombre;
	private String identificador;
	
	
	
	public Empresa(String idEmpresa, String nombre, String identificador) {
		this.idEmpresa = idEmpresa;
		this.nombre = nombre;
		this.identificador = identificador;
	}



	public Empresa(String nombre, String identificador) {
		this.nombre = nombre;
		this.identificador = identificador;
	}



	public Empresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}



	public Empresa() {
		// TODO Auto-generated constructor stub
	}



	public String getIdEmpresa() {
		return idEmpresa;
	}



	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getIdentificador() {
		return identificador;
	}



	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}



	@Override
	public int hashCode() {
		return Objects.hash(idEmpresa, identificador, nombre);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Empresa other = (Empresa) obj;
		return Objects.equals(idEmpresa, other.idEmpresa) && Objects.equals(identificador, other.identificador)
				&& Objects.equals(nombre, other.nombre);
	}



	@Override
	public String toString() {
		return "Empresa [idEmpresa=" + idEmpresa + ", nombre=" + nombre + ", identificador=" + identificador + "]";
	}
	
	

}
