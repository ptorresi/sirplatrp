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
	private Double montoCadete;
	private String tipocadete;
	private Double precioFormula;
	private String idListaFormula;
	private String idClienteRemite;
	private String nombreClienteRemite;
	private String idGrupo;
	private Boolean principalengrupo;
	private Double montoembalaje;
	private String nroComprobante;
	private Integer montoporbulto;
	

	public ServicioDet() {
	}


	public ServicioDet(String idServDet, String idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			Double volumen, String idListaPrecio, Double precioEnvio, Double porcentajeSeguro, Double montoSeguro,
			Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho, Boolean seCobro,
			Empresa empresa, String idListaPeso, String idListaVol, String idListaValor, Double precioPeso,
			Double precioVol, Double precioValor, Integer cantbultos, Double preciomanual, Double porcentajeiva,
			Double montoiva, Integer esFragil, Double montoCadete, String tipocadete, Double precioFormula,
			String idListaFormula, String idClienteRemite, String nombreClienteRemite, String idGrupo,
			Boolean principalengrupo, Double montoembalaje, String nroComprobante, Integer montoPorBulto) {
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
		this.esFragil = esFragil;
		this.montoCadete = montoCadete;
		this.tipocadete = tipocadete;
		this.precioFormula = precioFormula;
		this.idListaFormula = idListaFormula;
		this.idClienteRemite = idClienteRemite;
		this.nombreClienteRemite = nombreClienteRemite;
		this.idGrupo = idGrupo;
		this.principalengrupo = principalengrupo;
		this.montoembalaje = montoembalaje;
		this.nroComprobante = nroComprobante;
		this.montoporbulto = montoPorBulto;
	}


	public ServicioDet(String idServDet) {
		this.idServDet = idServDet;
	}


	public ServicioDet(String idServicio, String lineaDetalle, Double cantidad, String referencia,
			String descripcionenvio, Double valorDeclarado, Double peso, Double largo, Double ancho, Double alto,
			Double volumen, String idListaPrecio, Double precioEnvio, Double porcentajeSeguro, Double montoSeguro,
			Double porcentajeDto, Double montoDescuento, Double montoTotal, Boolean seDespacho, Boolean seCobro,
			Empresa empresa, String idListaPeso, String idListaVol, String idListaValor, Double precioPeso,
			Double precioVol, Double precioValor, Integer cantbultos, Double preciomanual, Double porcentajeiva,
			Double montoiva, Integer esFragil, Double montoCadete, String tipocadete, Double precioFormula,
			String idListaFormula, String idClienteRemite, String nombreClienteRemite, String idGrupo,
			Boolean principalengrupo, Double montoembalaje, String nroComprobante, Integer montoPorBulto) {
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
		this.montoCadete = montoCadete;
		this.tipocadete = tipocadete;
		this.precioFormula = precioFormula;
		this.idListaFormula = idListaFormula;
		this.idClienteRemite = idClienteRemite;
		this.nombreClienteRemite = nombreClienteRemite;
		this.idGrupo = idGrupo;
		this.principalengrupo = principalengrupo;
		this.montoembalaje = montoembalaje;
		this.nroComprobante = nroComprobante;
		this.montoporbulto = montoPorBulto;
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


	public Double getPreciomanual() {
		return preciomanual;
	}


	public void setPreciomanual(Double preciomanual) {
		this.preciomanual = preciomanual;
	}


	public Double getPorcentajeiva() {
		return porcentajeiva;
	}


	public void setPorcentajeiva(Double porcentajeiva) {
		this.porcentajeiva = porcentajeiva;
	}


	public Double getMontoiva() {
		return montoiva;
	}


	public void setMontoiva(Double montoiva) {
		this.montoiva = montoiva;
	}


	public Integer getEsFragil() {
		return esFragil;
	}


	public void setEsFragil(Integer esFragil) {
		this.esFragil = esFragil;
	}


	public Double getMontoCadete() {
		return montoCadete;
	}


	public void setMontoCadete(Double montoCadete) {
		this.montoCadete = montoCadete;
	}


	public String getTipocadete() {
		return tipocadete;
	}


	public void setTipocadete(String tipocadete) {
		this.tipocadete = tipocadete;
	}


	public Double getPrecioFormula() {
		return precioFormula;
	}


	public void setPrecioFormula(Double precioFormula) {
		this.precioFormula = precioFormula;
	}


	public String getIdListaFormula() {
		return idListaFormula;
	}


	public void setIdListaFormula(String idListaFormula) {
		this.idListaFormula = idListaFormula;
	}


	public String getIdClienteRemite() {
		return idClienteRemite;
	}


	public void setIdClienteRemite(String idClienteRemite) {
		this.idClienteRemite = idClienteRemite;
	}


	public String getNombreClienteRemite() {
		return nombreClienteRemite;
	}


	public void setNombreClienteRemite(String nombreClienteRemite) {
		this.nombreClienteRemite = nombreClienteRemite;
	}


	public String getIdGrupo() {
		return idGrupo;
	}


	public void setIdGrupo(String idGrupo) {
		this.idGrupo = idGrupo;
	}


	public Boolean getPrincipalengrupo() {
		return principalengrupo;
	}


	public void setPrincipalengrupo(Boolean principalengrupo) {
		this.principalengrupo = principalengrupo;
	}


	public Double getMontoembalaje() {
		return montoembalaje;
	}


	public void setMontoembalaje(Double montoembalaje) {
		this.montoembalaje = montoembalaje;
	}


	public String getNroComprobante() {
		return nroComprobante;
	}


	public void setNroComprobante(String nroComprobante) {
		this.nroComprobante = nroComprobante;
	}

	public Integer getMontoPorBulto() {
		return montoporbulto;
	}

	public void setMontoPorBulto(Integer montoPorBulto) {
		this.montoporbulto = montoPorBulto;
	}

	@Override
	public int hashCode() {
		return Objects.hash(alto, ancho, cantbultos, cantidad, descripcionenvio, empresa, esFragil, idClienteRemite,
				idGrupo, idListaFormula, idListaPeso, idListaPrecio, idListaValor, idListaVol, idServDet, idServicio,
				largo, lineaDetalle, montoCadete, montoDescuento, montoSeguro, montoTotal, montoembalaje, montoiva,
				nombreClienteRemite, nroComprobante, peso, porcentajeDto, porcentajeSeguro, porcentajeiva, precioEnvio,
				precioFormula, precioPeso, precioValor, precioVol, preciomanual, principalengrupo, referencia, seCobro,
				seDespacho, tipocadete, valorDeclarado, volumen, montoporbulto);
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
				&& Objects.equals(esFragil, other.esFragil) 
				&& Objects.equals(idGrupo, other.idGrupo) && Objects.equals(idListaFormula, other.idListaFormula)
				&& Objects.equals(idListaPeso, other.idListaPeso) && Objects.equals(idListaPrecio, other.idListaPrecio)
				&& Objects.equals(idListaValor, other.idListaValor) && Objects.equals(idListaVol, other.idListaVol)
				&& Objects.equals(idServDet, other.idServDet) && Objects.equals(idServicio, other.idServicio)
				&& Objects.equals(largo, other.largo) 
				&& Objects.equals(montoCadete, other.montoCadete)
				&& Objects.equals(montoDescuento, other.montoDescuento)
				&& Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoTotal, other.montoTotal)
				&& Objects.equals(montoembalaje, other.montoembalaje) && Objects.equals(montoiva, other.montoiva)
				&& Objects.equals(nombreClienteRemite, other.nombreClienteRemite)
				&& Objects.equals(nroComprobante, other.nroComprobante) && Objects.equals(peso, other.peso)
				&& Objects.equals(porcentajeDto, other.porcentajeDto)
				&& Objects.equals(porcentajeSeguro, other.porcentajeSeguro)
				&& Objects.equals(porcentajeiva, other.porcentajeiva) && Objects.equals(precioEnvio, other.precioEnvio)
				&& Objects.equals(precioFormula, other.precioFormula) && Objects.equals(precioPeso, other.precioPeso)
				&& Objects.equals(precioValor, other.precioValor) && Objects.equals(precioVol, other.precioVol)
				&& Objects.equals(preciomanual, other.preciomanual)
				&& Objects.equals(principalengrupo, other.principalengrupo)
				&& Objects.equals(referencia, other.referencia) && Objects.equals(seCobro, other.seCobro)
				&& Objects.equals(seDespacho, other.seDespacho) && Objects.equals(tipocadete, other.tipocadete)
				&& Objects.equals(valorDeclarado, other.valorDeclarado) && Objects.equals(volumen, other.volumen)
				&& Objects.equals(montoporbulto, other.montoporbulto);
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
				+ ", montoiva=" + montoiva + ", esFragil=" + esFragil + ", montoCadete=" + montoCadete + ", tipocadete="
				+ tipocadete + ", precioFormula=" + precioFormula + ", idListaFormula=" + idListaFormula
				+ ", idClienteRemite=" + idClienteRemite + ", nombreClienteRemite=" + nombreClienteRemite + ", idGrupo="
				+ idGrupo + ", principalengrupo=" + principalengrupo + ", montoembalaje=" + montoembalaje
				+ ", nroComprobante=" + nroComprobante + ", montoPorBulto=" + montoporbulto + "]";
	}


	
	

}