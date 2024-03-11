package entities;

import java.io.Serializable;
import java.util.Objects;

public class Cliente implements Serializable {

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
    private Usuario usuario;
    private String tipoCliente;
    private String barrio; // Nueva columna "barrio"

    public Cliente() {
    }

    public Cliente(String idCliente, String nombre, String apellido, String telefono, String email, String calle,
                   String numero, String piso, String dto, String codPost, String localidad, String provincia, String pais,
                   String condicionIva, String documento, String nombreFantasia, String tipoDoc, Usuario usuario,
                   String tipoCliente, String barrio) {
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
        this.usuario = usuario;
        this.tipoCliente = tipoCliente;
        this.barrio = barrio; 
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    @Override
    public int hashCode() {
        return Objects.hash(apellido, calle, codPost, condicionIva, documento, dto, email, idCliente, localidad, nombre,
                nombreFantasia, numero, pais, piso, provincia, telefono, tipoCliente, tipoDoc, usuario, barrio);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cliente other = (Cliente) obj;
        return Objects.equals(apellido, other.apellido) && Objects.equals(calle, other.calle)
                && Objects.equals(codPost, other.codPost) && Objects.equals(condicionIva, other.condicionIva)
                && Objects.equals(documento, other.documento) && Objects.equals(dto, other.dto)
                && Objects.equals(email, other.email) && Objects.equals(idCliente, other.idCliente)
                && Objects.equals(localidad, other.localidad) && Objects.equals(nombre, other.nombre)
                && Objects.equals(nombreFantasia, other.nombreFantasia) && Objects.equals(numero, other.numero)
                && Objects.equals(pais, other.pais) && Objects.equals(piso, other.piso)
                && Objects.equals(provincia, other.provincia) && Objects.equals(telefono, other.telefono)
                && Objects.equals(tipoCliente, other.tipoCliente) && Objects.equals(tipoDoc, other.tipoDoc)
                && Objects.equals(usuario, other.usuario) && Objects.equals(barrio, other.barrio);
    }

    @Override
    public String toString() {
        return "Cliente [idCliente=" + idCliente + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono="
                + telefono + ", email=" + email + ", calle=" + calle + ", numero=" + numero + ", piso=" + piso
                + ", dto=" + dto + ", codPost=" + codPost + ", localidad=" + localidad + ", provincia=" + provincia
                + ", pais=" + pais + ", condicionIva=" + condicionIva + ", documento=" + documento + ", nombreFantasia="
                + nombreFantasia + ", tipoDoc=" + tipoDoc + ", usuario=" + usuario + ", tipoCliente=" + tipoCliente
                + ", barrio=" + barrio + "]";
    }
}
