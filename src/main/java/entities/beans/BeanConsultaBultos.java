package entities.beans;


import java.io.Serializable;
import java.util.Date;

public class BeanConsultaBultos implements Serializable {
    private static final long serialVersionUID = 1L;

    private String idBulto;
    private Integer cantidad;
    private String descripcion;
    private Double peso;
    private Integer sedespacho;
    private String nroServicio;
    private Date fechaSolicitud;
    private Integer seFracciona;
    private String nombreClienteDestino;
    private String apellidoClienteDestino;
    private String domicilioClienteDestino;
    private Double valorDeclarado;
    private Double montoTotal;
    private Double montoSeguro;
    private Double volumen;
    private String idServicio;
    private String idServicioDet;
    private String destino;
    private String idCliente;
    private String idOrdenCarga;
    private String codigoOrdenCarga;
    private Date fechaAperturaOrdenCarga;
    private String nombreChoferOrdenCarga;
    private String patenteOrdenCarga;
    private String idOrdenCargaDet;
    private String descripcionEnvioOrdenCargaDet;
    private Integer seDespachoOrdenCargaDet;
    private String descripcionEnvioServicioDet;
    private String sedeDespachoServicioDet;
    private String idServicioDetOrdenCargaDet;
    private String idServicioOrdenCargaDet;
    private String idServicioDetServicioDet;
    private String idServicioServicioDet;
    private String idEmpresa;
    private String origen;
    private String usuarioServicio;
    private String estadoEnvio;
    private String usuarioRecepcion;
    private Date fecharecepcion;  // Asumiendo que tu variable es de tipo Date, ajusta si es de otro tipo    
    private Double volumenBulto;
    private Integer cantidadBulto;
    private String chofer;
    private String patenteSemi;
    private String nroBien;

    private Date fechaEntrega;
    private String recibio;
    private String tipoDoc;
    private String dni;
    private String codUbRecepcion;
    
    public String getcodUbRecepcion() {
        return codUbRecepcion;
    }

    // Setter para tipoDoc
    public void setcodUbRecepcion(String codUbRecepcion) {
        this.codUbRecepcion = codUbRecepcion;
    }
    

    // Getter para fechaEntrega
    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    // Setter para fechaEntrega
    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    // Getter para recibio
    public String getRecibio() {
        return recibio;
    }

    // Setter para recibio
    public void setRecibio(String recibio) {
        this.recibio = recibio;
    }

    // Getter para tipoDoc
    public String getTipoDoc() {
        return tipoDoc;
    }

    // Setter para tipoDoc
    public void setTipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    // Getter para dni
    public String getDni() {
        return dni;
    }

    // Setter para dni
    public void setDni(String dni) {
        this.dni = dni;
    }
    

    // Getter para chofer
    public String getChofer() {
        return chofer;
    }

    // Setter para chofer
    public void setChofer(String chofer) {
        this.chofer = chofer;
    }

    // Getter para patenteSemi
    public String getPatenteSemi() {
        return patenteSemi;
    }

    // Setter para patenteSemi
    public void setPatenteSemi(String patenteSemi) {
        this.patenteSemi = patenteSemi;
    }

    // Getter para nroBien
    public String getNroBien() {
        return nroBien;
    }

    // Setter para nroBien
    public void setNroBien(String nroBien) {
        this.nroBien = nroBien;
    }

    public Integer getcantidadBulto() {
        return cantidadBulto;
    }

    // Setter para fecharecepcion
    public void setcantidadBulto(Integer cantidadBulto) {
        this.cantidadBulto = cantidadBulto;
    }
    
    
    public Double getvolumenBulto() {
        return volumenBulto;
    }

    // Setter para fecharecepcion
    public void setvolumenBulto(Double volumenBulto) {
        this.volumenBulto = volumenBulto;
    }
    
    
    // Getter para fecharecepcion
    public Date getFecharecepcion() {
        return fecharecepcion;
    }

    // Setter para fecharecepcion
    public void setFecharecepcion(Date fecharecepcion) {
        this.fecharecepcion = fecharecepcion;
    }
    // Getter para usuarioRecepcion
    public String getUsuarioRecepcion() {
        return usuarioRecepcion;
    }

    // Setter para usuarioRecepcion
    public void setUsuarioRecepcion(String usuarioRecepcion) {
        this.usuarioRecepcion = usuarioRecepcion;
    }    
    public String getIdBulto() {
        return idBulto;
    }

    public void setIdBulto(String idBulto) {
        this.idBulto = idBulto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Integer getSedespacho() {
        return sedespacho;
    }

    public void setSedespacho(Integer sedespacho) {
        this.sedespacho = sedespacho;
    }

    public String getNroServicio() {
        return nroServicio;
    }

    public void setNroServicio(String nroServicio) {
        this.nroServicio = nroServicio;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Integer getSeFracciona() {
        return seFracciona;
    }

    public void setSeFracciona(Integer seFracciona) {
        this.seFracciona = seFracciona;
    }

    public String getNombreClienteDestino() {
        return nombreClienteDestino;
    }

    public void setNombreClienteDestino(String nombreClienteDestino) {
        this.nombreClienteDestino = nombreClienteDestino;
    }

    public String getApellidoClienteDestino() {
        return apellidoClienteDestino;
    }

    public void setApellidoClienteDestino(String apellidoClienteDestino) {
        this.apellidoClienteDestino = apellidoClienteDestino;
    }

    public String getDomicilioClienteDestino() {
        return domicilioClienteDestino;
    }

    public void setDomicilioClienteDestino(String domicilioClienteDestino) {
        this.domicilioClienteDestino = domicilioClienteDestino;
    }

    public Double getValorDeclarado() {
        return valorDeclarado;
    }

    public void setValorDeclarado(Double valorDeclarado) {
        this.valorDeclarado = valorDeclarado;
    }

    public Double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(Double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public Double getMontoSeguro() {
        return montoSeguro;
    }

    public void setMontoSeguro(Double montoSeguro) {
        this.montoSeguro = montoSeguro;
    }

    public Double getVolumen() {
        return volumen;
    }

    public void setVolumen(Double volumen) {
        this.volumen = volumen;
    }

    public String getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(String idServicio) {
        this.idServicio = idServicio;
    }

    public String getIdServicioDet() {
        return idServicioDet;
    }

    public void setIdServicioDet(String idServicioDet) {
        this.idServicioDet = idServicioDet;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdOrdenCarga() {
        return idOrdenCarga;
    }

    public void setIdOrdenCarga(String idOrdenCarga) {
        this.idOrdenCarga = idOrdenCarga;
    }

    public String getCodigoOrdenCarga() {
        return codigoOrdenCarga;
    }

    public void setCodigoOrdenCarga(String codigoOrdenCarga) {
        this.codigoOrdenCarga = codigoOrdenCarga;
    }

    public Date getFechaAperturaOrdenCarga() {
        return fechaAperturaOrdenCarga;
    }

    public void setFechaAperturaOrdenCarga(Date fechaAperturaOrdenCarga) {
        this.fechaAperturaOrdenCarga = fechaAperturaOrdenCarga;
    }

    public String getNombreChoferOrdenCarga() {
        return nombreChoferOrdenCarga;
    }

    public void setNombreChoferOrdenCarga(String nombreChoferOrdenCarga) {
        this.nombreChoferOrdenCarga = nombreChoferOrdenCarga;
    }

    public String getPatenteOrdenCarga() {
        return patenteOrdenCarga;
    }

    public void setPatenteOrdenCarga(String patenteOrdenCarga) {
        this.patenteOrdenCarga = patenteOrdenCarga;
    }

    public String getIdOrdenCargaDet() {
        return idOrdenCargaDet;
    }

    public void setIdOrdenCargaDet(String idOrdenCargaDet) {
        this.idOrdenCargaDet = idOrdenCargaDet;
    }

    public String getDescripcionEnvioOrdenCargaDet() {
        return descripcionEnvioOrdenCargaDet;
    }

    public void setDescripcionEnvioOrdenCargaDet(String descripcionEnvioOrdenCargaDet) {
        this.descripcionEnvioOrdenCargaDet = descripcionEnvioOrdenCargaDet;
    }

    public Integer getSeDespachoOrdenCargaDet() {
        return seDespachoOrdenCargaDet;
    }

    public void setSeDespachoOrdenCargaDet(Integer seDespachoOrdenCargaDet) {
        this.seDespachoOrdenCargaDet = seDespachoOrdenCargaDet;
    }

    public String getDescripcionEnvioServicioDet() {
        return descripcionEnvioServicioDet;
    }

    public void setDescripcionEnvioServicioDet(String descripcionEnvioServicioDet) {
        this.descripcionEnvioServicioDet = descripcionEnvioServicioDet;
    }

    public String getSedeDespachoServicioDet() {
        return sedeDespachoServicioDet;
    }

    public void setSedeDespachoServicioDet(String sedeDespachoServicioDet) {
        this.sedeDespachoServicioDet = sedeDespachoServicioDet;
    }

    public String getIdServicioDetOrdenCargaDet() {
        return idServicioDetOrdenCargaDet;
    }

    public void setIdServicioDetOrdenCargaDet(String idServicioDetOrdenCargaDet) {
        this.idServicioDetOrdenCargaDet = idServicioDetOrdenCargaDet;
    }

    public String getIdServicioOrdenCargaDet() {
        return idServicioOrdenCargaDet;
    }

    public void setIdServicioOrdenCargaDet(String idServicioOrdenCargaDet) {
        this.idServicioOrdenCargaDet = idServicioOrdenCargaDet;
    }

    public String getIdServicioDetServicioDet() {
        return idServicioDetServicioDet;
    }

    public void setIdServicioDetServicioDet(String idServicioDetServicioDet) {
        this.idServicioDetServicioDet = idServicioDetServicioDet;
    }

    public String getIdServicioServicioDet() {
        return idServicioServicioDet;
    }

    public void setIdServicioServicioDet(String idServicioServicioDet) {
        this.idServicioServicioDet = idServicioServicioDet;
    }

    public String getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(String idEmpresa) {
        this.idEmpresa = idEmpresa;
    }
    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }
    
    public String getusuarioServicio() {
    return usuarioServicio;
    }
    
    public void setusuarioServicio(String usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }
    
    public String getestadoEnvio() {
        return estadoEnvio;
        }
        
        public void setestadoEnvio(String estadoEnvio) {
            this.estadoEnvio = estadoEnvio;
        }
    
    // Método toString
    @Override
    public String toString() {
        return "BeanConsultaBultos{" +
                "idBulto='" + idBulto + '\'' +
                ", cantidad=" + cantidad +
                ", descripcion='" + descripcion + '\'' +
                ", peso=" + peso +
                ", sedespacho=" + sedespacho +
                ", nroServicio='" + nroServicio + '\'' +
                ", fechaSolicitud=" + fechaSolicitud +
                ", seFracciona=" + seFracciona +
                ", nombreClienteDestino='" + nombreClienteDestino + '\'' +
                ", apellidoClienteDestino='" + apellidoClienteDestino + '\'' +
                ", domicilioClienteDestino='" + domicilioClienteDestino + '\'' +
                ", valorDeclarado=" + valorDeclarado +
                ", montoTotal=" + montoTotal +
                ", montoSeguro=" + montoSeguro +
                ", volumen=" + volumen +
                ", idServicio='" + idServicio + '\'' +
                ", idServicioDet='" + idServicioDet + '\'' +
                ", destino='" + destino + '\'' +
                ", idCliente='" + idCliente + '\'' +
                ", idOrdenCarga='" + idOrdenCarga + '\'' +
                ", codigoOrdenCarga='" + codigoOrdenCarga + '\'' +
                ", fechaAperturaOrdenCarga=" + fechaAperturaOrdenCarga +
                ", nombreChoferOrdenCarga='" + nombreChoferOrdenCarga + '\'' +
                ", patenteOrdenCarga='" + patenteOrdenCarga + '\'' +
                ", idOrdenCargaDet='" + idOrdenCargaDet + '\'' +
                ", descripcionEnvioOrdenCargaDet='" + descripcionEnvioOrdenCargaDet + '\'' +
                ", seDespachoOrdenCargaDet=" + seDespachoOrdenCargaDet +
                ", descripcionEnvioServicioDet='" + descripcionEnvioServicioDet + '\'' +
                ", sedeDespachoServicioDet='" + sedeDespachoServicioDet + '\'' +
                ", idServicioDetOrdenCargaDet='" + idServicioDetOrdenCargaDet + '\'' +
                ", idServicioOrdenCargaDet='" + idServicioOrdenCargaDet + '\'' +
                ", idServicioDetServicioDet='" + idServicioDetServicioDet + '\'' +
                ", idServicioServicioDet='" + idServicioServicioDet + '\'' +
                ", idEmpresa='" + idEmpresa + '\'' +
                '}';
    }
}
