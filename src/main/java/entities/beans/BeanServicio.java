package entities.beans;

import java.io.Serializable;
import java.util.Arrays;

import entities.Empresa;
import entities.Usuario;

public class BeanServicio implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String idServicio;
	private String idclienteremite;
	private String nombreclienteremite;
	private String apellidoclienteremite;
	private String domicilioclienteremite;
	private String emailclienteremite;
	private String telefonoclienteremite;
	private String idubicacionclienteremite;
	private String idclientedestino;
	private String nombreclientedestino;
	private String apellidoclientedestino;
	private String domicilioclientedestino;
	private String emailclientedestino;
	private String telefonoclientedestino;
	private String idubicaciondestino;
	private Boolean seFracciona;
	private	String estadoDespacho;
	private String estadoCobro;
	private String nota;
	private String nroservicio;
	private String iduser;
	private String idempresa;
	private Double alicDescuento;
	private Double montoDescuento;
	private Double alicSeguro;
	private Double montoSeguro;
	private Double alicIva;
	private Double montoIva;
	private Double montoServicio;
	private Integer cantidadBultos;
	private Double montoTotal;
	private Object[] detalle;
	
	public BeanServicio() {
	}

	public BeanServicio(String idServicio, String idclienteremite, String nombreclienteremite,
			String apellidoclienteremite, String domicilioclienteremite, String emailclienteremite,
			String telefonoclienteremite, String idubicacionclienteremite, String idclientedestino,
			String nombreclientedestino, String apellidoclientedestino, String domicilioclientedestino,
			String emailclientedestino, String telefonoclientedestino, String idubicaciondestino, Boolean seFracciona,
			String estadoDespacho, String estadoCobro, String nota, String nroservicio, String iduser, String idempresa,
			Double alicDescuento, Double montoDescuento, Double alicSeguro, Double montoSeguro, Double alicIva,
			Double montoIva, Double montoServicio, Integer cantidadBultos, Double montoTotal, Object[] detalle) {
		this.idServicio = idServicio;
		this.idclienteremite = idclienteremite;
		this.nombreclienteremite = nombreclienteremite;
		this.apellidoclienteremite = apellidoclienteremite;
		this.domicilioclienteremite = domicilioclienteremite;
		this.emailclienteremite = emailclienteremite;
		this.telefonoclienteremite = telefonoclienteremite;
		this.idubicacionclienteremite = idubicacionclienteremite;
		this.idclientedestino = idclientedestino;
		this.nombreclientedestino = nombreclientedestino;
		this.apellidoclientedestino = apellidoclientedestino;
		this.domicilioclientedestino = domicilioclientedestino;
		this.emailclientedestino = emailclientedestino;
		this.telefonoclientedestino = telefonoclientedestino;
		this.idubicaciondestino = idubicaciondestino;
		this.seFracciona = seFracciona;
		this.estadoDespacho = estadoDespacho;
		this.estadoCobro = estadoCobro;
		this.nota = nota;
		this.nroservicio = nroservicio;
		this.iduser = iduser;
		this.idempresa = idempresa;
		this.alicDescuento = alicDescuento;
		this.montoDescuento = montoDescuento;
		this.alicSeguro = alicSeguro;
		this.montoSeguro = montoSeguro;
		this.alicIva = alicIva;
		this.montoIva = montoIva;
		this.montoServicio = montoServicio;
		this.cantidadBultos = cantidadBultos;
		this.montoTotal = montoTotal;
		this.detalle = detalle;
	}

	public String getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}

	public String getIdclienteremite() {
		return idclienteremite;
	}

	public void setIdclienteremite(String idclienteremite) {
		this.idclienteremite = idclienteremite;
	}

	public String getNombreclienteremite() {
		return nombreclienteremite;
	}

	public void setNombreclienteremite(String nombreclienteremite) {
		this.nombreclienteremite = nombreclienteremite;
	}

	public String getApellidoclienteremite() {
		return apellidoclienteremite;
	}

	public void setApellidoclienteremite(String apellidoclienteremite) {
		this.apellidoclienteremite = apellidoclienteremite;
	}

	public String getDomicilioclienteremite() {
		return domicilioclienteremite;
	}

	public void setDomicilioclienteremite(String domicilioclienteremite) {
		this.domicilioclienteremite = domicilioclienteremite;
	}

	public String getEmailclienteremite() {
		return emailclienteremite;
	}

	public void setEmailclienteremite(String emailclienteremite) {
		this.emailclienteremite = emailclienteremite;
	}

	public String getTelefonoclienteremite() {
		return telefonoclienteremite;
	}

	public void setTelefonoclienteremite(String telefonoclienteremite) {
		this.telefonoclienteremite = telefonoclienteremite;
	}

	public String getIdubicacionclienteremite() {
		return idubicacionclienteremite;
	}

	public void setIdubicacionclienteremite(String idubicacionclienteremite) {
		this.idubicacionclienteremite = idubicacionclienteremite;
	}

	public String getIdclientedestino() {
		return idclientedestino;
	}

	public void setIdclientedestino(String idclientedestino) {
		this.idclientedestino = idclientedestino;
	}

	public String getNombreclientedestino() {
		return nombreclientedestino;
	}

	public void setNombreclientedestino(String nombreclientedestino) {
		this.nombreclientedestino = nombreclientedestino;
	}

	public String getApellidoclientedestino() {
		return apellidoclientedestino;
	}

	public void setApellidoclientedestino(String apellidoclientedestino) {
		this.apellidoclientedestino = apellidoclientedestino;
	}

	public String getDomicilioclientedestino() {
		return domicilioclientedestino;
	}

	public void setDomicilioclientedestino(String domicilioclientedestino) {
		this.domicilioclientedestino = domicilioclientedestino;
	}

	public String getEmailclientedestino() {
		return emailclientedestino;
	}

	public void setEmailclientedestino(String emailclientedestino) {
		this.emailclientedestino = emailclientedestino;
	}

	public String getTelefonoclientedestino() {
		return telefonoclientedestino;
	}

	public void setTelefonoclientedestino(String telefonoclientedestino) {
		this.telefonoclientedestino = telefonoclientedestino;
	}

	public String getIdubicaciondestino() {
		return idubicaciondestino;
	}

	public void setIdubicaciondestino(String idubicaciondestino) {
		this.idubicaciondestino = idubicaciondestino;
	}

	public Boolean getSeFracciona() {
		return seFracciona;
	}

	public void setSeFracciona(Boolean seFracciona) {
		this.seFracciona = seFracciona;
	}

	public String getEstadoDespacho() {
		return estadoDespacho;
	}

	public void setEstadoDespacho(String estadoDespacho) {
		this.estadoDespacho = estadoDespacho;
	}

	public String getEstadoCobro() {
		return estadoCobro;
	}

	public void setEstadoCobro(String estadoCobro) {
		this.estadoCobro = estadoCobro;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}

	public String getNroservicio() {
		return nroservicio;
	}

	public void setNroservicio(String nroservicio) {
		this.nroservicio = nroservicio;
	}

	public String getIduser() {
		return iduser;
	}

	public void setIduser(String iduser) {
		this.iduser = iduser;
	}

	public String getIdempresa() {
		return idempresa;
	}

	public void setIdempresa(String idempresa) {
		this.idempresa = idempresa;
	}

	public Double getAlicDescuento() {
		return alicDescuento;
	}

	public void setAlicDescuento(Double alicDescuento) {
		this.alicDescuento = alicDescuento;
	}

	public Double getMontoDescuento() {
		return montoDescuento;
	}

	public void setMontoDescuento(Double montoDescuento) {
		this.montoDescuento = montoDescuento;
	}

	public Double getAlicSeguro() {
		return alicSeguro;
	}

	public void setAlicSeguro(Double alicSeguro) {
		this.alicSeguro = alicSeguro;
	}

	public Double getMontoSeguro() {
		return montoSeguro;
	}

	public void setMontoSeguro(Double montoSeguro) {
		this.montoSeguro = montoSeguro;
	}

	public Double getAlicIva() {
		return alicIva;
	}

	public void setAlicIva(Double alicIva) {
		this.alicIva = alicIva;
	}

	public Double getMontoIva() {
		return montoIva;
	}

	public void setMontoIva(Double montoIva) {
		this.montoIva = montoIva;
	}

	public Double getMontoServicio() {
		return montoServicio;
	}

	public void setMontoServicio(Double montoServicio) {
		this.montoServicio = montoServicio;
	}

	public Integer getCantidadBultos() {
		return cantidadBultos;
	}

	public void setCantidadBultos(Integer cantidadBultos) {
		this.cantidadBultos = cantidadBultos;
	}

	public Double getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}

	public Object[] getDetalle() {
		return detalle;
	}

	public void setDetalle(Object[] detalle) {
		this.detalle = detalle;
	}

	@Override
	public String toString() {
		return "BeanServicio [idServicio=" + idServicio + ", idclienteremite=" + idclienteremite
				+ ", nombreclienteremite=" + nombreclienteremite + ", apellidoclienteremite=" + apellidoclienteremite
				+ ", domicilioclienteremite=" + domicilioclienteremite + ", emailclienteremite=" + emailclienteremite
				+ ", telefonoclienteremite=" + telefonoclienteremite + ", idubicacionclienteremite="
				+ idubicacionclienteremite + ", idclientedestino=" + idclientedestino + ", nombreclientedestino="
				+ nombreclientedestino + ", apellidoclientedestino=" + apellidoclientedestino
				+ ", domicilioclientedestino=" + domicilioclientedestino + ", emailclientedestino="
				+ emailclientedestino + ", telefonoclientedestino=" + telefonoclientedestino + ", idubicaciondestino="
				+ idubicaciondestino + ", seFracciona=" + seFracciona + ", estadoDespacho=" + estadoDespacho
				+ ", estadoCobro=" + estadoCobro + ", nota=" + nota + ", nroservicio=" + nroservicio + ", iduser="
				+ iduser + ", idempresa=" + idempresa + ", alicDescuento=" + alicDescuento + ", montoDescuento="
				+ montoDescuento + ", alicSeguro=" + alicSeguro + ", montoSeguro=" + montoSeguro + ", alicIva="
				+ alicIva + ", montoIva=" + montoIva + ", montoServicio=" + montoServicio + ", cantidadBultos="
				+ cantidadBultos + ", montoTotal=" + montoTotal + ", detalle=" + Arrays.toString(detalle) + "]";
	}

	
	

}
