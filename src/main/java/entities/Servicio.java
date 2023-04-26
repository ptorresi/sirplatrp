package entities;
import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class Servicio implements Serializable  {
	private static final long serialVersionUID = 1L;
	
	private String idServicio;
	private Cliente origen;
	private Cliente destino;
	private Boolean seFracciona;
	private	String estadoDespacho;
	private String estadoCobro;
	private String nota;
	private String nroservicio;
	private Usuario user;
	private Empresa empresa;
	
   public Servicio() {
		
	}

public Servicio(String idServicio, Cliente origen, Cliente destino, Boolean seFracciona, String estadoDespacho,
		String estadoCobro, String nota, String nroservicio, Usuario user, Empresa empresa) {
	
	this.idServicio = idServicio;
	this.origen = origen;
	this.destino = destino;
	this.seFracciona = seFracciona;
	this.estadoDespacho = estadoDespacho;
	this.estadoCobro = estadoCobro;
	this.nota = nota;
	this.nroservicio = nroservicio;
	this.user = user;
	this.empresa = empresa;
}

public Servicio(String idServicio) {
	
	this.idServicio = idServicio;
}

public Servicio(Cliente origen, Cliente destino, Boolean seFracciona, String estadoDespacho, String estadoCobro,
		String nota, String nroservicio, Usuario user, Empresa empresa) {
	this.origen = origen;
	this.destino = destino;
	this.seFracciona = seFracciona;
	this.estadoDespacho = estadoDespacho;
	this.estadoCobro = estadoCobro;
	this.nota = nota;
	this.nroservicio = nroservicio;
	this.user = user;
	this.empresa = empresa;
}

/**
 * @return the idServicio
 */
public String getIdServicio() {
	return idServicio;
}

/**
 * @param idServicio the idServicio to set
 */
public void setIdServicio(String idServicio) {
	this.idServicio = idServicio;
}

/**
 * @return the origen
 */
public Cliente getOrigen() {
	return origen;
}

/**
 * @param origen the origen to set
 */
public void setOrigen(Cliente origen) {
	this.origen = origen;
}

/**
 * @return the destino
 */
public Cliente getDestino() {
	return destino;
}

/**
 * @param destino the destino to set
 */
public void setDestino(Cliente destino) {
	this.destino = destino;
}

/**
 * @return the seFracciona
 */
public Boolean getSeFracciona() {
	return seFracciona;
}

/**
 * @param seFracciona the seFracciona to set
 */
public void setSeFracciona(Boolean seFracciona) {
	this.seFracciona = seFracciona;
}

/**
 * @return the estadoDespacho
 */
public String getEstadoDespacho() {
	return estadoDespacho;
}

/**
 * @param estadoDespacho the estadoDespacho to set
 */
public void setEstadoDespacho(String estadoDespacho) {
	this.estadoDespacho = estadoDespacho;
}

/**
 * @return the estadoCobro
 */
public String getEstadoCobro() {
	return estadoCobro;
}

/**
 * @param estadoCobro the estadoCobro to set
 */
public void setEstadoCobro(String estadoCobro) {
	this.estadoCobro = estadoCobro;
}

/**
 * @return the nota
 */
public String getNota() {
	return nota;
}

/**
 * @param nota the nota to set
 */
public void setNota(String nota) {
	this.nota = nota;
}

/**
 * @return the nroservicio
 */
public String getNroservicio() {
	return nroservicio;
}

/**
 * @param nroservicio the nroservicio to set
 */
public void setNroservicio(String nroservicio) {
	this.nroservicio = nroservicio;
}

/**
 * @return the user
 */
public Usuario getUser() {
	return user;
}

/**
 * @param user the user to set
 */
public void setUser(Usuario user) {
	this.user = user;
}

/**
 * @return the empresa
 */
public Empresa getEmpresa() {
	return empresa;
}

/**
 * @param empresa the empresa to set
 */
public void setEmpresa(Empresa empresa) {
	this.empresa = empresa;
}

@Override
public int hashCode() {
	return Objects.hash(destino, empresa, estadoCobro, estadoDespacho, idServicio, nota, nroservicio, origen,
			seFracciona, user);
}

@Override
public boolean equals(Object obj) {
	if (this == obj) {
		return true;
	}
	if (!(obj instanceof Servicio)) {
		return false;
	}
	Servicio other = (Servicio) obj;
	return Objects.equals(destino, other.destino) && Objects.equals(empresa, other.empresa)
			&& Objects.equals(estadoCobro, other.estadoCobro) && Objects.equals(estadoDespacho, other.estadoDespacho)
			&& Objects.equals(idServicio, other.idServicio) && Objects.equals(nota, other.nota)
			&& Objects.equals(nroservicio, other.nroservicio) && Objects.equals(origen, other.origen)
			&& Objects.equals(seFracciona, other.seFracciona) && Objects.equals(user, other.user);
}

@Override
public String toString() {
	return "Servicio [idServicio=" + idServicio + ", origen=" + origen + ", destino=" + destino + ", seFracciona="
			+ seFracciona + ", estadoDespacho=" + estadoDespacho + ", estadoCobro=" + estadoCobro + ", nota=" + nota
			+ ", nroservicio=" + nroservicio + ", user=" + user + ", empresa=" + empresa + "]";
}
   


   
	
}
