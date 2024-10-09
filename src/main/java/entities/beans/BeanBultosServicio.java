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
	private String nombreClienteDestino;
	private String apellidoClienteDestino;
	private String domicilioClienteDestino;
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

	public String getNombreClienteDestino() {
		return nombreClienteDestino;
	}

	public void setNombreClienteDestino(String nombreClienteDestino) {
		this.nombreClienteDestino = nombreClienteDestino;
	}

	public String getApellidoClienteDestino() {
		return apellidoClienteDestino;
	}

	public void setApellidoClienteDestino(String apellidoClienteDestino) {
		this.apellidoClienteDestino = apellidoClienteDestino;
	}

	public String getDomicilioClienteDestino() {
		return domicilioClienteDestino;
	}

	public void setDomicilioClienteDestino(String domicilioClienteDestino) {
		this.domicilioClienteDestino = domicilioClienteDestino;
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



	
	
	
	
	

}
