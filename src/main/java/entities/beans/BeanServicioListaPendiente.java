package entities.beans;

import java.io.Serializable;
import java.sql.Date;

import entities.Empresa;
import entities.Usuario;

public class BeanServicioListaPendiente implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String idServicio;
	private String idclienteremite;
	private String origen;
	private String idclientedestino;
	private String destino;
	private String nroservicio;
	private Double montoSeguro;
	private Double montoServicio;
	private Double montoTotal;
	private Date fechaservicio;
	
	
	
	public BeanServicioListaPendiente(String idServicio, String idclienteremite, String origen, String idclientedestino,
			String destino, String nroservicio, Double montoSeguro, Double montoServicio, Double montoTotal, Date fechaServicio) {
		this.idServicio = idServicio;
		this.idclienteremite = idclienteremite;
		this.origen = origen;
		this.idclientedestino = idclientedestino;
		this.destino = destino;
		this.nroservicio = nroservicio;
		this.montoSeguro = montoSeguro;
		this.montoServicio = montoServicio;
		this.montoTotal = montoTotal;
		this.fechaservicio = fechaServicio;
	}


	public BeanServicioListaPendiente() {
	}


	public String getIdServicio() {
		return idServicio;
	}


	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}


	public String getIdclienteremite() {
		return idclienteremite;
	}


	public void setIdclienteremite(String idclienteremite) {
		this.idclienteremite = idclienteremite;
	}


	public String getOrigen() {
		return origen;
	}


	public void setOrigen(String origen) {
		this.origen = origen;
	}


	public String getIdclientedestino() {
		return idclientedestino;
	}


	public void setIdclientedestino(String idclientedestino) {
		this.idclientedestino = idclientedestino;
	}


	public String getDestino() {
		return destino;
	}


	public void setDestino(String destino) {
		this.destino = destino;
	}


	public String getNroservicio() {
		return nroservicio;
	}


	public void setNroservicio(String nroservicio) {
		this.nroservicio = nroservicio;
	}


	public Double getMontoSeguro() {
		return montoSeguro;
	}


	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}


	public Double getMontoServicio() {
		return montoServicio;
	}


	public void setMontoServicio(Double montoServicio) {
		this.montoServicio = montoServicio;
	}


	public Double getMontoTotal() {
		return montoTotal;
	}


	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}

	public Date getFechaServicio() {
		return fechaservicio;
	}


	public void setFechaServicio(Date fechaServicio) {
		this.fechaservicio = fechaServicio;
	}


	@Override
	public String toString() {
		return "BeanServicioListaPendiente [idServicio=" + idServicio + ", idclienteremite=" + idclienteremite
				+ ", origen=" + origen + ", idclientedestino=" + idclientedestino + ", destino=" + destino
				+ ", nroservicio=" + nroservicio + ", montoSeguro=" + montoSeguro + ", montoServicio=" + montoServicio
				+ ", montoTotal=" + montoTotal + ", fechaservicio=" + fechaservicio + "]";
	}


	

	
	
	
	

}
