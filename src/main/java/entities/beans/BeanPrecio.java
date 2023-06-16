package entities.beans;

import java.io.Serializable;
import java.sql.Date;


public class BeanPrecio implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String idLista;
	private String nombreLista;
	private Date fechaCreacion;
	private Double precioTotal;
	
	public BeanPrecio(String idLista, String nombreLista, Date fechaCreacion, Double precioTotal) {
		this.idLista = idLista;
		this.nombreLista = nombreLista;
		this.fechaCreacion = fechaCreacion;
		this.precioTotal = precioTotal;
	}

	public BeanPrecio() {
	}

	public String getIdLista() {
		return idLista;
	}

	public void setIdLista(String idLista) {
		this.idLista = idLista;
	}

	public String getNombreLista() {
		return nombreLista;
	}

	public void setNombreLista(String nombreLista) {
		this.nombreLista = nombreLista;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}

	@Override
	public String toString() {
		return "BeanPrecio [idLista=" + idLista + ", nombreLista=" + nombreLista + ", fechaCreacion=" + fechaCreacion
				+ ", precioTotal=" + precioTotal + "]";
	}
	
	
	
	
	
	
	
	
	
}
