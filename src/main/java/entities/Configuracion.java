package entities;

import java.io.Serializable;
import java.sql.Date;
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
    private Double inicioTalonario;
    private Double finTalonario;
    private Integer cantCopiasImpre;
    private Date fechaVtoTalonario;
    private Integer habilitado;
    
    
    

    public Configuracion() {
    }


	public Configuracion(String idConfiguracion, String nombreConfiguracion, String valorConfigurable,
			String descripcion, Integer codigoConfiguracion, String idEmpresa, String idUbicacion, String codUbicacion,
			Double inicioTalonario, Double finTalonario, Integer cantCopiasImpre, Date fechaVtoTalonario, Integer habilitado) {
		this.idConfiguracion = idConfiguracion;
		this.nombreConfiguracion = nombreConfiguracion;
		this.valorConfigurable = valorConfigurable;
		this.descripcion = descripcion;
		this.codigoConfiguracion = codigoConfiguracion;
		this.idEmpresa = idEmpresa;
		this.idUbicacion = idUbicacion;
		this.codUbicacion = codUbicacion;
		this.inicioTalonario = inicioTalonario;
		this.finTalonario = finTalonario;
		this.cantCopiasImpre = cantCopiasImpre;
		this.fechaVtoTalonario = fechaVtoTalonario;
		this.habilitado = habilitado;
	}


	public Configuracion(String nombreConfiguracion, String valorConfigurable, String descripcion,
			Integer codigoConfiguracion, String idEmpresa, String idUbicacion, String codUbicacion,
			Double inicioTalonario, Double finTalonario, Integer cantCopiasImpre, Date fechaVtoTalonario, Integer habilitado) {
		this.nombreConfiguracion = nombreConfiguracion;
		this.valorConfigurable = valorConfigurable;
		this.descripcion = descripcion;
		this.codigoConfiguracion = codigoConfiguracion;
		this.idEmpresa = idEmpresa;
		this.idUbicacion = idUbicacion;
		this.codUbicacion = codUbicacion;
		this.inicioTalonario = inicioTalonario;
		this.finTalonario = finTalonario;
		this.cantCopiasImpre = cantCopiasImpre;
		this.fechaVtoTalonario = fechaVtoTalonario;
		this.habilitado = habilitado;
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
	
	
	public Double getInicioTalonario() {
		return inicioTalonario;
	}


	public void setInicioTalonario(Double inicioTalonario) {
		this.inicioTalonario = inicioTalonario;
	}


	public Double getFinTalonario() {
		return finTalonario;
	}


	public void setFinTalonario(Double finTalonario) {
		this.finTalonario = finTalonario;
	}


	public Integer getCantCopiasImpre() {
		return cantCopiasImpre;
	}


	public void setCantCopiasImpre(Integer cantCopiasImpre) {
		this.cantCopiasImpre = cantCopiasImpre;
	}


	public Date getFechaVtoTalonario() {
		return fechaVtoTalonario;
	}


	public void setFechaVtoTalonario(Date fechaVtoTalonario) {
		this.fechaVtoTalonario = fechaVtoTalonario;
	}


	public Integer getHabilitado() {
		return habilitado;
	}


	public void setHabilitado(Integer habilitado) {
		this.habilitado = habilitado;
	}


	@Override
	public int hashCode() {
		return Objects.hash(cantCopiasImpre, codUbicacion, codigoConfiguracion, descripcion, fechaVtoTalonario,
				finTalonario, habilitado, idConfiguracion, idEmpresa, idUbicacion, inicioTalonario, nombreConfiguracion,
				valorConfigurable);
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
		return Objects.equals(cantCopiasImpre, other.cantCopiasImpre)
				&& Objects.equals(codUbicacion, other.codUbicacion)
				&& Objects.equals(codigoConfiguracion, other.codigoConfiguracion)
				&& Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(fechaVtoTalonario, other.fechaVtoTalonario)
				&& Objects.equals(finTalonario, other.finTalonario) && Objects.equals(habilitado, other.habilitado)
				&& Objects.equals(idConfiguracion, other.idConfiguracion) && Objects.equals(idEmpresa, other.idEmpresa)
				&& Objects.equals(idUbicacion, other.idUbicacion)
				&& Objects.equals(inicioTalonario, other.inicioTalonario)
				&& Objects.equals(nombreConfiguracion, other.nombreConfiguracion)
				&& Objects.equals(valorConfigurable, other.valorConfigurable);
	}


	@Override
	public String toString() {
		return "Configuracion [idConfiguracion=" + idConfiguracion + ", nombreConfiguracion=" + nombreConfiguracion
				+ ", valorConfigurable=" + valorConfigurable + ", descripcion=" + descripcion + ", codigoConfiguracion="
				+ codigoConfiguracion + ", idEmpresa=" + idEmpresa + ", idUbicacion=" + idUbicacion + ", codUbicacion="
				+ codUbicacion + ", inicioTalonario=" + inicioTalonario + ", finTalonario=" + finTalonario
				+ ", cantCopiasImpre=" + cantCopiasImpre + ", fechaVtoTalonario=" + fechaVtoTalonario + ", habilitado="
				+ habilitado + "]";
	}


	
	

   
}

