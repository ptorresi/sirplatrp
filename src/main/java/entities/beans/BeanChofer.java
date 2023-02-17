package entities.beans;

import java.io.Serializable;



public class BeanChofer implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String idMovil;
	private String marca;
	private String modelo;
	private String descripcion;
	private String patente;
	private Integer tara;
	private Integer cargaMax;
	private String nroBien;
	private String idUbicacion;
	private String userName;
	private String idEmpresa;
			  
	
	
	public String getIdMovil() {
		return idMovil;
	}
	public void setIdMovil(String idMovil) {
		this.idMovil = idMovil;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getPatente() {
		return patente;
	}
	public void setPatente(String patente) {
		this.patente = patente;
	}
	public Integer getTara() {
		return tara;
	}
	public void setTara(Integer tara) {
		this.tara = tara;
	}
	public Integer getCargaMax() {
		return cargaMax;
	}
	public void setCargaMax(Integer cargaMax) {
		this.cargaMax = cargaMax;
	}
	public String getNroBien() {
		return nroBien;
	}
	public void setNroBien(String nroBien) {
		this.nroBien = nroBien;
	}
	public String getidUbicacion() {
		return idUbicacion;
	}
	public void setidUbicacion(String idUbicacion) {
		this.idUbicacion = idUbicacion;
	}
	public String getuserName() {
		return userName;
	}
	public void setuserName(String userName) {
		this.userName = userName;
	}
	public String getidEmpresa() {
		return idEmpresa;
	}
	public void setidEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}
	
	public BeanChofer(String idMovil, String marca, String modelo, String descripcion, String patente, Integer tara,
			Integer cargaMax, String nroBien, String idUbicacion, String userName, String idEmpresa) {
		this.idMovil = idMovil;
		this.marca = marca;
		this.modelo = modelo;
		this.descripcion = descripcion;
		this.patente = patente;
		this.tara = tara;
		this.cargaMax = cargaMax;
		this.nroBien = nroBien;
		this.idUbicacion = idUbicacion;
		this.idEmpresa = idEmpresa;
		this.userName = userName;
	}
	public BeanChofer() {
	}
	public BeanChofer(String marca, String modelo, String descripcion, String patente, Integer tara,
			Integer cargaMax, String nroBien, String idUbicacion, String userName, String idEmpresa) {
		this.marca = marca;
		this.modelo = modelo;
		this.descripcion = descripcion;
		this.patente = patente;
		this.tara = tara;
		this.cargaMax = cargaMax;
		this.nroBien = nroBien;
		this.idUbicacion = idUbicacion;
		this.idEmpresa = idEmpresa;
		this.userName = userName;
	}
	public BeanChofer(String idMovil) {
		this.idMovil = idMovil;
	}
	
	
	
}
