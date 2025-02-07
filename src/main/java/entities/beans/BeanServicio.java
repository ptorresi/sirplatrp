package entities.beans;

import java.io.Serializable;
import java.sql.Date;
import java.util.Arrays;
import java.util.List;

import entities.Empresa;
import entities.ServicioDet;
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
	private Date fecha;
	private String codigoRecorrido;
	private String destino;
	private Boolean esMudanza;
	private List<ServicioDet> detalles;
	
	public BeanServicio() {
	}

	 public BeanServicio(String idServicio, String idclienteremite, String nombreclienteremite,
             String apellidoclienteremite, String domicilioclienteremite, String emailclienteremite,
             String telefonoclienteremite, String idubicacionclienteremite, String idclientedestino,
             String nombreclientedestino, String apellidoclientedestino, String domicilioclientedestino,
             String emailclientedestino, String telefonoclientedestino, String idubicaciondestino,
             Boolean seFracciona, String estadoDespacho, String estadoCobro, String nota, String nroservicio,
             String iduser, String idempresa, Double alicDescuento, Double montoDescuento, Double alicSeguro,
             Double montoSeguro, Double alicIva, Double montoIva, Double montoServicio, Integer cantidadBultos,
             Double montoTotal, Date fecha, List<ServicioDet> detalles, String codigoRecorrido, String destino, 
             Boolean esMudanza) {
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
		this.fecha = fecha;
		this.detalles = detalles;
		this.codigoRecorrido = codigoRecorrido;  // Inicialización del nuevo campo
		this.destino = destino ;
		this.esMudanza = esMudanza;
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
	 * @return the idclienteremite
	 */
	public String getIdclienteremite() {
		return idclienteremite;
	}

	/**
	 * @param idclienteremite the idclienteremite to set
	 */
	public void setIdclienteremite(String idclienteremite) {
		this.idclienteremite = idclienteremite;
	}

	/**
	 * @return the nombreclienteremite
	 */
	public String getNombreclienteremite() {
		return nombreclienteremite;
	}

	/**
	 * @param nombreclienteremite the nombreclienteremite to set
	 */
	public void setNombreclienteremite(String nombreclienteremite) {
		this.nombreclienteremite = nombreclienteremite;
	}

	/**
	 * @return the apellidoclienteremite
	 */
	public String getApellidoclienteremite() {
		return apellidoclienteremite;
	}

	/**
	 * @param apellidoclienteremite the apellidoclienteremite to set
	 */
	public void setApellidoclienteremite(String apellidoclienteremite) {
		this.apellidoclienteremite = apellidoclienteremite;
	}

	/**
	 * @return the domicilioclienteremite
	 */
	public String getDomicilioclienteremite() {
		return domicilioclienteremite;
	}

	/**
	 * @param domicilioclienteremite the domicilioclienteremite to set
	 */
	public void setDomicilioclienteremite(String domicilioclienteremite) {
		this.domicilioclienteremite = domicilioclienteremite;
	}

	/**
	 * @return the emailclienteremite
	 */
	public String getEmailclienteremite() {
		return emailclienteremite;
	}

	/**
	 * @param emailclienteremite the emailclienteremite to set
	 */
	public void setEmailclienteremite(String emailclienteremite) {
		this.emailclienteremite = emailclienteremite;
	}

	/**
	 * @return the telefonoclienteremite
	 */
	public String getTelefonoclienteremite() {
		return telefonoclienteremite;
	}

	/**
	 * @param telefonoclienteremite the telefonoclienteremite to set
	 */
	public void setTelefonoclienteremite(String telefonoclienteremite) {
		this.telefonoclienteremite = telefonoclienteremite;
	}

	/**
	 * @return the idubicacionclienteremite
	 */
	public String getIdubicacionclienteremite() {
		return idubicacionclienteremite;
	}

	/**
	 * @param idubicacionclienteremite the idubicacionclienteremite to set
	 */
	public void setIdubicacionclienteremite(String idubicacionclienteremite) {
		this.idubicacionclienteremite = idubicacionclienteremite;
	}

	/**
	 * @return the idclientedestino
	 */
	public String getIdclientedestino() {
		return idclientedestino;
	}

	/**
	 * @param idclientedestino the idclientedestino to set
	 */
	public void setIdclientedestino(String idclientedestino) {
		this.idclientedestino = idclientedestino;
	}

	/**
	 * @return the nombreclientedestino
	 */
	public String getNombreclientedestino() {
		return nombreclientedestino;
	}

	/**
	 * @param nombreclientedestino the nombreclientedestino to set
	 */
	public void setNombreclientedestino(String nombreclientedestino) {
		this.nombreclientedestino = nombreclientedestino;
	}

	/**
	 * @return the apellidoclientedestino
	 */
	public String getApellidoclientedestino() {
		return apellidoclientedestino;
	}

	/**
	 * @param apellidoclientedestino the apellidoclientedestino to set
	 */
	public void setApellidoclientedestino(String apellidoclientedestino) {
		this.apellidoclientedestino = apellidoclientedestino;
	}

	/**
	 * @return the domicilioclientedestino
	 */
	public String getDomicilioclientedestino() {
		return domicilioclientedestino;
	}

	/**
	 * @param domicilioclientedestino the domicilioclientedestino to set
	 */
	public void setDomicilioclientedestino(String domicilioclientedestino) {
		this.domicilioclientedestino = domicilioclientedestino;
	}

	/**
	 * @return the emailclientedestino
	 */
	public String getEmailclientedestino() {
		return emailclientedestino;
	}

	/**
	 * @param emailclientedestino the emailclientedestino to set
	 */
	public void setEmailclientedestino(String emailclientedestino) {
		this.emailclientedestino = emailclientedestino;
	}

	/**
	 * @return the telefonoclientedestino
	 */
	public String getTelefonoclientedestino() {
		return telefonoclientedestino;
	}

	/**
	 * @param telefonoclientedestino the telefonoclientedestino to set
	 */
	public void setTelefonoclientedestino(String telefonoclientedestino) {
		this.telefonoclientedestino = telefonoclientedestino;
	}

	/**
	 * @return the idubicaciondestino
	 */
	public String getIdubicaciondestino() {
		return idubicaciondestino;
	}

	/**
	 * @param idubicaciondestino the idubicaciondestino to set
	 */
	public void setIdubicaciondestino(String idubicaciondestino) {
		this.idubicaciondestino = idubicaciondestino;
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
	 * @return the iduser
	 */
	public String getIduser() {
		return iduser;
	}

	/**
	 * @param iduser the iduser to set
	 */
	public void setIduser(String iduser) {
		this.iduser = iduser;
	}

	/**
	 * @return the idempresa
	 */
	public String getIdempresa() {
		return idempresa;
	}

	/**
	 * @param idempresa the idempresa to set
	 */
	public void setIdempresa(String idempresa) {
		this.idempresa = idempresa;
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

	/**
	 * @return the fecha
	 */
	public Date getFecha() {
		return fecha;
	}

	/**
	 * @param fecha the fecha to set
	 */
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	/**
	 * @return the detalles
	 */
	public List<ServicioDet> getDetalles() {
		return detalles;
	}

	/**
	 * @param detalles the detalles to set
	 */
	public void setDetalles(List<ServicioDet> detalles) {
		this.detalles = detalles;
	}
	
	
	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino=destino;
	}

	
    // Getters y Setters para el nuevo campo
    public String getCodigoRecorrido() {
        return codigoRecorrido;
    }

    public void setCodigoRecorrido(String codigoRecorrido) {
        this.codigoRecorrido = codigoRecorrido;
    }
    
    

	public Boolean getEsMudanza() {
		return esMudanza;
	}

	public void setEsMudanza(Boolean esMudanza) {
		this.esMudanza = esMudanza;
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
				+ cantidadBultos + ", montoTotal=" + montoTotal + ", fecha=" + fecha + ", codigoRecorrido="
				+ codigoRecorrido + ", destino=" + destino + ", esMudanza=" + esMudanza + ", detalles=" + detalles
				+ "]";
	}

	
	
    
    
	
}