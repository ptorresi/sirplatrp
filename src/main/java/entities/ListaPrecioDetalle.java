package entities;

import java.io.Serializable;
import java.util.Objects;

public class ListaPrecioDetalle implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private String idListaPrecioDet;
	private String idListaPrecio;
	private String limitemin;
	private String limitemax;
	private String tipomagnitud;
	private String precio;
	private Boolean esfragil;
	
	
    public ListaPrecioDetalle() {
		
	}
	public ListaPrecioDetalle(String idListaPrecioDet, String idListaPrecio, String limitemin, String limitemax,
			String tipomagnitud, String precio, Boolean esfragil) {
		this.idListaPrecioDet = idListaPrecioDet;
		this.idListaPrecio = idListaPrecio;
		this.limitemin = limitemin;
		this.limitemax = limitemax;
		this.tipomagnitud = tipomagnitud;
		this.precio = precio;
		this.esfragil = esfragil;
	}
	public ListaPrecioDetalle( Boolean esfragil) {
		
		this.esfragil = esfragil;
	}
	public String getIdListaPrecioDet() {
		return idListaPrecioDet;
	}
	public void setIdListaPrecioDet(String idListaPrecioDet) {
		this.idListaPrecioDet = idListaPrecioDet;
	}
	public String getIdListaPrecio() {
		return idListaPrecio;
	}
	public void setIdListaPrecio(String idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}
	public String getLimitemin() {
		return limitemin;
	}
	public void setLimitemin(String limitemin) {
		this.limitemin = limitemin;
	}
	public String getLimitemax() {
		return limitemax;
	}
	public void setLimitemax(String limitemax) {
		this.limitemax = limitemax;
	}
	public String getTipomagnitud() {
		return tipomagnitud;
	}
	public void setTipomagnitud(String tipomagnitud) {
		this.tipomagnitud = tipomagnitud;
	}
	public String getPrecio() {
		return precio;
	}
	public void setPrecio(String precio) {
		this.precio = precio;
	}
	public boolean isEsfragil() {
		return esfragil;
	}
	public void setEsfragil(boolean esfragil) {
		this.esfragil = esfragil;
	}


	@Override
	public String toString() {
		return "ListaPrecioDetalle [idListaPrecioDet=" + idListaPrecioDet + ", idListaPrecio=" + idListaPrecio
				+ ", limitemin=" + limitemin + ", limitemax=" + limitemax + ", tipomagnitud=" + tipomagnitud
				+ ", precio=" + precio + ", esfragil=" + esfragil + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(esfragil, idListaPrecio, idListaPrecioDet, limitemax, limitemin, precio, tipomagnitud);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ListaPrecioDetalle other = (ListaPrecioDetalle) obj;
		return esfragil == other.esfragil && Objects.equals(idListaPrecio, other.idListaPrecio)
				&& Objects.equals(idListaPrecioDet, other.idListaPrecioDet)
				&& Objects.equals(limitemax, other.limitemax) && Objects.equals(limitemin, other.limitemin)
				&& Objects.equals(precio, other.precio) && Objects.equals(tipomagnitud, other.tipomagnitud);
	}
	



}

