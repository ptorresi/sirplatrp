/**
 * 
 */
var mnuIdUser = document.getElementById('idUser').value;
var mnuIdEmpresa = document.getElementById('mnuidEmpresa').value;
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
var btnGrabarDespacho = document.getElementById('grabarDespacho');

// Variables para almacenar los arrays de bultos
let arrayListaBultos = []; // Lista en el modal
let arrayListaPrincipal = []; // Lista principal en la pantalla madre
let arrayListaServ = [] //Lista en el modal
let arrayListaServAux=[]//Lista auxiliar para guardar los seleccionados para facilitar el borrado

var dataTableModal;
var dataTablePrincipal;
var pruebaBultos ;
var dataTableServModal;

var bultoSelected;
let listaPrincipalCargada = false;
let validacionListaServicio = false;
//var dataTableDetalleEnvio = new DataTable('#detalleOrden', {
//	columns: [
//        { title: 'Bulto' },
//        { title: 'Cantidad' },
//        { title: 'Descripcion' },
//        { title: 'Peso' },
//        { title: 'Se Despacho', visible: false },
//        { title: 'Servicio' },
//        { title: 'Fecha' },
//        { title: 'nombre', visible: false },
//        { title: 'apellido', visible: false },
//        { title: 'domicilio', visible: false },
//        { title: 'seFracciona', visible: false }       
//    ],
//    data:arrayListaDetalleEnvios
//    });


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


//Funcion que carga los bultos del servicio indivisible.
async function cargarBultosDelServicio(idServicio){
	let strCadena = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=BULTOSPORSERVICIO&usuario=' + mnuIdUser + '&idServ=' + idServicio ;
	
	let respuesta = await fetch(strCadena);
	let dataBultos = await respuesta.json();
	
	dataBultos.forEach(item =>{
		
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
			item.seFracciona,
			item.valorDeclarado,
			item.montoTotal,
			item.montoSeguro
			
			];
	//		
			arrayListaPrincipal.push(arrayBulto);
			dataTablePrincipal.clear().rows.add(arrayListaPrincipal).draw();
			
		
	})
	
	
}

// Función para manejar la selección de un bulto
function seleccionarBulto(idBulto) {
    const bultoSeleccionado = arrayListaBultos.find(bulto => bulto[0] === idBulto);

    if (bultoSeleccionado) {
        const index = arrayListaBultos.indexOf(bultoSeleccionado);
        arrayListaBultos.splice(index, 1);
        arrayListaPrincipal.push(bultoSeleccionado);
        actualizarTablas();
    }
}

// Función para actualizar las tablas
function actualizarTablas() {
    if (dataTableModal) {
        dataTableModal.clear().rows.add(arrayListaBultos).draw();
    }
    if (dataTablePrincipal) {
        dataTablePrincipal.clear().rows.add(arrayListaPrincipal).draw();
    }
   
}



// Configuración de la tabla principal en la pantalla madre
dataTablePrincipal = null; // Inicializado como null
const principalTablaElement = document.querySelector('#principalTabla');
if (principalTablaElement) {
		dataTablePrincipal = new DataTable(principalTablaElement, {
	    columns: [
	        { title: 'Bulto', visible: true },
	        { title: 'Cantidad', visible: true },
	        { title: 'Descripcion', visible: true },
	        { title: 'Peso', visible: true },
	        { title: 'Sedespacho', visible: false },
	        { title: 'Servicio', visible: true },
	        { title: 'Fecha', visible: true },
	        { title: 'nombre', visible: false },
	        { title: 'apellido', visible: false },
	        { title: 'domicilio', visible: false },
	        { title: 'seFracciona', visible: false },
	        { title: 'Valor', visible:true},
	        { title: 'Monto', visible: true},
	        { title: 'Seguro', visible:true}, 
	        { title: 'Acciones', visible:true,
	        	render: function(data, type, row, meta) {
			                return "<button type='button' class='btn btn-light' "
								+ "data-bs-placement='top' title='Borrar Bulto' "
								+ "name='btnBorrarEnvio'"
								+ "><i class='fa-solid fa-trash-can'></i></button>"} }     
	    ],                //'<a href="#" class="bulto-link" data-bulto-id="' + row[0] + '">' + data + '</a>';
			
	    data: arrayListaPrincipal
	});
	
	principalTablaElement.addEventListener('click', function(event) {
        
        const boton=event.target.closest('button'); //El elemento que recibio el click
        
        if(boton && boton.closest('td')){
			const fila = boton.closest('tr'); // Obtiene la fila
    		let bultoSeleccionado = fila.querySelector('td:first-child').textContent;//fila.find('td:eq(0)').text(); // Contenido de la primera columna
    		borrarEnvio(bultoSeleccionado);	
		}
        
        
	});
	

	
}

//Funcion que arma la lisa de servicios
async function armarListaServicios(){
	if(!validacionListaServicio){
		let strCadena = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=SERVICIOSPENDIENTES&usuario=' + mnuIdUser;
		let respuesta = await fetch(strCadena);
		let data = await respuesta.json();
		
		data.forEach(item=>{
			if(!item.seFracciona){
				let arrayServ = [
					item.idServicio,
					item.nroservicio,
					item.idclienteremite,
					item.nombreclienteremite,
					item.apellidoclienteremite,
					item.domicilioclienteremite,
					item.emailclienteremite,
					item.telefonoclienteremite,
					item.idubicacionclienteremite,
					item.idclientedestino,
					item.nombreclientedestino,
					item.apellidoclientedestino,
					item.domicilioclientedestino,
					item.emailclientedestino,
					item.telefonoclientedestino,
					item.idubicaciondestino,
					item.estadoDespacho,
					item.estadoCobro,
					item.nota,
					item.seFracciona,
					item.alicDescuento,
					item.montoDescuento,
					item.alicIva,
					item.montoIva,
					item.alicSeguro,
					item.montoSeguro,
					item.montoServicio,
					item.cantidadBultos,
					item.montoTotal,
					item.fecha
					
				]
				
				arrayListaServ.push(arrayServ);
			}
			
		});
		
		dataTableServModal = null //Inicializo como null el datatable de la busqueda de servicios
		const modalServTableElement = document.querySelector('#findServicios');
		if(modalServTableElement){
			dataTableServModal = new DataTable(modalServTableElement,{
				columns:[
					{title: 'idServicio', visible:false},
					{title: 'Servicio', visible:true,
						render: function(data,type,row,meta){
							return '<a href="#" class="servicio-link" data-servicio-id="' + row[0] + '">' + data + '</a>';
						}},
					{title: 'idclienteremite', visible:false},
					{title: 'Origen Nombre', visible:true},
					{title: 'Origen Ap.', visible:true},
					{title: 'domicilioclienteremite', visible:false},
					{title: 'emailclienteremite', visible:false},
					{title: 'telefonoclienteremite', visible:false},
					{title: 'idubicacionclienteremite', visible:false},
					{title: 'idclientedestino', visible:false},
					{title: 'Destino Nom.', visible:true},
					{title: 'Destino Ap.', visible:true},
					{title: 'Destino Dom.', visible:true},
					{title: 'emailclientedestino', visible:false},
					{title: 'telefonoclientedestino', visible:false},
					{title: 'idubicaciondestino', visible:false},
					{title: 'estadoDespacho', visible:false},
					{title: 'estadoCobro', visible:false},
					{title: 'nota', visible:false},
					{title: 'seFracciona', visible:false},
					{title: 'alicDescuento', visible:false},
					{title: 'montoDescuento', visible:false},
					{title: 'alicIva', visible:false},
					{title: 'montoIva', visible:false},
					{title: 'alicSeguro', visible:false},
					{title: 'montoSeguro', visible:false},
					{title: 'montoServicio', visible:false},
					{title: 'cantidadBultos', visible:false},
					{title: 'montoTotal', visible:false},
					{title: 'fecha', visible:true}
				],
				
				data:arrayListaServ
				
			});
			modalServTableElement.addEventListener('click', function(event){
				if (event.target.classList.contains('servicio-link')) {
		            const idServicio = event.target.getAttribute('data-servicio-id');
		            
		            cargarBultosDelServicio(idServicio);
		            
		            const idServSeleccionado = arrayListaServ.find(Serv => Serv[0] === idServicio);
		            const index = arrayListaServ.indexOf(idServSeleccionado);
		            arrayListaServAux.push(arrayListaServ[index]);
        			arrayListaServ.splice(index, 1);
        			dataTableServModal.clear().rows.add(arrayListaServ).draw();
		            
		        }
			})
		}
		
	}
	validacionListaServicio=true;
}

//Funcion que arma la lista de la busqueda de bultos
async function armarListaBultos(){
	 if (!listaPrincipalCargada) {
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
			item.seFracciona,
			item.valorDeclarado,
			item.montoTotal,
			item.montoSeguro
			
			];
	//		
			arrayListaBultos.push(arrayBulto);
			
		});
		
	
		dataTableModal = null; // Inicializado como null
		const modalTablaElement = document.querySelector('#findBultos');
		if (modalTablaElement) {
				dataTableModal = new DataTable(modalTablaElement, {
			    columns: [
			        { title: 'Bulto', visible: true,
			            render: function(data, type, row, meta) {
			                return '<a href="#" class="bulto-link" data-bulto-id="' + row[0] + '">' + data + '</a>';
			            }
			        },
			        { title: 'Cantidad', visible: true },
			        { title: 'Descripcion', visible: true },
			        { title: 'Peso', visible: true },
			        { title: 'Sedespacho', visible: false },
			        { title: 'Servicio', visible: true },
			        { title: 'Fecha', visible: true },
			        { title: 'nombre', visible: false },
			        { title: 'apellido', visible: false },
			        { title: 'domicilio', visible: false },
			        { title: 'seFracciona', visible: false },
			        { title: 'Valor', visible:false},
	        		{ title: 'Monto', visible: false},
	        		{ title: 'Seguro', visible:false}              
			    ],
			    
			    data: arrayListaBultos
			});
			modalTablaElement.addEventListener('click', function(event) {
		        if (event.target.classList.contains('bulto-link')) {
		            const idBulto = event.target.getAttribute('data-bulto-id');
		            seleccionarBulto(idBulto);
		        }
	    	});
		}
		listaPrincipalCargada = true;
	}
}	
	
	
function borrarEnvio(idBulto){
	
	 const bultoSeleccionado = arrayListaPrincipal.find(bulto => bulto[0] === idBulto);
		if(bultoSeleccionado[10]===1){
			if (bultoSeleccionado) {
	        	const index = arrayListaPrincipal.indexOf(bultoSeleccionado);
	        	arrayListaPrincipal.splice(index, 1);
	        	arrayListaBultos.push(bultoSeleccionado);
	        }
		} else {
			let nroServicio = bultoSeleccionado[5];
			arrayListaPrincipal = arrayListaPrincipal.filter(array=>array[5]!== nroServicio);
			
			const idServSeleccionado = arrayListaServAux.find(serv => serv[1]=== nroServicio);
			const index = arrayListaServAux.indexOf(idServSeleccionado);
		    arrayListaServ.push(arrayListaServAux[index]);
        	arrayListaServAux.splice(index, 1);
        	dataTableServModal.clear().rows.add(arrayListaServ).draw();
		}
		actualizarTablas();
    
}
	
btnGrabarDespacho.addEventListener('click',async (e)=>{
	//Creo el objeto cabecera
	let nroEnvio = document.getElementById('nroEnvio').innerText;
	let fechaEnvio = document.getElementById('fechaEnvio').innerText;
	
	
	let envioCabecera = new Object();
	envioCabecera.codigoordencarga=nroEnvio;
	envioCabecera.fechaapertura=fechaEnvio;
	envioCabecera.idubicacionorigen = objUbicacionOrigen.idUbicacion;
	envioCabecera.idubicaciondestino = objUbicacionDestino.idUbicacion;
	envioCabecera.codubicacionorigen = objUbicacionOrigen.codUbicacion;
	envioCabecera.codubicaciondestino = objUbicacionDestino.codUbicacion;
	envioCabecera.idmovil = objCamion.idmovil;
	envioCabecera.idchofer = objChofer.idChoferes;
	envioCabecera.nombrechofer = objChofer.nombre + " " + objChofer.apellido;
	envioCabecera.marca = objCamion.marca;
	envioCabecera.modelo = objCamion.modelo;
	envioCabecera.patente = objCamion.patente;
	envioCabecera.nrobien = objCamion.nrobien;
	envioCabecera.llevasemi = objAcoplado.idmovil!=null?1:0;
	envioCabecera.idmovilsemi = objAcoplado.idmovil;
	envioCabecera.marcasemi= objAcoplado.marca;
	envioCabecera.modelosemi = objAcoplado.modelo;
	envioCabecera.patentesemi = objAcoplado.patente
	envioCabecera.nrobiensemi = objAcoplado.nrobien;
//	envioCabecera.fechacierre = '';
	envioCabecera.usernameapertura = userName;
//	envioCabecera.usernamecierre = '';
	envioCabecera.estado = 'P'
	envioCabecera.idempresa = mnuIdEmpresa
	envioCabecera.nota = '';
	envioCabecera.preciototaldeclarado = 0.0; 
	envioCabecera.preciototalseguro = 0.0;
//		
	let jsonEnvio = {
		envio: envioCabecera,
		envioDet: ConstruirArrayDeObjetos(arrayListaPrincipal)
	};
	
	let response = await fetch('/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=ALTADESPACHO&usuario=' + mnuIdUser , {
		method: 'POST',
		headers: {
			'Accept': 'application/json',
			'Content-type': 'application/json'
		},
		body: JSON.stringify(jsonEnvio)
	});
	
	let dato = await response.json();
	if (dato) {
		console.log(dato);
	}
	

})

function ConstruirArrayDeObjetos(r){
	
	let lista=[];
	
	r.forEach(item=>{
		let detalleLista=new Object();
		
		detalleLista.idBulto = item[0],
		detalleLista.cantidad =	item[1],
		detalleLista.descripcion = item[2],
		detalleLista.peso =	item[3],
		detalleLista.sedespacho = item[4],
		detalleLista.nroServicio = item[5],
		detalleLista.fechaSolicitud = item[6],
		detalleLista.nombreClienteDestino =	item[7],
		detalleLista.apellidoClienteDestino = item[8],
		detalleLista.domicilioClienteDestino = item[9],
		detalleLista.seFracciona = item[10],
		detalleLista.valorDeclarado = item[11],
		detalleLista.montoTotal = item[12],
		detalleLista.montoSeguro = item[13]
		
		lista.push(detalleLista);	
		
	})
	
	return lista;
}

