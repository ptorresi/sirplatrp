package entities;

import java.io.Serializable;
import java.util.Objects;

public class ListaPrecioDetalle implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private String idListaPrecioDet;
	private String idListaPrecio;
	private Double limitemin;
	private Double limitemax;
	private String tipomagnitud;
	private Double precio;
	private Boolean esfragil;
	private Double impuesto1;
	private Double impuesto2;
	private Double precioTotal;
	private String formula;
	
	public ListaPrecioDetalle() {
		
	}

	public ListaPrecioDetalle(String idListaPrecioDet, String idListaPrecio, Double limitemin, Double limitemax,
			String tipomagnitud, Double precio, Boolean esfragil, Double impuesto1, Double impuesto2,
			Double precioTotal, String formula) {
		this.idListaPrecioDet = idListaPrecioDet;
		this.idListaPrecio = idListaPrecio;
		this.limitemin = limitemin;
		this.limitemax = limitemax;
		this.tipomagnitud = tipomagnitud;
		this.precio = precio;
		this.esfragil = esfragil;
		this.impuesto1 = impuesto1;
		this.impuesto2 = impuesto2;
		this.precioTotal = precioTotal;
		this.formula=formula;
	}

	public ListaPrecioDetalle(String idListaPrecio, Double limitemin, Double limitemax, String tipomagnitud,
			Double precio, Boolean esfragil, Double impuesto1, Double impuesto2, Double precioTotal, String formula) {
		this.idListaPrecio = idListaPrecio;
		this.limitemin = limitemin;
		this.limitemax = limitemax;
		this.tipomagnitud = tipomagnitud;
		this.precio = precio;
		this.esfragil = esfragil;
		this.impuesto1 = impuesto1;
		this.impuesto2 = impuesto2;
		this.precioTotal = precioTotal;
		this.formula = formula;
	}

	public ListaPrecioDetalle(String idListaPrecioDet) {
		this.idListaPrecioDet = idListaPrecioDet;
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

	public Double getLimitemin() {
		return limitemin;
	}

	public void setLimitemin(Double limitemin) {
		this.limitemin = limitemin;
	}

	public Double getLimitemax() {
		return limitemax;
	}

	public void setLimitemax(Double limitemax) {
		this.limitemax = limitemax;
	}

	public String getTipomagnitud() {
		return tipomagnitud;
	}

	public void setTipomagnitud(String tipomagnitud) {
		this.tipomagnitud = tipomagnitud;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Boolean getEsfragil() {
		return esfragil;
	}

	public void setEsfragil(Boolean esfragil) {
		this.esfragil = esfragil;
	}

	public Double getImpuesto1() {
		return impuesto1;
	}

	public void setImpuesto1(Double impuesto1) {
		this.impuesto1 = impuesto1;
	}

	public Double getImpuesto2() {
		return impuesto2;
	}

	public void setImpuesto2(Double impuesto2) {
		this.impuesto2 = impuesto2;
	}

	public Double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}

	public String getFormula() {
		return formula;
	}

	public void setFormula(String formula) {
		this.formula = formula;
	}

	@Override
	public int hashCode() {
		return Objects.hash(esfragil, formula, idListaPrecio, idListaPrecioDet, impuesto1, impuesto2, limitemax,
				limitemin, precio, precioTotal, tipomagnitud);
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
		return Objects.equals(esfragil, other.esfragil) && Objects.equals(formula, other.formula)
				&& Objects.equals(idListaPrecio, other.idListaPrecio)
				&& Objects.equals(idListaPrecioDet, other.idListaPrecioDet)
				&& Objects.equals(impuesto1, other.impuesto1) && Objects.equals(impuesto2, other.impuesto2)
				&& Objects.equals(limitemax, other.limitemax) && Objects.equals(limitemin, other.limitemin)
				&& Objects.equals(precio, other.precio) && Objects.equals(precioTotal, other.precioTotal)
				&& Objects.equals(tipomagnitud, other.tipomagnitud);
	}

	@Override
	public String toString() {
		return "ListaPrecioDetalle [idListaPrecioDet=" + idListaPrecioDet + ", idListaPrecio=" + idListaPrecio
				+ ", limitemin=" + limitemin + ", limitemax=" + limitemax + ", tipomagnitud=" + tipomagnitud
				+ ", precio=" + precio + ", esfragil=" + esfragil + ", impuesto1=" + impuesto1 + ", impuesto2="
				+ impuesto2 + ", precioTotal=" + precioTotal + ", formula=" + formula + "]";
	}

	
	
	
	
	
    

}

