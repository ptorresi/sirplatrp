package entities;

import java.io.Serializable;
import java.util.Objects;

public class Movil implements Serializable {

	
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
				  
	public Movil() {
	
	}

	public Movil(String idMovil, String marca, String modelo, String descripcion, String patente, Integer tara,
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
		this.userName = userName;
		this.idEmpresa = idEmpresa;
	}

	public Movil(String marca, String modelo, String descripcion, String patente, Integer tara, Integer cargaMax,
			String nroBien, String idUbicacion, String userName, String idEmpresa) {
		this.marca = marca;
		this.modelo = modelo;
		this.descripcion = descripcion;
		this.patente = patente;
		this.tara = tara;
		this.cargaMax = cargaMax;
		this.nroBien = nroBien;
		this.idUbicacion = idUbicacion;
		this.userName = userName;
		this.idEmpresa = idEmpresa;
	}

	public Movil(String idMovil) {
		this.idMovil = idMovil;
	}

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

	@Override
	public int hashCode() {
		return Objects.hash(cargaMax, descripcion, idEmpresa, idMovil, idUbicacion, marca, modelo, nroBien, patente,
				tara, userName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movil other = (Movil) obj;
		return Objects.equals(cargaMax, other.cargaMax) && Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(idEmpresa, other.idEmpresa) && Objects.equals(idMovil, other.idMovil)
				&& Objects.equals(idUbicacion, other.idUbicacion) && Objects.equals(marca, other.marca)
				&& Objects.equals(modelo, other.modelo) && Objects.equals(nroBien, other.nroBien)
				&& Objects.equals(patente, other.patente) && Objects.equals(tara, other.tara)
				&& Objects.equals(userName, other.userName);
	}

	@Override
	public String toString() {
		return "Moviles [idMovil=" + idMovil + ", marca=" + marca + ", modelo=" + modelo + ", descripcion="
				+ descripcion + ", patente=" + patente + ", tara=" + tara + ", cargaMax=" + cargaMax + ", nroBien="
				+ nroBien + ", idUbicacion=" + idUbicacion + ", userName=" + userName + ", idEmpresa=" + idEmpresa
				+ "]";
	}

	public Object setPatente() {
		// TODO Auto-generated method stub
		return null;
	}

	public Usuario setNroBien() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setNombreFantasia(String parameter) {
		// TODO Auto-generated method stub
		
	}

	public void setTara1(Integer parameter) {
		// TODO Auto-generated method stub
		
	}

	public void setCargaMax1(Integer parameter) {
		// TODO Auto-generated method stub
		
	}
	
	

}
