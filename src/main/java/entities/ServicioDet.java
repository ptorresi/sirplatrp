package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class ServicioDet implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String idServDet;
	private Servicio idServicio;
	private String lineaDetalle;
	private Double cantidad;
	private String referencia;
	private String descripcionenvio;
	private Double valorDeclarado;
	private Double peso;
	private Double largo;
	private Double ancho;
	private Double alto;
	private String volumen;
	private ListaPrecioDetalle idListaPrecio;
	private Double precioEnvio;
	private Double porcentajeSeguro;
	private Double montoSeguro;
	private Double porcentajeDto;
	private Double montoDescuento;
	private Double montoTotal;
	private Boolean seDespacho;
	private Boolean seCobro; 
	private Empresa empresa;
	public ServicioDet(String idServDet, Servicio idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			String volumen, ListaPrecioDetalle idListaPrecio, Double precioEnvio, Double porcentajeSeguro,
			Double montoSeguro, Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho,
			Boolean seCobro, Empresa empresa) {
		super();
		this.idServDet = idServDet;
		this.idServicio = idServicio;
		this.lineaDetalle = lineaDetalle;
		this.cantidad = cantidad;
		this.referencia = referencia;
		this.descripcionenvio = descripcionenvio;
		this.valorDeclarado = valorDeclarado;
		this.peso = peso;
		this.largo = largo;
		this.ancho = ancho;
		this.alto = alto;
		this.volumen = volumen;
		this.idListaPrecio = idListaPrecio;
		this.precioEnvio = precioEnvio;
		this.porcentajeSeguro = porcentajeSeguro;
		this.montoSeguro = montoSeguro;
		this.porcentajeDto = porcentajeDto;
		this.montoDescuento = montoDescuento;
		this.montoTotal = montoTotal;
		this.seDespacho = seDespacho;
		this.seCobro = seCobro;
		this.empresa = empresa;
	}
	public ServicioDet() {
		
	}
	/**
	 * @return the idServDet
	 */
	public String getIdServDet() {
		return idServDet;
	}
	/**
	 * @param idServDet the idServDet to set
	 */
	public void setIdServDet(String idServDet) {
		this.idServDet = idServDet;
	}
	/**
	 * @return the idServicio
	 */
	public Servicio getIdServicio() {
		return idServicio;
	}
	/**
	 * @param idServicio the idServicio to set
	 */
	public void setIdServicio(Servicio idServicio) {
		this.idServicio = idServicio;
	}
	/**
	 * @return the lineaDetalle
	 */
	public String getLineaDetalle() {
		return lineaDetalle;
	}
	/**
	 * @param lineaDetalle the lineaDetalle to set
	 */
	public void setLineaDetalle(String lineaDetalle) {
		this.lineaDetalle = lineaDetalle;
	}
	/**
	 * @return the cantidad
	 */
	public Double getCantidad() {
		return cantidad;
	}
	/**
	 * @param cantidad the cantidad to set
	 */
	public void setCantidad(Double cantidad) {
		this.cantidad = cantidad;
	}
	/**
	 * @return the referencia
	 */
	public String getReferencia() {
		return referencia;
	}
	/**
	 * @param referencia the referencia to set
	 */
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	/**
	 * @return the descripcionenvio
	 */
	public String getDescripcionenvio() {
		return descripcionenvio;
	}
	/**
	 * @param descripcionenvio the descripcionenvio to set
	 */
	public void setDescripcionenvio(String descripcionenvio) {
		this.descripcionenvio = descripcionenvio;
	}
	/**
	 * @return the valorDeclarado
	 */
	public Double getValorDeclarado() {
		return valorDeclarado;
	}
	/**
	 * @param valorDeclarado the valorDeclarado to set
	 */
	public void setValorDeclarado(Double valorDeclarado) {
		this.valorDeclarado = valorDeclarado;
	}
	/**
	 * @return the peso
	 */
	public Double getPeso() {
		return peso;
	}
	/**
	 * @param peso the peso to set
	 */
	public void setPeso(Double peso) {
		this.peso = peso;
	}
	/**
	 * @return the largo
	 */
	public Double getLargo() {
		return largo;
	}
	/**
	 * @param largo the largo to set
	 */
	public void setLargo(Double largo) {
		this.largo = largo;
	}
	/**
	 * @return the ancho
	 */
	public Double getAncho() {
		return ancho;
	}
	/**
	 * @param ancho the ancho to set
	 */
	public void setAncho(Double ancho) {
		this.ancho = ancho;
	}
	/**
	 * @return the alto
	 */
	public Double getAlto() {
		return alto;
	}
	/**
	 * @param alto the alto to set
	 */
	public void setAlto(Double alto) {
		this.alto = alto;
	}
	/**
	 * @return the volumen
	 */
	public String getVolumen() {
		return volumen;
	}
	/**
	 * @param volumen the volumen to set
	 */
	public void setVolumen(String volumen) {
		this.volumen = volumen;
	}
	/**
	 * @return the idListaPrecio
	 */
	public ListaPrecioDetalle getIdListaPrecio() {
		return idListaPrecio;
	}
	/**
	 * @param idListaPrecio the idListaPrecio to set
	 */
	public void setIdListaPrecio(ListaPrecioDetalle idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}
	/**
	 * @return the precioEnvio
	 */
	public Double getPrecioEnvio() {
		return precioEnvio;
	}
	/**
	 * @param precioEnvio the precioEnvio to set
	 */
	public void setPrecioEnvio(Double precioEnvio) {
		this.precioEnvio = precioEnvio;
	}
	/**
	 * @return the porcentajeSeguro
	 */
	public Double getPorcentajeSeguro() {
		return porcentajeSeguro;
	}
	/**
	 * @param porcentajeSeguro the porcentajeSeguro to set
	 */
	public void setPorcentajeSeguro(Double porcentajeSeguro) {
		this.porcentajeSeguro = porcentajeSeguro;
	}
	/**
	 * @return the montoSeguro
	 */
	public Double getMontoSeguro() {
		return montoSeguro;
	}
	/**
	 * @param montoSeguro the montoSeguro to set
	 */
	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}
	/**
	 * @return the porcentajeDto
	 */
	public Double getPorcentajeDto() {
		return porcentajeDto;
	}
	/**
	 * @param porcentajeDto the porcentajeDto to set
	 */
	public void setPorcentajeDto(Double porcentajeDto) {
		this.porcentajeDto = porcentajeDto;
	}
	/**
	 * @return the montoDescuento
	 */
	public Double getMontoDescuento() {
		return montoDescuento;
	}
	/**
	 * @param montoDescuento the montoDescuento to set
	 */
	public void setMontoDescuento(Double montoDescuento) {
		this.montoDescuento = montoDescuento;
	}
	/**
	 * @return the montoTotal
	 */
	public Double getMontoTotal() {
		return montoTotal;
	}
	/**
	 * @param montoTotal the montoTotal to set
	 */
	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}
	/**
	 * @return the seDespacho
	 */
	public Boolean getSeDespacho() {
		return seDespacho;
	}
	/**
	 * @param seDespacho the seDespacho to set
	 */
	public void setSeDespacho(Boolean seDespacho) {
		this.seDespacho = seDespacho;
	}
	/**
	 * @return the seCobro
	 */
	public Boolean getSeCobro() {
		return seCobro;
	}
	/**
	 * @param seCobro the seCobro to set
	 */
	public void setSeCobro(Boolean seCobro) {
		this.seCobro = seCobro;
	}
	/**
	 * @return the empresa
	 */
	public Empresa getEmpresa() {
		return empresa;
	}
	/**
	 * @param empresa the empresa to set
	 */
	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}
	@Override
	public String toString() {
		return "ServicioDet [idServDet=" + idServDet + ", idServicio=" + idServicio + ", lineaDetalle=" + lineaDetalle
				+ ", cantidad=" + cantidad + ", referencia=" + referencia + ", descripcionenvio=" + descripcionenvio
				+ ", valorDeclarado=" + valorDeclarado + ", peso=" + peso + ", largo=" + largo + ", ancho=" + ancho
				+ ", alto=" + alto + ", volumen=" + volumen + ", idListaPrecio=" + idListaPrecio + ", precioEnvio="
				+ precioEnvio + ", porcentajeSeguro=" + porcentajeSeguro + ", montoSeguro=" + montoSeguro
				+ ", porcentajeDto=" + porcentajeDto + ", montoDescuento=" + montoDescuento + ", montoTotal="
				+ montoTotal + ", seDespacho=" + seDespacho + ", seCobro=" + seCobro + ", empresa=" + empresa + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(alto, ancho, cantidad, descripcionenvio, empresa, idListaPrecio, idServDet, idServicio,
				largo, lineaDetalle, montoDescuento, montoSeguro, montoTotal, peso, porcentajeDto, porcentajeSeguro,
				precioEnvio, referencia, seCobro, seDespacho, valorDeclarado, volumen);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof ServicioDet)) {
			return false;
		}
		ServicioDet other = (ServicioDet) obj;
		return Objects.equals(alto, other.alto) && Objects.equals(ancho, other.ancho)
				&& Objects.equals(cantidad, other.cantidad) && Objects.equals(descripcionenvio, other.descripcionenvio)
				&& Objects.equals(empresa, other.empresa) && Objects.equals(idListaPrecio, other.idListaPrecio)
				&& Objects.equals(idServDet, other.idServDet) && Objects.equals(idServicio, other.idServicio)
				&& Objects.equals(largo, other.largo) && Objects.equals(lineaDetalle, other.lineaDetalle)
				&& Objects.equals(montoDescuento, other.montoDescuento)
				&& Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoTotal, other.montoTotal)
				&& Objects.equals(peso, other.peso) && Objects.equals(porcentajeDto, other.porcentajeDto)
				&& Objects.equals(porcentajeSeguro, other.porcentajeSeguro)
				&& Objects.equals(precioEnvio, other.precioEnvio) && Objects.equals(referencia, other.referencia)
				&& Objects.equals(seCobro, other.seCobro) && Objects.equals(seDespacho, other.seDespacho)
				&& Objects.equals(valorDeclarado, other.valorDeclarado) && Objects.equals(volumen, other.volumen);
	}
	
	//falta hash codeandequals
	

}