package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class Chofer implements Serializable {

	private static final long serialVersionUID = 1L;

	private String idChoferes;
	private String Nombre;
	private String Apellido;
	private String NroRegistro;
	private String Categoria;
	private Date Vencimiento;
	private String Email;
	private String Calle;
	private String Numero;
	private Integer Piso;
	private String Dto;
	private String CodPost;
	private String Localidad;
	private String Provincia;
	private String Pais;
	private String IdUbicacion;
	private String UserName;
	private String IdEmpresa;

	public Chofer(String idChoferes, String nombre, String apellido, String nroRegistro, String categoria,
			Date vencimiento, String email, String calle, String numero, Integer piso, String dto, String codPost,
			String localidad, String provincia, String pais, String idUbicacion, String userName, String idEmpresa) {
		this.idChoferes = idChoferes;
		Nombre = nombre;
		Apellido = apellido;
		NroRegistro = nroRegistro;
		Categoria = categoria;
		Vencimiento = vencimiento;
		Email = email;
		Calle = calle;
		Numero = numero;
		Piso = piso;
		Dto = dto;
		CodPost = codPost;
		Localidad = localidad;
		Provincia = provincia;
		Pais = pais;
		IdUbicacion = idUbicacion;
		UserName = userName;
		IdEmpresa = idEmpresa;
	}

	public Chofer(String nombre, String apellido, String nroRegistro, String categoria, Date vencimiento, String email,
			String calle, String numero, Integer piso, String dto, String codPost, String localidad, String provincia,
			String pais, String idUbicacion, String userName, String idEmpresa) {
		Nombre = nombre;
		Apellido = apellido;
		NroRegistro = nroRegistro;
		Categoria = categoria;
		Vencimiento = vencimiento;
		Email = email;
		Calle = calle;
		Numero = numero;
		Piso = piso;
		Dto = dto;
		CodPost = codPost;
		Localidad = localidad;
		Provincia = provincia;
		Pais = pais;
		IdUbicacion = idUbicacion;
		UserName = userName;
		IdEmpresa = idEmpresa;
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
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public String getNroRegistro() {
		return NroRegistro;
	}

	public void setNroRegistro(String nroRegistro) {
		NroRegistro = nroRegistro;
	}

	public String getCategoria() {
		return Categoria;
	}

	public void setCategoria(String categoria) {
		Categoria = categoria;
	}

	public Date getVencimiento() {
		return Vencimiento;
	}

	public void setVencimiento(Date vencimiento) {
		Vencimiento = vencimiento;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getCalle() {
		return Calle;
	}

	public void setCalle(String calle) {
		Calle = calle;
	}

	public String getNumero() {
		return Numero;
	}

	public void setNumero(String numero) {
		Numero = numero;
	}

	public Integer getPiso() {
		return Piso;
	}

	public void setPiso(Integer piso) {
		Piso = piso;
	}

	public String getDto() {
		return Dto;
	}

	public void setDto(String dto) {
		Dto = dto;
	}

	public String getCodPost() {
		return CodPost;
	}

	public void setCodPost(String codPost) {
		CodPost = codPost;
	}

	public String getLocalidad() {
		return Localidad;
	}

	public void setLocalidad(String localidad) {
		Localidad = localidad;
	}

	public String getProvincia() {
		return Provincia;
	}

	public void setProvincia(String provincia) {
		Provincia = provincia;
	}

	public String getPais() {
		return Pais;
	}

	public void setPais(String pais) {
		Pais = pais;
	}

	public String getIdUbicacion() {
		return IdUbicacion;
	}

	public void setIdUbicacion(String idUbicacion) {
		IdUbicacion = idUbicacion;
	}

	public String getUserName() {
		return UserName;
	}

	public void setUserName(String userName) {
		UserName = userName;
	}

	public String getIdEmpresa() {
		return IdEmpresa;
	}

	public void setIdEmpresa(String idEmpresa) {
		IdEmpresa = idEmpresa;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Apellido, Calle, Categoria, CodPost, Dto, Email, IdEmpresa, IdUbicacion, Localidad, Nombre,
				NroRegistro, Numero, Pais, Piso, Provincia, UserName, Vencimiento, idChoferes);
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
		return Objects.equals(Apellido, other.Apellido) && Objects.equals(Calle, other.Calle)
				&& Objects.equals(Categoria, other.Categoria) && Objects.equals(CodPost, other.CodPost)
				&& Objects.equals(Dto, other.Dto) && Objects.equals(Email, other.Email)
				&& Objects.equals(IdEmpresa, other.IdEmpresa) && Objects.equals(IdUbicacion, other.IdUbicacion)
				&& Objects.equals(Localidad, other.Localidad) && Objects.equals(Nombre, other.Nombre)
				&& Objects.equals(NroRegistro, other.NroRegistro) && Objects.equals(Numero, other.Numero)
				&& Objects.equals(Pais, other.Pais) && Objects.equals(Piso, other.Piso)
				&& Objects.equals(Provincia, other.Provincia) && Objects.equals(UserName, other.UserName)
				&& Objects.equals(Vencimiento, other.Vencimiento) && Objects.equals(idChoferes, other.idChoferes);
	}

	@Override
	public String toString() {
		return "Chofer [idChoferes=" + idChoferes + ", Nombre=" + Nombre + ", Apellido=" + Apellido + ", NroRegistro="
				+ NroRegistro + ", Categoria=" + Categoria + ", Vencimiento=" + Vencimiento + ", Email=" + Email
				+ ", Calle=" + Calle + ", Numero=" + Numero + ", Piso=" + Piso + ", Dto=" + Dto + ", CodPost=" + CodPost
				+ ", Localidad=" + Localidad + ", Provincia=" + Provincia + ", Pais=" + Pais + ", IdUbicacion="
				+ IdUbicacion + ", UserName=" + UserName + ", IdEmpresa=" + IdEmpresa + "]";
	}
	
}
