package entities.beans;

import java.io.Serializable;

public class BeanCliente implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private String idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String calle;
    private String numero;
    private String piso;
    private String dto;
    private String codPost;
    private String localidad;
    private String provincia;
    private String pais;
    private String condicionIva;
    private String documento;
    private String nombreFantasia;
    private String tipoDoc;
    private String idUbicacion;
    private String idEmpresa;
    private String userName;
    private String tipoCliente;
    private String barrio; // Nuevo atributo "barrio"
    private String codUbicacionCliente;
    
    public String getTipoCliente() {
        return tipoCliente;
    }
    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }
    public String getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    public String getCodUbicacionCliente() {
        return codUbicacionCliente;
    }
    public void setCodUbicacionCliente(String codUbicacionCliente) {
        this.codUbicacionCliente = codUbicacionCliente;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCalle() {
        return calle;
    }
    public void setCalle(String calle) {
        this.calle = calle;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public String getPiso() {
        return piso;
    }
    public void setPiso(String piso) {
        this.piso = piso;
    }
    public String getDto() {
        return dto;
    }
    public void setDto(String dto) {
        this.dto = dto;
    }
    public String getCodPost() {
        return codPost;
    }
    public void setCodPost(String codPost) {
        this.codPost = codPost;
    }
    public String getLocalidad() {
        return localidad;
    }
    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }
    public String getProvincia() {
        return provincia;
    }
    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public String getCondicionIva() {
        return condicionIva;
    }
    public void setCondicionIva(String condicionIva) {
        this.condicionIva = condicionIva;
    }
    public String getDocumento() {
        return documento;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }
    public String getNombreFantasia() {
        return nombreFantasia;
    }
    public void setNombreFantasia(String nombreFantasia) {
        this.nombreFantasia = nombreFantasia;
    }
    public String getTipoDoc() {
        return tipoDoc;
    }
    public void setTipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }
    public String getIdUbicacion() {
        return idUbicacion;
    }
    public void setIdUbicacion(String idUbicacion) {
        this.idUbicacion = idUbicacion;
    }
    public String getIdEmpresa() {
        return idEmpresa;
    }
    public void setIdEmpresa(String idEmpresa) {
        this.idEmpresa = idEmpresa;
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getBarrio() {
        return barrio;
    }
    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }
    
    public BeanCliente() {
    }
    public BeanCliente(String idCliente, String nombre, String apellido, String telefono, String email, String calle,
            String numero, String piso, String dto, String codPost, String localidad, String provincia, String pais,
            String condicionIva, String documento, String nombreFantasia, String tipoDoc, String idUbicacion,
            String idEmpresa, String userName, String tipoCliente, String barrio, String codUbicacionCliente) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.calle = calle;
        this.numero = numero;
        this.piso = piso;
        this.dto = dto;
        this.codPost = codPost;
        this.localidad = localidad;
        this.provincia = provincia;
        this.pais = pais;
        this.condicionIva = condicionIva;
        this.documento = documento;
        this.nombreFantasia = nombreFantasia;
        this.tipoDoc = tipoDoc;
        this.idUbicacion = idUbicacion;
        this.idEmpresa = idEmpresa;
        this.userName = userName;
        this.tipoCliente = tipoCliente;
        this.barrio = barrio;
        this.codUbicacionCliente = codUbicacionCliente;
    }
    public BeanCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    public BeanCliente(String nombre, String apellido, String telefono, String email, String calle, String numero,
            String piso, String dto, String codPost, String localidad, String provincia, String pais,
            String condicionIva, String documento, String nombreFantasia, String tipoDoc, String idUbicacion,
            String idEmpresa, String userName, String tipoCliente, String barrio, String codUbicacionCliente) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.calle = calle;
        this.numero = numero;
        this.piso = piso;
        this.dto = dto;
        this.codPost = codPost;
        this.localidad = localidad;
        this.provincia = provincia;
        this.pais = pais;
        this.condicionIva = condicionIva;
        this.documento = documento;
        this.nombreFantasia = nombreFantasia;
        this.tipoDoc = tipoDoc;
        this.idUbicacion = idUbicacion;
        this.idEmpresa = idEmpresa;
        this.userName = userName;
        this.tipoCliente = tipoCliente;
        this.barrio = barrio;
        this.codUbicacionCliente = codUbicacionCliente;
    }
    @Override
    public String toString() {
        return "BeanCliente [idCliente=" + idCliente + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono="
                + telefono + ", email=" + email + ", calle=" + calle + ", numero=" + numero + ", piso=" + piso
                + ", dto=" + dto + ", codPost=" + codPost + ", localidad=" + localidad + ", provincia=" + provincia
                + ", pais=" + pais + ", condicionIva=" + condicionIva + ", documento=" + documento + ", nombreFantasia="
                + nombreFantasia + ", tipoDoc=" + tipoDoc + ", idUbicacion=" + idUbicacion + ", idEmpresa=" + idEmpresa
                + ", userName=" + userName + ", tipoCliente=" + tipoCliente + ", barrio=" + barrio
                + ", codUbicacionCliente=" + codUbicacionCliente + "]";
    }
}
