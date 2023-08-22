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
var userName = document.getElementById("userName").value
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
var cargaMaxCamion = 0;
var cargaMaxSemi = 0;

var arrayListaBultos=[];
var arrayListaDetalleEnvios=[];
var pruebaBultos ;

var bultoSelected;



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
	let cargaMax = document.getElementById('cargaMax');
	let cargaTot = 0;
	switch(tipoBusquedaMovil.value){
		case "CAM":
			let datoCamion = document.getElementById('datoCamion');
			cargarDatosCamion (objCamion, data);
			txtEnvioCamion.value = objCamion.descripcion;
			cargaMaxCamion=objCamion.cargaMax;
			datoCamion.innerText = "Marca: " + objCamion.marca + " - Modelo: " + objCamion.Modelo
			+ " - Patente: " + objCamion.patente + " - Tara: " + objCamion.tara
			cargaTot=number(cargaMaxCamion) + number(cargaMaxSemi);
			break;
		case "ACO":
			let datoSemi = document.getElementById('datoSemi');
			cargarDatosCamion(objAcoplado,data);
			txtEnvioAcoplado.value=objAcoplado.descripcion;
			cargaMaxSemi = objAcoplado.cargaMax
			datoSemi.innerText = "Marca: " + objAcoplado.marca + " - Modelo: " + objAcoplado.Modelo
			+ " - Patente: " + objAcoplado.patente + " - Tara: " + objAcoplado.tara
			cargaTot=number(cargaMaxCamion) + number(cargaMaxSemi);
			break;
	}
	cargaMax.innerText = 'Carga Maxima Equipo= ' + String(cargaTot);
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
	
		cargarDatosChofer(objChofer, data)
		txtEnvioChofer.value=objChofer.nombre + " " + objChofer.apellido;
	
		let datoChofer = document.getElementById('datoChofer');
		datoChofer.innerText = "Nro. Registro: " + objChofer.nroRegistro + " - " + "Categoria: " + objChofer.categopropertyIsEnumerable
		+ "vto: " + objChofer.vencimiento; 
	
}

function cargarDatosChofer(obj, data){
	obj.idChoferes = data ['idChoferes'];
	obj.nombre= data ['nombre'];
	obj.apellido = data['apellido'];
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

async function armarListaBultos(){
	let strCadena = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=BULTOSPENDIENTES&usuario=' + mnuIdUser;

	let respuesta = await fetch(strCadena);
	let data = await respuesta.json();
	
	
	data.forEach(item=>{
		let arrayBulto = [
		
		item.idBulto,
		item.cantidad,
		item.descripcion,
		item.peso,
		item.sedespacho,
		item.nroServicio,
		item.fechaSolicitud,
		item.nombreClienteDestino,
		item.apellidoClienteDestino,
		item.domicilioClienteDestino,
		item.seFracciona
		
		];
//		
		arrayListaBultos.push(arrayBulto);
		
	})
	
	var dataTableBusquedaBultos = new DataTable('#findBultos', {
    columns: [
        { title: 'Bulto', 
        "render": function(data,type,row,meta){
			return '<a href="#" id="nroBulto" data-bs-dismiss="modal">' + data + '</a>'
			
		} },
        { title: 'Cantidad' },
        { title: 'descripcion' },
        { title: 'peso' },
        { title: 'sedespacho', visible: false },
        { title: 'nroServicio' },
        { title: 'fecha' },
        { title: 'nombre', visible: false },
        { title: 'apellido', visible: false },
        { title: 'domicilio', visible: false },
        { title: 'seFracciona', visible: false }       
    ],
    data: arrayListaBultos
});

	dataTableBusquedaBultos.on('click', 'tr', function(){
		var dato = dataTableBusquedaBultos.row(this).data();
		
		armarListaBultosEnvio(dato);
		  
	})		
}


function armarListaBultosEnvio(arrayBulto){
	arrayBulto.forEach(item=>{
		let arrayEnvioDetalle = [
			item.idBulto,
			item.cantidad,
			item.descripcion,
			item.peso,
			item.sedespacho,
			item.nroServicio,
			item.fechaSolicitud,
			item.nombreClienteDestino,
			item.apellidoClienteDestino,
			item.domicilioClienteDestino,
			item.seFracciona
		]
		arrayListaDetalleEnvios.push(arrayEnvioDetalle);
	})
	
	var dataTableDetalleEnvio = new DataTable('#detalleOrden', {
	columns: [
        { title: 'Bulto', 
        "render": function(data,type,row,meta){
			return '<a href="#" id="nroBulto" data-bs-dismiss="modal">' + data + '</a>'
			
		} },
        { title: 'Cantidad' },
        { title: 'descripcion' },
        { title: 'peso' },
        { title: 'sedespacho', visible: false },
        { title: 'nroServicio' },
        { title: 'fecha' },
        { title: 'nombre', visible: false },
        { title: 'apellido', visible: false },
        { title: 'domicilio', visible: false },
        { title: 'seFracciona', visible: false }       
    ],
    data: arrayListaDetalleEnvios
	});
}





