package entities;
import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

public class Servicio implements Serializable  {
	private static final long serialVersionUID = 1L;
	
	private String idServicio;
	private String idClienteRemite;
	private String nombreClienteRemite;
	private String apellidoClienteRemite;
	private String domicilioClienteRemite;
	private String emailClienteRemite;
	private String telefonoClienteRemite;
	private String idUbicacionClienteRemite;
	private String idClienteDestino;
	private String nombreClienteDestino;
	private String apellidoClienteDestino;
	private String domicilioClienteDestino;
	private String emailClienteDestino;
	private String telefonoClienteDestino;
	private String idUbicacionDestino;
	private Boolean seFracciona;
	private	String estadoDespacho;
	private String estadoCobro;
	private String nota;
	private String username;
	private String idempresa;
}
