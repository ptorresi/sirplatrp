package entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class ServicioDet implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String idServDet;
	private String idServicio;
	private String lineaDetalle;
	private Double cantidad;
	private String referencia;
	private String descripcionenvio;
	private Double valorDeclarado;
	private Double peso;
	private Double largo;
	private Double ancho;
	private Double alto;
	private String volumen;
	private String idListaPrecio;
	private Double precioEnvio;
	private Double porcentajeSeguro;
	private Double montoSeguro;
	private Double porcentajeDto;
	private Double montoDescuento;
	private Double montoTotal;
	private Boolean seDespacho;
	private Boolean seCobro; 
	private String idEmpresa;
	
	

}