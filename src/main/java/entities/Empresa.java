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
	private String domicilio;
	private String codpos;
	private String localidad;
	private String provincia;
	private String pais;
	private String razonsocial;
	private String telefono;
	private String email;
	private String website;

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

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getCodpos() {
		return codpos;
	}

	public void setCodpos(String codpos) {
		this.codpos = codpos;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getRazonsocial() {
		return razonsocial;
	}

	public void setRazonsocial(String razonsocial) {
		this.razonsocial = razonsocial;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getWebsite() {
		return website;
	}

	public void setWebsite(String website) {
		this.website = website;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		Empresa empresa = (Empresa) o;
		return idEmpresa.equals(empresa.idEmpresa) && nombre.equals(empresa.nombre) && Objects.equals(identificador, empresa.identificador) && Objects.equals(domicilio, empresa.domicilio) && Objects.equals(codpos, empresa.codpos) && Objects.equals(localidad, empresa.localidad) && Objects.equals(provincia, empresa.provincia) && Objects.equals(pais, empresa.pais) && Objects.equals(razonsocial, empresa.razonsocial) && Objects.equals(telefono, empresa.telefono) && Objects.equals(email, empresa.email) && Objects.equals(website, empresa.website);
	}

	@Override
	public int hashCode() {
		int result = idEmpresa.hashCode();
		result = 31 * result + nombre.hashCode();
		result = 31 * result + Objects.hashCode(identificador);
		result = 31 * result + Objects.hashCode(domicilio);
		result = 31 * result + Objects.hashCode(codpos);
		result = 31 * result + Objects.hashCode(localidad);
		result = 31 * result + Objects.hashCode(provincia);
		result = 31 * result + Objects.hashCode(pais);
		result = 31 * result + Objects.hashCode(razonsocial);
		result = 31 * result + Objects.hashCode(telefono);
		result = 31 * result + Objects.hashCode(email);
		result = 31 * result + Objects.hashCode(website);
		return result;
	}

	@Override
	public String toString() {
		return "Empresa{" +
				"idEmpresa='" + idEmpresa + '\'' +
				", nombre='" + nombre + '\'' +
				", identificador='" + identificador + '\'' +
				", domicilio='" + domicilio + '\'' +
				", codpos='" + codpos + '\'' +
				", localidad='" + localidad + '\'' +
				", provincia='" + provincia + '\'' +
				", pais='" + pais + '\'' +
				", razonsocial='" + razonsocial + '\'' +
				", telefono='" + telefono + '\'' +
				", email='" + email + '\'' +
				", website='" + website + '\'' +
				'}';
	}
}
