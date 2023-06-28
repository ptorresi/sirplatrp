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
    private Integer codigoConfiguracion;
    private String idEmpresa;
    private String idUbicacion;
    private String codUbicacion;
    

    public Configuracion() {
    }


	public Configuracion(String idConfiguracion, String nombreConfiguracion, String valorConfigurable,
			String descripcion, Integer codigoConfiguracion, String idEmpresa, String idUbicacion, String codUbicacion) {
		this.idConfiguracion = idConfiguracion;
		this.nombreConfiguracion = nombreConfiguracion;
		this.valorConfigurable = valorConfigurable;
		this.descripcion = descripcion;
		this.codigoConfiguracion = codigoConfiguracion;
		this.idEmpresa = idEmpresa;
		this.idUbicacion = idUbicacion;
		this.codUbicacion = codUbicacion;
	}


	public Configuracion(String nombreConfiguracion, String valorConfigurable, String descripcion,
			Integer codigoConfiguracion, String idEmpresa, String idUbicacion, String codUbicacion) {
		this.nombreConfiguracion = nombreConfiguracion;
		this.valorConfigurable = valorConfigurable;
		this.descripcion = descripcion;
		this.codigoConfiguracion = codigoConfiguracion;
		this.idEmpresa = idEmpresa;
		this.idUbicacion = idUbicacion;
		this.codUbicacion = codUbicacion;
	}


	public Configuracion(String idConfiguracion) {
		this.idConfiguracion = idConfiguracion;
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


	public Integer getCodigoConfiguracion() {
		return codigoConfiguracion;
	}


	public void setCodigoConfiguracion(Integer codigoConfiguracion) {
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


	public String getCodUbicacion() {
		return codUbicacion;
	}


	public void setCodUbicacion(String codUbicacion) {
		this.codUbicacion = codUbicacion;
	}


	@Override
	public int hashCode() {
		return Objects.hash(codUbicacion, codigoConfiguracion, descripcion, idConfiguracion, idEmpresa, idUbicacion,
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
		return Objects.equals(codUbicacion, other.codUbicacion)
				&& Objects.equals(codigoConfiguracion, other.codigoConfiguracion)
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
				+ codigoConfiguracion + ", idEmpresa=" + idEmpresa + ", idUbicacion=" + idUbicacion + ", codUbicacion="
				+ codUbicacion + "]";
	}

	

   
}

