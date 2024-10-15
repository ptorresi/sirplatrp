package entities.beans;

import java.io.Serializable;
import java.sql.Date;

import colecciones.Colecciones;

public class BeanBultosServicio implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	
	private String idBulto;
	private String descripcion;
	private Integer seFracciona;
	private String nombreclientedestino;
	private String apellidoclientedestino;
	private String domicilioclientedestino;
	private String idServicio;
	private String idServicioDet;


	public BeanBultosServicio() {
	}

	public String getIdBulto() {
		return idBulto;
	}

	public void setIdBulto(String idBulto) {
		this.idBulto = idBulto;
	}
	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Integer getSeFracciona() {
		return seFracciona;
	}

	public void setSeFracciona(Integer seFracciona) {
		this.seFracciona = seFracciona;
	}

	public String getNombreclienteDestino() {
		return nombreclientedestino;
	}

	public void setNombreClienteDestino(String nombreclienteDestino) {
		this.nombreclientedestino = nombreclienteDestino;
	}

	public String geapellidoclientedestino() {
		return apellidoclientedestino;
	}

	public void setapellidoclientedestino(String apellidoclientedestino) {
		this.apellidoclientedestino = apellidoclientedestino;
	}

	public String getdomicilioclientedestino() {
		return domicilioclientedestino;
	}

	public void setDomicilioClienteDestino(String domicilioclientedestino) {
		this.domicilioclientedestino = domicilioclientedestino;
	}


	public String getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}

	public String getIdServicioDet() {
		return idServicioDet;
	}

	public void setIdServicioDet(String idServicioDet) {
		this.idServicioDet = idServicioDet;
	}


	@Override
	public String toString() {
	    return "BeanBultosServicio{" +
	            "idBulto='" + idBulto + '\'' +
	            ", idServicio='" + idServicio + '\'' +
	            ", idServicioDet='" + idServicioDet + '\'' +
	            ", descripcion='" + descripcion + '\'' +
	            ", seFracciona=" + seFracciona +
	            ", nombreClienteDestino='" + nombreclientedestino + '\'' +
	            ", apellidoClienteDestino='" + apellidoclientedestino + '\'' +
	            ", domicilioClienteDestino='" + domicilioclientedestino + '\'' +
	            '}';
	}

	
	
	
	
	

}
