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

	}
	
	//TODO Hacer Coleccion para listaPreciosDetalle

	public static class Empresas{
		public static final String NOMBRE_TABLA="empresas";
		public static final String ID="id_empresa";
		public static final String NOMBRE="nombre";
		public static final String CODIGO="identificador";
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
	}
	
	
	public static final Integer TIPOPERMISO_ADMINISTRADOR = 1;
	public static final Integer TIPOPERMISO_SUPERUSUARIO = 2;
	public static final Integer TIPOPERMISO_USUARIO = 3;
	
	public static final String NUEVO_SERVICIO = "NUEVOSERVICIO";
	public static final String NUEVO_DESPACHO = "NUEVODESPACHO";
}
