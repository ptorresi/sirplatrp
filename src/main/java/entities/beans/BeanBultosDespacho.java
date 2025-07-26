package entities.beans;

import java.io.Serializable;
import java.sql.Date;

public class BeanBultosDespacho implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String idBulto;
	private Integer cantidad;
	private String descripcion;
	private Double peso;
	private Integer sedespacho;
	private String nroServicio;
	private Date fechaSolicitud;
	private Integer seFracciona;
	private String nombreClienteDestino;
	private String apellidoClienteDestino;
	private String domicilioClienteDestino;
	private Double valorDeclarado;
	private Double montoTotal;
	private Double montoSeguro;
	private Double volumen;
	private String idServicio;
	private String idServicioDet;
	private String destino;
	private String idCliente;
	private Double valorDeclaradoEnBulto;
	private Double pesoEnBulto;
	private Double volumenEnBulto;
	private Double montoSeguroEnBulto;
	private Double precioEnvioEnBulto;
	
	
	
	public BeanBultosDespacho() {
	}



	public String getIdBulto() {
		return idBulto;
	}



	public void setIdBulto(String idBulto) {
		this.idBulto = idBulto;
	}



	public Integer getCantidad() {
		return cantidad;
	}



	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}



	public String getDescripcion() {
		return descripcion;
	}



	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}



	public Double getPeso() {
		return peso;
	}



	public void setPeso(Double peso) {
		this.peso = peso;
	}



	public Integer getSedespacho() {
		return sedespacho;
	}



	public void setSedespacho(Integer sedespacho) {
		this.sedespacho = sedespacho;
	}



	public String getNroServicio() {
		return nroServicio;
	}



	public void setNroServicio(String nroServicio) {
		this.nroServicio = nroServicio;
	}



	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}



	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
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



	public Double getValorDeclarado() {
		return valorDeclarado;
	}



	public void setValorDeclarado(Double valorDeclarado) {
		this.valorDeclarado = valorDeclarado;
	}



	public Double getMontoTotal() {
		return montoTotal;
	}



	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}



	public Double getMontoSeguro() {
		return montoSeguro;
	}



	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}



	public Double getVolumen() {
		return volumen;
	}



	public void setVolumen(Double volumen) {
		this.volumen = volumen;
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



	public String getDestino() {
		return destino;
	}



	public void setDestino(String destino) {
		this.destino = destino;
	}


	

	public String getIdCliente() {
		return idCliente;
	}



	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}


	public Double getValorDeclaradoEnBulto() {
		return valorDeclaradoEnBulto;
	}

	public void setValorDeclaradoEnBulto(Double valorDeclaradoEnBulto) {
		this.valorDeclaradoEnBulto = valorDeclaradoEnBulto;
	}

	public Double getPesoEnBulto() {
		return pesoEnBulto;
	}

	public void setPesoEnBulto(Double pesoEnBulto) {
		this.pesoEnBulto = pesoEnBulto;
	}

	public Double getVolumenEnBulto() {
		return volumenEnBulto;
	}

	public void setVolumenEnBulto(Double volumenEnBulto) {
		this.volumenEnBulto = volumenEnBulto;
	}

	public Double getMontoSeguroEnBulto() {
		return montoSeguroEnBulto;
	}

	public void setMontoSeguroEnBulto(Double montoSeguroEnBulto) {
		this.montoSeguroEnBulto = montoSeguroEnBulto;
	}

	public Double getPrecioEnvioEnBulto() {
		return precioEnvioEnBulto;
	}

	public void setPrecioEnvioEnBulto(Double precioEnvioEnBulto) {
		this.precioEnvioEnBulto = precioEnvioEnBulto;
	}

	@Override
	public String toString() {
		return "BeanBultosDespacho{" +
				"idBulto='" + idBulto + '\'' +
				", cantidad=" + cantidad +
				", descripcion='" + descripcion + '\'' +
				", peso=" + peso +
				", sedespacho=" + sedespacho +
				", nroServicio='" + nroServicio + '\'' +
				", fechaSolicitud=" + fechaSolicitud +
				", seFracciona=" + seFracciona +
				", nombreClienteDestino='" + nombreClienteDestino + '\'' +
				", apellidoClienteDestino='" + apellidoClienteDestino + '\'' +
				", domicilioClienteDestino='" + domicilioClienteDestino + '\'' +
				", valorDeclarado=" + valorDeclarado +
				", montoTotal=" + montoTotal +
				", montoSeguro=" + montoSeguro +
				", volumen=" + volumen +
				", idServicio='" + idServicio + '\'' +
				", idServicioDet='" + idServicioDet + '\'' +
				", destino='" + destino + '\'' +
				", idCliente='" + idCliente + '\'' +
				", valorDeclaradoEnBulto=" + valorDeclaradoEnBulto +
				", pesoEnBulto=" + pesoEnBulto +
				", volumenEnBulto=" + volumenEnBulto +
				", montoSeguroEnBulto=" + montoSeguroEnBulto +
				", precioEnvioEnBulto=" + precioEnvioEnBulto +
				'}';
	}
}
