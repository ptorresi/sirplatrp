package colecciones;

import java.io.Serializable;

public class Colecciones implements Serializable {

	private static final long serialVersionUID = 1L;

	public Colecciones() {
		
	}
	
	public static class Usuarios{
        public static final String NOMBRE_TABLA="usuarios";
        public static final String NOMBRE = "nombre";
        public static final String ID = "id_usuario";
        public static final String APELLIDO = "apellido";
        public static final String EMAIL = "email";
        public static final String CONTRASENIA = "pass";
        public static final String PERMISO = "tipo_permiso";
        public static final String EMPRESA = "id_empresa";
        public static final String UBICACION = "id_ubicacion";
        public static final String USERNAME = "user_name";
    }
	
	public static class Ubicaciones{
		public static final String NOMBRE_TABLA="ubicaciones";
		public static final String ID="id_ubicacion";
		public static final String CODIGO="cod_ubicacion";
		public static final String EMPRESA="id_empresa";
		public static final String NOMBRE="nombre_ubicacion";
	}
	
	public static class listaPrecios{
		public static final String NOMBRE_TABLA ="listaprecio";
		public static final String ID ="idlistaprecio";
		public static final String NOMBRE_LISTA ="nombre";
		public static final String FECHA_DE_CREACION= "fechaCreacion";
		public static final String ESTA_ACTIVA ="estado";
		public static final String ID_USUARIO ="idUsuario";
		public static final String ID_EMPRESA ="idEmpresa";
		public static final String ID_UBICACION ="idUbicacion";
		public static final String ES_FORMULA = "esformula"; 
		public static final String SIRVE_PARA_CALCULO = "sirveCalculo"; 
		public static final String CODIGO_LISTA = "codListaPrecio"; 
		
	}
	public static class listaPreciosDetalle{
		public static final String NOMBRE_TABLA ="listapreciodet";
		public static final String ID ="idlistapreciodet";
		public static final String ID_LISTA_PRECIO ="idlistaprecio";
		public static final String LIMITEMIN= "limitemin";
		public static final String LIMITEMAX ="limiteMax";
		public static final String TIPOMAGNITUD ="tipomagnitud";
		public static final String PRECIO ="precio";
		public static final String ESFRAGIL ="esfragil";
		public static final String IMPUESTO1="impuesto1";
		public static final String IMPUESTO2="impuesto2";
		public static final String PRECIO_FINAL = "precioTotal";
		public static final String FORMULA = "formula"; 

	}
	public static class servicio{
		public static final String NOMBRE_TABLA ="servicio";
		public static final String ID ="idservicio";
		public static final String NROSERVICIO ="nroservicio";
		public static final String IDCLIENTEREMITE = "idclienteremite";
		public static final String NOMBRECLIENTEREMITE ="nombreclienteremite";
		public static final String APELLIDOCLIENTEREMITE ="apellidoclienteremite";
		public static final String DOMICILIOCLIENTEREMITE ="domicilioclienteremite";
		public static final String EMAILCLIENTEREMITE ="emailclienteremite";
		public static final String TELEFONOCLIENTEREMITE="telefonoclienteremite";
		public static final String IDUBICACIONCLIENTEREMITE="idubicacionremitente";
		public static final String IDCLIENTEDESTINO = "idclientedestino";
		public static final String NOMBRECLIENTEDESTINO = "nombreclientedestino";
		public static final String APELLIDOCLIENTEDESTINO = "apellidoclientedestino";
		public static final String DOMICILIOCLIENTEDESTINO = "domicilioclientedestino";
		public static final String EMAILCLIENTEDESTINO = "emailclientedestino";
		public static final String TELEFONOCLIENTEDESTINO = "telefonoclientedestino";
		public static final String IDUBICACIONDESTINO = "idubicaciondestino";
		public static final String SEFRACCIONA = "sefracciona";
		public static final String ESTADODESPACHO = "estadodespacho";
		public static final String ESTADOCOBRO = "estadocobro";
		public static final String NOTA = "nota";
		public static final String USERNAME = "username";
		public static final String IDEMPRESA = "idempresa";
		public static final String PORCENTAJE_DESCUENTO = "alicdescuento";
		public static final String MONTO_DESCUENTO = "montodescuento";
		public static final String PORCENTAJE_SEGURO = "alicseguro";
		public static final String MONTO_SEGURO = "montoseguro";
		public static final String PORCENTAJE_IVA = "aliciva";
		public static final String MONTO_IVA = "montoiva";
		public static final String MONTO_SERVICIO = "montoservicio";
		public static final String CANTIDAD_BULTOS = "cantbultos";
		public static final String MONTO_TOTAL = "montototal";
		public static final String FECHA_SERVICIO = "fechasolicitud";
		public static final String CODIGO_RECORRIDO = "codigoRecorrido";
		public static final String ES_MUDANZA = "esmudanza";

		

	}
	
	public static class servicioDet{
		public static final String NOMBRE_TABLA ="servdet";
		public static final String ID ="idservdet";
		public static final String IDSERVICIO = "idservicio";
		public static final String LINEADETALLE ="lineadetalle";
		public static final String CANTIDAD ="cantidad";
		public static final String REFERENCIA ="referencia";
		public static final String DESCRIPCIONENVIO ="descripcionenvio";
		public static final String VALORDECLARADO="valordeclarado";
		public static final String PESO="peso";
		public static final String LARGO = "largo";
		public static final String ANCHO = "ancho";
		public static final String ALTO = "alto";
		public static final String VOLUMEN = "volumen";
		public static final String IDLISTAPRECIO = "idlistaprecio";
		public static final String PRECIOENVIO = "precioenvio";
		public static final String PORCENTAJESEGURO = "porcentajeseguro";
		public static final String MONTOSEGURO = "montoseguro";
		public static final String PORCENTAJEDTO = "porcentajedto";
		public static final String MONTODESCUENTO = "montodescuento";
		public static final String MONTOIVA = "montoiva";
		public static final String PORCENTAJEIVA = "porcentajeiva";
		public static final String MONTOMANUAL = "preciomanual";
		public static final String MONTOTOTAL = "montototal";
		public static final String SEDESPACHO = "sedespacho";
		public static final String SECOBRO = "secobro";
		public static final String IDEMPRESA = "idempresa";
		public static final String ID_LISTA_POR_PESO = "idlistapeso";
		public static final String ID_LISTA_POR_VOLUMEN = "idlistavol";
		public static final String ID_LISTA_POR_VALOR = "idlistavalor";
		public static final String PRECIO_POR_PESO = "preciopeso";
		public static final String PRECIO_POR_VOLUMEN = "preciovol";
		public static final String PRECIO_POR_VALOR = "preciovalor";
		public static final String CANTIDAD_BULTOS = "cantbultos";
		public static final String ES_FRAGIL = "esfragil";
		public static final String MONTO_CADETERIA = "montocadete"; 
		public static final String TIPO_CADETERIA = "tipocadete"; 
		public static final String PRECIO_POR_FORMULA = "precioformula";
		public static final String ID_LISTA_POR_FORMULA = "idlistaformula";
		public static final String ID_ORIGEN = "idclienteremite";
		public static final String ORIGEN = "nombreclienteremite";
		public static final String ID_GRUPO = "idgrupo";
		public static final String ES_PRINCIPAL = "principalengrupo";
		public static final String MONTOEMBALAJE = "montoembalaje";
		public static final String NRO_COMPROBANTE = "nrocomprobante";
		public static final String MONTO_POR_BULTO = "montoporbulto";

	}
	//TODO Hacer Coleccion para listaPreciosDetalle

	public static class Empresas{
		public static final String NOMBRE_TABLA="empresas";
		public static final String ID="id_empresa";
		public static final String NOMBRE="nombre";
		public static final String CODIGO="identificador";
		public static final String DOMICILIO = "domicilio";
		public static final String LOCALIDAD = "localidad";
		public static final String PROVINCIA = "provincia";
		public static final String PAIS = "pais";
		public static final String TELEFONO = "telefono";
		public static final String EMAIL = "email";
		public static final String CODIGO_POSTAL = "codpos";
		public static final String RAZON_SOCIAL = "razonsocial";
		public static final String SITIO_WEB =  "website";
	}
	
	public static class Clientes{
		public static final String NOMBRE_TABLA="clientes";
		public static final String ID="idCliente";				  
		public static final String NOMBRE="Nombre";
		public static final String APELLIDO="Apellido";
		public static final String TELEFONO="Telefono";
		public static final String EMAIL="Email";
		public static final String CALLE="Calle";
		public static final String NUMERO="Numero";
		public static final String PISO="Piso";
		public static final String DEPARTAMENTO="Dto";
		public static final String CODIGO_POSTAL="CodPost";
		public static final String LOCALIDAD="Localidad";
		public static final String PROVINCIA="Provincia";
		public static final String PAIS="Pais";
		public static final String CONDICION_IVA="CondicionIva";
		public static final String DOCUMENTO="Documento";
		public static final String NOMBRE_COMERCIAL="NombreFantasia";
		public static final String TIPO_DOCUMENTO="TipoDoc";
		public static final String EMPRESA = "id_empresa"; 
		public static final String UBICACION = "id_Ubicacion";
		public static final String USUARIO = "userName";
		public static final String TIPO_CLIENTE = "tipoCliente";
		public static final String BARRIO = "barrio";
		public static final String CODBUICACIONCLIENTE = "codUbicacionCliente";


	}		  
	
	public static class moviles {
		public static final String NOMBRE_TABLA="moviles";
		public static final String ID ="idMovil";
		public static final String MARCA="Marca";
		public static final String MODELO = "Modelo";
		public static final String DESCRIPCION ="Descripcion";
		public static final String PATENTE ="Patente";
		public static final String TARA = "Tara";
		public static final String CARGA_MAX ="CargaMax";
		public static final String NRO_BIEN	="NroBien";
		public static final String UBICACION ="IdUbicacion";
		public static final String USUARIO ="UserName";
		public static final String EMPRESA ="IdEmpresa";
				  

	}
	
	public static class choferes {
		public static final String NOMBRE_TABLA="choferes";
		public static final String ID = "idChoferes";
		public static final String NOMBRE = "Nombre";
		public static final String APELLIDO ="Apellido";
		public static final String NUMERO_REGISTRO  ="NroRegistro";
		public static final String CATEGORIA_REGISTRO ="Categoria";
		public static final String VENCIMIENTO_REGISTRO ="Vencimiento";
		public static final String TELEFONO = "Telefono";
		public static final String EMAIL ="Email";
		public static final String CALLE ="Calle";
		public static final String NUMERO ="Numero";
		public static final String PISO ="Piso";
		public static final String DTO ="Dto";
		public static final String CODIGO_POSTAL ="CodPost";
		public static final String LOCALIDAD ="Localidad";
		public static final String PROVINCIA ="Provincia";
		public static final String PAIS ="Pais";
		public static final String UBICACION ="IdUbicacion";
		public static final String USERNAME ="UserName";
		public static final String EMPRESA ="IdEmpresa";
				 
	}
	
	public static class configuracion{
		// Nombre de la tabla
	    public static final String NOMBRE_TABLA = "configuracion";

	    // Columnas de la tabla
	    public static final String ID_CONFIGURACION = "idconfiguracion";
	    public static final String NOMBRE_CONFIGURACION = "nombreconfiguracion";
	    public static final String VALOR_CONFIGURABLE = "valorconfigurable";
	    public static final String DESCRIPCION = "descripcion";
	    public static final String CODIGO_CONFIGURACION = "codigoconfiguracion";
	    public static final String ID_EMPRESA = "idempresa";
	    public static final String ID_UBICACION="idubicacion";
	    public static final String CODIGO_UBICACION = "cod_ubicacion";
	
	    public static final String INICIO_TALONARIO = "iniciotalonario";
	    public static final String FINAL_TALONARIO = "fintalonario";
	    public static final String CANTIDAD_COPIAS = "cantcopiasimpre";
	    public static final String FECHA_VTO_TALONARIO = "fechavtotalonario";
	    public static final String ESTA_HABILITADO = "habilitado";
	    
	    public static final String SUCURSAL = "numerosucursaltalonario";
	    public static final String LETRA_TALONARIO = "letratalonario";
	}
	
	
	public static class bultos{
		public static final String NOMBRE_TABLA = "bultos";
		
		public static final String ID = "idbultos"; 
		public static final String ID_SERVICIO = "idservicio"; 
		public static final String ID_SERVDET = "idservdet"; 
		public static final String ID_ORDEN_CARGA = "idordencarga"; 
		public static final String ID_ORDEN_CARGA_DET="idordencargadet"; 
		public static final String ID_EMPRESA="idempresa"; 
		public static final String ID_UBICACION="idubicacion";
		public static final String NRO_COMPROBANTE = "nrocomprobante";
		public static final String ESTADO = "estadodespacho";
		public static final String VALOR_DECLARADO = "valordeclarado";
		public static final String PESO = "peso";
		public static final String VOLUMEN = "volumen";
		public static final String PRECIO_ENVIO = "precioenvio";
		public static final String MONTO_SEGURO = "montoseguro";
	}
	
	public static class OrdenCarga {
		public static final String NOMBRE_TABLA = "ordencarga";
		public static final String ID_ORDENCARGA = "idordencarga";
		public static final String ID_MOVIL = "idmovil";
		public static final String ID_CHOFER = "idchofer";
		public static final String CODIGO_ORDENCARGA = "codigoordencarga";
		public static final String MARCA = "marca";
		public static final String MODELO = "modelo";
		public static final String PATENTE = "patente";
		public static final String NRO_BIEN = "nrobien";
		public static final String LLEVA_SEMI = "llevasemi";
		public static final String ID_MOVIL_SEMI = "idmovilsemi";
		public static final String MARCA_SEMI = "marcasemi";
		public static final String MODELO_SEMI = "modelosemi";
		public static final String PATENTE_SEMI = "patentesemi";
		public static final String NRO_BIEN_SEMI = "nrobiensemi";
		public static final String NOMBRE_CHOFER = "nombrechofer";
		public static final String FECHA_CIERRE = "fechacierre";
		public static final String USERNAME_APERTURA = "usernameapertura";
		public static final String USERNAME_CIERRE = "usernamecierre";
		public static final String ESTADO = "estado";
		public static final String ID_EMPRESA = "idempresa";
		public static final String FECHA_APERTURA = "fechaapertura";
		public static final String ID_UBICACION_ORIGEN = "idubicacionorigen";
		public static final String ID_UBICACION_DESTINO = "idubicaciondestino";
		public static final String COD_UBICACION_ORIGEN = "codubicacionorigen";
		public static final String COD_UBICACION_DESTINO = "codubicaciondestino";
		public static final String NOTA = "nota";
		public static final String PRECIO_TOTAL_DECLARADO = "preciototaldeclarado";
		public static final String PRECIO_TOTAL_SEGURO = "preciototalseguro";
	}
	
	public static class OrdenCargaDet {
		public static final String NOMBRE_TABLA = "ordencargadet";
		public static final String ID = "idordencargadet";
		public static final String ID_ORDEN_CARGA = "idordencarga";
		public static final String ID_SERVICIO_DET = "idserviciodet";
		public static final String CANTIDAD = "cantidad";
		public static final String ID_SERVICIO = "idservicio";
		public static final String SE_ENTREGO = "seentrego";
		public static final String FECHA_ENTREGA = "fechaentrega";
		public static final String OBSERVACIONES = "observaciones";
		public static final String PERSONA_RECIBO = "recibio";
		public static final String DOCUMENTO_RECIBO = "documento";
		public static final String TIPO_DOCUMENTO_RECIBO = "tipodni";
		public static final String ID_BULTO = "idbulto";
		public static final String VALOR_DECLARADO = "valordeclarado";
		public static final String ID_CIENTE = "idcliente";
		public static final String PESO = "peso";
		public static final String VOLUMEN = "volumen";
		public static final String MONTO_SERVICIO = "montoservicio";
		public static final String MONTO_SEGURO="montoseguro";
		public static final String FECHA_DESPACHO="fechadespacho";
		public static final String USUARIO_QUE_RECIBE="usuariorecepcion";
		public static final String FECHA_RECEPCION = "fecharecepcion";
		public static final String ID_UBICACION_RECEPCION = "idubicacionrecepcion";
		public static final String CODIGO_UBICACION_RECEPCION = "codubicacionrecepcion";
		public static final String USUARIO_QUE_ENVIA="usuariodespacho";
		public static final String ID_UBICACION_DESPACHO="idubicaciondespacho";
		public static final String CODIGO_UBICACION_DESPACHO="codubicaciondespacho";
	}
	
	public static final Integer TIPOPERMISO_ADMINISTRADOR = 1;
	public static final Integer TIPOPERMISO_SUPERUSUARIO = 2;
	public static final Integer TIPOPERMISO_USUARIO = 3;
	public static final Integer TIPOPERMISO_CONSULTA = 4;
	public static final Integer TIPOPERMISO_LISTAFORMULA = 5;
	
	public static final String NUEVO_SERVICIO = "NUEVOSERVICIO";
	public static final String NUEVO_DESPACHO = "ORDENDESPACHO";
	
	public static final Integer PESO = 2;
	public static final Integer VOLUMEN = 1;
	public static final Integer VALOR = 3;
	
	public static final String SEGURO = "SEG";
	public static final String DESCUENTO = "DES";
	public static final String IVA = "IVA";
	
	public static final String TIPO_ENTREGA_TOTAL = "TOT";
	public static final String TIPO_ENTREGA_INDIVIDUAL = "IND";
	
	public static final String ESTADO_DESPACHO_PENDIENTE = "P";
	public static final String ESTADO_DESPACHO_CAMINO = "C";
	public static final String ESTADO_DESPACHO_RECIBIDO = "R";
	
	public enum ESTADO_SERVICIO{
		Pendiente("P","P"),
		Despachandose("D","D"),
		EnCamino("C","F"),
		Realizado("R","R");

		private final String letra;
	    private final String nombreCampo;
		
		
		ESTADO_SERVICIO(String letra, String nombreCampo) {
			this.letra = letra;
			this.nombreCampo = nombreCampo;
		}


		public String getLetra() {
			return letra;
		}


		public String getNombreCampo() {
			return nombreCampo;
		}
		
		
	}
	
}
//let uno = 1  //Volumen
//let dos = 2 //peso
//let tres = 3 //valor