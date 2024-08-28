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
	
	public Bulto() {
	}

	public Bulto(String idbultos, String idservicio, String idservdet, String idordencarga, String idordencargadet,
			String idempresa, String idubicacion, String nrocomprobante, String estadodespacho) {
		this.idbultos = idbultos;
		this.idservicio = idservicio;
		this.idservdet = idservdet;
		this.idordencarga = idordencarga;
		this.idordencargadet = idordencargadet;
		this.idempresa = idempresa;
		this.idubicacion = idubicacion;
		this.nrocomprobante = nrocomprobante;
		this.estadodespacho = estadodespacho;
	}

	public Bulto(String idservicio, String idservdet, String idordencarga, String idordencargadet, String idempresa,
			String idubicacion, String nrocomprobante, String estadodespacho) {
		this.idservicio = idservicio;
		this.idservdet = idservdet;
		this.idordencarga = idordencarga;
		this.idordencargadet = idordencargadet;
		this.idempresa = idempresa;
		this.idubicacion = idubicacion;
		this.nrocomprobante = nrocomprobante;
		this.estadodespacho = estadodespacho;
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

	@Override
	public int hashCode() {
		return Objects.hash(estadodespacho, idbultos, idempresa, idordencarga, idordencargadet, idservdet, idservicio,
				idubicacion, nrocomprobante);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Bulto other = (Bulto) obj;
		return Objects.equals(estadodespacho, other.estadodespacho) && Objects.equals(idbultos, other.idbultos)
				&& Objects.equals(idempresa, other.idempresa) && Objects.equals(idordencarga, other.idordencarga)
				&& Objects.equals(idordencargadet, other.idordencargadet) && Objects.equals(idservdet, other.idservdet)
				&& Objects.equals(idservicio, other.idservicio) && Objects.equals(idubicacion, other.idubicacion)
				&& Objects.equals(nrocomprobante, other.nrocomprobante);
	}

	@Override
	public String toString() {
		return "Bulto [idbultos=" + idbultos + ", idservicio=" + idservicio + ", idservdet=" + idservdet
				+ ", idordencarga=" + idordencarga + ", idordencargadet=" + idordencargadet + ", idempresa=" + idempresa
				+ ", idubicacion=" + idubicacion + ", nrocomprobante=" + nrocomprobante + ", estadodespacho="
				+ estadodespacho + "]";
	}
	
	
	

}
