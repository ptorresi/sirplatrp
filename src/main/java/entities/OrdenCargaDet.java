package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class OrdenCargaDet implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String idOrdenCargaDet;
	private String idOrdenCarga;
	private String idServicioDet;
	private String cantidad;
	private String idServicio;
	private Integer seEntrego;
	private Date fechaEntrega;
	private String observaciones;
	private String recibio;
	private String documento;
	private String tipoDni;
	private String idBulto;
	private Double valorDeclarado;
	private String idCliente;
	private Double peso;
	private Double volumen;
	private Double montoServicio;
	private Double montoSeguro;
	private Date fechaDespacho;
	private String usuarioRecepcion;
	private Date fechaRecepcion;
	private String idUbicacionRecepcion;
	private String codUbicacionRecepcion;
	private String usuarioDespacho;
	private String idUbicacionDespacho;
	private String codUbicacionDespacho;
	
	
	public OrdenCargaDet() {
	}


	public OrdenCargaDet(String idOrdenCargaDet, String idOrdenCarga, String idServicioDet, String cantidad,
			String idServicio, Integer seEntrego, Date fechaEntrega, String observaciones, String recibio,
			String documento, String tipoDni, String idBulto, Double valorDeclarado, String idCliente, Double peso,
			Double volumen, Double montoServicio, Double montoSeguro, Date fechaDespacho, String usuarioRecepcion,
			Date fechaRecepcion, String idUbicacionRecepcion, String codUbicacionRecepcion, String usuarioDespacho,
			String idUbicacionDespacho, String codUbicacionDespacho) {
		this.idOrdenCargaDet = idOrdenCargaDet;
		this.idOrdenCarga = idOrdenCarga;
		this.idServicioDet = idServicioDet;
		this.cantidad = cantidad;
		this.idServicio = idServicio;
		this.seEntrego = seEntrego;
		this.fechaEntrega = fechaEntrega;
		this.observaciones = observaciones;
		this.recibio = recibio;
		this.documento = documento;
		this.tipoDni = tipoDni;
		this.idBulto = idBulto;
		this.valorDeclarado = valorDeclarado;
		this.idCliente = idCliente;
		this.peso = peso;
		this.volumen = volumen;
		this.montoServicio = montoServicio;
		this.montoSeguro = montoSeguro;
		this.fechaDespacho = fechaDespacho;
		this.usuarioRecepcion = usuarioRecepcion;
		this.fechaRecepcion = fechaRecepcion;
		this.idUbicacionRecepcion = idUbicacionRecepcion;
		this.codUbicacionRecepcion = codUbicacionRecepcion;
		this.usuarioDespacho = usuarioDespacho;
		this.idUbicacionDespacho = idUbicacionDespacho;
		this.codUbicacionDespacho = codUbicacionDespacho;
	}


	public OrdenCargaDet(String idOrdenCarga, String idServicioDet, String cantidad, String idServicio,
			Integer seEntrego, Date fechaEntrega, String observaciones, String recibio, String documento,
			String tipoDni, String idBulto, Double valorDeclarado, String idCliente, Double peso, Double volumen,
			Double montoServicio, Double montoSeguro, Date fechaDespacho, String usuarioRecepcion, Date fechaRecepcion,
			String idUbicacionRecepcion, String codUbicacionRecepcion, String usuarioDespacho,
			String idUbicacionDespacho, String codUbicacionDespacho) {
		this.idOrdenCarga = idOrdenCarga;
		this.idServicioDet = idServicioDet;
		this.cantidad = cantidad;
		this.idServicio = idServicio;
		this.seEntrego = seEntrego;
		this.fechaEntrega = fechaEntrega;
		this.observaciones = observaciones;
		this.recibio = recibio;
		this.documento = documento;
		this.tipoDni = tipoDni;
		this.idBulto = idBulto;
		this.valorDeclarado = valorDeclarado;
		this.idCliente = idCliente;
		this.peso = peso;
		this.volumen = volumen;
		this.montoServicio = montoServicio;
		this.montoSeguro = montoSeguro;
		this.fechaDespacho = fechaDespacho;
		this.usuarioRecepcion = usuarioRecepcion;
		this.fechaRecepcion = fechaRecepcion;
		this.idUbicacionRecepcion = idUbicacionRecepcion;
		this.codUbicacionRecepcion = codUbicacionRecepcion;
		this.usuarioDespacho = usuarioDespacho;
		this.idUbicacionDespacho = idUbicacionDespacho;
		this.codUbicacionDespacho = codUbicacionDespacho;
	}


	public OrdenCargaDet(String idOrdenCargaDet) {
		this.idOrdenCargaDet = idOrdenCargaDet;
	}


	public String getIdOrdenCargaDet() {
		return idOrdenCargaDet;
	}


	public void setIdOrdenCargaDet(String idOrdenCargaDet) {
		this.idOrdenCargaDet = idOrdenCargaDet;
	}


	public String getIdOrdenCarga() {
		return idOrdenCarga;
	}


	public void setIdOrdenCarga(String idOrdenCarga) {
		this.idOrdenCarga = idOrdenCarga;
	}


	public String getIdServicioDet() {
		return idServicioDet;
	}


	public void setIdServicioDet(String idServicioDet) {
		this.idServicioDet = idServicioDet;
	}


	public String getCantidad() {
		return cantidad;
	}


	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}


	public String getIdServicio() {
		return idServicio;
	}


	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}


	public Integer getSeEntrego() {
		return seEntrego;
	}


	public void setSeEntrego(Integer seEntrego) {
		this.seEntrego = seEntrego;
	}


	public Date getFechaEntrega() {
		return fechaEntrega;
	}


	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}


	public String getObservaciones() {
		return observaciones;
	}


	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}


	public String getRecibio() {
		return recibio;
	}


	public void setRecibio(String recibio) {
		this.recibio = recibio;
	}


	public String getDocumento() {
		return documento;
	}


	public void setDocumento(String documento) {
		this.documento = documento;
	}


	public String getTipoDni() {
		return tipoDni;
	}


	public void setTipoDni(String tipoDni) {
		this.tipoDni = tipoDni;
	}


	public String getIdBulto() {
		return idBulto;
	}


	public void setIdBulto(String idBulto) {
		this.idBulto = idBulto;
	}


	public Double getValorDeclarado() {
		return valorDeclarado;
	}


	public void setValorDeclarado(Double valorDeclarado) {
		this.valorDeclarado = valorDeclarado;
	}


	public String getIdCliente() {
		return idCliente;
	}


	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}


	public Double getPeso() {
		return peso;
	}


	public void setPeso(Double peso) {
		this.peso = peso;
	}


	public Double getVolumen() {
		return volumen;
	}


	public void setVolumen(Double volumen) {
		this.volumen = volumen;
	}


	public Double getMontoServicio() {
		return montoServicio;
	}


	public void setMontoServicio(Double montoServicio) {
		this.montoServicio = montoServicio;
	}


	public Double getMontoSeguro() {
		return montoSeguro;
	}


	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}


	public Date getFechaDespacho() {
		return fechaDespacho;
	}


	public void setFechaDespacho(Date fechaDespacho) {
		this.fechaDespacho = fechaDespacho;
	}


	public String getUsuarioRecepcion() {
		return usuarioRecepcion;
	}


	public void setUsuarioRecepcion(String usuarioRecepcion) {
		this.usuarioRecepcion = usuarioRecepcion;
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


	public String getUsuarioDespacho() {
		return usuarioDespacho;
	}


	public void setUsuarioDespacho(String usuarioDespacho) {
		this.usuarioDespacho = usuarioDespacho;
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


	@Override
	public int hashCode() {
		return Objects.hash(cantidad, codUbicacionDespacho, codUbicacionRecepcion, documento, fechaDespacho,
				fechaEntrega, fechaRecepcion, idBulto, idCliente, idOrdenCarga, idOrdenCargaDet, idServicio,
				idServicioDet, idUbicacionDespacho, idUbicacionRecepcion, montoSeguro, montoServicio, observaciones,
				peso, recibio, seEntrego, tipoDni, usuarioDespacho, usuarioRecepcion, valorDeclarado, volumen);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OrdenCargaDet other = (OrdenCargaDet) obj;
		return Objects.equals(cantidad, other.cantidad)
				&& Objects.equals(codUbicacionDespacho, other.codUbicacionDespacho)
				&& Objects.equals(codUbicacionRecepcion, other.codUbicacionRecepcion)
				&& Objects.equals(documento, other.documento) && Objects.equals(fechaDespacho, other.fechaDespacho)
				&& Objects.equals(fechaEntrega, other.fechaEntrega)
				&& Objects.equals(fechaRecepcion, other.fechaRecepcion) && Objects.equals(idBulto, other.idBulto)
				&& Objects.equals(idCliente, other.idCliente) && Objects.equals(idOrdenCarga, other.idOrdenCarga)
				&& Objects.equals(idOrdenCargaDet, other.idOrdenCargaDet)
				&& Objects.equals(idServicio, other.idServicio) && Objects.equals(idServicioDet, other.idServicioDet)
				&& Objects.equals(idUbicacionDespacho, other.idUbicacionDespacho)
				&& Objects.equals(idUbicacionRecepcion, other.idUbicacionRecepcion)
				&& Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoServicio, other.montoServicio)
				&& Objects.equals(observaciones, other.observaciones) && Objects.equals(peso, other.peso)
				&& Objects.equals(recibio, other.recibio) && Objects.equals(seEntrego, other.seEntrego)
				&& Objects.equals(tipoDni, other.tipoDni) && Objects.equals(usuarioDespacho, other.usuarioDespacho)
				&& Objects.equals(usuarioRecepcion, other.usuarioRecepcion)
				&& Objects.equals(valorDeclarado, other.valorDeclarado) && Objects.equals(volumen, other.volumen);
	}


	@Override
	public String toString() {
		return "OrdenCargaDet [idOrdenCargaDet=" + idOrdenCargaDet + ", idOrdenCarga=" + idOrdenCarga
				+ ", idServicioDet=" + idServicioDet + ", cantidad=" + cantidad + ", idServicio=" + idServicio
				+ ", seEntrego=" + seEntrego + ", fechaEntrega=" + fechaEntrega + ", observaciones=" + observaciones
				+ ", recibio=" + recibio + ", documento=" + documento + ", tipoDni=" + tipoDni + ", idBulto=" + idBulto
				+ ", valorDeclarado=" + valorDeclarado + ", idCliente=" + idCliente + ", peso=" + peso + ", volumen="
				+ volumen + ", montoServicio=" + montoServicio + ", montoSeguro=" + montoSeguro + ", fechaDespacho="
				+ fechaDespacho + ", usuarioRecepcion=" + usuarioRecepcion + ", fechaRecepcion=" + fechaRecepcion
				+ ", idUbicacionRecepcion=" + idUbicacionRecepcion + ", codUbicacionRecepcion=" + codUbicacionRecepcion
				+ ", usuarioDespacho=" + usuarioDespacho + ", idUbicacionDespacho=" + idUbicacionDespacho
				+ ", codUbicacionDespacho=" + codUbicacionDespacho + "]";
	}


	
	

	}
