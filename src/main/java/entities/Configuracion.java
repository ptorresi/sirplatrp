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
	private String letraTalonario;
	private String numeroSucursalTalonario;
    
    
    

    public Configuracion() {
    }


	public Configuracion(String idConfiguracion, String nombreConfiguracion, String valorConfigurable,
			String descripcion, Integer codigoConfiguracion, String idEmpresa, String idUbicacion, String codUbicacion,
			Double inicioTalonario, Double finTalonario, Integer cantCopiasImpre, Date fechaVtoTalonario, Integer habilitado,
						 String letraTalonario, String numeroSucursalTalonario) {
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
		this.letraTalonario = letraTalonario;
		this.numeroSucursalTalonario = numeroSucursalTalonario;
	}


	public Configuracion(String nombreConfiguracion, String valorConfigurable, String descripcion,
			Integer codigoConfiguracion, String idEmpresa, String idUbicacion, String codUbicacion,
			Double inicioTalonario, Double finTalonario, Integer cantCopiasImpre, Date fechaVtoTalonario, Integer habilitado,
						 String letraTalonario, String numeroSucursalTalonario) {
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
		this.letraTalonario = letraTalonario;
		this.numeroSucursalTalonario = numeroSucursalTalonario;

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

	public String getLetraTalonario() {
		return letraTalonario;
	}

	public void setLetraTalonario(String letraTalonario) {
		this.letraTalonario = letraTalonario;
	}

	public String getNumeroSucursalTalonario() {
		return numeroSucursalTalonario;
	}

	public void setNumeroSucursalTalonario(String numeroSucursalTalonario) {
		this.numeroSucursalTalonario = numeroSucursalTalonario;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		Configuracion that = (Configuracion) o;
		return idConfiguracion.equals(that.idConfiguracion) && nombreConfiguracion.equals(that.nombreConfiguracion) && Objects.equals(valorConfigurable, that.valorConfigurable) && Objects.equals(descripcion, that.descripcion) && Objects.equals(codigoConfiguracion, that.codigoConfiguracion) && idEmpresa.equals(that.idEmpresa) && idUbicacion.equals(that.idUbicacion) && Objects.equals(codUbicacion, that.codUbicacion) && Objects.equals(inicioTalonario, that.inicioTalonario) && Objects.equals(finTalonario, that.finTalonario) && Objects.equals(cantCopiasImpre, that.cantCopiasImpre) && Objects.equals(fechaVtoTalonario, that.fechaVtoTalonario) && Objects.equals(habilitado, that.habilitado) && letraTalonario.equals(that.letraTalonario) && numeroSucursalTalonario.equals(that.numeroSucursalTalonario);
	}

	@Override
	public int hashCode() {
		int result = idConfiguracion.hashCode();
		result = 31 * result + nombreConfiguracion.hashCode();
		result = 31 * result + Objects.hashCode(valorConfigurable);
		result = 31 * result + Objects.hashCode(descripcion);
		result = 31 * result + Objects.hashCode(codigoConfiguracion);
		result = 31 * result + idEmpresa.hashCode();
		result = 31 * result + idUbicacion.hashCode();
		result = 31 * result + Objects.hashCode(codUbicacion);
		result = 31 * result + Objects.hashCode(inicioTalonario);
		result = 31 * result + Objects.hashCode(finTalonario);
		result = 31 * result + Objects.hashCode(cantCopiasImpre);
		result = 31 * result + Objects.hashCode(fechaVtoTalonario);
		result = 31 * result + Objects.hashCode(habilitado);
		result = 31 * result + letraTalonario.hashCode();
		result = 31 * result + numeroSucursalTalonario.hashCode();
		return result;
	}

	@Override
	public String toString() {
		return "Configuracion{" +
				"idConfiguracion='" + idConfiguracion + '\'' +
				", nombreConfiguracion='" + nombreConfiguracion + '\'' +
				", valorConfigurable='" + valorConfigurable + '\'' +
				", descripcion='" + descripcion + '\'' +
				", codigoConfiguracion=" + codigoConfiguracion +
				", idEmpresa='" + idEmpresa + '\'' +
				", idUbicacion='" + idUbicacion + '\'' +
				", codUbicacion='" + codUbicacion + '\'' +
				", inicioTalonario=" + inicioTalonario +
				", finTalonario=" + finTalonario +
				", cantCopiasImpre=" + cantCopiasImpre +
				", fechaVtoTalonario=" + fechaVtoTalonario +
				", habilitado=" + habilitado +
				", letraTalonario='" + letraTalonario + '\'' +
				", numeroSucursalTalonario='" + numeroSucursalTalonario + '\'' +
				'}';
	}
}

