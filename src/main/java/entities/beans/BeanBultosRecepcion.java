package entities.beans;

import java.io.Serializable;
import java.sql.Date;

import colecciones.Colecciones;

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
	private String idCliente;
	private String clienteNombre;
	private String clienteTelefono;
	private String clienteEmail;
	private String clienteApellido;
	private String clienteCalle;
	private String clienteNumero;
	private String clientePiso;
	private String clienteDepto;
	private String clienteCodPost;
	private String clienteLocalidad;
	private String clienteBarrio;
	private String clienteProvincia;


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

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}

	public String getClienteNombre() {
		return clienteNombre;
	}

	public void setClienteNombre(String clienteNombre) {
		this.clienteNombre = clienteNombre;
	}

	public String getClienteTelefono() {
		return clienteTelefono;
	}

	public void setClienteTelefono(String clienteTelefono) {
		this.clienteTelefono = clienteTelefono;
	}

	public String getClienteEmail() {
		return clienteEmail;
	}

	public void setClienteEmail(String clienteEmail) {
		this.clienteEmail = clienteEmail;
	}

	public String getClienteApellido() {
		return clienteApellido;
	}

	public void setClienteApellido(String clienteApellido) {
		this.clienteApellido = clienteApellido;
	}

	public String getClienteCalle() {
		return clienteCalle;
	}

	public void setClienteCalle(String clienteCalle) {
		this.clienteCalle = clienteCalle;
	}

	public String getClienteNumero() {
		return clienteNumero;
	}

	public void setClienteNumero(String clienteNumero) {
		this.clienteNumero = clienteNumero;
	}

	public String getClientePiso() {
		return clientePiso;
	}

	public void setClientePiso(String clientePiso) {
		this.clientePiso = clientePiso;
	}

	public String getClienteDepto() {
		return clienteDepto;
	}

	public void setClienteDepto(String clienteDepto) {
		this.clienteDepto = clienteDepto;
	}

	public String getClienteCodPost() {
		return clienteCodPost;
	}

	public void setClienteCodPost(String clienteCodPost) {
		this.clienteCodPost = clienteCodPost;
	}

	public String getClienteLocalidad() {
		return clienteLocalidad;
	}

	public void setClienteLocalidad(String clienteLocalidad) {
		this.clienteLocalidad = clienteLocalidad;
	}

	public String getClienteBarrio() {
		return clienteBarrio;
	}

	public void setClienteBarrio(String clienteBarrio) {
		this.clienteBarrio = clienteBarrio;
	}

	public String getClienteProvincia() {
		return clienteProvincia;
	}

	public void setClienteProvincia(String clienteProvincia) {
		this.clienteProvincia = clienteProvincia;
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
				+ ", usuarioDespacho=" + usuarioDespacho + ", idCliente=" + idCliente + ", clienteNombre="
				+ clienteNombre + ", clienteTelefono=" + clienteTelefono + ", clienteEmail=" + clienteEmail
				+ ", clienteApellido=" + clienteApellido + ", clienteCalle=" + clienteCalle + ", clienteNumero="
				+ clienteNumero + ", clientePiso=" + clientePiso + ", clienteDepto=" + clienteDepto
				+ ", clienteCodPost=" + clienteCodPost + ", clienteLocalidad=" + clienteLocalidad + ", clienteBarrio="
				+ clienteBarrio + ", clienteProvincia=" + clienteProvincia + "]";
	}

	
	
	
	
	

}
