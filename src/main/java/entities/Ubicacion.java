package entities;

import java.io.Serializable;
import java.util.Objects;

public class Ubicacion implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idUbicacion;
	private String codUbicacion;
	private Empresa empresa;
	private String nombreUbicacion;


	
	public Ubicacion(String idUbicacion, String codUbicacion, Empresa empresa, String nombreUbicacion) {
		this.idUbicacion = idUbicacion;
		this.codUbicacion = codUbicacion;
		this.empresa = empresa;
		this.nombreUbicacion = nombreUbicacion;
	}

	public Ubicacion(String codUbicacion, Empresa empresa, String nombreUbicacion) {
		this.codUbicacion = codUbicacion;
		this.empresa = empresa;
		this.nombreUbicacion = nombreUbicacion;
	}

	
	public Ubicacion(String idUbicacion) {
		this.idUbicacion = idUbicacion;
	}

	public Ubicacion() {
		
	}

	public String getIdUbicacion() {
		return idUbicacion;
	}

	public void setIdUbicacion(String idUbicacion) {
		this.idUbicacion = idUbicacion;
	}

	public String getCodUbicacion() {
		return codUbicacion;
	}

	public void setCodUbicacion(String codUbicacion) {
		this.codUbicacion = codUbicacion;
	}

	public Empresa getEmpresa() {
		return empresa;
	}

	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}

	public String getNombreUbicacion() {
		return nombreUbicacion;
	}

	public void setNombreUbicacion(String nombreUbicacion) {
		this.nombreUbicacion = nombreUbicacion;
	}

	@Override
	public int hashCode() {
		return Objects.hash(codUbicacion, empresa, idUbicacion, nombreUbicacion);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ubicacion other = (Ubicacion) obj;
		return Objects.equals(codUbicacion, other.codUbicacion) && Objects.equals(empresa, other.empresa)
				&& Objects.equals(idUbicacion, other.idUbicacion)
				&& Objects.equals(nombreUbicacion, other.nombreUbicacion);
	}

	@Override
	public String toString() {
		return "Ubicacion [idUbicacion=" + idUbicacion + ", codUbicacion=" + codUbicacion + ", empresa=" + empresa
				+ ", nombreUbicacion=" + nombreUbicacion + "]";
	}

	
	
}
