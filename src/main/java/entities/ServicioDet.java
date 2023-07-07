package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class ServicioDet implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String idServDet;
	private String idServicio;
	private String lineaDetalle;
	private Double cantidad;
	private String referencia;
	private String descripcionenvio;
	private Double valorDeclarado;
	private Double peso;
	private Double largo;
	private Double ancho;
	private Double alto;
	private Double volumen;
	private String idListaPrecio;
	private Double precioEnvio;
	private Double porcentajeSeguro;
	private Double montoSeguro;
	private Double porcentajeDto;
	private Double montoDescuento;
	private Double montoTotal;
	private Boolean seDespacho;
	private Boolean seCobro; 
	private Empresa empresa;
	private String idListaPeso;
	private String idListaVol;
	private String idListaValor;
	private Double precioPeso;
	private Double precioVol;
	private Double precioValor;
	private Integer cantbultos;

	public ServicioDet() {
	}

	public ServicioDet(String idServDet, String idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			Double volumen, String idListaPrecio, Double precioEnvio, Double porcentajeSeguro, Double montoSeguro,
			Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho, Boolean seCobro,
			Empresa empresa, String idListaPeso, String idListaVol, String idListaValor, Double precioPeso,
			Double precioVol, Double precioValor, Integer cantbultos) {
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
		this.idListaPeso = idListaPeso;
		this.idListaVol = idListaVol;
		this.idListaValor = idListaValor;
		this.precioPeso = precioPeso;
		this.precioVol = precioVol;
		this.precioValor = precioValor;
		this.cantbultos = cantbultos;
	}

	public ServicioDet(String idServDet) {
		this.idServDet = idServDet;
	}

	public ServicioDet(String idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			Double volumen, String idListaPrecio, Double precioEnvio, Double porcentajeSeguro, Double montoSeguro,
			Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho, Boolean seCobro,
			Empresa empresa, String idListaPeso, String idListaVol, String idListaValor, Double precioPeso,
			Double precioVol, Double precioValor, Integer cantbultos) {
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
		this.idListaPeso = idListaPeso;
		this.idListaVol = idListaVol;
		this.idListaValor = idListaValor;
		this.precioPeso = precioPeso;
		this.precioVol = precioVol;
		this.precioValor = precioValor;
		this.cantbultos = cantbultos;
	}

	public String getIdServDet() {
		return idServDet;
	}

	public void setIdServDet(String idServDet) {
		this.idServDet = idServDet;
	}

	public String getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}

	public String getLineaDetalle() {
		return lineaDetalle;
	}

	public void setLineaDetalle(String lineaDetalle) {
		this.lineaDetalle = lineaDetalle;
	}

	public Double getCantidad() {
		return cantidad;
	}

	public void setCantidad(Double cantidad) {
		this.cantidad = cantidad;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getDescripcionenvio() {
		return descripcionenvio;
	}

	public void setDescripcionenvio(String descripcionenvio) {
		this.descripcionenvio = descripcionenvio;
	}

	public Double getValorDeclarado() {
		return valorDeclarado;
	}

	public void setValorDeclarado(Double valorDeclarado) {
		this.valorDeclarado = valorDeclarado;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public Double getLargo() {
		return largo;
	}

	public void setLargo(Double largo) {
		this.largo = largo;
	}

	public Double getAncho() {
		return ancho;
	}

	public void setAncho(Double ancho) {
		this.ancho = ancho;
	}

	public Double getAlto() {
		return alto;
	}

	public void setAlto(Double alto) {
		this.alto = alto;
	}

	public Double getVolumen() {
		return volumen;
	}

	public void setVolumen(Double volumen) {
		this.volumen = volumen;
	}

	public String getIdListaPrecio() {
		return idListaPrecio;
	}

	public void setIdListaPrecio(String idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}

	public Double getPrecioEnvio() {
		return precioEnvio;
	}

	public void setPrecioEnvio(Double precioEnvio) {
		this.precioEnvio = precioEnvio;
	}

	public Double getPorcentajeSeguro() {
		return porcentajeSeguro;
	}

	public void setPorcentajeSeguro(Double porcentajeSeguro) {
		this.porcentajeSeguro = porcentajeSeguro;
	}

	public Double getMontoSeguro() {
		return montoSeguro;
	}

	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}

	public Double getPorcentajeDto() {
		return porcentajeDto;
	}

	public void setPorcentajeDto(Double porcentajeDto) {
		this.porcentajeDto = porcentajeDto;
	}

	public Double getMontoDescuento() {
		return montoDescuento;
	}

	public void setMontoDescuento(Double montoDescuento) {
		this.montoDescuento = montoDescuento;
	}

	public Double getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}

	public Boolean getSeDespacho() {
		return seDespacho;
	}

	public void setSeDespacho(Boolean seDespacho) {
		this.seDespacho = seDespacho;
	}

	public Boolean getSeCobro() {
		return seCobro;
	}

	public void setSeCobro(Boolean seCobro) {
		this.seCobro = seCobro;
	}

	public Empresa getEmpresa() {
		return empresa;
	}

	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}

	public String getIdListaPeso() {
		return idListaPeso;
	}

	public void setIdListaPeso(String idListaPeso) {
		this.idListaPeso = idListaPeso;
	}

	public String getIdListaVol() {
		return idListaVol;
	}

	public void setIdListaVol(String idListaVol) {
		this.idListaVol = idListaVol;
	}

	public String getIdListaValor() {
		return idListaValor;
	}

	public void setIdListaValor(String idListaValor) {
		this.idListaValor = idListaValor;
	}

	public Double getPrecioPeso() {
		return precioPeso;
	}

	public void setPrecioPeso(Double precioPeso) {
		this.precioPeso = precioPeso;
	}

	public Double getPrecioVol() {
		return precioVol;
	}

	public void setPrecioVol(Double precioVol) {
		this.precioVol = precioVol;
	}

	public Double getPrecioValor() {
		return precioValor;
	}

	public void setPrecioValor(Double precioValor) {
		this.precioValor = precioValor;
	}

	public Integer getCantbultos() {
		return cantbultos;
	}

	public void setCantbultos(Integer cantbultos) {
		this.cantbultos = cantbultos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(alto, ancho, cantbultos, cantidad, descripcionenvio, empresa, idListaPeso, idListaPrecio,
				idListaValor, idListaVol, idServDet, idServicio, largo, lineaDetalle, montoDescuento, montoSeguro,
				montoTotal, peso, porcentajeDto, porcentajeSeguro, precioEnvio, precioPeso, precioValor, precioVol,
				referencia, seCobro, seDespacho, valorDeclarado, volumen);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ServicioDet other = (ServicioDet) obj;
		return Objects.equals(alto, other.alto) && Objects.equals(ancho, other.ancho)
				&& Objects.equals(cantbultos, other.cantbultos) && Objects.equals(cantidad, other.cantidad)
				&& Objects.equals(descripcionenvio, other.descripcionenvio) && Objects.equals(empresa, other.empresa)
				&& Objects.equals(idListaPeso, other.idListaPeso) && Objects.equals(idListaPrecio, other.idListaPrecio)
				&& Objects.equals(idListaValor, other.idListaValor) && Objects.equals(idListaVol, other.idListaVol)
				&& Objects.equals(idServDet, other.idServDet) && Objects.equals(idServicio, other.idServicio)
				&& Objects.equals(largo, other.largo) && Objects.equals(lineaDetalle, other.lineaDetalle)
				&& Objects.equals(montoDescuento, other.montoDescuento)
				&& Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoTotal, other.montoTotal)
				&& Objects.equals(peso, other.peso) && Objects.equals(porcentajeDto, other.porcentajeDto)
				&& Objects.equals(porcentajeSeguro, other.porcentajeSeguro)
				&& Objects.equals(precioEnvio, other.precioEnvio) && Objects.equals(precioPeso, other.precioPeso)
				&& Objects.equals(precioValor, other.precioValor) && Objects.equals(precioVol, other.precioVol)
				&& Objects.equals(referencia, other.referencia) && Objects.equals(seCobro, other.seCobro)
				&& Objects.equals(seDespacho, other.seDespacho) && Objects.equals(valorDeclarado, other.valorDeclarado)
				&& Objects.equals(volumen, other.volumen);
	}

	@Override
	public String toString() {
		return "ServicioDet [idServDet=" + idServDet + ", idServicio=" + idServicio + ", lineaDetalle=" + lineaDetalle
				+ ", cantidad=" + cantidad + ", referencia=" + referencia + ", descripcionenvio=" + descripcionenvio
				+ ", valorDeclarado=" + valorDeclarado + ", peso=" + peso + ", largo=" + largo + ", ancho=" + ancho
				+ ", alto=" + alto + ", volumen=" + volumen + ", idListaPrecio=" + idListaPrecio + ", precioEnvio="
				+ precioEnvio + ", porcentajeSeguro=" + porcentajeSeguro + ", montoSeguro=" + montoSeguro
				+ ", porcentajeDto=" + porcentajeDto + ", montoDescuento=" + montoDescuento + ", montoTotal="
				+ montoTotal + ", seDespacho=" + seDespacho + ", seCobro=" + seCobro + ", empresa=" + empresa
				+ ", idListaPeso=" + idListaPeso + ", idListaVol=" + idListaVol + ", idListaValor=" + idListaValor
				+ ", precioPeso=" + precioPeso + ", precioVol=" + precioVol + ", precioValor=" + precioValor
				+ ", cantbultos=" + cantbultos + "]";
	}

	
	
	
	
	

}