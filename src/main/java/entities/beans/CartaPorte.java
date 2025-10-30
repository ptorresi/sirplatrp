package entities.beans;

import java.io.Serializable;

public class CartaPorte implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String codigoOrdenCarga;
	private String idEmpresa;
	private String nroServicio;
	private String idOrdenCarga;
	private String idServicio;
	private String nombreClienteRemite;
	private String nombreClienteDestino;
	private Double cantBultos;
	private Double pesoTotal;
	private Double valorDeclaradoTotal;
	private Double montoSeguroTotal;
	private String descripcion;
	private String localidad;
	private String provincia;
	private String nroDocumento;

	public CartaPorte() {
		
	}

	public String getCodigoOrdenCarga() {
		return codigoOrdenCarga;
	}

	public void setCodigoOrdenCarga(String codigoOrdenCarga) {
		this.codigoOrdenCarga = codigoOrdenCarga;
	}

	public String getIdEmpresa() {
		return idEmpresa;
	}

	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}

	public String getNroServicio() {
		return nroServicio;
	}

	public void setNroServicio(String nroServicio) {
		this.nroServicio = nroServicio;
	}

	public String getIdOrdenCarga() {
		return idOrdenCarga;
	}

	public void setIdOrdenCarga(String idOrdenCarga) {
		this.idOrdenCarga = idOrdenCarga;
	}

	public String getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}

	public String getNombreClienteRemite() {
		return nombreClienteRemite;
	}

	public void setNombreClienteRemite(String nombreClienteRemite) {
		this.nombreClienteRemite = nombreClienteRemite;
	}

	public String getNombreClienteDestino() {
		return nombreClienteDestino;
	}

	public void setNombreClienteDestino(String nombreClienteDestino) {
		this.nombreClienteDestino = nombreClienteDestino;
	}

	public Double getCantBultos() {
		return cantBultos;
	}

	public void setCantBultos(Double cantBultos) {
		this.cantBultos = cantBultos;
	}

	public Double getPesoTotal() {
		return pesoTotal;
	}

	public void setPesoTotal(Double pesoTotal) {
		this.pesoTotal = pesoTotal;
	}

	public Double getValorDeclaradoTotal() {
		return valorDeclaradoTotal;
	}

	public void setValorDeclaradoTotal(Double valorDeclaradoTotal) {
		this.valorDeclaradoTotal = valorDeclaradoTotal;
	}

	public Double getMontoSeguroTotal() {
		return montoSeguroTotal;
	}

	public void setMontoSeguroTotal(Double montoSeguroTotal) {
		this.montoSeguroTotal = montoSeguroTotal;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getNroDocumento() {
		return nroDocumento;
	}

	public void setNroDocumento(String nroDocumento) {
		this.nroDocumento = nroDocumento;
	}

	@Override
	public String toString() {
		return "CartaPorte{" +
				"codigoOrdenCarga='" + codigoOrdenCarga + '\'' +
				", idEmpresa='" + idEmpresa + '\'' +
				", nroServicio='" + nroServicio + '\'' +
				", idOrdenCarga='" + idOrdenCarga + '\'' +
				", idServicio='" + idServicio + '\'' +
				", nombreClienteRemite='" + nombreClienteRemite + '\'' +
				", nombreClienteDestino='" + nombreClienteDestino + '\'' +
				", cantBultos=" + cantBultos +
				", pesoTotal=" + pesoTotal +
				", valorDeclaradoTotal=" + valorDeclaradoTotal +
				", montoSeguroTotal=" + montoSeguroTotal +
				", descripcion='" + descripcion + '\'' +
				", localidad='" + localidad + '\'' +
				", provincia='" + provincia + '\'' +
				", nroDocumento='" + nroDocumento + '\'' +
				'}';
	}


}
