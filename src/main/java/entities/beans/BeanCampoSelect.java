package entities.beans;

import java.io.Serializable;

public class BeanCampoSelect implements Serializable {
	
	private String campoId;
	private String campoValor;
	

	public BeanCampoSelect() {
		// TODO Auto-generated constructor stub
	}


	public String getCampoId() {
		return campoId;
	}


	public void setCampoId(String campoId) {
		this.campoId = campoId;
	}


	public String getCampoValor() {
		return campoValor;
	}


	public void setCampoValor(String campoValor) {
		this.campoValor = campoValor;
	}


	@Override
	public String toString() {
		return "BeanCampoSelect [campoId=" + campoId + ", campoValor=" + campoValor + "]";
	}

	
}
