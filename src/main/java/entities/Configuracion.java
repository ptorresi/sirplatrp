package entities;

import java.io.Serializable;
import java.util.Objects;

public class Configuracion implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idConfiguracion;
    private String nombreConfiguracion;
    private String valorConfigurable;
    private String descripcion;
    private Double codigoConfiguracion;
    private String idEmpresa;
    private String idUbicacion;

    public Configuracion() {
    }

	public Configuracion(String idConfiguracion, String nombreConfiguracion, String valorConfigurable,
			String descripcion, Double codigoConfiguracion, String idEmpresa, String idUbicacion) {
		this.idConfiguracion = idConfiguracion;
		this.nombreConfiguracion = nombreConfiguracion;
		this.valorConfigurable = valorConfigurable;
		this.descripcion = descripcion;
		this.codigoConfiguracion = codigoConfiguracion;
		this.idEmpresa = idEmpresa;
		this.idUbicacion = idUbicacion;
	}

	public Configuracion(String nombreConfiguracion, String idEmpresa, String idUbicacion) {
		this.nombreConfiguracion = nombreConfiguracion;
		this.idEmpresa = idEmpresa;
		this.idUbicacion = idUbicacion;
	}

	public String getIdConfiguracion() {
		return idConfiguracion;
	}

	public void setIdConfiguracion(String idConfiguracion) {
		this.idConfiguracion = idConfiguracion;
	}

	public String getNombreConfiguracion() {
		return nombreConfiguracion;
	}

	public void setNombreConfiguracion(String nombreConfiguracion) {
		this.nombreConfiguracion = nombreConfiguracion;
	}

	public String getValorConfigurable() {
		return valorConfigurable;
	}

	public void setValorConfigurable(String valorConfigurable) {
		this.valorConfigurable = valorConfigurable;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Double getCodigoConfiguracion() {
		return codigoConfiguracion;
	}

	public void setCodigoConfiguracion(Double codigoConfiguracion) {
		this.codigoConfiguracion = codigoConfiguracion;
	}

	public String getIdEmpresa() {
		return idEmpresa;
	}

	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}

	public String getIdUbicacion() {
		return idUbicacion;
	}

	public void setIdUbicacion(String idUbicacion) {
		this.idUbicacion = idUbicacion;
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigoConfiguracion, descripcion, idConfiguracion, idEmpresa, idUbicacion,
				nombreConfiguracion, valorConfigurable);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Configuracion other = (Configuracion) obj;
		return Objects.equals(codigoConfiguracion, other.codigoConfiguracion)
				&& Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(idConfiguracion, other.idConfiguracion) && Objects.equals(idEmpresa, other.idEmpresa)
				&& Objects.equals(idUbicacion, other.idUbicacion)
				&& Objects.equals(nombreConfiguracion, other.nombreConfiguracion)
				&& Objects.equals(valorConfigurable, other.valorConfigurable);
	}

	@Override
	public String toString() {
		return "Configuracion [idConfiguracion=" + idConfiguracion + ", nombreConfiguracion=" + nombreConfiguracion
				+ ", valorConfigurable=" + valorConfigurable + ", descripcion=" + descripcion + ", codigoConfiguracion="
				+ codigoConfiguracion + ", idEmpresa=" + idEmpresa + ", idUbicacion=" + idUbicacion + "]";
	}
	
	

   
}

