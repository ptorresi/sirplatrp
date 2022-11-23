package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class Chofer implements Serializable {

	private static final long serialVersionUID = 1L;

	private String idChoferes;
	private String nombre;
	private String apellido;
	private String nroRegistro;
	private String categoria;
	private Date vencimiento;
	private String telefono;
	private String email;
	private String calle;
	private String numero;
	private String piso;
	private String dto;
	private String codPost;
	private String localidad;
	private String provincia;
	private String pais;
	private String idUbicacion;
	private String userName;
	private String idEmpresa;

	public Chofer(String idChoferes, String nombre, String apellido, String nroRegistro, String categoria,
			Date vencimiento, String telefono, String email, String calle, String numero, String piso, String dto, String codPost,
			String localidad, String provincia, String pais, String idUbicacion, String userName, String idEmpresa) {
		this.idChoferes = idChoferes;
		this.nombre = nombre;
		this.apellido = apellido;
		this.nroRegistro = nroRegistro;
		this.categoria = categoria;
		this.vencimiento = vencimiento;
		this.telefono=telefono;
		this.email = email;
		this.calle = calle;
		this.numero = numero;
		this.piso = piso;
		this.dto = dto;
		this.codPost = codPost;
		this.localidad = localidad;
		this.provincia = provincia;
		this.pais = pais;
		this.idUbicacion = idUbicacion;
		this.userName = userName;
		this.idEmpresa = idEmpresa;
	}

	public Chofer(String nombre, String apellido, String nroRegistro, String categoria, Date vencimiento, String telefono, String email,
			String calle, String numero, String piso, String dto, String codPost, String localidad, String provincia,
			String pais, String idUbicacion, String userName, String idEmpresa) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.nroRegistro = nroRegistro;
		this.categoria = categoria;
		this.vencimiento = vencimiento;
		this.telefono=telefono;
		this.email = email;
		this.calle = calle;
		this.numero = numero;
		this.piso = piso;
		this.dto = dto;
		this.codPost = codPost;
		this.localidad = localidad;
		this.provincia = provincia;
		this.pais = pais;
		this.idUbicacion = idUbicacion;
		this.userName = userName;
		this.idEmpresa = idEmpresa;
	}

	public Chofer(String idChoferes) {
		this.idChoferes = idChoferes;
	}

	public Chofer() {
		// TODO Auto-generated constructor stub
	}

	public String getIdChoferes() {
		return idChoferes;
	}

	public void setIdChoferes(String idChoferes) {
		this.idChoferes = idChoferes;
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

	public String getNroRegistro() {
		return nroRegistro;
	}

	public void setNroRegistro(String nroRegistro) {
		this.nroRegistro = nroRegistro;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public Date getVencimiento() {
		return vencimiento;
	}

	public void setVencimiento(String string) {
		this.vencimiento = string;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getPiso() {
		return piso;
	}

	public void setPiso(String piso) {
		this.piso = piso;
	}

	public String getDto() {
		return dto;
	}

	public void setDto(String dto) {
		this.dto = dto;
	}

	public String getCodPost() {
		return codPost;
	}

	public void setCodPost(String codPost) {
		this.codPost = codPost;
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

	public String getIdUbicacion() {
		return idUbicacion;
	}

	public void setIdUbicacion(String idUbicacion) {
		this.idUbicacion = idUbicacion;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getIdEmpresa() {
		return idEmpresa;
	}

	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}
	
	

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	@Override
	public int hashCode() {
		return Objects.hash(apellido, calle, categoria, codPost, dto, email, idChoferes, idEmpresa, idUbicacion,
				localidad, nombre, nroRegistro, numero, pais, piso, provincia, telefono, userName, vencimiento);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Chofer other = (Chofer) obj;
		return Objects.equals(apellido, other.apellido) && Objects.equals(calle, other.calle)
				&& Objects.equals(categoria, other.categoria) && Objects.equals(codPost, other.codPost)
				&& Objects.equals(dto, other.dto) && Objects.equals(email, other.email)
				&& Objects.equals(idChoferes, other.idChoferes) && Objects.equals(idEmpresa, other.idEmpresa)
				&& Objects.equals(idUbicacion, other.idUbicacion) && Objects.equals(localidad, other.localidad)
				&& Objects.equals(nombre, other.nombre) && Objects.equals(nroRegistro, other.nroRegistro)
				&& Objects.equals(numero, other.numero) && Objects.equals(pais, other.pais)
				&& Objects.equals(piso, other.piso) && Objects.equals(provincia, other.provincia)
				&& Objects.equals(telefono, other.telefono) && Objects.equals(userName, other.userName)
				&& Objects.equals(vencimiento, other.vencimiento);
	}

	@Override
	public String toString() {
		return "Chofer [idChoferes=" + idChoferes + ", nombre=" + nombre + ", apellido=" + apellido + ", nroRegistro="
				+ nroRegistro + ", categoria=" + categoria + ", vencimiento=" + vencimiento + ", telefono=" + telefono
				+ ", email=" + email + ", calle=" + calle + ", numero=" + numero + ", piso=" + piso + ", dto=" + dto
				+ ", codPost=" + codPost + ", localidad=" + localidad + ", provincia=" + provincia + ", pais=" + pais
				+ ", idUbicacion=" + idUbicacion + ", userName=" + userName + ", idEmpresa=" + idEmpresa + "]";
	}

<<<<<<< HEAD
	public Object getIdChofer() {
		// TODO Auto-generated method stub
		return null;
	}

	

	public void setNombreFantasia(String parameter) {
		// TODO Auto-generated method stub
		
	}

	public void setNombreFantasia(String parameter) {
		// TODO Auto-generated method stub
		
	}


	public void setVencimiento(String parameter) {
		// TODO Auto-generated method stub
		
	}

	public Object getTipoDoc() {
		// TODO Auto-generated method stub
		return null;
	}

	public Chofer getDocumento() {
		// TODO Auto-generated method stub
		return null;
	}
=======
	
>>>>>>> refs/heads/main

}