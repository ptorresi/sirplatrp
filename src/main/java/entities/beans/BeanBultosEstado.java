package entities.beans;

import java.io.Serializable;
import java.sql.Date;

public class BeanBultosEstado extends BeanBultosRecepcion implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String codigoEnvio;
	private int seEntrego;
	
	public BeanBultosEstado(String codigoEnvio, int seEntrego) {
		super();
		this.codigoEnvio = codigoEnvio;
		this.seEntrego = seEntrego;
	}
	
	public BeanBultosEstado() {
		super();
		
	}

	/**
	 * @return the codigoEnvio
	 */
	public String getCodigoEnvio() {
		return codigoEnvio;
	}

	/**
	 * @param codigoEnvio the codigoEnvio to set
	 */
	public void setCodigoEnvio(String codigoEnvio) {
		this.codigoEnvio = codigoEnvio;
	}

	/**
	 * @return the seEntrego
	 */
	public int getSeEntrego() {
		return seEntrego;
	}

	/**
	 * @param seEntrego the seEntrego to set
	 */
	public void setSeEntrego(int seEntrego) {
		this.seEntrego = seEntrego;
	}

	@Override
	public String toString() {
		return "BeanBultosEstado [ codigoEnvio=" + codigoEnvio + ", seEntrego=" + seEntrego + "]";
	}
	
	
	

}
