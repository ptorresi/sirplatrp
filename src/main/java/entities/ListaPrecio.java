package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class ListaPrecio implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String idListaPrecio;
	private String nombreLista;
	private Date fechaCreacion;
	private boolean estado;
	private Usuario usuario;
	private Empresa empresa;
	private Ubicacion ubicacion;
	
	public ListaPrecio() {
		
	}

	public ListaPrecio(String idListaPrecio, String nombreLista, Date fechaCreacion, boolean estado, Usuario usuario,
			Empresa empresa, Ubicacion ubicacion) {
		
		this.idListaPrecio = idListaPrecio;
		this.nombreLista = nombreLista;
		this.fechaCreacion = fechaCreacion;
		this.estado = estado;
		this.usuario = usuario;
		this.empresa = empresa;
		this.ubicacion = ubicacion;
	}

	public ListaPrecio(String nombreLista, Date fechaCreacion, boolean estado, Usuario usuario, Empresa empresa,
			Ubicacion ubicacion) {
		
		this.nombreLista = nombreLista;
		this.fechaCreacion = fechaCreacion;
		this.estado = estado;
		this.usuario = usuario;
		this.empresa = empresa;
		this.ubicacion = ubicacion;
	}

	public ListaPrecio(String idListaPrecio) {
		
		this.idListaPrecio = idListaPrecio;
	}

	public String getIdListaPrecio() {
		return idListaPrecio;
	}

	public void setIdListaPrecio(String idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}

	public String getNombreLista() {
		return nombreLista;
	}

	public void setNombreLista(String nombreLista) {
		this.nombreLista = nombreLista;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public boolean getEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Empresa getEmpresa() {
		return empresa;
	}

	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}

	public Ubicacion getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(Ubicacion ubicacion) {
		this.ubicacion = ubicacion;
	}

	
	@Override
	public int hashCode() {
		return Objects.hash(empresa, estado, fechaCreacion, idListaPrecio, nombreLista, ubicacion, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof ListaPrecio)) {
			return false;
		}
		ListaPrecio other = (ListaPrecio) obj;
		return Objects.equals(empresa, other.empresa) && estado == other.estado
				&& Objects.equals(fechaCreacion, other.fechaCreacion)
				&& Objects.equals(idListaPrecio, other.idListaPrecio) && Objects.equals(nombreLista, other.nombreLista)
				&& Objects.equals(ubicacion, other.ubicacion) && Objects.equals(usuario, other.usuario);
	}

	@Override
	public String toString() {
		return "ListaPrecio [idListaPrecio=" + idListaPrecio + ", nombreLista=" + nombreLista + ", fechaCreacion="
				+ fechaCreacion + ", estado=" + estado + ", usuario=" + usuario + ", empresa=" + empresa
				+ ", ubicacion=" + ubicacion + "]";
	}
	
	
	
	
	
	
}
