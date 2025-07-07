package entities;

import java.io.Serializable;
import java.util.Objects;

public class Bulto implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idbultos; 
	private String idservicio ;
	private String idservdet ;
	private String idordencarga ;
	private String idordencargadet ;
	private String idempresa ;
	private String idubicacion ;
	private String nrocomprobante;
	private String estadodespacho;
	private Double valordeclarado;
	private Double peso;
	private Double volumen;
	private Double montoseguro;
	private Double precioenvio;
	
	public Bulto() {
	}

	public Bulto(String idbultos, String idservicio, String idservdet, String idordencarga, String idordencargadet,
			String idempresa, String idubicacion, String nrocomprobante, String estadodespacho, Double valordeclarado,
				 Double peso, Double volumen, Double montoseguro, Double precioenvio) {
		this.idbultos = idbultos;
		this.idservicio = idservicio;
		this.idservdet = idservdet;
		this.idordencarga = idordencarga;
		this.idordencargadet = idordencargadet;
		this.idempresa = idempresa;
		this.idubicacion = idubicacion;
		this.nrocomprobante = nrocomprobante;
		this.estadodespacho = estadodespacho;
		this.valordeclarado = valordeclarado;
		this.peso = peso;
		this.volumen = volumen;
		this.montoseguro = montoseguro;
		this.precioenvio = precioenvio;
	}

	public Bulto(String idservicio, String idservdet, String idordencarga, String idordencargadet, String idempresa,
			String idubicacion, String nrocomprobante, String estadodespacho, Double valordeclarado, Double peso,
				 Double volumen, Double montoseguro, Double precioenvio) {
		this.idservicio = idservicio;
		this.idservdet = idservdet;
		this.idordencarga = idordencarga;
		this.idordencargadet = idordencargadet;
		this.idempresa = idempresa;
		this.idubicacion = idubicacion;
		this.nrocomprobante = nrocomprobante;
		this.estadodespacho = estadodespacho;
		this.valordeclarado = valordeclarado;
		this.peso = peso;
		this.volumen = volumen;
		this.montoseguro = montoseguro;
		this.precioenvio = precioenvio;
	}

	public Bulto(String idbultos) {
		this.idbultos = idbultos;
	}

	public String getIdbultos() {
		return idbultos;
	}

	public void setIdbultos(String idbultos) {
		this.idbultos = idbultos;
	}

	public String getIdservicio() {
		return idservicio;
	}

	public void setIdservicio(String idservicio) {
		this.idservicio = idservicio;
	}

	public String getIdservdet() {
		return idservdet;
	}

	public void setIdservdet(String idservdet) {
		this.idservdet = idservdet;
	}

	public String getIdordencarga() {
		return idordencarga;
	}

	public void setIdordencarga(String idordencarga) {
		this.idordencarga = idordencarga;
	}

	public String getIdordencargadet() {
		return idordencargadet;
	}

	public void setIdordencargadet(String idordencargadet) {
		this.idordencargadet = idordencargadet;
	}

	public String getIdempresa() {
		return idempresa;
	}

	public void setIdempresa(String idempresa) {
		this.idempresa = idempresa;
	}

	public String getIdubicacion() {
		return idubicacion;
	}

	public void setIdubicacion(String idubicacion) {
		this.idubicacion = idubicacion;
	}

	public String getNrocomprobante() {
		return nrocomprobante;
	}

	public void setNrocomprobante(String nrocomprobante) {
		this.nrocomprobante = nrocomprobante;
	}

	public String getEstadodespacho() {
		return estadodespacho;
	}

	public void setEstadodespacho(String estadodespacho) {
		this.estadodespacho = estadodespacho;
	}

	public Double getValordeclarado() {
		return valordeclarado;

	}

	public void setValordeclarado(Double valordeclarado) {
		this.valordeclarado = valordeclarado;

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

	public Double getMontoseguro() {
		return montoseguro;
	}

	public void setMontoseguro(Double montoseguro) {
		this.montoseguro = montoseguro;
	}

	public Double getPrecioenvio() {return precioenvio;	}

	public void setPrecioenvio(Double precioenvio) {this.precioenvio = precioenvio;	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		Bulto bulto = (Bulto) o;
		return idbultos.equals(bulto.idbultos) && idservicio.equals(bulto.idservicio) && idservdet.equals(bulto.idservdet)
				&& Objects.equals(idordencarga, bulto.idordencarga) && Objects.equals(idordencargadet, bulto.idordencargadet)
				&& idempresa.equals(bulto.idempresa) && idubicacion.equals(bulto.idubicacion)
				&& Objects.equals(nrocomprobante, bulto.nrocomprobante) && Objects.equals(estadodespacho, bulto.estadodespacho)
				&& Objects.equals(valordeclarado, bulto.valordeclarado) && Objects.equals(peso, bulto.peso)
				&& Objects.equals(volumen, bulto.volumen) && Objects.equals(montoseguro, bulto.montoseguro)
				&& Objects.equals(precioenvio, bulto.precioenvio);
	}

	@Override
	public int hashCode() {
		int result = idbultos.hashCode();
		result = 31 * result + idservicio.hashCode();
		result = 31 * result + idservdet.hashCode();
		result = 31 * result + Objects.hashCode(idordencarga);
		result = 31 * result + Objects.hashCode(idordencargadet);
		result = 31 * result + idempresa.hashCode();
		result = 31 * result + idubicacion.hashCode();
		result = 31 * result + Objects.hashCode(nrocomprobante);
		result = 31 * result + Objects.hashCode(estadodespacho);
		result = 31 * result + Objects.hashCode(valordeclarado);
		result = 31 * result + Objects.hashCode(peso);
		result = 31 * result + Objects.hashCode(volumen);
		result = 31 * result + Objects.hashCode(montoseguro);
		result = 31 * result + Objects.hashCode(precioenvio);
		return result;
	}

	@Override
	public String toString() {
		return "Bulto{" +
				"idbultos='" + idbultos + '\'' +
				", idservicio='" + idservicio + '\'' +
				", idservdet='" + idservdet + '\'' +
				", idordencarga='" + idordencarga + '\'' +
				", idordencargadet='" + idordencargadet + '\'' +
				", idempresa='" + idempresa + '\'' +
				", idubicacion='" + idubicacion + '\'' +
				", nrocomprobante='" + nrocomprobante + '\'' +
				", estadodespacho='" + estadodespacho + '\'' +
				", valordeclarado=" + valordeclarado +
				", peso=" + peso +
				", volumen=" + volumen +
				", montoseguro=" + montoseguro +
				", precioenvio=" + precioenvio +
				'}';
	}
}
