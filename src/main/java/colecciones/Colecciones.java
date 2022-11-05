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
}
