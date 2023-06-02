package entities.beans;

import java.io.Serializable;
import java.sql.Date;


public class BeanPrecio implements Serializable {
	
	
	private String nombreLista;
	private Date fechaCreacion;
	private Double precioTotal;
	/**
	 * @return the nombreLista
	 */
	public String getNombreLista() {
		return nombreLista;
	}
	/**
	 * @param nombreLista the nombreLista to set
	 */
	public void setNombreLista(String nombreLista) {
		this.nombreLista = nombreLista;
	}
	/**
	 * @return the fechaCreacion
	 */
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	/**
	 * @param fechaCreacion the fechaCreacion to set
	 */
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	/**
	 * @return the precioTotal
	 */
	public Double getPrecioTotal() {
		return precioTotal;
	}
	/**
	 * @param precioTotal the precioTotal to set
	 */
	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}
	
	public BeanPrecio(String nombreLista, Date fechaCreacion, Double precioTotal) {
		this.nombreLista = nombreLista;
		this.fechaCreacion = fechaCreacion;
		this.precioTotal = precioTotal;
	}
	
	public BeanPrecio() {
	}
	
	
	@Override
	public String toString() {
		return "BeanPrecio [nombreLista=" + nombreLista + ", fechaCreacion=" + fechaCreacion + ", precioTotal="
				+ precioTotal + "]";
	}
	
	
	
	
	
	
	
	
}
