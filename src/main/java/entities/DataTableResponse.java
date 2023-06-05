package entities;

import java.util.List;
import entities.beans.*;

@SuppressWarnings("hiding")
public class DataTableResponse<BeanCliente> {
	private int draw;
    private long recordsTotal;
    private long recordsFiltered;
    private List<BeanCliente> data;
    
	

	public DataTableResponse() {
	}

	public DataTableResponse(int draw, long recordsTotal, long recordsFiltered, List<BeanCliente> data) {
		this.draw = draw;
		this.recordsTotal = recordsTotal;
		this.recordsFiltered = recordsFiltered;
		this.data = (List<BeanCliente>) data;
	}

	public int getDraw() {
		return draw;
	}

	public void setDraw(int draw) {
		this.draw = draw;
	}

	public long getRecordsTotal() {
		return recordsTotal;
	}

	public void setRecordsTotal(long recordsTotal) {
		this.recordsTotal = recordsTotal;
	}

	public long getRecordsFiltered() {
		return recordsFiltered;
	}

	public void setRecordsFiltered(long recordsFiltered) {
		this.recordsFiltered = recordsFiltered;
	}

	public List<BeanCliente> getData() {
		return data;
	}

	@SuppressWarnings("unchecked")
	public void setData(List<entities.beans.BeanCliente> clientes) {
		this.data = (List<BeanCliente>) clientes;
	}
	
    
	
    

}
