/**
 * 
 */


var tipoMER = document.getElementById('nuevoDespachoTipoABM');
var idDespacho = document.getElementById('idDespacho');
const tipoPermiso = document.getElementById('mnuTipoPermiso');

let txtNota = document.getElementById('nota');

let Nota;
let auxNota = document.getElementById('auxNota').value;

	txtNota.value = auxNota;
	Nota = auxNota;

var btnGuardarNota = document.getElementById('btnGuardarNota');
var mnuIdUser = document.getElementById('idUser').value;
var mnuIdEmpresa = document.getElementById('mnuidEmpresa').value;
const mnuIdUbicacion = document.getElementById('idUbicacion').value;
var btnNuevaOrden = document.getElementById('llamadorNuevaOrdenTransporte');
var tipoABM = document.getElementById('tipoABM');
var nroEnvio = document.getElementById('nroEnvio');
var fechaEnvio = document.getElementById('fechaEnvio');
var cardDetDespacho = document.getElementById('cardDetDespacho');
let contFilaEnEjecucion = 1;
var contFilaEjecutadas = 1;
var contFila=1;
var userName = document.getElementById("userName").value
var tipoBusquedaUbi = document.getElementById('modTipoBusquedaUbi');
var tipoBusquedaMovil = document.getElementById('modTipoBusquedaMovil');
var tipoBusquedaChofer = document.getElementById('modTipoBusquedaChofer');
var envioOrigen = document.getElementById('envioOrigen');
var envioDestino = document.getElementById('envioDestino');
var objUbicacionDestino = new Object();
var objUbicacionOrigen=new Object();
var idOrigen = document.getElementById('idOrigen');
var idDestino = document.getElementById('idDestino');
var codigoOrigen=document.getElementById('codigoOrigen');
var codigoDestino=document.getElementById('codigoDestino');
var nombreOrigen=document.getElementById('nombreOrigen');
var nombreDestino=document.getElementById('nombreDestino');
var txtEnvioCamion = document.getElementById('txtEnvioCamion');
var txtEnvioAcoplado = document.getElementById('txtEnvioAcoplado');
var objCamion = new Object();
var objAcoplado = new Object();
var txtEnvioChofer = document.getElementById('txtEnvioChofer')
var objChofer = new Object();
var cargaMaxCamion = 0;
var cargaMaxSemi = 0;
var totalCargado = 0;
var btnGrabarDespacho = document.getElementById('grabarDespacho');

// Variables para almacenar los arrays de bultos
let arrayListaBultos = []; // Lista en el modal
let arrayListaPrincipal = []; // Lista principal en la pantalla madre
let arrayListaServ = [] //Lista en el modal
let arrayListaServAux=[]//Lista auxiliar para guardar los seleccionados para facilitar el borrado
let arrayRecibidos=[] //Array para guardar los recibidos
let arrayBorrados=[] // Array que guarda los bultos borrados en las ediciones del despacho


var dataTableModal;
var dataTablePrincipal;
var pruebaBultos ;
var dataTableServModal;

var objCabeceraDespacho = new Object(
		idordencarga = '',
		idmovil = '',
		idchofer = '',
		codigoordencarga= '',
		marca = '',
		modelo = '',
		patente = '',
		nrobien = '',
		llevasemi = '',
		idmovilsemi = '',
		marcasemi = '',
		modelosemi = '',
		patentesemi = '',
		nrobiensemi = '',
		nombrechofer = '',
		fechacierre = '',
		usernameapertura = '',
		usernamecierre = '',
		estado = '',
		idempresa = '',
		fechaapertura = '',
		idubicacionorigen = '',
		idubicaciondestino = '',
		codubicacionorigen = '',
		codubicaciondestino = '',
		nota = '',
		preciototaldeclarado = '',
		preciototalseguro = ''
	);


var bultoSelected;
let listaPrincipalCargada = false;
let validacionListaServicio = false;

let lblcargaMax = document.getElementById('cargaMax');
let lblcargaTot = document.getElementById('cargaTot');
let lblTotDeclarado = document.getElementById('lblTotDeclarado');
let lblTotSeguro = document.getElementById('lblTotSeguro');
let totalDeclarado = 0;
let totalSeguro = 0;
let cargaMaxima = 0;
let cargaTotal = 0;

let btnBlanquearOrigen = document.getElementById('btnBlanquearOrigen');
let btnBlanquearDestino = document.getElementById('btnBlanquearDestino');
let btnBlanquearCamion = document.getElementById('btnBlanquearCamion');
let btnBlanquearSemi = document.getElementById('btnBlanquearSemi');
let btnBlanquearChofer = document.getElementById('btnBlanquearChofer');



inicializarPantallaEnEdicion(tipoMER, idDespacho);


/**
 * Formatea una cadena o un número ingresado en un Número eliminando espacios adicionales,
 * reemplazar comas con puntos como marcadores decimales si están presentes,
 * y convertir la cadena finalizada a un formato numérico.
 *
 * @param {cadena|número} numero: el número o cadena que se va a formatear.
 * @return {número} El valor numérico formateado.
 */
function formatearNumero(numero){
	let auxNumero = numero.toString().trim();
	if(auxNumero.includes(",")){
		auxPartNum = auxNumero.split(",");
		if(auxPartNum[0].includes(".")){
			auxPartNum[0] = auxPartNum[0].replace(/\./g, "");
		}
		auxNumero = auxPartNum[0] + "." + auxPartNum[1];
	}
	return Number(auxNumero);
}

/**
 * Formats a given number to the European number format (using Spanish locale).
 *
 * @param {number|string} numero - The number to be formatted. It can be a number or a string that can be parsed into a number.
 * @return {string} The formatted number in European style with two decimal places.
 */
function formatoEuropeo(numero) {
	// Aseguramos que sea un número
	const num = typeof numero === 'string' ? parseFloat(numero) : numero;

	// Convertimos a formato europeo (es-ES utiliza el formato europeo)
	return num.toLocaleString('es-ES', {
		minimumFractionDigits: 2,
		maximumFractionDigits: 2
	});
}



/**
 * ==== FUNCIONES QUE BLANQUEAN LOS CAMPOS =====
 */
btnBlanquearOrigen.addEventListener('click',(e)=>{
	objUbicacionOrigen=new Object();
	envioOrigen.value = '';
})

btnBlanquearDestino.addEventListener('click', (e)=>{
	objUbicacionDestino=new Object();
	envioDestino.value='';
})

btnBlanquearCamion.addEventListener('click',(e)=>{
	objCamion=new Object();
	txtEnvioCamion.value='';
	cargaMaxCamion=0;
	cargaMaxima = cargaMaxCamion + cargaMaxSemi;
	lblcargaMax.textContent = cargaMaxima;
})

btnBlanquearSemi.addEventListener('click',(e)=>{
	objAcoplado=new Object();
	txtEnvioAcoplado.value='';
	cargaMaxSemi = 0;
	cargaMaxima = cargaMaxCamion + cargaMaxSemi;
	lblcargaMax.textContent = cargaMaxima;
})

btnBlanquearChofer.addEventListener('click',(e)=>{
	objChofer=new Object();
	txtEnvioChofer.value='';
})

btnGuardarNota.addEventListener('click', (e)=>{
	Nota = txtNota.value;
	
})

/**
 * ==== FIN DE FUNCIONES QUE BLANQUEAN LOS CAMPOS =====
 */





/**
 * FUNCION QUE SE LLAMA ANTES DE CARGAR UN NUEVO FORMULARIO DE
 * ORDEN DE DESPACHO
 */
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

/**
 * FUNCION QUE SELECCIONA QUE TIPO DE UBICACION SE
 * SELECCIONA
 */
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


/**
 * FUNCION QUE CARGA LOS DATOS DE LA UBICACION
 */
function cargarDatosUbicacion(obj,data){
	obj.idUbicacion = data['idUbicacion'];
	obj.nombreUbicacion = data['nombreUbicacion'] ;
	obj.codUbicacion = data['codUbicacion'];
	obj.idEmpresa = data['idEmpresa'];

}

function cargarDatosUbicacionParaEdicionNormal(obj, idUbicacion, nombre, codigo, idEmpresa){
	obj.idUbicacion = idUbicacion;
	obj.nombreUbicacion = nombre ;
	obj.codUbicacion = codigo;
	obj.idEmpresa = idEmpresa;
}


/**
 * FUNCION QUE SELECCIONA QUE TIPO DE MOVIL SE SELECCIONA
 */
function seleccionMovil(data){
	switch(tipoBusquedaMovil.value){
		case "CAM":
			let datoCamion = document.getElementById('datoCamion');
			cargarDatosCamion (objCamion, data);
			txtEnvioCamion.value = objCamion.descripcion;
			cargaMaxCamion=0;
			cargaMaxCamion=objCamion.cargamax;
			datoCamion.innerText = "Marca: " + objCamion.marca + " - Modelo: " + objCamion.modelo
			+ " - Patente: " + objCamion.patente + " - Tara: " + objCamion.tara + " - Carga.Max: " + objCamion.cargaMax
			
			break;
		case "ACO":
			let datoSemi = document.getElementById('datoSemi');
			cargarDatosCamion(objAcoplado,data);
			txtEnvioAcoplado.value=objAcoplado.descripcion;
			cargaMaxSemi=0;
			cargaMaxSemi = objAcoplado.cargamax
			datoSemi.innerText = "Marca: " + objAcoplado.marca + " - Modelo: " + objAcoplado.modelo
			+ " - Patente: " + objAcoplado.patente + " - Tara: " + objAcoplado.tara + " - Carga.Max: " + objCamion.cargaMax
			
			break;
	}
	cargaMaxima=cargaMaxCamion + cargaMaxSemi ;
	lblcargaMax.textContent = cargaMaxima;
}


/**
 * FUNCION QUE CARGA LOS DATOS DEL MOVIL QUE SE SELECCIONA
 */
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



/**
 * FUNCION QUE SELECCIONA EL CHOFER.
 */
function seleccionChofer(data){
	
		cargarDatosChofer(objChofer, data)
		txtEnvioChofer.value=objChofer.nombre + " " + objChofer.apellido;
	
		let datoChofer = document.getElementById('datoChofer');
		datoChofer.innerText = "Nro. Registro: " + objChofer.nroRegistro + " - " + "Categoria: " + objChofer.categopropertyIsEnumerable
		+ "vto: " + objChofer.vencimiento; 
	
}


/**
 * FUNCION QUE CARGA LOS DATOS DEL CHOFER
 */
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

	console.log(dataBultos);
	
	inicializarTotales();
	
	dataBultos.forEach(item =>{
		
			let arrayBulto = [
			
			item.idBulto,
			item.cantidad,
			item.descripcion,
			parseFloat((item.pesoEnBulto||0).toFixed(2)),
			parseFloat((item.volumenEnBulto||0).toFixed(2)),
			item.idServicio,
			item.sedespacho,
			item.nroServicio,
			item.fechaSolicitud,
			item.nombreClienteDestino,
			item.apellidoClienteDestino,
			item.domicilioClienteDestino,
			item.seFracciona,
			parseFloat((item.valorDeclaradoEnBulto||0).toFixed(2)),
			parseFloat((item.precioEnvioEnBulto).toFixed(2)),
			parseFloat((item.montoSeguroEnBulto).toFixed(2)),
			item.idServicioDet,
			item.idCliente
			];
			
			if(tipoMER.value=='E'){
				arrayBulto.push('');
				arrayBulto.push('');
				arrayBulto.push('');
				arrayBulto.push('');
				arrayBulto.push('');
				arrayBulto.push('');
				arrayBulto.push('');
				arrayBulto.push('');
					
			}
			if(tipoMER.value=='M'){
				arrayBulto.push('');
			}
			
			
	//		
			arrayListaPrincipal.push(arrayBulto);
			dataTablePrincipal.clear().rows.add(arrayListaPrincipal).draw();
			
			cargaTotal += item.pesoEnBulto;
			lblcargaTot.textContent = formatoEuropeo(cargaTotal.toFixed(2).toString());
			
			totalDeclarado += (item.valorDeclarado!=null? item.valorDeclaradoEnBulto:0);
			lblTotDeclarado.textContent = formatoEuropeo(totalDeclarado.toFixed(2).toString());
			

			totalSeguro += (item.montoSeguroEnBulto!=null? item.montoSeguroEnBulto:0);
			lblTotSeguro.textContent = formatoEuropeo(totalSeguro.toFixed(2).toString());
	})
	
	
}

// Función para manejar la selección de un bulto
function seleccionarBulto(idBulto) {
    const bultoSeleccionado = arrayListaBultos.find(bulto => bulto[0] === idBulto);

	console.log(bultoSeleccionado);
	
	inicializarTotales();
	
    if (bultoSeleccionado) {

        const index = arrayListaBultos.indexOf(bultoSeleccionado);
        arrayListaBultos.splice(index, 1);
        
			arrayListaPrincipal.push(bultoSeleccionado);	
		
        
        
//        console.log(arrayListaPrincipal);
        
        //Acumulo peso
        cargaTotal += bultoSeleccionado[3];
        lblcargaTot.textContent = cargaTotal.toFixed(2);
        //Acumulo el valor declarado
       	totalDeclarado += (bultoSeleccionado[13]!=null?bultoSeleccionado[13]:0);
       	lblTotDeclarado.textContent = totalDeclarado;
       	//Acumulo el monto del seguro
       	totalSeguro += (bultoSeleccionado[15]!=null?bultoSeleccionado[15]:0);
       	lblTotSeguro.textContent=totalSeguro.toString();
        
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
    
    if(dataTableServModal) {
		dataTableServModal.clear().rows.add(arrayListaServ).draw();	
	}
    
   
}



	
	
function inicializarTotales(){
	if(lblcargaTot.textContent!=null && lblcargaTot.textContent.trim() !== ''){
		let auxCargaTotal = lblcargaTot.textContent.trim();
		if(Number(auxCargaTotal)< 0){
			cargaTotal = 0;
			lblcargaTot.textContent = "0";
		}else {
			cargaTotal = formatearNumero(auxCargaTotal);
			lblcargaTot.textContent = auxCargaTotal;
		}
	}else {
		cargaTotal = 0;
		lblcargaTot.textContent = "0";
	}


	if(lblTotDeclarado.textContent!=null && lblTotDeclarado.textContent.trim() !== ''){
		let auxTotalDeclarado = lblTotDeclarado.textContent.trim();
		if(Number(auxTotalDeclarado)< 0){
			totalDeclarado = 0;
			lblTotDeclarado.textContent = "0";
		} else {
			totalDeclarado = formatearNumero(auxTotalDeclarado);
			lblTotDeclarado.textContent = auxTotalDeclarado;
		}
	} else {
		totalDeclarado = 0;
		lblTotDeclarado.textContent = "0";
	}

	if(lblTotSeguro.textContent!=null && lblTotSeguro.textContent.trim() !== ''){
		let auxTotalSeguro = lblTotSeguro.textContent.trim();
		if(Number(auxTotalSeguro)< 0){
			totalSeguro = 0;
			lblTotSeguro.textContent = "0";
		} else {
			totalSeguro = formatearNumero(auxTotalSeguro);
			lblTotSeguro.textContent = auxTotalSeguro;
		}
	} else {
		totalSeguro = 0;
		lblTotSeguro.textContent = "0";
	}

}
	

/**
 * FUNCION QUE ELIMINA EL DETALLE DEL ENVIO
 *
 * ## Refactorización propuesta:
 * Aplicaré los siguientes refactorings:
 * - **Extracción de funciones** para operaciones comunes
 * - **Renombrado de variables** para mayor claridad
 * - **Introducción de constantes** para los índices del array
 * - **Mejora en la estructura condicional**
 */

// Constantes para los índices del array para mejorar legibilidad
const INDICES = {
	ID: 0,
	ES_BULTO_INDIVIDUAL: 12,
	PESO: 3,
	VALOR_DECLARADO: 13,
	VALOR_SEGURO: 15,
	NRO_SERVICIO: 7,
	ID_SERVICIO: 5
};
// Tipos de operación válidos para guardar en arrayBorrados
const TIPOS_OPERACION_BORRADO = ['E', 'M'];

/**
 * Elimina un envío del listado principal y actualiza los totales correspondientes
 * @param {string} idBulto - Identificador del bulto a eliminar
 */
async function borrarEnvio(idBulto) {
	inicializarTotales();

	const bultoSeleccionado = arrayListaPrincipal.find(bulto => bulto[INDICES.ID] === idBulto);
	if (!bultoSeleccionado) return;

	const esBultoIndividual = bultoSeleccionado[INDICES.ES_BULTO_INDIVIDUAL] === 1;
	const debeRegistrarBorrado = TIPOS_OPERACION_BORRADO.includes(tipoMER.value);

	if (esBultoIndividual) {
		procesarBultoIndividual(bultoSeleccionado, debeRegistrarBorrado);
	} else {
		await procesarGrupoBultos(bultoSeleccionado, debeRegistrarBorrado);
	}

	actualizarTablas();
}

/**
 * Procesa la eliminación de un bulto individual
 * @param {Array} bulto - Bulto a eliminar
 * @param {boolean} registrarBorrado - Indica si debe registrarse en arrayBorrados
 */
function procesarBultoIndividual(bulto, registrarBorrado) {
	if (registrarBorrado) {
		arrayBorrados.push(bulto);
	}

	// Quitar del listado principal y agregar a listado de bultos
	const index = arrayListaPrincipal.indexOf(bulto);
	arrayListaPrincipal.splice(index, 1);
	arrayListaBultos.push(bulto);

	// Actualizar totales
	actualizarTotalesEnPantalla({
		peso: bulto[INDICES.PESO],
		valorDeclarado: bulto[INDICES.VALOR_DECLARADO],
		valorSeguro: bulto[INDICES.VALOR_SEGURO] != null ? Number(bulto[INDICES.VALOR_SEGURO]) : 0
	});
}

/**
 * Procesa la eliminación de un grupo de bultos asociados al mismo servicio
 * @param {Array} bultoReferencia - Bulto de referencia para identificar el servicio
 * @param {boolean} registrarBorrado - Indica si debe registrarse en arrayBorrados
 */
async function procesarGrupoBultos(bultoReferencia, registrarBorrado) {
	const nroServicio = bultoReferencia[INDICES.NRO_SERVICIO];

	// Restar totales de todos los bultos del servicio
	let restasTotales = {peso: 0, valorDeclarado: 0, valorSeguro: 0};

	arrayListaPrincipal.forEach(bulto => {
		if (bulto[INDICES.NRO_SERVICIO] === nroServicio) {
			restasTotales.peso += bulto[INDICES.PESO];
			restasTotales.valorDeclarado += (bulto[INDICES.VALOR_DECLARADO] != null ? Number(bulto[INDICES.VALOR_DECLARADO]) : 0);
			restasTotales.valorSeguro += (bulto[INDICES.VALOR_SEGURO] != null ? Number(bulto[INDICES.VALOR_SEGURO]) : 0);

			if (registrarBorrado) {
				arrayBorrados.push(bulto);
			}
		}
	});

	// Actualizar totales en pantalla
	actualizarTotalesEnPantalla(restasTotales);

	// Filtrar los bultos del servicio
	arrayListaPrincipal = arrayListaPrincipal.filter(bulto => bulto[INDICES.NRO_SERVICIO] !== nroServicio);

	// Procesamiento de la lista de servicios
	const servicioSeleccionado = arrayListaServAux.find(serv => serv[1] === nroServicio);
	const indexServicio = arrayListaServAux.indexOf(servicioSeleccionado);

	if (registrarBorrado) {
		// Obtener datos del servicio desde el servidor
		const respuesta = await fetch('/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=SERVICIOVINCULADO&usuario='
			+ mnuIdUser + '&idServ=' + bultoReferencia[INDICES.ID_SERVICIO]);
		const datosServicio = await respuesta.json();

		if (arrayListaServ) {
			const nuevoServicio = crearArregloServicio(datosServicio);
			arrayListaServ.push(nuevoServicio);
		}
	} else {
		arrayListaServ.push(arrayListaServAux[indexServicio]);
		arrayListaServAux.splice(indexServicio, 1);
	}
}

/**
 * Actualiza los totales en pantalla restando los valores especificados
 * @param {Object} valores - Objeto con los valores a restar
 */
function actualizarTotalesEnPantalla({peso, valorDeclarado, valorSeguro}) {
	cargaTotal -= peso.toFixed(2);
	totalDeclarado -= valorDeclarado.toFixed(2);
	totalSeguro -= valorSeguro.toFixed(2);

	let lblcargaTotal= document.getElementById('cargaTot') ;
	lblcargaTotal.textContent = cargaTotal;
	let lblTotalDeclarado = document.getElementById('lblTotDeclarado');
	lblTotalDeclarado.textContent = totalDeclarado < 1 ? 0:formatoEuropeo(totalDeclarado.toString());
	let lblTotalSeguro = document.getElementById("lblTotSeguro");
	lblTotalSeguro.textContent = totalSeguro<1?0:formatoEuropeo(totalSeguro.toString());
}

/**
 * Crea un arreglo con los datos del servicio para agregar a arrayListaServ
 * @param {Object} datos - Datos del servicio recibidos del servidor
 * @returns {Array} - Arreglo formateado para agregar a arrayListaServ
 */
function crearArregloServicio(datos) {
	return [
		datos.idServicio,
		datos.nroservicio,
		datos.idclienteremite,
		datos.nombreclienteremite,
		datos.apellidoclienteremite,
		datos.domicilioclienteremite,
		datos.emailclienteremite,
		datos.telefonoclienteremite,
		datos.idubicacionclienteremite,
		datos.idclientedestino,
		datos.nombreclientedestino,
		datos.apellidoclientedestino,
		datos.domicilioclientedestino,
		datos.emailclientedestino,
		datos.telefonoclientedestino,
		datos.idubicaciondestino,
		datos.estadoDespacho,
		datos.estadoCobro,
		datos.nota,
		datos.seFracciona,
		datos.alicDescuento,
		datos.montoDescuento,
		datos.alicIva,
		datos.montoIva,
		datos.alicSeguro,
		datos.montoSeguro,
		datos.montoServicio,
		datos.cantidadBultos,
		datos.montoTotal,
		datos.fecha
	];
}






// async function borrarEnvio(idBulto){
//
// 	inicializarTotales();
//
// 	 const bultoSeleccionado = arrayListaPrincipal.find(bulto => bulto[0] === idBulto);
// 		if(bultoSeleccionado[12]===1){
// 			if (bultoSeleccionado) {
//
// 				if(tipoMER.value == 'E' || tipoMER.value=='M'){
// 					arrayBorrados.push(bultoSeleccionado);
// 				}
//
//
// 	        	const index = arrayListaPrincipal.indexOf(bultoSeleccionado);
// 	        	arrayListaPrincipal.splice(index, 1);
// 	        	arrayListaBultos.push(bultoSeleccionado);
//
// 	        	cargaTotal -= bultoSeleccionado[3]
// 	        	lblcargaTot.textContent = cargaTotal;
//
// 	        	totalDeclarado -= bultoSeleccionado[13];
// 	        	lblTotDeclarado.textContent = totalDeclarado;
//
// 	        	totalSeguro -= (bultoSeleccionado[15]!=null ? Number(bultoSeleccionado[15]):0);
// 	        	lblTotSeguro.textContent = totalSeguro;
// 	        }
// 		} else {
// 			console.log(bultoSeleccionado);
// 			let nroServicio = bultoSeleccionado[7];
//
//
//
// 			arrayListaPrincipal.forEach(e =>{
// 				if(e[7]=== nroServicio){
// 					cargaTotal -= e[3];
//
// 					totalDeclarado -= e[13];
//
// 					totalSeguro -= (e[15]!=null? Number(e[15]):0);
//
// 					if(tipoMER.value == 'E' || tipoMER.value =='M'){
// 						arrayBorrados.push(e);
// 					}
// 				}
//
// 			})
// 			//Aqui refresco los totales restados en pantalla.
// 			lblcargaTot.textContent = cargaTotal;
// 			lblTotDeclarado.textContent=totalDeclarado;
// 			lblTotSeguro.textContent=totalSeguro;
//
// 			console.log(arrayBorrados);
// 			arrayListaPrincipal = arrayListaPrincipal.filter(array=>array[7]!== nroServicio);
//
//
//
//
// 			const idServSeleccionado = arrayListaServAux.find(serv => serv[1]=== nroServicio);
// 			const index = arrayListaServAux.indexOf(idServSeleccionado);
//
// 		    if(tipoMER.value=='E' || tipoMER.value=='M'){
//
// 				let resp = await fetch('/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=SERVICIOVINCULADO&usuario=' + mnuIdUser + '&idServ=' + bultoSeleccionado[5]);
// 				dato = await resp.json();
//
// 				console.log(dato);
//
// 				if(arrayListaServ){
// 					let arrayServ = [
// 						dato.idServicio,
// 						dato.nroservicio,
// 						dato.idclienteremite,
// 						dato.nombreclienteremite,
// 						dato.apellidoclienteremite,
// 						dato.domicilioclienteremite,
// 						dato.emailclienteremite,
// 						dato.telefonoclienteremite,
// 						dato.idubicacionclienteremite,
// 						dato.idclientedestino,
// 						dato.nombreclientedestino,
// 						dato.apellidoclientedestino,
// 						dato.domicilioclientedestino,
// 						dato.emailclientedestino,
// 						dato.telefonoclientedestino,
// 						dato.idubicaciondestino,
// 						dato.estadoDespacho,
// 						dato.estadoCobro,
// 						dato.nota,
// 						dato.seFracciona,
// 						dato.alicDescuento,
// 						dato.montoDescuento,
// 						dato.alicIva,
// 						dato.montoIva,
// 						dato.alicSeguro,
// 						dato.montoSeguro,
// 						dato.montoServicio,
// 						dato.cantidadBultos,
// 						dato.montoTotal,
// 						dato.fecha
// 					]
//
// 					arrayListaServ.push(arrayServ);
// 				}
// //				arrayListaServ.push(arrayListaServAux[index]);
// //    	    	arrayListaServAux.splice(index, 1);
//
// 			} else {
// 				arrayListaServ.push(arrayListaServAux[index]);
//     	    	arrayListaServAux.splice(index, 1);
//
// 			}
//
//         	console.log(arrayListaServ);
//
// 		}
// 		actualizarTablas();
//
// }

async function borrarOrdenDespachoEnBlanco(idOrdenDespacho) {
	let cadenaFetchEnvio =  '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=DELETE&usuario=' + mnuIdUser + '&id=' + idOrdenDespacho ;
	console.log(cadenaFetchEnvio);
	response = await fetch(cadenaFetchEnvio);
	dato = await response.json();

	if(dato){
		window.location.href = "/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARORDENESPENDIENTES&usuario=" + mnuIdUser;
	}
}

/**
 * FUNCION QUE SE LLAMA AL HACER CLICK EN ACEPTAR
 * (Graba el Despacho)
 */
btnGrabarDespacho.addEventListener('click',async (e)=>{
	
	
	switch(tipoMER.value){
		case 'R':
			if(arrayRecibidos.length>0){
				try{
				let response = await fetch('/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=RECIBIRDESPACHO&usuario=' + mnuIdUser + '&id=' + idDespacho.value, {
				method: 'POST',
				headers: {
					'Accept': 'application/json',
					'Content-type': 'application/json'
				},
				body: JSON.stringify(arrayRecibidos)
				})
				setTimeout(function() {
						window.location.href = "/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARORDENESPENDIENTES&usuario=" + mnuIdUser
					}, 2000)
					}catch(error){
						console.log(error)
						alert("error al grabar")
					}
			}else{
				Swal.fire({
		      		icon: "error",
		      		title: "Recepcion de Bultos",
		      		text: "Debe recibir un bulto para grabar.",
		    	});
			}
			break;
		case 'E':
			await editarEnvio(tipoMER.value);
			
			break;
		case 'A':
			await grabarNuevoDespacho()
			break;
		case 'M':
			await editarEnvio(tipoMER.value);
			break;
	}

	/**
	 * Función principal para editar un envío
	 * @param {string} tipo - Tipo de edición ('E' para en tránsito, 'M' para modificación)
	 */
	async function editarEnvio(tipo) {
		try {
			// Mostrar indicador de carga


			const nroEnvio = document.getElementById('nroEnvio').innerText;
			const fechaEnvio = document.getElementById('fechaEnvio').innerText;

			// Preparar objeto base de cabecera
			const envioCabecera = {};
			cargarCabecera(envioCabecera, nroEnvio, fechaEnvio);

			// Preparar datos según tipo de edición
			const datosEnvio = prepararDatosEnvio(tipo, envioCabecera, nroEnvio, fechaEnvio);
			const urlEndpoint = obtenerUrlEndpoint(tipo);

			// Construir objeto JSON para enviar
			const jsonEnvioEdicion = {
				envio: datosEnvio.cabecera,
				nuevoDetalle: ConstruirArrayDeObjetos(arrayListaPrincipal),
				detalleBaja: ConstruirArrayDeObjetos(arrayBorrados)
			};

			// Verificar bultos antes de proceder
			const accion = await verificarBultosDespacho(arrayListaPrincipal);

			switch (accion) {
				case "grabar":
					await enviarDatos(urlEndpoint, jsonEnvioEdicion);
					toggleLoadingIndicator(true);
					break;
				case "eliminar":
					let idOrdenDespacho = idDespacho.value;
					await borrarOrdenDespachoEnBlanco(idOrdenDespacho);
					break;
				case "cancelar":

					break;
			}


			// Redireccionar después de una pausa
			setTimeout(() => {
				redirigirSegunTipo(tipo);
			}, 2000);
		} catch (error) {
			console.error('Error al editar envío:', error);
		} finally {
			toggleLoadingIndicator(false);
		}
	}

	/**
	 * Controla la visibilidad del indicador de carga
	 * @param {boolean} mostrar - Indica si se debe mostrar el indicador
	 */
	function toggleLoadingIndicator(mostrar) {
		const display = mostrar ? 'flex' : 'none';
		document.getElementById('spinner').style.display = mostrar ? 'grid' : 'none';
		document.getElementById('overlay').style.display = display;
	}

	/**
	 * Prepara los datos del envío según el tipo de edición
	 * @param {string} tipo - Tipo de edición
	 * @param {Object} envioCabeceraBase - Objeto base de cabecera
	 * @param {string} nroEnvio - Número de envío
	 * @param {string} fechaEnvio - Fecha de envío
	 * @returns {Object} Datos preparados para enviar
	 */
	function prepararDatosEnvio(tipo, envioCabeceraBase, nroEnvio, fechaEnvio) {
		if (tipo === 'E') {
			const cabeceraEnTransito = { ...envioCabeceraBase };
			// Datos que se modifican en la actualización del envío en tránsito
			cabeceraEnTransito.codigoordencarga = nroEnvio;
			cabeceraEnTransito.fechaenvio = fechaEnvio;
			cabeceraEnTransito.cargamaxima = totalCargado;
			cabeceraEnTransito.preciototaldeclarado = totalDeclarado;
			cabeceraEnTransito.preciototalseguro = totalSeguro;
			cabeceraEnTransito.nota = Nota;

			return { cabecera: cabeceraEnTransito };
		}

		return { cabecera: envioCabeceraBase };
	}

	/**
	 * Obtiene la URL del endpoint según el tipo de edición
	 * @param {string} tipo - Tipo de edición
	 * @returns {string} URL del endpoint
	 */
	function obtenerUrlEndpoint(tipo) {
		const baseUrl = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio';
		const accion = tipo === 'E' ? 'EDITARENTRANSITO' : 'GRABARMODIFICACION';
		return `${baseUrl}?accion=${accion}&usuario=${mnuIdUser}`;
	}

	/**
	 * Envía los datos al servidor
	 * @param {string} url - URL del endpoint
	 * @param {Object} datos - Datos a enviar
	 * @returns {Promise<Response>} Promesa con la respuesta del servidor
	 */
	async function enviarDatos(url, datos) {
		return fetch(url, {
			method: 'POST',
			headers: {
				'Accept': 'application/json',
				'Content-type': 'application/json'
			},
			body: JSON.stringify(datos)
		});
	}

	/**
	 * Redirige al usuario a la página correspondiente según el tipo de edición
	 * @param {string} tipo - Tipo de edición
	 */
	function redirigirSegunTipo(tipo) {
		let urlBase = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio';
		const accion = tipo === 'E' ? 'LISTARORDENESEJEC' : 'LISTARORDENESPENDIENTES';

		window.location.href = `${urlBase}?accion=${accion}&usuario=${mnuIdUser}`;
	}
	/**
	 * Redirige al usuario a la página correspondiente según el tipo de edición
	 * @param {string} tipo - Tipo de edición
	 */
	function redirigirSegunTipo(tipo) {
		let urlBase = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio';
		const accion = tipo === 'E' ? 'LISTARORDENESEJEC' : 'LISTARORDENESPENDIENTES';

		window.location.href = `${urlBase}?accion=${accion}&usuario=${mnuIdUser}`;
	}

	/**
	 * Verifica si hay bultos en el despacho y muestra un SweetAlert si está vacío
	 * @param {Array} arrayBultos - Array con los bultos
	 * @returns {Promise<string>} Promesa que resuelve con un valor según la elección del usuario
	 */
	function verificarBultosDespacho(arrayBultos) {
		return new Promise((resolve) => {
			if (arrayBultos.length === 0) {
				// Mostrar SweetAlert con las tres opciones
				Swal.fire({
					title: '¡Atencion!',
					text: 'Esta por grabar un despacho sin ningun bulto.',
					icon: 'warning',
					showCancelButton: true,
					showDenyButton: true,
					confirmButtonColor: '#3085d6',
					cancelButtonColor: '#d33',
					denyButtonColor: '#6c757d',
					confirmButtonText: 'Grabar de todas formas',
					cancelButtonText: 'Eliminar el envio',
					denyButtonText: 'Cancelar grabacion'
				}).then((result) => {
					if (result.isConfirmed) {
						resolve("grabar");
					} else if (result.isDismissed && result.dismiss === Swal.DismissReason.cancel) {
						resolve("eliminar");
					} else {
						resolve("cancelar");
					}
				});
			} else {
				resolve("grabar");
			}
		});
	}




	// async function editarEnvio(tipo){
	// 	 document.getElementById('spinner').style.display = 'grid';
	// 	          document.getElementById('overlay').style.display = 'flex';
	//
	// 	let nroEnvio = document.getElementById('nroEnvio').innerText;
	// 	let fechaEnvio = document.getElementById('fechaEnvio').innerText;
	//
	// 	let envioCabecera = new Object();
	// 	let envioCabeceraEdicionEnTransito = new Object();
	//
	// 	let cadena = ''
	// 	cargarCabecera(envioCabecera, nroEnvio, fechaEnvio);
	//
	// 	if (tipo === 'E'){
	// 		//Asigno el objto envioCabecera a envioCabeceraEdicionEnTransito
	// 		envioCabeceraEdicionEnTransito = envioCabecera;
	// 		//Estos datos son los que se modifican con la actualizacion del
	// 		// envio en transito
	// 		envioCabeceraEdicionEnTransito.codigoordencarga = nroEnvio;
	// 		envioCabeceraEdicionEnTransito.fechaenvio = fechaEnvio;
	// 		envioCabeceraEdicionEnTransito.cargamaxima = totalCargado;
	// 		envioCabeceraEdicionEnTransito.preciototaldeclarado = totalDeclarado;
	// 		envioCabeceraEdicionEnTransito.preciototalseguro = totalSeguro;
	// 		envioCabeceraEdicionEnTransito.nota = Nota;
	//
	//
	// 		cadena = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=EDITARENTRANSITO&usuario=' + mnuIdUser
	// 	} else if (tipo === 'M'){
	// 		cadena = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=GRABARMODIFICACION&usuario=' + mnuIdUser
	// 	}
	//
	// 	let jsonEnvioEdicionEnTransito = {
	// 		envio: (tipo==='E'?envioCabeceraEdicionEnTransito:envioCabecera),
	// 		nuevoDetalle: ConstruirArrayDeObjetos(arrayListaPrincipal),
	// 		detalleBaja: ConstruirArrayDeObjetos(arrayBorrados)
	// 	};
	//
	// 	verificarBultosDespacho( arrayListaPrincipal).then((accion)=>{
	// 		switch (accion) {
	// 			case "grabar":
	// 				let response = await fetch( cadena , {
	// 					method: 'POST',
	// 					headers: {
	// 						'Accept': 'application/json',
	// 						'Content-type': 'application/json'
	// 					},
	// 					body: JSON.stringify(jsonEnvioEdicionEnTransito)
	// 				});
	// 			break;
	// 			case "eliminar":
	// 			break;
	// 			case "cancelar":
	// 			break;
	//
	// 		}
	//
	// 	});
	//
	//
	//
	//
	//
	//
	// 	setTimeout(function() {
	// 		let cadena;
	//
	// 		document.getElementById('spinner').style.display = 'none';
    //               document.getElementById('overlay').style.display = 'none';
	//
	// 		if (tipo === 'E'){
	// 			cadena = "/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARORDENESEJEC&usuario="
	// 		} else if(tipo==='M'){
	// 			cadena = "/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARORDENESPENDIENTES&usuario="
	// 		}
	//
	//
	// 		window.location.href = cadena + mnuIdUser
	// 	}, 2000)
	//
	//
	// }

	/**
	 * Verifica si hay bultos en el despacho y muestra un SweetAlert si está vacío
	 * @returns {Promise} Promesa que resuelve con un valor según la elección del usuario:
	 *   - "grabar": Grabar de todas formas
	 *   - "eliminar": Eliminar el envío
	 *   - "cancelar": Cancelar grabación
	 */
	// function verificarBultosDespacho( arrayListaPrincipal) {
	// 	return new Promise((resolve) => {
	// 		if (arrayListaPrincipal.length === 0) {
	// 			// Mostrar SweetAlert con las tres opciones
	// 			Swal.fire({
	// 				title: '¡Atención!',
	// 				text: 'Está por grabar un despacho sin ningún bulto.',
	// 				icon: 'warning',
	// 				showCancelButton: true,
	// 				showDenyButton: true,
	// 				confirmButtonColor: '#3085d6',
	// 				cancelButtonColor: '#d33',
	// 				denyButtonColor: '#6c757d',
	// 				confirmButtonText: 'Grabar de todas formas',
	// 				cancelButtonText: 'Eliminar el envío',
	// 				denyButtonText: 'Cancelar grabación'
	// 			}).then((result) => {
	// 				if (result.isConfirmed) {
	// 					// El usuario eligió "Grabar de todas formas"
	// 					resolve("grabar");
	// 				} else if (result.isDismissed && result.dismiss === Swal.DismissReason.cancel) {
	// 					// El usuario eligió "Eliminar el envío"
	// 					resolve("eliminar");
	// 				} else {
	// 					// El usuario eligió "Cancelar grabación" o cerró el diálogo
	// 					resolve("cancelar");
	// 				}
	// 			});
	// 		} else {
	// 			// Si hay bultos, no mostrar alerta y proceder con la grabación normal
	// 			resolve("grabar");
	// 		}
	// 	});
	// }


	function cargarCabecera(envioCabecera, nroEnvio, fechaEnvio){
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
		envioCabecera.idmovilsemi = objAcoplado.idmovil!=null?objAcoplado.idmovil:'';
		envioCabecera.marcasemi= objAcoplado.marca!=null?objAcoplado.marca:'';
		envioCabecera.modelosemi = objAcoplado.modelo!=null?objAcoplado.modelo:'';
		envioCabecera.patentesemi = objAcoplado.patente!=null?objAcoplado.patente:'';
		envioCabecera.nrobiensemi = objAcoplado.nrobien!=null?objAcoplado.nrobien:'';
	//	envioCabecera.fechacierre = '';
		envioCabecera.usernameapertura = userName;
	//	envioCabecera.usernamecierre = '';
		envioCabecera.estado = 'P'
		envioCabecera.idempresa = mnuIdEmpresa
		envioCabecera.nota = Nota;
		envioCabecera.preciototaldeclarado = totalDeclarado; 
		envioCabecera.preciototalseguro = totalSeguro;
			
	}
	
	async function grabarNuevoDespacho(){
		if (seGraba()){
		    document.getElementById('spinner').style.display = 'grid';
		          document.getElementById('overlay').style.display = 'flex';


			//Creo el objeto cabecera'
			let nroEnvio = document.getElementById('nroEnvio').innerText;
			let fechaEnvio = document.getElementById('fechaEnvio').innerText;
			
			
			let envioCabecera = new Object();
			
			cargarCabecera(envioCabecera, nroEnvio, fechaEnvio);
			
			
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
			            


					setTimeout(function() {
						document.getElementById('spinner').style.display = 'none';
			                  document.getElementById('overlay').style.display = 'none';
						window.location.href = "/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARORDENESPENDIENTES&usuario=" + mnuIdUser
					}, 2000)
			}
			
		}
		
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
		detalleLista.volumen = item[4],
		detalleLista.idServicio = item[5],
		detalleLista.sedespacho = item[6],
		detalleLista.nroServicio = item[7],
		detalleLista.fechaSolicitud = item[8],
		detalleLista.nombreClienteDestino =	item[9],
		detalleLista.apellidoClienteDestino = item[10],
		detalleLista.domicilioClienteDestino = item[11],
		detalleLista.seFracciona = item[12],
		detalleLista.valorDeclarado = item[13],
		detalleLista.montoTotal = item[14],
		detalleLista.montoSeguro = item[15],
		detalleLista.idServicioDet = item[16],
		detalleLista.idCliente = item[17]
		
		if(tipoMER == 'E'){
			detalleLista.codUbicacionDespacho = item[18],
			detalleLista.idUbicacionDespacho = item[19],
			detalleLista.fechaDespacho = item[20],
			detalleLista.usuarioDespacho = item[21],
			detalleLista.codUbicacionRecepcion = item[22],
			detalleLista.idUbicacionRecepcion = item[23],
			detalleLista.fechaRecepcion = item[24],
			detalleLista.usuarioRecepcion = item[25]
		}
		
		if(tipoMER == 'M'){
			detalleLista.destino = item[18];
		}
		
		lista.push(detalleLista);	
		
	})
	
	return lista;
}


/**
 * FUNCION QUE REALIZA LA VALIDACION ANTES DE GRABAR
 */
function seGraba(){
	let retorno = true;
	
	if( Object.keys(objUbicacionOrigen).length===0){
		Swal.fire({
      		icon: "error",
      		title: "Faltan datos",
      		text: "El remitente u origen es un dato obligatorio.",
    	});
    	retorno = false;
		
	}
	
	
	if(retorno && Object.keys(objUbicacionDestino).length === 0){
		Swal.fire({
      		icon: "error",
      		title: "Faltan datos",
      		text: "El destino es un dato obligatorio.",
    	});
    	retorno = false;
	}
	
	
	
	
	if(retorno && Object.keys(objCamion).length===0){
		Swal.fire({
      		icon: "error",
      		title: "Faltan datos",
      		text: "El despacho debe tener un camion vinculado.",
    	});
    	retorno = false;
	}
	
	if(retorno && objAcoplado.idmovil === objCamion.idmovil){
		Swal.fire({
      		icon: "error",
      		title: "Datos mal cargados",
      		text: "El acoplado o semi no puede ser el mismo que el camion.",
    	});
    	objAcoplado = new Object();
    	txtEnvioAcoplado.value = '';
    	
    	lblcargaMax.textContent=cargaMaxCamion;
    	retorno = false;
	}
	
	if(retorno && Object.keys(objChofer).length===0){
		Swal.fire({
      		icon: "error",
      		title: "Faltan datos",
      		text: "El despacho debe tener un chofer vinculado.",
    	});
    	retorno = false;
	}
	
	if(retorno && arrayListaPrincipal.length===0){
		Swal.fire({
      		icon: "error",
      		title: "Faltan datos",
      		text: "El despacho no incluye ningun servicio.",
    	});
    	retorno = false;
	}
	
	return retorno;
}



/**
 * FUNCION QUE REALIZA EL BORRADO DE LA ORDEN 
 */

function borrarOrdenDespacho(btn){
	
	//"${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=DELETE&usuario=<%=usuariologin.getIdUsuario() %>&id=${OrdenesEnvio.idordencarga}"
	let indice = btn.id.split("_");
	let ind = indice[1];
	
	let idOrdenDespacho = document.getElementById('idOrdenCarga_' + ind).innerText;
	let nroDespacho = document.getElementById('nroOrden_' + ind).innerText;
	
	
	const swalWithBootstrapButtons = Swal.mixin({
	  	customClass: {
	    	confirmButton: 'btn btn-success',
	    	cancelButton: 'btn btn-danger'
	  	},
	  	buttonsStyling: false
	})

	swalWithBootstrapButtons.fire({
	  title: 'Eliminar el despacho? ', 
	  text: nroDespacho,
	  icon: 'question',
	  showCancelButton: true,
	  confirmButtonText: 'Si, Eliminarlo!',
	  cancelButtonText: 'No, aun no!',
	  reverseButtons: true
	}).then(async (result) => {
	  if (result.isConfirmed) {
		
		let cadenaFetchEnvio =  '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=DELETE&usuario=' + mnuIdUser + '&id=' + idOrdenDespacho ; 
		  response = await fetch(cadenaFetchEnvio);
		  dato = await response.json();
			 
		 if(dato){
			 
			 swalWithBootstrapButtons.fire(
	      		'Eliminado!',
	      		'El envio ya fue eliminado.',	      
	   		 )	   		 
	   		 location.reload();
	   		 
		 } else{
			/* Read more about handling dismissals below */
	    	result.dismiss === Swal.DismissReason.cancel
			 
		 }
		 
	  } else 
	   {
	    swalWithBootstrapButtons.fire(
	      'Cancelado',
	      'El Envio aun no esta disponible'
	    )
	  }
	 
})
}



/**
 * FUNCION QUE REALIZA EL DESPACHO DE LA ORDEN
 */
function enviarOrden(btn){
	
	let indice = btn.id.split("_");
	let ind = indice[1];
	
	let idOrdenDespacho = document.getElementById('idOrdenCarga_' + ind).innerText;
	let nroDespacho = document.getElementById('nroOrden_' + ind).innerText;
	
	
	const swalWithBootstrapButtons = Swal.mixin({
	  	customClass: {
	    	confirmButton: 'btn btn-success',
	    	cancelButton: 'btn btn-danger'
	  	},
	  	buttonsStyling: false
	})

	swalWithBootstrapButtons.fire({
	  title: 'Despachar el pedido? ', 
	  text: nroDespacho,
	  icon: 'question',
	  showCancelButton: true,
	  confirmButtonText: 'Si, despacharlo!',
	  cancelButtonText: 'No, aun no!',
	  reverseButtons: true
	}).then(async (result) => {
	  if (result.isConfirmed) {
		
		let cadenaFetchEnvio =  '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=DESPACHAR&usuario=' + mnuIdUser + '&ide=' + idOrdenDespacho ;  
		  response = await fetch(cadenaFetchEnvio);
		  dato = await response.json();
			 
		 if(dato){
			 
			 swalWithBootstrapButtons.fire(
	      		'Despachado!',
	      		'El envio ya fue despachado.',	      
	   		 )	   		 
	   		 location.reload();
	   		 
		 } else{
			/* Read more about handling dismissals below */
	    	result.dismiss === Swal.DismissReason.cancel
			 
		 }
		 
	  } else 
	   {
	    swalWithBootstrapButtons.fire(
	      'Cancelado',
	      'El Envio aun no sera despachado'
	    )
	  }
	 
})
}










/**FUNCION QUE ME INICIALIZA LA PANTALLA DEL
 * DESPACHO CADA VEZ QUE ENTRO EN ALGUN MODO DE EDICION
 */
async function inicializarPantallaEnEdicion(tipo, id){
	let divTablaComun = document.getElementById('listaEnvioComun');
	let divTablaRecepcion = document.getElementById('listaEnvioRecepcion');
	let divTablaEdicionEnTransito = document.getElementById('editarEnTransito');
	let divTablaEdicionPrincipal = document.getElementById('editarListaPrincipal');
	let strCadenaCabecera='';
	let strCadenaDetalle='';
	
	cargarDatosUbicacionParaEdicionNormal(objUbicacionOrigen,idOrigen.value,nombreDestino.value,codigoOrigen.value,mnuIdEmpresa);
	cargarDatosUbicacionParaEdicionNormal(objUbicacionDestino,idDestino.value,nombreDestino.value,codigoDestino.value,mnuIdEmpresa);

	// <input type="hidden" id="nuevoDespachoTipoABM" name="nuevoDespachoTipoABM"
	// 	   value="${requestScope.nuevoDespachoTipoABM}"></input>
	// <input type="hidden" id="idDespacho" name="idDespacho" value="${requestScope.idDespacho}"></input>
	// <input type="hidden" id="idOrigen" name="idOrigen" value="${requestScope.idOrigen}"></input>
	// <input type="hidden" id="idDestino" name="idDestino" value="${requestScope.idDestino}"></input>
	// <input type="hidden" id="idCamion" name="idCamion" value="${requestScope.idCamion}"></input>
	// <input type="hidden" id="idSemi" name="idSemi" value="${requestScope.idSemi}"></input>
	// <input type="hidden" id="idChofer" name="idChofer" value="${requestScope.idchofer}"></input>
	// <input type="hidden" id="codigoOrigen" name="codigoOrigen" value="${origen.codUbicacion}"></input>
	// <input type="hidden" id="codigoDestino" name="codigoDestino" value="${destino.codUbicacion}"></input>
	// <input type="hidden" id="nombreOrigen" name="nombreOrigen" value="${origen.nombreUbicacion}"></input>
	// <input type="hidden" id="nombreDestino" name="nombreDestino" value="${destino.nombreUbicacion}"></input>
	// <input type="hidden" id="auxNota" name="auxNota" value="${despacho.nota}"></input>


	switch(tipo.value){
		case 'R':
			strCadenaDetalle = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=CARGARORDENDETALLE&id=' + id.value + '&usuario=' + mnuIdUser;
			//Cargo el json con el detalle del envio
			let responseR = await fetch(strCadenaDetalle);
			let datoR = await responseR.json();
			console.log(datoR);
					
			cargarArrayDeBultos(datoR);
			break;
		case 'E':
			strCadenaDetalle = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=MODIFICARENVIAJE&id=' + id.value + '&usuario=' + mnuIdUser;
			let responseE = await fetch(strCadenaDetalle);
			let datoE = await responseE.json();
			console.log(datoE);
			
			cargarArrayDeBultosConEntregas(datoE)
			break;
		case 'M':
			strCadenaDetalle = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=DETALLEENVIO&id=' + id.value + '&usuario=' + mnuIdUser;	
			//Cargo el Json con lo datos del envio para editar sin Despacho
			let responseM = await fetch(strCadenaDetalle);
			let datoM=await responseM.json();
			console.log(datoM);
			
			cargarArrayDeBultosParaModificar(datoM);
			break;
		
	}
	
	
	
	console.log("===VERIFICANDO VARIABLES INVISIBLES===");
	console.log(idDespacho.value);

	console.log(objCabeceraDespacho)
	
	// voy a cambiar la lista principal
	if(tipoMER.value==='R'){
			divTablaComun.classList.add('d-none');
			divTablaRecepcion.classList.remove('d-none');
			divTablaEdicionEnTransito.classList.add('d-none');
			divTablaEdicionPrincipal.classList.add('d-none');
			
	}
	if(tipoMER.value==='E'){
		divTablaComun.classList.add('d-none');
		divTablaRecepcion.classList.add('d-none');
		divTablaEdicionEnTransito.classList.remove('d-none');
		divTablaEdicionPrincipal.classList.add('d-none');
	}
	if(tipoMER.value==='M'){
		divTablaComun.classList.add('d-none');
		divTablaRecepcion.classList.add('d-none');
		divTablaEdicionEnTransito.classList.add('d-none');
		divTablaEdicionPrincipal.classList.remove('d-none');
	}
		
	
}	



/**
 * ================ FUNCIONES ARMADORAS DE LISTAS (NO COLOCAR NADA DESPUES)==========================
 */

/**
 * FUNCION QUE ARMA LA TABLA PRINCIPAL DEL DESPACHO
 */
dataTablePrincipal = null; // Inicializado como null
const principalTablaElement = document.querySelector('#principalTabla');
if (principalTablaElement) {
		dataTablePrincipal = new DataTable(principalTablaElement, {
	    columns: [
	        { title: 'Bulto', visible: true },
	        { title: 'Cantidad', visible: true },
	        { title: 'Descripcion', visible: true },
	        { title: 'Peso', visible: true },
	        { title: 'Volumen', visible: false},
	        { title: 'idServicio', visible: false},
	        { title: 'Sedespacho', visible: false },
	        { title: 'Servicio', visible: true },
	        { title: 'Fecha', visible: true },
	        { title: 'nombre', visible: false },
	        { title: 'apellido', visible: false },
	        { title: 'domicilio', visible: false },
	        { title: 'seFracciona', visible: false },
	        { title: 'Valor', visible:true},
	        { title: 'Monto', visible: false},
	        { title: 'Seguro', visible:true},
	        { title: 'idServicioDet', visible:false},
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

/**
 * FUNCION QUE ARMA LA BUSQUEDA Y SELECCION DE SERVICIOS INDIVISIBLES
 */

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
					parseFloat((item.montoDescuento||0).toFixed(2)),
					item.alicIva,
					parseFloat((item.montoIva||0).toFixed(2)),
					item.alicSeguro,
					parseFloat((item.montoSeguro||0).toFixed(2)),
					parseFloat((item.montoServicio||0).toFixed(2)),
					item.cantidadBultos,
					parseFloat((item.montoTotal||0).toFixed(2)),
					item.fecha
					
				]
				
				arrayListaServ.push(arrayServ);
				console.log(arrayServ);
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
		            
		            if(tipoMER.value=='E' || tipoMER.value == 'M'){
						//Aqui filtro el array de borrados para ver si existen el servicio
						//seleccionado de la lista
						let arrayAuxBorradosFiltrados = arrayBorrados.filter(array=>array[5] == idServicio);
						
						if(arrayAuxBorradosFiltrados.length > 0){
							// Si existe hago un push en la lista principal y reemplazo la lista de borrados por
							// una listara filtrada con los bultos que se quitaron
						
							arrayAuxBorradosFiltrados.forEach(e =>{
								arrayListaPrincipal.push(e);
								
							});
						
							
							arrayBorrados = arrayBorrados.filter(array=>array[5] !== idServicio)
							
							actualizarTablas();
						} else {
							//Si no existe en el array de borrados llamo a la funcion cargarBultosDelServicio
							cargarBultosDelServicio(idServicio);	
						}
						
					}else{
						cargarBultosDelServicio(idServicio);	
					}
		            
		            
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

/**
 * FUNCION QUE ARMA LA BUSQUEDA Y SELECCION DE BULTOS INDIVIDUALES
 */
async function armarListaBultos(){
	 if (!listaPrincipalCargada) {
		let strCadena = '/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=BULTOSPENDIENTES&usuario=' + mnuIdUser;
	
		let respuesta = await fetch(strCadena);
		let data = await respuesta.json();
		let arrayBulto = [];

		console.log("Array de bultos individuales.")
		console.log(data);

		data.forEach(item=>{
			arrayBulto = [			
					item.idBulto,
					item.cantidad,
					item.descripcion,
					parseFloat((item.pesoEnBulto || 0).toFixed(2)),
					parseFloat((item.volumenEnBulto || 0).toFixed(2)),
					item.idServicio,
					item.sedespacho,
					item.nroServicio,
					item.fechaSolicitud,
					item.nombreClienteDestino,
					item.apellidoClienteDestino,
					item.domicilioClienteDestino,
					item.seFracciona,
					parseFloat((item.valorDeclaradoEnBulto||0).toFixed(2)),
					parseFloat((item.precioEnvioEnBulto||0).toFixed(2)),
					parseFloat((item.montoSeguroEnBulto||0).toFixed(2)),
					item.idServicioDet,
					item.idCliente,
					
				];
				
				if(tipoMER.value=='M'){
					arrayBulto.push('');
				}
			
			
				if(tipoMER.value=='E'){
						arrayBulto.push('');
						arrayBulto.push('');
						arrayBulto.push('');
						arrayBulto.push('');
						arrayBulto.push('');
						arrayBulto.push('');
						arrayBulto.push('');
						arrayBulto.push('');
						
						
					}
			
					
				arrayListaBultos.push(arrayBulto);	
			
			
		});
		
	
		dataTableModal = null; // Inicializado como null
		const modalTablaElement = document.querySelector('#findBultos');
		if (modalTablaElement) {
			
				if(tipoMER.value !='E'){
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
			        { title: 'Volumen', visible: false},
			        { title: 'idServicio', visible:false},
			        { title: 'Sedespacho', visible: false },
			        { title: 'Servicio', visible: true },
			        { title: 'Fecha', visible: true },
			        { title: 'nombre', visible: true },
			        { title: 'apellido', visible: true },
			        { title: 'domicilio', visible: true },
			        { title: 'seFracciona', visible: false },
			        { title: 'Valor', visible:false},
	        		{ title: 'Monto', visible: false},
	        		{ title: 'Seguro', visible:false},
	        		{ title: 'idServicioDet', visible:false}, 
	        		{ title: 'idCliente', visible:false} 
	        		        
			    ],
			    
			    data: arrayListaBultos
			});
				} else {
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
				        { title: 'Volumen', visible: false},
				        { title: 'idServicio', visible: false},
				        { title: 'Sedespacho', visible: false },
				        { title: 'Servicio', visible: true },
				        { title: 'Fecha', visible: true },
				        { title: 'nombre', visible: true },
				        { title: 'apellido', visible: true },
				        { title: 'domicilio', visible: true },
				        { title: 'seFracciona', visible: false },
				        { title: 'Valor', visible:true},
				        { title: 'Monto', visible: false},
				        { title: 'Seguro', visible:true},
				        { title: 'idServicioDet', visible:false},	
				        { title: 'idCliente', visible:false},        
				        { title: 'codUbicacionDespacho', visible:false},
						{ title: 'idUbicacionDespacho', visible:false},
						{ title: 'fechadespacho', visible:false},
						{ title: 'usuariodespacho', visible:false},
						{ title: 'codubicacionrecepcion', visible:false},
						{ title: 'idubicacionrecepcion', visible:false},
						{ title: 'fechaRecepcion', visible:false},
						{ title: 'usuariorecepcion', visible:false}
						
				            
				    ],            
					data: arrayListaBultos
					});
					
				}
				
				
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

/**
 * FUNCION QUE CARGA LA LISTA DE ENVIOS EN LA EDICION EN TRANSITO
 */
function cargarArrayDeBultosConEntregas(dato){
	console.log(dato);
	
	inicializarTotales();
	
	dato.forEach(item => {
		let arrayBulto = [				
				item.idBulto,
				item.cantidad,
				item.descripcion,
				parseFloat((item.peso||0).toFixed(2)),
				parseFloat((item.volumen||0).toFixed(2)),
				item.idServicio,
				item.sedespacho,
				item.nroServicio,
				item.fechaSolicitud,
				item.nombreClienteDestino,
				item.apellidoClienteDestino,
				item.domicilioClienteDestino,
				item.seFracciona,
				parseFloat((item.valorDeclarado||0).toFixed(2)),
				parseFloat((item.montoTotal||0).toFixed(2)),
				parseFloat((item.montoSeguro||0).toFixed(2)),
				item.idServicioDet,
				item.codUbicacionDespacho,
				item.idUbicacionDespacho,
				item.fechaDespacho,
				item.usuarioDespacho,
				item.codUbicacionRecepcion,
				item.idUbicacionRecepcion,
				item.fechaRecepcion,
				item.usuarioRecepcion,
				item.idCliente
							
				];
				arrayListaPrincipal.push(arrayBulto);
				
				console.log(item.peso);
				cargaTotal += item.peso;
				lblcargaTot.textContent = cargaTotal.toFixed(2);
				
		}
		
		);
		dataTablePrincipal = null; // Inicializado como null
	const enTransitoTableElement = document.querySelector('#editarEnTransitoTable');
	if (enTransitoTableElement) {
		dataTablePrincipal = new DataTable(enTransitoTableElement, {
	    columns: [
			{ title: 'Bulto', visible: true },
	        { title: 'Cantidad', visible: true },
	        { title: 'Descripcion', visible: true },
	        { title: 'Peso', visible: true },
	        { title: 'Volumen', visible: false},
	        { title: 'idServicio', visible: false},
	        { title: 'Sedespacho', visible: false },
	        { title: 'Servicio', visible: true },
	        { title: 'Fecha', visible: true },
	        { title: 'nombre', visible: false },
	        { title: 'apellido', visible: false },
	        { title: 'domicilio', visible: false },
	        { title: 'seFracciona', visible: false },
	        { title: 'Valor', visible:true},
	        { title: 'Monto', visible: false},
	        { title: 'Seguro', visible:true},
	        { title: 'idServicioDet', visible:false},	        
	        { title: 'codUbicacionDespacho', visible:false},
			{ title: 'idUbicacionDespacho', visible:false},
			{ title: 'fechadespacho', visible:false},
			{ title: 'usuariodespacho', visible:false},
			{ title: 'codubicacionrecepcion', visible:false},
			{ title: 'idubicacionrecepcion', visible:false},
			{ title: 'fechaRecepcion', visible:false},
			{ title: 'usuariorecepcion', visible:false},
			{ title: 'idCliente', visible:false},
			{ title: 'Estado', visible:true, 
	        	render: function(data, type, row, meta){
					if(row[24]!==''){
						return 'Recibido ' + row[21];
					} else {
						return '';
					}
//
			}},
	        { title: 'Accion', visible:true, data:null,
	        	render: function(data, type, row, meta){
					if(row[24]!==''){
						return ''
					} else {
						if(row[18] === mnuIdUbicacion){
								return "<button type='button' class='btn btn-light' "
								+ "data-bs-placement='top' title='Borrar Bulto' "
								+ "name='btnBorrarEnvio'"
								+ "><i class='fa-solid fa-trash-can'></i></button>"   

							
						} else{ 
							if(row[18]===''){
								return "<button type='button' class='btn btn-light' "
								+ "data-bs-placement='top' title='Borrar Bulto' "
								+ "name='btnBorrarEnvio'"
								+ "><i class='fa-solid fa-trash-can'></i></button>"   

							}else{
								return ""
							}
									
						}
						    
					}
//
			}},
//	        	
			
//			                   
	    ],                
			
	    data: arrayListaPrincipal
	});
}

 	enTransitoTableElement.addEventListener('click', function(event) {
        
        const boton=event.target.closest('button'); //El elemento que recibio el click
        
        if(boton && boton.closest('td')){
			const fila = boton.closest('tr'); // Obtiene la fila
    		let bultoSeleccionado = fila.querySelector('td:first-child').textContent;//fila.find('td:eq(0)').text(); // Contenido de la primera columna
    		borrarEnvio(bultoSeleccionado);	
		}
        
        
	});

}


/**
 * FUNCION QUE ASIGNA EL CONTENIDO DE LA CABECERA DEL DESPACHO
 * A LA PANTALLA DE EDICION DE LA ORDEN DE DESPACHO
 */
function cargarArrayDeBultos(dato){
	console.log(dato);
	dato.forEach(item=>{
				let arrayBulto = [
				
				item.idBulto,
				item.cantidad,
				item.descripcion,
				parseFloat((item.peso||0).toFixed(2)),
				parseFloat((item.volumen||0).toFixed(2)),
				item.idServicio,
				item.sedespacho,
				item.nroServicio,
				item.fechaSolicitud,
				item.nombreClienteDestino,
				item.apellidoClienteDestino,
				item.domicilioClienteDestino,
				item.seFracciona,
				parseFloat((item.valorDeclarado||0).toFixed(2)),
				parseFloat((item.montoTotal||0).toFixed(2)),
				parseFloat((item.montoSeguro||0).toFixed(2)),
				item.idServicioDet,
				item.destino
				];
				

				arrayListaPrincipal.push(arrayBulto);
				
				cargaTotal += item.peso;
				lblcargaTot.textContent = cargaTotal.toFixed(2);
			});
			
	dataTablePrincipal = null; // Inicializado como null
	const recepcionTableElement = document.querySelector('#recepcionTabla');
	if (recepcionTableElement) {
		dataTablePrincipal = new DataTable(recepcionTableElement, {
	    columns: [
//			{ title: 'Recibido', visible:true,
//				render: function(data,type,row,meta){
//					return "<input type='checkbox' name='chkRecibido'"
//				}
//			},
	        { title: 'Bulto', visible: true },
	        { title: 'Cantidad', visible: true },
	        { title: 'Descripcion', visible: true },
	        { title: 'Peso', visible: true },
	        { title: 'Volumen', visible: false},
	        { title: 'idServicio', visible: false},
	        { title: 'Sedespacho', visible: false },
	        { title: 'Servicio', visible: true },
	        { title: 'Fecha', visible: true },
	        { title: 'nombre', visible: false },
	        { title: 'apellido', visible: false },
	        { title: 'domicilio', visible: false },
	        { title: 'seFracciona', visible: false },
	        { title: 'Valor', visible:true},
	        { title: 'Monto', visible: false},
	        { title: 'Seguro', visible:true},
	        { title: 'idServicioDet', visible:false},
	        { title: 'destino', visible:true},
	        { title: 'Acciones', visible:true,
	        	render: function(data, type, row, meta) {
						return "<div class='form-check'>" + 
						"<input class='form-check-input' type='checkbox' value='' id='flexCheckDefault' name='recibirBulto'>" + 
						"<label class='form-check-label' for='flexCheckDefault'>" + 
						" Recibir " + "</label></div>"
						
						}
			}
//			                   
	    ],                //'<a href="#" class="bulto-link" data-bulto-id="' + row[0] + '">' + data + '</a>';
			
	    data: arrayListaPrincipal
	    
	});
		
	}
	
	recepcionTableElement.addEventListener('click', function(event) {
        const check=event.target.closest('input'); //El elemento que recibio el click
        if(check && check.closest('td')){
			const fila = check.closest('tr'); // Obtiene la fila
    		let bultoRecibido = fila.querySelector('td:first-child').textContent;//fila.find('td:eq(0)').text(); // Contenido de la primera columna
    		
    		if(check.checked){
				arrayRecibidos.push(bultoRecibido);
			}else{
				const idBultoRecibido = arrayRecibidos.find(Serv => Serv[0] === bultoRecibido);
		        const index = arrayRecibidos.indexOf(idBultoRecibido);
		        arrayRecibidos.splice(index, 1);
			}
    		
		}
        
	});
	
}

/**
 * FUNCION QUE CARGA LA LISTA DE BULTOS EN LA MODIFICACION DEL
 * ENVIO ANTES DE DESPACHAR.
 */
function cargarArrayDeBultosParaModificar(dato){
	arrayListaPrincipal=[];
	console.log(dato);
	dato.forEach(item=>{
		let arrayBulto=[
			item.idBulto,
			item.cantidad,
			item.descripcion,
			parseFloat((item.peso||0).toFixed(2)),
			parseFloat((item.volumen||0).toFixed(2)),
			item.idServicio,
			item.sedespacho,
			item.nroServicio,
			item.fechaSolicitud,
			item.nombreClienteDestino,
			item.apellidoClienteDestino,
			item.domicilioClienteDestino,
			item.seFracciona,
			parseFloat((item.valorDeclarado||0).toFixed(2)),
			parseFloat((item.montoTotal||0).toFixed(2)),
			parseFloat((item.montoSeguro||0).toFixed(2)),
			item.idServicioDet,
			item.idCliente,
			item.destino			
			];
			
			arrayListaPrincipal.push(arrayBulto);
			
			cargaTotal += item.peso;
			lblcargaTot.textContent = cargaTotal.toFixed(2);
	});
	
	dataTablePrincipal = null; // Inicializado como null
	const editTableElement = document.querySelector('#tablaPrincipalAEditar');
	if(editTableElement){
		dataTablePrincipal = new DataTable(editTableElement, {
			columns: [
	        { title: 'Bulto', visible: true },
	        { title: 'Cantidad', visible: true },
	        { title: 'Descripcion', visible: true },
	        { title: 'Peso', visible: true },
	        { title: 'Volumen', visible: false},
	        { title: 'idServicio', visible: false},
	        { title: 'Sedespacho', visible: false },
	        { title: 'Servicio', visible: true },
	        { title: 'Fecha', visible: true },
	        { title: 'nombre', visible: false },
	        { title: 'apellido', visible: false },
	        { title: 'domicilio', visible: false },
	        { title: 'seFracciona', visible: false },
	        { title: 'Valor', visible:true},
	        { title: 'Monto', visible: false},
	        { title: 'Seguro', visible:true},
	        { title: 'idServicioDet', visible:false},
	        { title: 'idCliente', visible:false},
	        { title: 'destino', visible:false},
	        { title: 'Acciones', visible:true,
	        	render: function(data, type, row, meta) {
			                return "<button type='button' class='btn btn-light' "
								+ "data-bs-placement='top' title='Borrar Bulto' "
								+ "name='btnBorrarEnvio'"
								+ "><i class='fa-solid fa-trash-can'></i></button>"} }     
	    ],              
			
	    data: arrayListaPrincipal
		});
		
		editTableElement.addEventListener('click', function(event){
			
		});
	}
	

	editTableElement.addEventListener('click', function(event) {
        
        const boton=event.target.closest('button'); //El elemento que recibio el click
        
        if(boton && boton.closest('td')){
			const fila = boton.closest('tr'); // Obtiene la fila
    		let bultoSeleccionado = fila.querySelector('td:first-child').textContent;//fila.find('td:eq(0)').text(); // Contenido de la primera columna
    		borrarEnvio(bultoSeleccionado);	
		}
        
        
	});

}





/**
 * =================FIN DE FUNCIONES ARMADORAS DE LISTAS (NO COLOCAR NADA ANTES)======================
 */


fetch("sirplaTransporteServletOrdenesEnvio", {
	method: "POST"
})
.then(response => response.json())
.then(data => {
	if(data.error){
		Swal.fire({
			icon: "error",
			title: data.titulo,
			text: data.mensaje,
			confirmButtonText: "Continuar",
			confirmButtonColor: '#3085d6'

		});
	}
});