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
	private Date fechasolicitud;
	private String codigoRecorrido;
	
   public Servicio() {
		
	}


	public Servicio(String idServicio) {
		
		this.idServicio = idServicio;
	}


	public Servicio(String idServicio, Cliente origen, Cliente destino, Boolean seFracciona, String estadoDespacho,
            String estadoCobro, String nota, String nroservicio, Usuario user, Empresa empresa, 
            Double alicDescuento, Double montoDescuento, Double alicSeguro, Double montoSeguro, 
            Double alicIva, Double montoIva, Double montoServicio, Integer cantidadBultos, 
            Double montoTotal, Date fechasolicitud, String codigoRecorrido) { // Incluye codigoRecorrido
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
this.fechasolicitud = fechasolicitud;
this.codigoRecorrido = codigoRecorrido;
}



	public Servicio(Cliente origen, Cliente destino, Boolean seFracciona, String estadoDespacho, String estadoCobro,
            String nota, String nroservicio, Usuario user, Empresa empresa, Double alicDescuento, 
            Double montoDescuento, Double alicSeguro, Double montoSeguro, Double alicIva, Double montoIva, 
            Double montoServicio, Integer cantidadBultos, Double montoTotal, Date fechasolicitud, 
            String codigoRecorrido) { // Incluye codigoRecorrido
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
this.fechasolicitud = fechasolicitud;
this.codigoRecorrido = codigoRecorrido;
}



	public String getIdServicio() {
		return idServicio;
	}


	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}


	public Cliente getOrigen() {
		return origen;
	}


	public void setOrigen(Cliente origen) {
		this.origen = origen;
	}


	public Cliente getDestino() {
		return destino;
	}


	public void setDestino(Cliente destino) {
		this.destino = destino;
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


	public Usuario getUser() {
		return user;
	}


	public void setUser(Usuario user) {
		this.user = user;
	}


	public Empresa getEmpresa() {
		return empresa;
	}


	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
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


	public Date getFechasolicitud() {
		return fechasolicitud;
	}


	public void setFechasolicitud(Date fechasolicitud) {
		this.fechasolicitud = fechasolicitud;
	}
	
	public String getCodigoRecorrido() {
        return codigoRecorrido;
    }

    public void setCodigoRecorrido(String codigoRecorrido) {
        this.codigoRecorrido = codigoRecorrido;
    }


	@Override
	 public int hashCode() {
        return Objects.hash(alicDescuento, alicIva, alicSeguro, cantidadBultos, destino, empresa, estadoCobro,
                estadoDespacho, fechasolicitud, idServicio, montoDescuento, montoIva, montoSeguro, montoServicio,
                montoTotal, nota, nroservicio, origen, seFracciona, user, codigoRecorrido);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Servicio other = (Servicio) obj;
        return Objects.equals(alicDescuento, other.alicDescuento) && Objects.equals(alicIva, other.alicIva)
                && Objects.equals(alicSeguro, other.alicSeguro) && Objects.equals(cantidadBultos, other.cantidadBultos)
                && Objects.equals(destino, other.destino) && Objects.equals(empresa, other.empresa)
                && Objects.equals(estadoCobro, other.estadoCobro)
                && Objects.equals(estadoDespacho, other.estadoDespacho)
                && Objects.equals(fechasolicitud, other.fechasolicitud) && Objects.equals(idServicio, other.idServicio)
                && Objects.equals(montoDescuento, other.montoDescuento) && Objects.equals(montoIva, other.montoIva)
                && Objects.equals(montoSeguro, other.montoSeguro) && Objects.equals(montoServicio, other.montoServicio)
                && Objects.equals(montoTotal, other.montoTotal) && Objects.equals(nota, other.nota)
                && Objects.equals(nroservicio, other.nroservicio) && Objects.equals(origen, other.origen)
                && Objects.equals(seFracciona, other.seFracciona) && Objects.equals(user, other.user)
                && Objects.equals(codigoRecorrido, other.codigoRecorrido); // Incluye codigoRecorrido
    }

    @Override
    public String toString() {
        return "Servicio [idServicio=" + idServicio + ", origen=" + origen + ", destino=" + destino + ", seFracciona="
                + seFracciona + ", estadoDespacho=" + estadoDespacho + ", estadoCobro=" + estadoCobro + ", nota=" + nota
                + ", nroservicio=" + nroservicio + ", user=" + user + ", empresa=" + empresa + ", alicDescuento="
                + alicDescuento + ", montoDescuento=" + montoDescuento + ", alicSeguro=" + alicSeguro + ", montoSeguro="
                + montoSeguro + ", alicIva=" + alicIva + ", montoIva=" + montoIva + ", montoServicio=" + montoServicio
                + ", cantidadBultos=" + cantidadBultos + ", montoTotal=" + montoTotal + ", fechasolicitud="
                + fechasolicitud + ", codigoRecorrido=" + codigoRecorrido + "]"; // Incluye codigoRecorrido
    }
}
