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
	private boolean esformula;
	private boolean sirveCalculo;
	private String codListaPrecio;
	
	public ListaPrecio() {
		
	}

	public ListaPrecio(String idListaPrecio, String nombreLista, Date fechaCreacion, boolean estado, Usuario usuario,
			Empresa empresa, Ubicacion ubicacion, boolean esformula, boolean sirveCalculo, String codListaPrecio) {
		this.idListaPrecio = idListaPrecio;
		this.nombreLista = nombreLista;
		this.fechaCreacion = fechaCreacion;
		this.estado = estado;
		this.usuario = usuario;
		this.empresa = empresa;
		this.ubicacion = ubicacion;
		this.esformula = esformula;
		this.sirveCalculo = sirveCalculo;
		this.codListaPrecio = codListaPrecio;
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

	public boolean isEstado() {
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

	public boolean isEsformula() {
		return esformula;
	}

	public void setEsformula(boolean esformula) {
		this.esformula = esformula;
	}

	public boolean isSirveCalculo() {
		return sirveCalculo;
	}

	public void setSirveCalculo(boolean sirveCalculo) {
		this.sirveCalculo = sirveCalculo;
	}

	public String getCodListaPrecio() {
		return codListaPrecio;
	}

	public void setCodListaPrecio(String codListaPrecio) {
		this.codListaPrecio = codListaPrecio;
	}

	@Override
	public String toString() {
		return "ListaPrecio [idListaPrecio=" + idListaPrecio + ", nombreLista=" + nombreLista + ", fechaCreacion="
				+ fechaCreacion + ", estado=" + estado + ", usuario=" + usuario + ", empresa=" + empresa
				+ ", ubicacion=" + ubicacion + ", esformula=" + esformula + ", sirveCalculo=" + sirveCalculo
				+ ", codListaPrecio=" + codListaPrecio + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codListaPrecio, empresa, esformula, estado, fechaCreacion, idListaPrecio, nombreLista,
				sirveCalculo, ubicacion, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ListaPrecio other = (ListaPrecio) obj;
		return Objects.equals(codListaPrecio, other.codListaPrecio) && Objects.equals(empresa, other.empresa)
				&& esformula == other.esformula && estado == other.estado
				&& Objects.equals(fechaCreacion, other.fechaCreacion)
				&& Objects.equals(idListaPrecio, other.idListaPrecio) && Objects.equals(nombreLista, other.nombreLista)
				&& sirveCalculo == other.sirveCalculo && Objects.equals(ubicacion, other.ubicacion)
				&& Objects.equals(usuario, other.usuario);
	}

	
	
	
}
