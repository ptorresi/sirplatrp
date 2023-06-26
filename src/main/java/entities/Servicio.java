package entities;
import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class Servicio implements Serializable  {
	private static final long serialVersionUID = 1L;
	
	private String idServicio;
	private Cliente origen;
	private Cliente destino;
	private Boolean seFracciona;
	private	String estadoDespacho;
	private String estadoCobro;
	private String nota;
	private String nroservicio;
	private Usuario user;
	private Empresa empresa;
	private Double alicDescuento;
	private Double montoDescuento;
	private Double alicSeguro;
	private Double montoSeguro;
	private Double alicIva;
	private Double montoIva;
	private Double montoServicio;
	private Integer cantidadBultos;
	private Double montoTotal;
	
   public Servicio() {
		
	}


	public Servicio(String idServicio) {
		
		this.idServicio = idServicio;
	}


	public Servicio(String idServicio, Cliente origen, Cliente destino, Boolean seFracciona, String estadoDespacho,
			String estadoCobro, String nota, String nroservicio, Usuario user, Empresa empresa, Double alicDescuento,
			Double montoDescuento, Double alicSeguro, Double montoSeguro, Double alicIva, Double montoIva,
			Double montoServicio, Integer cantidadBultos, Double montoTotal) {
		this.idServicio = idServicio;
		this.origen = origen;
		this.destino = destino;
		this.seFracciona = seFracciona;
		this.estadoDespacho = estadoDespacho;
		this.estadoCobro = estadoCobro;
		this.nota = nota;
		this.nroservicio = nroservicio;
		this.user = user;
		this.empresa = empresa;
		this.alicDescuento = alicDescuento;
		this.montoDescuento = montoDescuento;
		this.alicSeguro = alicSeguro;
		this.montoSeguro = montoSeguro;
		this.alicIva = alicIva;
		this.montoIva = montoIva;
		this.montoServicio = montoServicio;
		this.cantidadBultos = cantidadBultos;
		this.montoTotal = montoTotal;
	}


	public Servicio(Cliente origen, Cliente destino, Boolean seFracciona, String estadoDespacho, String estadoCobro,
			String nota, String nroservicio, Usuario user, Empresa empresa, Double alicDescuento, Double montoDescuento,
			Double alicSeguro, Double montoSeguro, Double alicIva, Double montoIva, Double montoServicio,
			Integer cantidadBultos, Double montoTotal) {
		this.origen = origen;
		this.destino = destino;
		this.seFracciona = seFracciona;
		this.estadoDespacho = estadoDespacho;
		this.estadoCobro = estadoCobro;
		this.nota = nota;
		this.nroservicio = nroservicio;
		this.user = user;
		this.empresa = empresa;
		this.alicDescuento = alicDescuento;
		this.montoDescuento = montoDescuento;
		this.alicSeguro = alicSeguro;
		this.montoSeguro = montoSeguro;
		this.alicIva = alicIva;
		this.montoIva = montoIva;
		this.montoServicio = montoServicio;
		this.cantidadBultos = cantidadBultos;
		this.montoTotal = montoTotal;
	}


	/**
	 * @return the idServicio
	 */
	public String getIdServicio() {
		return idServicio;
	}


	/**
	 * @param idServicio the idServicio to set
	 */
	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}


	/**
	 * @return the origen
	 */
	public Cliente getOrigen() {
		return origen;
	}


	/**
	 * @param origen the origen to set
	 */
	public void setOrigen(Cliente origen) {
		this.origen = origen;
	}


	/**
	 * @return the destino
	 */
	public Cliente getDestino() {
		return destino;
	}


	/**
	 * @param destino the destino to set
	 */
	public void setDestino(Cliente destino) {
		this.destino = destino;
	}


	/**
	 * @return the seFracciona
	 */
	public Boolean getSeFracciona() {
		return seFracciona;
	}


	/**
	 * @param seFracciona the seFracciona to set
	 */
	public void setSeFracciona(Boolean seFracciona) {
		this.seFracciona = seFracciona;
	}


	/**
	 * @return the estadoDespacho
	 */
	public String getEstadoDespacho() {
		return estadoDespacho;
	}


	/**
	 * @param estadoDespacho the estadoDespacho to set
	 */
	public void setEstadoDespacho(String estadoDespacho) {
		this.estadoDespacho = estadoDespacho;
	}


	/**
	 * @return the estadoCobro
	 */
	public String getEstadoCobro() {
		return estadoCobro;
	}


	/**
	 * @param estadoCobro the estadoCobro to set
	 */
	public void setEstadoCobro(String estadoCobro) {
		this.estadoCobro = estadoCobro;
	}


	/**
	 * @return the nota
	 */
	public String getNota() {
		return nota;
	}


	/**
	 * @param nota the nota to set
	 */
	public void setNota(String nota) {
		this.nota = nota;
	}


	/**
	 * @return the nroservicio
	 */
	public String getNroservicio() {
		return nroservicio;
	}


	/**
	 * @param nroservicio the nroservicio to set
	 */
	public void setNroservicio(String nroservicio) {
		this.nroservicio = nroservicio;
	}


	/**
	 * @return the user
	 */
	public Usuario getUser() {
		return user;
	}


	/**
	 * @param user the user to set
	 */
	public void setUser(Usuario user) {
		this.user = user;
	}


	/**
	 * @return the empresa
	 */
	public Empresa getEmpresa() {
		return empresa;
	}


	/**
	 * @param empresa the empresa to set
	 */
	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}


	/**
	 * @return the alicDescuento
	 */
	public Double getAlicDescuento() {
		return alicDescuento;
	}


	/**
	 * @param alicDescuento the alicDescuento to set
	 */
	public void setAlicDescuento(Double alicDescuento) {
		this.alicDescuento = alicDescuento;
	}


	/**
	 * @return the montoDescuento
	 */
	public Double getMontoDescuento() {
		return montoDescuento;
	}


	/**
	 * @param montoDescuento the montoDescuento to set
	 */
	public void setMontoDescuento(Double montoDescuento) {
		this.montoDescuento = montoDescuento;
	}


	/**
	 * @return the alicSeguro
	 */
	public Double getAlicSeguro() {
		return alicSeguro;
	}


	/**
	 * @param alicSeguro the alicSeguro to set
	 */
	public void setAlicSeguro(Double alicSeguro) {
		this.alicSeguro = alicSeguro;
	}


	/**
	 * @return the montoSeguro
	 */
	public Double getMontoSeguro() {
		return montoSeguro;
	}


	/**
	 * @param montoSeguro the montoSeguro to set
	 */
	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}


	/**
	 * @return the alicIva
	 */
	public Double getAlicIva() {
		return alicIva;
	}


	/**
	 * @param alicIva the alicIva to set
	 */
	public void setAlicIva(Double alicIva) {
		this.alicIva = alicIva;
	}


	/**
	 * @return the montoIva
	 */
	public Double getMontoIva() {
		return montoIva;
	}


	/**
	 * @param montoIva the montoIva to set
	 */
	public void setMontoIva(Double montoIva) {
		this.montoIva = montoIva;
	}


	/**
	 * @return the montoServicio
	 */
	public Double getMontoServicio() {
		return montoServicio;
	}


	/**
	 * @param montoServicio the montoServicio to set
	 */
	public void setMontoServicio(Double montoServicio) {
		this.montoServicio = montoServicio;
	}


	/**
	 * @return the cantidadBultos
	 */
	public Integer getCantidadBultos() {
		return cantidadBultos;
	}


	/**
	 * @param cantidadBultos the cantidadBultos to set
	 */
	public void setCantidadBultos(Integer cantidadBultos) {
		this.cantidadBultos = cantidadBultos;
	}


	/**
	 * @return the montoTotal
	 */
	public Double getMontoTotal() {
		return montoTotal;
	}


	/**
	 * @param montoTotal the montoTotal to set
	 */
	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}


	@Override
	public int hashCode() {
		return Objects.hash(alicDescuento, alicIva, alicSeguro, cantidadBultos, destino, empresa, estadoCobro,
				estadoDespacho, idServicio, montoDescuento, montoIva, montoSeguro, montoServicio, montoTotal, nota,
				nroservicio, origen, seFracciona, user);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Servicio)) {
			return false;
		}
		Servicio other = (Servicio) obj;
		return Objects.equals(alicDescuento, other.alicDescuento) && Objects.equals(alicIva, other.alicIva)
				&& Objects.equals(alicSeguro, other.alicSeguro) && Objects.equals(cantidadBultos, other.cantidadBultos)
				&& Objects.equals(destino, other.destino) && Objects.equals(empresa, other.empresa)
				&& Objects.equals(estadoCobro, other.estadoCobro)
				&& Objects.equals(estadoDespacho, other.estadoDespacho) && Objects.equals(idServicio, other.idServicio)
				&& Objects.equals(montoDescuento, other.montoDescuento) && Objects.equals(montoIva, other.montoIva)
				&& Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoServicio, other.montoServicio)
				&& Objects.equals(montoTotal, other.montoTotal) && Objects.equals(nota, other.nota)
				&& Objects.equals(nroservicio, other.nroservicio) && Objects.equals(origen, other.origen)
				&& Objects.equals(seFracciona, other.seFracciona) && Objects.equals(user, other.user);
	}


	@Override
	public String toString() {
		return "Servicio [idServicio=" + idServicio + ", origen=" + origen + ", destino=" + destino + ", seFracciona="
				+ seFracciona + ", estadoDespacho=" + estadoDespacho + ", estadoCobro=" + estadoCobro + ", nota=" + nota
				+ ", nroservicio=" + nroservicio + ", user=" + user + ", empresa=" + empresa + ", alicDescuento="
				+ alicDescuento + ", montoDescuento=" + montoDescuento + ", alicSeguro=" + alicSeguro + ", montoSeguro="
				+ montoSeguro + ", alicIva=" + alicIva + ", montoIva=" + montoIva + ", montoServicio=" + montoServicio
				+ ", cantidadBultos=" + cantidadBultos + ", montoTotal=" + montoTotal + "]";
	}

	
	
	
}
