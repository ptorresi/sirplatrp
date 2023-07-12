package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class OrdenCarga implements Serializable {
	
	    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
		private String idordencarga;
	    private String idmovil;
	    private String idchofer;
	    private String codigoordencarga;
	    private String marca;
	    private String modelo;
	    private String patente;
	    private String nrobien;
	    private Boolean llevasemi;
	    private String idmovilsemi;
	    private String marcasemi;
	    private String modelosemi;
	    private String patentesemi;
	    private String nrobiensemi;
	    private String nombrechofer;
	    private Date fechacierre;
	    private String usernameapertura;
	    private String usernamecierre;
	    private String estado;
	    private String idempresa;
	    private Date fechaapertura;
	    private String idubicacionorigen;
	    private String idubicaciondestino;
	    private String codubicacionorigen;
	    private String codubicaciondestino;
	    private String nota;
	    private double preciototaldeclarado;
	    private double preciototalseguro;
	    
		public OrdenCarga() {
		}

		public OrdenCarga(String idordencarga, String idmovil, String idchofer, String codigoordencarga, String marca,
				String modelo, String patente, String nrobien, Boolean llevasemi, String idmovilsemi, String marcasemi,
				String modelosemi, String patentesemi, String nrobiensemi, String nombrechofer, Date fechacierre,
				String usernameapertura, String usernamecierre, String estado, String idempresa, Date fechaapertura,
				String idubicacionorigen, String idubicaciondestino, String codubicacionorigen,
				String codubicaciondestino, String nota, double preciototaldeclarado, double preciototalseguro) {
			this.idordencarga = idordencarga;
			this.idmovil = idmovil;
			this.idchofer = idchofer;
			this.codigoordencarga = codigoordencarga;
			this.marca = marca;
			this.modelo = modelo;
			this.patente = patente;
			this.nrobien = nrobien;
			this.llevasemi = llevasemi;
			this.idmovilsemi = idmovilsemi;
			this.marcasemi = marcasemi;
			this.modelosemi = modelosemi;
			this.patentesemi = patentesemi;
			this.nrobiensemi = nrobiensemi;
			this.nombrechofer = nombrechofer;
			this.fechacierre = fechacierre;
			this.usernameapertura = usernameapertura;
			this.usernamecierre = usernamecierre;
			this.estado = estado;
			this.idempresa = idempresa;
			this.fechaapertura = fechaapertura;
			this.idubicacionorigen = idubicacionorigen;
			this.idubicaciondestino = idubicaciondestino;
			this.codubicacionorigen = codubicacionorigen;
			this.codubicaciondestino = codubicaciondestino;
			this.nota = nota;
			this.preciototaldeclarado = preciototaldeclarado;
			this.preciototalseguro = preciototalseguro;
		}

		public OrdenCarga(String idordencarga) {
			this.idordencarga = idordencarga;
		}

		public OrdenCarga(String idmovil, String idchofer, String codigoordencarga, String marca, String modelo,
				String patente, String nrobien, Boolean llevasemi, String idmovilsemi, String marcasemi,
				String modelosemi, String patentesemi, String nrobiensemi, String nombrechofer, Date fechacierre,
				String usernameapertura, String usernamecierre, String estado, String idempresa, Date fechaapertura,
				String idubicacionorigen, String idubicaciondestino, String codubicacionorigen,
				String codubicaciondestino, String nota, double preciototaldeclarado, double preciototalseguro) {
			this.idmovil = idmovil;
			this.idchofer = idchofer;
			this.codigoordencarga = codigoordencarga;
			this.marca = marca;
			this.modelo = modelo;
			this.patente = patente;
			this.nrobien = nrobien;
			this.llevasemi = llevasemi;
			this.idmovilsemi = idmovilsemi;
			this.marcasemi = marcasemi;
			this.modelosemi = modelosemi;
			this.patentesemi = patentesemi;
			this.nrobiensemi = nrobiensemi;
			this.nombrechofer = nombrechofer;
			this.fechacierre = fechacierre;
			this.usernameapertura = usernameapertura;
			this.usernamecierre = usernamecierre;
			this.estado = estado;
			this.idempresa = idempresa;
			this.fechaapertura = fechaapertura;
			this.idubicacionorigen = idubicacionorigen;
			this.idubicaciondestino = idubicaciondestino;
			this.codubicacionorigen = codubicacionorigen;
			this.codubicaciondestino = codubicaciondestino;
			this.nota = nota;
			this.preciototaldeclarado = preciototaldeclarado;
			this.preciototalseguro = preciototalseguro;
		}

		public String getIdordencarga() {
			return idordencarga;
		}

		public void setIdordencarga(String idordencarga) {
			this.idordencarga = idordencarga;
		}

		public String getIdmovil() {
			return idmovil;
		}

		public void setIdmovil(String idmovil) {
			this.idmovil = idmovil;
		}

		public String getIdchofer() {
			return idchofer;
		}

		public void setIdchofer(String idchofer) {
			this.idchofer = idchofer;
		}

		public String getCodigoordencarga() {
			return codigoordencarga;
		}

		public void setCodigoordencarga(String codigoordencarga) {
			this.codigoordencarga = codigoordencarga;
		}

		public String getMarca() {
			return marca;
		}

		public void setMarca(String marca) {
			this.marca = marca;
		}

		public String getModelo() {
			return modelo;
		}

		public void setModelo(String modelo) {
			this.modelo = modelo;
		}

		public String getPatente() {
			return patente;
		}

		public void setPatente(String patente) {
			this.patente = patente;
		}

		public String getNrobien() {
			return nrobien;
		}

		public void setNrobien(String nrobien) {
			this.nrobien = nrobien;
		}

		public Boolean getLlevasemi() {
			return llevasemi;
		}

		public void setLlevasemi(Boolean llevasemi) {
			this.llevasemi = llevasemi;
		}

		public String getIdmovilsemi() {
			return idmovilsemi;
		}

		public void setIdmovilsemi(String idmovilsemi) {
			this.idmovilsemi = idmovilsemi;
		}

		public String getMarcasemi() {
			return marcasemi;
		}

		public void setMarcasemi(String marcasemi) {
			this.marcasemi = marcasemi;
		}

		public String getModelosemi() {
			return modelosemi;
		}

		public void setModelosemi(String modelosemi) {
			this.modelosemi = modelosemi;
		}

		public String getPatentesemi() {
			return patentesemi;
		}

		public void setPatentesemi(String patentesemi) {
			this.patentesemi = patentesemi;
		}

		public String getNrobiensemi() {
			return nrobiensemi;
		}

		public void setNrobiensemi(String nrobiensemi) {
			this.nrobiensemi = nrobiensemi;
		}

		public String getNombrechofer() {
			return nombrechofer;
		}

		public void setNombrechofer(String nombrechofer) {
			this.nombrechofer = nombrechofer;
		}

		public Date getFechacierre() {
			return fechacierre;
		}

		public void setFechacierre(Date fechacierre) {
			this.fechacierre = fechacierre;
		}

		public String getUsernameapertura() {
			return usernameapertura;
		}

		public void setUsernameapertura(String usernameapertura) {
			this.usernameapertura = usernameapertura;
		}

		public String getUsernamecierre() {
			return usernamecierre;
		}

		public void setUsernamecierre(String usernamecierre) {
			this.usernamecierre = usernamecierre;
		}

		public String getEstado() {
			return estado;
		}

		public void setEstado(String estado) {
			this.estado = estado;
		}

		public String getIdempresa() {
			return idempresa;
		}

		public void setIdempresa(String idempresa) {
			this.idempresa = idempresa;
		}

		public Date getFechaapertura() {
			return fechaapertura;
		}

		public void setFechaapertura(Date fechaapertura) {
			this.fechaapertura = fechaapertura;
		}

		public String getIdubicacionorigen() {
			return idubicacionorigen;
		}

		public void setIdubicacionorigen(String idubicacionorigen) {
			this.idubicacionorigen = idubicacionorigen;
		}

		public String getIdubicaciondestino() {
			return idubicaciondestino;
		}

		public void setIdubicaciondestino(String idubicaciondestino) {
			this.idubicaciondestino = idubicaciondestino;
		}

		public String getCodubicacionorigen() {
			return codubicacionorigen;
		}

		public void setCodubicacionorigen(String codubicacionorigen) {
			this.codubicacionorigen = codubicacionorigen;
		}

		public String getCodubicaciondestino() {
			return codubicaciondestino;
		}

		public void setCodubicaciondestino(String codubicaciondestino) {
			this.codubicaciondestino = codubicaciondestino;
		}

		public String getNota() {
			return nota;
		}

		public void setNota(String nota) {
			this.nota = nota;
		}

		public double getPreciototaldeclarado() {
			return preciototaldeclarado;
		}

		public void setPreciototaldeclarado(double preciototaldeclarado) {
			this.preciototaldeclarado = preciototaldeclarado;
		}

		public double getPreciototalseguro() {
			return preciototalseguro;
		}

		public void setPreciototalseguro(double preciototalseguro) {
			this.preciototalseguro = preciototalseguro;
		}

		@Override
		public int hashCode() {
			return Objects.hash(codigoordencarga, codubicaciondestino, codubicacionorigen, estado, fechaapertura,
					fechacierre, idchofer, idempresa, idmovil, idmovilsemi, idordencarga, idubicaciondestino,
					idubicacionorigen, llevasemi, marca, marcasemi, modelo, modelosemi, nombrechofer, nota, nrobien,
					nrobiensemi, patente, patentesemi, preciototaldeclarado, preciototalseguro, usernameapertura,
					usernamecierre);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			OrdenCarga other = (OrdenCarga) obj;
			return Objects.equals(codigoordencarga, other.codigoordencarga)
					&& Objects.equals(codubicaciondestino, other.codubicaciondestino)
					&& Objects.equals(codubicacionorigen, other.codubicacionorigen)
					&& Objects.equals(estado, other.estado) && Objects.equals(fechaapertura, other.fechaapertura)
					&& Objects.equals(fechacierre, other.fechacierre) && Objects.equals(idchofer, other.idchofer)
					&& Objects.equals(idempresa, other.idempresa) && Objects.equals(idmovil, other.idmovil)
					&& Objects.equals(idmovilsemi, other.idmovilsemi)
					&& Objects.equals(idordencarga, other.idordencarga)
					&& Objects.equals(idubicaciondestino, other.idubicaciondestino)
					&& Objects.equals(idubicacionorigen, other.idubicacionorigen)
					&& Objects.equals(llevasemi, other.llevasemi) && Objects.equals(marca, other.marca)
					&& Objects.equals(marcasemi, other.marcasemi) && Objects.equals(modelo, other.modelo)
					&& Objects.equals(modelosemi, other.modelosemi) && Objects.equals(nombrechofer, other.nombrechofer)
					&& Objects.equals(nota, other.nota) && Objects.equals(nrobien, other.nrobien)
					&& Objects.equals(nrobiensemi, other.nrobiensemi) && Objects.equals(patente, other.patente)
					&& Objects.equals(patentesemi, other.patentesemi)
					&& Double.doubleToLongBits(preciototaldeclarado) == Double
							.doubleToLongBits(other.preciototaldeclarado)
					&& Double.doubleToLongBits(preciototalseguro) == Double.doubleToLongBits(other.preciototalseguro)
					&& Objects.equals(usernameapertura, other.usernameapertura)
					&& Objects.equals(usernamecierre, other.usernamecierre);
		}

		@Override
		public String toString() {
			return "OrdenCarga [idordencarga=" + idordencarga + ", idmovil=" + idmovil + ", idchofer=" + idchofer
					+ ", codigoordencarga=" + codigoordencarga + ", marca=" + marca + ", modelo=" + modelo
					+ ", patente=" + patente + ", nrobien=" + nrobien + ", llevasemi=" + llevasemi + ", idmovilsemi="
					+ idmovilsemi + ", marcasemi=" + marcasemi + ", modelosemi=" + modelosemi + ", patentesemi="
					+ patentesemi + ", nrobiensemi=" + nrobiensemi + ", nombrechofer=" + nombrechofer + ", fechacierre="
					+ fechacierre + ", usernameapertura=" + usernameapertura + ", usernamecierre=" + usernamecierre
					+ ", estado=" + estado + ", idempresa=" + idempresa + ", fechaapertura=" + fechaapertura
					+ ", idubicacionorigen=" + idubicacionorigen + ", idubicaciondestino=" + idubicaciondestino
					+ ", codubicacionorigen=" + codubicacionorigen + ", codubicaciondestino=" + codubicaciondestino
					+ ", nota=" + nota + ", preciototaldeclarado=" + preciototaldeclarado + ", preciototalseguro="
					+ preciototalseguro + "]";
		}

	    
	
	
	
}
