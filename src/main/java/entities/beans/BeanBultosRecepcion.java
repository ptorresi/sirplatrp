package entities.beans;

import java.io.Serializable;
import java.sql.Date;

public class BeanBultosRecepcion implements Serializable {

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
	private Date fechaRecepcion;
	private String idUbicacionRecepcion;
	private String codUbicacionRecepcion;
	private String usuarioRecepcion;
	private Date fechaDespacho;
	private String idUbicacionDespacho;
	private String codUbicacionDespacho;
	private String usuarioDespacho;
	
	public BeanBultosRecepcion(String idBulto, Integer cantidad, String descripcion, Double peso, Integer sedespacho,
			String nroServicio, Date fechaSolicitud, Integer seFracciona, String nombreClienteDestino,
			String apellidoClienteDestino, String domicilioClienteDestino, Double valorDeclarado, Double montoTotal,
			Double montoSeguro, Double volumen, String idServicio, String idServicioDet, String destino,
			Date fechaRecepcion, String idUbicacionRecepcion, String codUbicacionRecepcion, String usuarioRecepcion,
			Date fechaDespacho, String idUbicacionDespacho, String codUbicacionDespacho, String usuarioDespacho) {
		this.idBulto = idBulto;
		this.cantidad = cantidad;
		this.descripcion = descripcion;
		this.peso = peso;
		this.sedespacho = sedespacho;
		this.nroServicio = nroServicio;
		this.fechaSolicitud = fechaSolicitud;
		this.seFracciona = seFracciona;
		this.nombreClienteDestino = nombreClienteDestino;
		this.apellidoClienteDestino = apellidoClienteDestino;
		this.domicilioClienteDestino = domicilioClienteDestino;
		this.valorDeclarado = valorDeclarado;
		this.montoTotal = montoTotal;
		this.montoSeguro = montoSeguro;
		this.volumen = volumen;
		this.idServicio = idServicio;
		this.idServicioDet = idServicioDet;
		this.destino = destino;
		this.fechaRecepcion = fechaRecepcion;
		this.idUbicacionRecepcion = idUbicacionRecepcion;
		this.codUbicacionRecepcion = codUbicacionRecepcion;
		this.usuarioRecepcion = usuarioRecepcion;
		this.fechaDespacho = fechaDespacho;
		this.idUbicacionDespacho = idUbicacionDespacho;
		this.codUbicacionDespacho = codUbicacionDespacho;
		this.usuarioDespacho = usuarioDespacho;
	}

	public BeanBultosRecepcion() {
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

	public Date getFechaRecepcion() {
		return fechaRecepcion;
	}

	public void setFechaRecepcion(Date fechaRecepcion) {
		this.fechaRecepcion = fechaRecepcion;
	}

	public String getIdUbicacionRecepcion() {
		return idUbicacionRecepcion;
	}

	public void setIdUbicacionRecepcion(String idUbicacionRecepcion) {
		this.idUbicacionRecepcion = idUbicacionRecepcion;
	}

	public String getCodUbicacionRecepcion() {
		return codUbicacionRecepcion;
	}

	public void setCodUbicacionRecepcion(String codUbicacionRecepcion) {
		this.codUbicacionRecepcion = codUbicacionRecepcion;
	}

	public String getUsuarioRecepcion() {
		return usuarioRecepcion;
	}

	public void setUsuarioRecepcion(String usuarioRecepcion) {
		this.usuarioRecepcion = usuarioRecepcion;
	}

	public Date getFechaDespacho() {
		return fechaDespacho;
	}

	public void setFechaDespacho(Date fechaDespacho) {
		this.fechaDespacho = fechaDespacho;
	}

	public String getIdUbicacionDespacho() {
		return idUbicacionDespacho;
	}

	public void setIdUbicacionDespacho(String idUbicacionDespacho) {
		this.idUbicacionDespacho = idUbicacionDespacho;
	}

	public String getCodUbicacionDespacho() {
		return codUbicacionDespacho;
	}

	public void setCodUbicacionDespacho(String codUbicacionDespacho) {
		this.codUbicacionDespacho = codUbicacionDespacho;
	}

	public String getUsuarioDespacho() {
		return usuarioDespacho;
	}

	public void setUsuarioDespacho(String usuarioDespacho) {
		this.usuarioDespacho = usuarioDespacho;
	}

	@Override
	public String toString() {
		return "BeanBultosRecepcion [idBulto=" + idBulto + ", cantidad=" + cantidad + ", descripcion=" + descripcion
				+ ", peso=" + peso + ", sedespacho=" + sedespacho + ", nroServicio=" + nroServicio + ", fechaSolicitud="
				+ fechaSolicitud + ", seFracciona=" + seFracciona + ", nombreClienteDestino=" + nombreClienteDestino
				+ ", apellidoClienteDestino=" + apellidoClienteDestino + ", domicilioClienteDestino="
				+ domicilioClienteDestino + ", valorDeclarado=" + valorDeclarado + ", montoTotal=" + montoTotal
				+ ", montoSeguro=" + montoSeguro + ", volumen=" + volumen + ", idServicio=" + idServicio
				+ ", idServicioDet=" + idServicioDet + ", destino=" + destino + ", fechaRecepcion=" + fechaRecepcion
				+ ", idUbicacionRecepcion=" + idUbicacionRecepcion + ", codUbicacionRecepcion=" + codUbicacionRecepcion
				+ ", usuarioRecepcion=" + usuarioRecepcion + ", fechaDespacho=" + fechaDespacho
				+ ", idUbicacionDespacho=" + idUbicacionDespacho + ", codUbicacionDespacho=" + codUbicacionDespacho
				+ ", usuarioDespacho=" + usuarioDespacho + "]";
	}
	
	
	
	

}
