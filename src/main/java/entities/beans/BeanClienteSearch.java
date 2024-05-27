package entities.beans;

import java.io.Serializable;

import colecciones.Colecciones;

public class BeanClienteSearch implements Serializable {

	/**
	 * 
	 */
	
	
//	 "SELECT " + Colecciones.Clientes.ID + " , CONCAT( " + Colecciones.Clientes.NOMBRE + " , ' ' ," + Colecciones.Clientes.APELLIDO + " ) AS Nombre ,"
//		+ " as Nombre, " + Colecciones.Clientes.TELEFONO + " , " + Colecciones.Clientes.EMAIL + " , CONCAT( " 
//		+ Colecciones.Clientes.CALLE + " , ' ' ," + Colecciones.Clientes.NUMERO + " , ' ' , " + Colecciones.Clientes.PISO + " , ' ' , " + Colecciones.Clientes.DEPARTAMENTO 
//		+ " ) as Direccion , " + Colecciones.Clientes.TIPO_DOCUMENTO + ", " + Colecciones.Clientes.DOCUMENTO + " , " + Colecciones.Clientes.TIPO_CLIENTE + " FROM "
//		+ Colecciones.Clientes.NOMBRE_TABLA 
//		+ " WHERE"
//		+ Colecciones.Clientes.EMPRESA + " = ? ";
	private static final long serialVersionUID = 1L;
	
	private String idCliente;
	private String nombre;	
	private String telefono;
	private String email;
	private String domicilio;
	private String tipoDoc;
	private String documento;
	private String tipoCliente;
	private String apellido;
	private String calle;
	private String numero;
	private String piso;
	private String dto;
	private String codPost;
	private String localidad;
	private String provincia;
	private String pais;
	private String ubicacion;
	private String usuario;
	private String barrio; // Nuevo atributo "barrio"
	private String codUbicacion;

    public BeanClienteSearch() {
    }

    public BeanClienteSearch(String idCliente, String nombre, String telefono, String email, String domicilio,
            String tipoDoc, String documento, String tipoCliente, String apellido, String calle, String numero,
            String piso, String dto, String codPost, String localidad, String provincia, String pais, String ubicacion,
            String usuario, String barrio, String codUbicacion) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.domicilio = domicilio;
        this.tipoDoc = tipoDoc;
        this.documento = documento;
        this.tipoCliente = tipoCliente;
        this.apellido = apellido;
        this.calle = calle;
        this.numero = numero;
        this.piso = piso;
        this.dto = dto;
        this.codPost = codPost;
        this.localidad = localidad;
        this.provincia = provincia;
        this.pais = pais;
        this.ubicacion = ubicacion;
        this.usuario = usuario;
        this.barrio = barrio;
        this.codUbicacion = codUbicacion;
    }

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}
	
	public String getcodUbicacion() {
		return codUbicacion;
	}

	public void setcodUbicacion(String codUbicacion) {
		this.codUbicacion = codUbicacion;
	}
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getTipoDoc() {
		return tipoDoc;
	}

	public void setTipoDoc(String tipoDoc) {
		this.tipoDoc = tipoDoc;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getTipoCliente() {
		return tipoCliente;
	}

	public void setTipoCliente(String tipoCliente) {
		this.tipoCliente = tipoCliente;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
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

	public String getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	 public String getBarrio() {
	        return barrio;
	 }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }
	@Override
	 public String toString() {
        return "BeanClienteSearch [idCliente=" + idCliente + ", nombre=" + nombre + ", telefono=" + telefono
                + ", email=" + email + ", domicilio=" + domicilio + ", tipoDoc=" + tipoDoc + ", documento=" + documento
                + ", tipoCliente=" + tipoCliente + ", apellido=" + apellido + ", calle=" + calle + ", numero=" + numero
                + ", piso=" + piso + ", dto=" + dto + ", codPost=" + codPost + ", localidad=" + localidad
                + ", provincia=" + provincia + ", pais=" + pais + ", ubicacion=" + ubicacion + ", usuario=" + usuario
                + ", barrio=" + barrio + ", codUbicacion=" + codUbicacion + "]";
    }
	
	
}
