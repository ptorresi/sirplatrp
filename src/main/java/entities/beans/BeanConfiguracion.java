package entities.beans;

import java.io.Serializable;

public class BeanConfiguracion implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String mostrarIva;
	private String mostrarSeguro;
	private String mostrarDescuento;
	
	
	public BeanConfiguracion() {
	}


	public BeanConfiguracion(String mostrarIva, String mostrarSeguro, String mostrarDescuento) {
		this.mostrarIva = mostrarIva;
		this.mostrarSeguro = mostrarSeguro;
		this.mostrarDescuento = mostrarDescuento;
	}


	public String getMostrarIva() {
		return mostrarIva;
	}


	public void setMostrarIva(String mostrarIva) {
		this.mostrarIva = mostrarIva;
	}


	public String getMostrarSeguro() {
		return mostrarSeguro;
	}


	public void setMostrarSeguro(String mostrarSeguro) {
		this.mostrarSeguro = mostrarSeguro;
	}


	public String getMostrarDescuento() {
		return mostrarDescuento;
	}


	public void setMostrarDescuento(String mostrarDescuento) {
		this.mostrarDescuento = mostrarDescuento;
	}


	@Override
	public String toString() {
		return "BeanConfiguracion [mostrarIva=" + mostrarIva + ", mostrarSeguro=" + mostrarSeguro
				+ ", mostrarDescuento=" + mostrarDescuento + "]";
	}
	

	
	
	
}
