/**
 * 
 */
var mnuIdUser = document.getElementById('idUser').value;
var btnNuevaOrden = document.getElementById('llamadorNuevaOrdenTransporte');
var tipoABM = document.getElementById('tipoABM');
var nroEnvio = document.getElementById('nroEnvio');
var fechaEnvio = document.getElementById('fechaEnvio');
var cardDetDespacho = document.getElementById('cardDetDespacho');
var contFila = 1
var tipoBusquedaUbi = document.getElementById('modTipoBusquedaUbi');
var tipoBusquedaMovil = document.getElementById('modTipoBusquedaMovil');
var tipoBusquedaChofer = document.getElementById('modTipoBusquedaChofer');
var envioOrigen = document.getElementById('envioOrigen');
var envioDestino = document.getElementById('envioDestino');
var objUbicacionDestino = new Object();
var objUbicacionOrigen=new Object();
var txtEnvioCamion = document.getElementById('txtEnvioCamion');
var txtEnvioAcoplado = document.getElementById('txtEnvioAcoplado');
var objCamion = new Object();
var objAcoplado = new Object();
var txtEnvioChofer = document.getElementById('txtEnvioChofer')
var objChofer = new Object();



function mostrarNuevoFormDespacho(){
	
	tipoABM='A';
	let cadenaFecha = '/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=NUEVAFECHA';
	let cadenaNroDespacho = '/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=NUEVONUMERODESPACHO';
	
	respuestaFecha = fetch(cadenaFecha);
	valorFecha = respuestaFecha.Json();
	
	respuestaNro=fetch(cadenaNroDespacho);
	valorNro=respuestaNro.Json();
	
	console.log(valorFecha);
	console.log(valorNro);
	
}


function pasarTipoBusqueda(tipo){	
	tipoBusquedaUbi.value=tipo;
}

function pasarTipoBusquedaCamion(tipo){
	tipoBusquedaMovil.value=tipo;
}

function pasarTipoBusquedaChofer(tipo){
	tipoBusquedaChofer.value=tipo;
}

function seleccionUbicacion(data){
	
	switch(tipoBusquedaUbi.value){
		case "ORI":
			cargarDatosUbicacion(objUbicacionOrigen, data);		
			envioOrigen.value=objUbicacionOrigen.codUbicacion + " - " + objUbicacionOrigen.nombreUbicacion ;
			break;
		case "DES":
			cargarDatosUbicacion(objUbicacionDestino, data);
			envioDestino.value=	objUbicacionDestino.codUbicacion + " - " + objUbicacionDestino.nombreUbicacion ;	
			break;
	}
}

function cargarDatosUbicacion(obj,data){
	obj.idUbicacion = data['idUbicacion'];
	obj.nombreUbicacion = data['nombreUbicacion'] ;
	obj.codUbicacion = data['codUbicacion'];
	obj.idEmpresa = data['idEmpresa'];

}

function seleccionMovil(data){
	switch(tipoBusquedaMovil.value){
		case "CAM":
			cargarDatosCamion (objCamion, data);
			txtEnvioCamion.value = objCamion.descripcion;
			break;
		case "ACO":
			cargarDatosCamion(objAcoplado,data);
			txtEnvioAcoplado.value=objAcoplado.descripcion;
			break;
	}
}

function cargarDatosCamion(obj, data){
	obj.idmovil = data['idMovil'];
	obj.marca = data['marca'];
	obj.modelo = data['modelo'];
	obj.descripcion= data['descripcion'];
	obj.patente= data['patente'];
	obj.tara = data['tara'];
	obj.cargamax = data['cargaMax'];
	obj.nrobien= data['nroBien'];
	obj.idubicacion = data['idUbicacion'];
	obj.username = data['userName'];
	obj.idempresa = data['idEmpresa'];
}



function seleccionChofer(data){
	if(tipoBusquedaChofer=='CHOF'){
		cargarDatosChofer(objChofer, data)
		txtEnvioChofer.value=objChofer.nombre;
	
	}
}

function cargarDatosChofer(obj, data){
	obj.idChoferes = data ['idChoferes'];
	obj.nombre= data ['nombre'];
	obj.nroRegistro= data ['nroRegistro'];
	obj.categoria= data ['categoria'];
	obj.vencimiento= data ['vencimiento'];
	obj.telefono= data ['telefono'];
	obj.email= data ['email'];
	obj.calle= data ['calle'];
	obj.numero= data ['numero'];
	obj.piso= data ['piso'];
	obj.dto= data ['dto'];
	obj.codPost= data ['codPost'];
	obj.localidad= data ['localidad'];
	obj.provincia= data ['provincia'];
	obj.pais= data ['pais'];
	obj.idUbicacion= data ['idUbicacion'];
	obj.userName= data ['userName'];
	obj.idEmpresa= data ['idEmpresa'];
}

//Funcion para probar el select de busqueda de choferes
function datosChoferes(){
	let cadenaFetch = '/sirpla-transporte/sirplaTransporteServletCamiones?accion=BUSCARCAMION&usuario=' + mnuIdUser ;
	
}