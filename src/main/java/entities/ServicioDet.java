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
	private Double preciomanual;
	private Double porcentajeiva;
	private Double montoiva;
	private Integer esFragil;
	private Double montocadete;
	private String tipocadete;
	

	public ServicioDet() {
	}

	public ServicioDet(String idServDet, String idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			Double volumen, String idListaPrecio, Double precioEnvio, Double porcentajeSeguro, Double montoSeguro,
			Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho, Boolean seCobro,
			Empresa empresa, String idListaPeso, String idListaVol, String idListaValor, Double precioPeso,
			Double precioVol, Double precioValor, Integer cantbultos, Double preciomanual, Double porcentajeiva,
			Double montoiva, Integer esFragil, Double montocadete, String tipocadete) {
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
		this.preciomanual = preciomanual;
		this.porcentajeiva = porcentajeiva;
		this.montoiva = montoiva;
		this.esFragil=esFragil;
		this.montocadete=montocadete;
		this.tipocadete=tipocadete;
	}

	public ServicioDet(String idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			Double volumen, String idListaPrecio, Double precioEnvio, Double porcentajeSeguro, Double montoSeguro,
			Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho, Boolean seCobro,
			Empresa empresa, String idListaPeso, String idListaVol, String idListaValor, Double precioPeso,
			Double precioVol, Double precioValor, Integer cantbultos, Double preciomanual, Double porcentajeiva,
			Double montoiva, Integer esFragil, Double montocadete, String tipocadete) {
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
		this.preciomanual = preciomanual;
		this.porcentajeiva = porcentajeiva;
		this.montoiva = montoiva;
		this.esFragil = esFragil;
		this.montocadete=montocadete;
		this.tipocadete=tipocadete;
	}

	public ServicioDet(String idServDet) {
		this.idServDet = idServDet;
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
	public String getIdServicio() {
		return idServicio;
	}

	/**
	 * @param idServicio the idServicio to set
	 */
	public void setIdServicio(String idServicio) {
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
	public Double getVolumen() {
		return volumen;
	}

	/**
	 * @param volumen the volumen to set
	 */
	public void setVolumen(Double volumen) {
		this.volumen = volumen;
	}

	/**
	 * @return the idListaPrecio
	 */
	public String getIdListaPrecio() {
		return idListaPrecio;
	}

	/**
	 * @param idListaPrecio the idListaPrecio to set
	 */
	public void setIdListaPrecio(String idListaPrecio) {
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

	/**
	 * @return the idListaPeso
	 */
	public String getIdListaPeso() {
		return idListaPeso;
	}

	/**
	 * @param idListaPeso the idListaPeso to set
	 */
	public void setIdListaPeso(String idListaPeso) {
		this.idListaPeso = idListaPeso;
	}

	/**
	 * @return the idListaVol
	 */
	public String getIdListaVol() {
		return idListaVol;
	}

	/**
	 * @param idListaVol the idListaVol to set
	 */
	public void setIdListaVol(String idListaVol) {
		this.idListaVol = idListaVol;
	}

	/**
	 * @return the idListaValor
	 */
	public String getIdListaValor() {
		return idListaValor;
	}

	/**
	 * @param idListaValor the idListaValor to set
	 */
	public void setIdListaValor(String idListaValor) {
		this.idListaValor = idListaValor;
	}

	/**
	 * @return the precioPeso
	 */
	public Double getPrecioPeso() {
		return precioPeso;
	}

	/**
	 * @param precioPeso the precioPeso to set
	 */
	public void setPrecioPeso(Double precioPeso) {
		this.precioPeso = precioPeso;
	}

	/**
	 * @return the precioVol
	 */
	public Double getPrecioVol() {
		return precioVol;
	}

	/**
	 * @param precioVol the precioVol to set
	 */
	public void setPrecioVol(Double precioVol) {
		this.precioVol = precioVol;
	}

	/**
	 * @return the precioValor
	 */
	public Double getPrecioValor() {
		return precioValor;
	}

	/**
	 * @param precioValor the precioValor to set
	 */
	public void setPrecioValor(Double precioValor) {
		this.precioValor = precioValor;
	}

	/**
	 * @return the cantbultos
	 */
	public Integer getCantbultos() {
		return cantbultos;
	}

	/**
	 * @param cantbultos the cantbultos to set
	 */
	public void setCantbultos(Integer cantbultos) {
		this.cantbultos = cantbultos;
	}

	/**
	 * @return the preciomanual
	 */
	public Double getPreciomanual() {
		return preciomanual;
	}

	/**
	 * @param preciomanual the preciomanual to set
	 */
	public void setPreciomanual(Double preciomanual) {
		this.preciomanual = preciomanual;
	}

	/**
	 * @return the porcentajeiva
	 */
	public Double getPorcentajeiva() {
		return porcentajeiva;
	}

	/**
	 * @param porcentajeiva the porcentajeiva to set
	 */
	public void setPorcentajeiva(Double porcentajeiva) {
		this.porcentajeiva = porcentajeiva;
	}

	/**
	 * @return the montoiva
	 */
	public Double getMontoiva() {
		return montoiva;
	}

	/**
	 * @param montoiva the montoiva to set
	 */
	public void setMontoiva(Double montoiva) {
		this.montoiva = montoiva;
	}
	
	/**
	 * @return the esFragil
	 */
	public Integer getEsFragil() {
		return esFragil;
	}

	/**
	 * @param esFragil the esFragil to set
	 */
	public void setEsFragil(Integer esFragil) {
		this.esFragil = esFragil;
	}

	public Double getMontocadete() {
		return montocadete;
	}

	public void setMontocadete(Double montocadete) {
		this.montocadete = montocadete;
	}

	public String getTipocadete() {
		return tipocadete;
	}

	public void setTipocadete(String tipocadete) {
		this.tipocadete = tipocadete;
	}

	@Override
	public int hashCode() {
		return Objects.hash(alto, ancho, cantbultos, cantidad, descripcionenvio, empresa, esFragil, idListaPeso,
				idListaPrecio, idListaValor, idListaVol, idServDet, idServicio, largo, lineaDetalle, montoDescuento,
				montoSeguro, montoTotal, montocadete, montoiva, peso, porcentajeDto, porcentajeSeguro, porcentajeiva,
				precioEnvio, precioPeso, precioValor, precioVol, preciomanual, referencia, seCobro, seDespacho,
				tipocadete, valorDeclarado, volumen);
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
				&& Objects.equals(esFragil, other.esFragil) && Objects.equals(idListaPeso, other.idListaPeso)
				&& Objects.equals(idListaPrecio, other.idListaPrecio)
				&& Objects.equals(idListaValor, other.idListaValor) && Objects.equals(idListaVol, other.idListaVol)
				&& Objects.equals(idServDet, other.idServDet) && Objects.equals(idServicio, other.idServicio)
				&& Objects.equals(largo, other.largo) && Objects.equals(lineaDetalle, other.lineaDetalle)
				&& Objects.equals(montoDescuento, other.montoDescuento)
				&& Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoTotal, other.montoTotal)
				&& Objects.equals(montocadete, other.montocadete) && Objects.equals(montoiva, other.montoiva)
				&& Objects.equals(peso, other.peso) && Objects.equals(porcentajeDto, other.porcentajeDto)
				&& Objects.equals(porcentajeSeguro, other.porcentajeSeguro)
				&& Objects.equals(porcentajeiva, other.porcentajeiva) && Objects.equals(precioEnvio, other.precioEnvio)
				&& Objects.equals(precioPeso, other.precioPeso) && Objects.equals(precioValor, other.precioValor)
				&& Objects.equals(precioVol, other.precioVol) && Objects.equals(preciomanual, other.preciomanual)
				&& Objects.equals(referencia, other.referencia) && Objects.equals(seCobro, other.seCobro)
				&& Objects.equals(seDespacho, other.seDespacho) && Objects.equals(tipocadete, other.tipocadete)
				&& Objects.equals(valorDeclarado, other.valorDeclarado) && Objects.equals(volumen, other.volumen);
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
				+ ", cantbultos=" + cantbultos + ", preciomanual=" + preciomanual + ", porcentajeiva=" + porcentajeiva
				+ ", montoiva=" + montoiva + ", esFragil=" + esFragil + ", montocadete=" + montocadete + ", tipocadete="
				+ tipocadete + "]";
	}

	
	

}