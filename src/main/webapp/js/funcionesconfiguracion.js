/**
 * 
 */
var mnuIdUser = document.getElementById('idUser').value;

let entroFuncion = 0;

//Definicion de campos combos del modal de configuracion de mascaras de numeracion


let cmbModConfDocumUbicacion = document.getElementById('cmbModConfDocumUbicacion');
let cmbModConfComprobante = document.getElementById('cmbModConfComprobante');

//Definicion de campos combos del modal de configuracion de Talonarios
let cmbModConfUbicacion = document.getElementById('cmbModConfUbicacion');
let cmbModConfDocumComprobante = document.getElementById('cmbModConfDocumComprobante');

//Definicion de los helper de modal de configuracion de mascara de las operaciones
let helperCmbUbicacion = document.getElementById('helperModConfUbicacion');
let helperCmbComprobante = document.getElementById('helperModConfComprobante');
let helperComponente1 = document.getElementById('helperTxtModalConfiguracionComponente1');
let helperComponente2 = document.getElementById('helperTxtModalConfiguracionComponente2');
let helperComponente3 = document.getElementById('helperTxtModalConfiguracionComponente3');
let helperSemilla=document.getElementById('helpertxtModalConfiguracionSemilla');


//Definicion de campos input del modal de configuracion de numeracion
let txtComponente1 = document.getElementById('txtModalConfiguracionComponente1');
let txtComponente2 = document.getElementById('txtModalConfiguracionComponente2');
let txtComponente3 = document.getElementById('txtModalConfiguracionComponente3');
let txtSemilla = document.getElementById('txtModalConfiguracionSemilla');
let txtPruebaMascara = document.getElementById('txtPruebaMascara');
let txtPruebaNumero = document.getElementById('txtPruebaMascaraValor');
let modConfValorConfigurable = document.getElementById('modConfValorConfigurable');






let btnNuevaConfiguracion = document.getElementById('btnNuevaConfiguracion');
let tipoABM = document.getElementById('tipoABM');
var campoConfirmacion = document.getElementById('campoConfirmacion')
var submitBorrar = document.getElementById("submitBorrar")
var configObject = new Object();
var codUbicacion;
 
var codMes;
let btnSubmit = document.getElementById("submitFichaConfiguracion");
let btnModificarUbicacion = document.getElementById("modificarFichaConfiguracion");
let zero='0';	

let indiCmbUbi=0;
let indiCmbDocu=0;

var frmConfigVistaIva = document.getElementById("configIva");
var frmConfigVistaDto = document.getElementById("configDto");
var frmConfigVistaSeguro = document.getElementById("configSeguro");
var tipoSelectIva = document.getElementById("tipoSelectIva");
var tipoSelectSeguro = document.getElementById("tipoSelectSeguro");
var tipoSelectDto = document.getElementById("tipoSelectDto");
var optChekIva = document.getElementsByName('radioOptionIva');
var optChekSeguro = document.getElementsByName('radioOptionSeguro');
var optChekDescuento = document.getElementsByName('radioOptionDescuento');

var tabOpciones = document.getElementById('opciones');
var mnuConfMostrarIva = document.getElementById('muestroIva');
var mnuConfMostrarSeguro = document.getElementById('muestroSeguro');
var mnuConfMostrarDescuento = document.getElementById('muestroDescuento');

function ocultarBtnEnviar (){
	btnSubmit.style.display = "none";
	btnModificarUbicacion.style.display = "block";
}

function ocultarBtnModificar (){
	btnSubmit.style.display = "block";
	btnModificarUbicacion.style.display = "none";
}


function mostrarHelpers(helper){

	helper.style.display="block";
}

function ocultarHelpers(helper){
	helper.style.display="none";
}
// encontre bug en esta funcion. por cada vez que tocaba el boton se renderizaban de vuelta los elementos de la lista

let cantidadDeClics = 0;

btnNuevaConfiguracion.addEventListener('click', async (e)=>{
	tipoABM = "A";
	  cantidadDeClics++;
 if (cantidadDeClics == 1 && entroFuncion==0) {
	ocultarBtnModificar();
	
	const resultado= await fetch('/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + mnuIdUser);
	
	const ubicaciones = await resultado.json();
	ocultarHelpers(helperCmbUbicacion);
	ocultarHelpers(helperCmbComprobante);
	ocultarHelpers(helperComponente1);
	ocultarHelpers(helperComponente2);
	ocultarHelpers(helperComponente3);
	ocultarHelpers(helperSemilla);
	
	if (ubicaciones!=null){
		ubicaciones.forEach (element => (armarComboUbicacion(element,cmbModConfUbicacion)));
			
	}
	else{
		console.log("Ya renderizada la lista")
	}
}})
btnNuevaConfiguracion.addEventListener('click', async (e)=>{
	document.getElementById('idConfiguracionModalDet').value = '';
  document.getElementById('modConfidEmpresa').value = '';
  document.getElementById('modConfValorConfigurable').value = '';
  document.getElementById('cmbModConfUbicacion').value = 'Seleccione una Ubicacion';
  document.getElementById('cmbModConfComprobante').value = 'Seleccione un Comprobante';
  document.getElementById('txtModalConfiguracionComponente1').value = '';
  document.getElementById('txtModalConfiguracionComponente2').value = '';
  document.getElementById('txtModalConfiguracionComponente3').value = '';
  document.getElementById('txtModalConfiguracionSemilla').value = '';
  document.getElementById('txtPruebaMascara').value = '';
  document.getElementById('txtPruebaMascaraValor').value = '';
})



//Funcion que arma el desplegable de ubicaciones
function armarComboUbicacion(dato,lista){
	const option = document.createElement('option');
	option.textContent = dato.nombreUbicacion;
	option.value = dato.codUbicacion;
	
	lista.appendChild(option)

}


/**
 * =============
 * 
 * INICIO DE FUNCIONES Y METODOS QUE ARMAN LOS CODIGOS DE 
 * 
 * DOCUMENTOS (NO PONER NADA DESPUES DE ESTO)
 * 
 * =============
 */

//Funcion que retorna el codigo de ubicacion
function traerCodigoUbicacion(){
	return cmbModConfUbicacion.value;
	
}
//Funcion que retorna los 3 caracteres por el mes
function traerLetrasMes(){
	const fecha = new Date();
	const mesActual = fecha.getMonth() + 1; 
	let carMes = '';
	
	switch (mesActual) {
		case 1:
			carMes='ENE';
		break;
		case 2:
			carMes= 'FEB';
			break;
		case 3:
			carMes= 'MAR';
			break;
		case 4:
			carMes='ABR';
			break;
		case 5:
			carMes='MAY';
			break;
		case 6:
			carMes='JUN';
			break;
		case 7:
			carMes='JUL';
			break;
		case 8:
			carMes='AGO';
			break;
		case 9:
			carMes='SEP';
			break;
		case 10:
			carMes='OCT';
			break;
		case 11:
			carMes='NOV';
			break;
		case 12:
			carMes='DIC';
			break;
	}
	return carMes;
	
	
}
//Funcion que trae el numero formateado
function traerNumero(valor){
	
	let semilla = document.getElementById('txtModalConfiguracionSemilla').value;
	
	let aux = valor;
	let auxVec = aux.split('@');
	console.log(auxVec);
	let pos=auxVec[1];
	if (isNaN(pos)){
		return pos
	}else{
		if(pos <= 10){
			if(Number(pos)<semilla.length){
				return semilla;
			}else{
				let numdoc = zero.repeat(Number(pos) - semilla.length)+semilla;
				return numdoc;
			}
			
			
		} else {
			return pos;
		}
	}
}
//Funcion que retorna el valor del componente
function valorComponente1(){
	let componente1 = document.getElementById('txtModalConfiguracionComponente1').value;
	let retornoComp1 = '';
	if (componente1){
		if (componente1 != null || componente1 != ''){
			let auxComponente1 = componente1.split('@');
			
			
			if(!isNaN(auxComponente1[1])){
				retornoComp1 = traerNumero(componente1);
			} else {
				switch(componente1){
					case '@U':
						retornoComp1 = traerCodigoUbicacion();
						break;
					case '@M':
						retornoComp1 = traerLetrasMes();
						break;
					default:
						retornoComp1 = componente1;
				}
			}		
			
		}
	}
		
	return retornoComp1;
}
//Funcion que retorna el valor del componente
function valorComponente2(){
	let componente2 = document.getElementById('txtModalConfiguracionComponente2').value;
	let retornoComp2 = '';
	if (componente2){
		if (componente2 != null || componente2 != ''){
		
			let auxComponente2 = componente2.split('@');
	
			
			if(!isNaN(auxComponente2[1])){
				retornoComp2 = traerNumero(componente2);
			} else {
				switch(componente2){
					case '@U':
						retornoComp2 = traerCodigoUbicacion();
						break;
					case '@M':
						retornoComp2 = traerLetrasMes();
						break;
					default:
						retornoComp2 = componente2;
				}
			}
		
		}
	}
	
	
	
	return retornoComp2;
}
//Funcion que retorna el valor del componente
function valorComponente3(){
	let componente3 = document.getElementById('txtModalConfiguracionComponente3').value;
	
	let retornoComp3='';
	
	if (componente3){
		if (componente3 != null || componente3 != ''){
			let auxComponente3 = componente3.split('@');
			
			
			if(!isNaN(auxComponente3[1])){
				retornoComp3 = traerNumero(componente3);
			} else {
				switch(componente3){
					case '@U':
						retornoComp3 = traerCodigoUbicacion();
						break;
					case '@M':
						retornoComp3 = traerLetrasMes();
						break;
					default:
						retornoComp3 = componente3;
				}
			}
		}
	}	
	
	return retornoComp3;
}
//Funcion que arma el codigo correspondiente
function armarCodigo(){
	let codigoCompuesto = '';
	let vc1 = valorComponente1();
	let vc2 = valorComponente2();
	let vc3 = valorComponente3();
	
	codigoCompuesto = (vc1!=''? vc1 + '-': '') + ( vc2!=''? vc2 + '-':'') + (vc3!=''? vc3:'');
	
	return codigoCompuesto;
}
//Funcion que imprime la mascara en pantalle
function pruebaMascara(){
	let componente1 = document.getElementById('txtModalConfiguracionComponente1').value;
	let componente2 = document.getElementById('txtModalConfiguracionComponente2').value;
	let componente3 = document.getElementById('txtModalConfiguracionComponente3').value;
	
	txtPruebaMascara.value = (componente1!=''?componente1 + '-':'') + (componente2!=''?componente2 + '-':'') + (componente3!=''?componente3:'');
	modConfValorConfigurable.value = (componente1!=''?componente1 + '-':'') + (componente2!=''?componente2 + '-':'') + (componente3!=''?componente3:'');
	txtPruebaNumero.value = armarCodigo();
	
}

/**
 * =============
 * 
 * FIN DE FUNCIONES Y METODOS QUE ARMAN LOS CODIGOS DE 
 * 
 * DOCUMENTOS (NO PONER NADA ANTES DE ESTO)
 * 
 * =============
 */


cmbModConfUbicacion.addEventListener('change', (e)=>{
	if(cmbModConfUbicacion.selectedIndex!=0){
		ocultarHelpers(helperCmbUbicacion);
	}
})

cmbModConfComprobante.addEventListener('change', (e)=>{
	if(cmbModConfComprobante.selectedIndex!=0){
		ocultarHelpers(helperCmbComprobante);
	}
})

txtComponente1.addEventListener('change',(e)=>{
	ocultarHelpers(helperComponente1);
})

txtComponente2.addEventListener('change',(e)=>{
	ocultarHelpers(helperComponente2);
})

txtComponente3.addEventListener('change',(e)=>{
	ocultarHelpers(helperComponente3);
})

txtSemilla.addEventListener('change',(e)=>{
	ocultarHelpers(helperSemilla);
})

btnSubmit.addEventListener('click', (e)=>{
	
	e.preventDefault();
	if (seGraba()){
		
		document.getElementById('frmmodalFichaConfiguracion').submit();
//		
	}
})

function seGraba(){
	let retorno = true;
	indiCmbUbi = document.getElementById('cmbModConfUbicacion').selectedIndex;
	indiCmbDocu = document.getElementById('cmbModConfComprobante').selectedIndex;
	
	if(indiCmbUbi == 0){
		mostrarHelpers(helperCmbUbicacion);
		return false;		
	}
	
	if(indiCmbDocu == 0){
		mostrarHelpers(helperCmbComprobante);
		return false;
	}
	
	if(txtComponente1.value==""){
		mostrarHelpers(helperComponente1);
		return false;
	}
	
	if(txtComponente2.value==""){
		mostrarHelpers(helperComponente2);
		return false;
	}
	
	if(txtComponente3.value==""){
		mostrarHelpers(helperComponente3);
		return false;
	}
	
	if(txtSemilla.value==""){
		mostrarHelpers(helperSemilla);
		return false;
	}
	
	
	return retorno;
}



function mostrarConfiguracion(idConfiguracion, idUsuario){
	
}


async function mostrarConfiguracionEnModal(idConfiguracion, usuarioLogin) {
	entroFuncion++
	ocultarBtnEnviar()
	
	if(entroFuncion==1 &&cantidadDeClics==0){
	const resultado= await fetch('/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + mnuIdUser);
	
	const ubicaciones = await resultado.json();
	ocultarHelpers(helperCmbUbicacion);
	ocultarHelpers(helperCmbComprobante);
	ocultarHelpers(helperComponente1);
	ocultarHelpers(helperComponente2);
	ocultarHelpers(helperComponente3);
	ocultarHelpers(helperSemilla);
	
	if (ubicaciones!=null){
		ubicaciones.forEach (element => (armarComboUbicacion(element,cmbModConfUbicacion)));
			
	}
  ocultarHelpers(helperCmbUbicacion)
  ocultarHelpers(helperCmbComprobante)
  ocultarHelpers(helperComponente1);
  ocultarHelpers(helperComponente2);
  ocultarHelpers(helperComponente3);
  ocultarHelpers(helperSemilla);
}

	
	let modificarFichaConfiguracion = document.getElementById("modificarFichaConfiguracion")
    let url = `/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=MODIFICARCONFIGURACION&idConfiguracion=${idConfiguracion}&usuariologin=${usuarioLogin}`;
    let response = await fetch(url);

    if (response.ok) {
        let data = await response.json();
        console.log(data);
        
        let datoASplit = data.valorConfigurable
        const partes = datoASplit.split('-');

        
        // Asigna los valores a los campos del modal
        document.getElementById('idConfiguracionModalDet').value = data.idConfiguracion;
        document.getElementById('cmbModConfUbicacion').value = data.codUbicacion;
        document.getElementById('cmbModConfComprobante').value = data.nombreConfiguracion;
        document.getElementById('txtModalConfiguracionComponente1').value =partes[0]
        document.getElementById('txtModalConfiguracionComponente2').value =partes[1]
        document.getElementById('txtModalConfiguracionComponente3').value = partes[2]
        document.getElementById('txtModalConfiguracionSemilla').value = data.codigoConfiguracion;
        
        

// Luego, puedes llamar a esta función al hacer clic en un botón, por ejemplo:
	modificarFichaConfiguracion.addEventListener('click', (e) => {
    
    
      const formulario = document.getElementById('frmmodalFichaConfiguracion');
      //FALTA CREAR LA RUTA PARA Q MODIFIQUE 
	  formulario.action = '/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=EDITARCONF&usuario='+mnuIdUser; 
	  formulario.method = 'POST'
	  formulario.submit();
	  
	  setTimeout(function() {
				window.location.href = "/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=LISTARCONFIGURACION&usuario=" + mnuIdUser
			}, 2000)
    
});

        
     
        // Abre el modal
        $('#modalConfig').modal('show');
    } else {
        console.error('Error al obtener los datos de configuración existentes');
    }
}




if(frmConfigVistaIva){
	frmConfigVistaIva.addEventListener('click', async (event)=>{
	let strCadena = "/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=ALTACONFIGIVA"; 
	switch(event.target.id){
		case 'roiListaPrecio':
			tipoSelectIva.value="LP";
			break;
		case 'roiDetalle':
			tipoSelectIva.value="DE"
			break;
		case 'roiTotal':
			tipoSelectIva.value="TO"
			break;
		default:
			tipoSelectIva.value="TO"
	}
		if(tipoSelectIva.value!=""){
			
			respuesta = await fetch(strCadena + '&tsi=' + tipoSelectIva.value);
			
		}
	}
)

}

if(frmConfigVistaSeguro){
	frmConfigVistaSeguro.addEventListener('click', async (event)=>{
		let strCadena = "/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=ALTACONFIGSEGURO";
		
		switch(event.target.id){
			case 'rosListaPrecio':
				tipoSelectSeguro.value='LP';
				break;
			case 'rosDetalle':
				tipoSelectSeguro.value='DE';
				break;
			case 'rosTotal':
				tipoSelectSeguro.value='TO';
				break
			default:	
				tipoSelectSeguro.value='TO';
		}
		
		if(tipoSelectSeguro.value!=''){
			
			respuesta = await fetch(strCadena + '&tss=' + tipoSelectSeguro.value);
		}
	})
}

if(frmConfigVistaDto){
	frmConfigVistaDto.addEventListener('click',async (event)=>{
		let strCadena = "/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=ALTACONFIGDTO";
		switch(event.target.id){
			case 'rodDetalle':
				tipoSelectDto.value='DE';
				break;
			case 'rodTotal':
				tipoSelectDto.value='TO';
				break;
			default:
				tipoSelectDto.value='TO';
		}
		if(tipoSelectDto.value!=''){
			respuesta = await fetch(strCadena + '&tsd=' + tipoSelectDto.value);
		}
	})
}

tabOpciones.addEventListener('click', (e)=>{
	switch(mnuConfMostrarIva){
		case 'TO':
			let roiTotal = document.getElementById('roiTotal');
			roiTotal.checked=true;
			break;
		case 'LP':
			let roiListaPrecio = document.getElementById('roilistaPrecio');
			roiListaPrecio.checked=true;
			break;
		default:
			let roiDetalle=document.getElementById('roiDetalle');
			roiDetalle.checked=true;
	}
	switch(mnuConfMostrarSeguro){
		case 'TO':
			break;
		case 'LP':
			break;
		default:
			
	}
	switch(mnuConfMostrarDescuento){
		case 'TO':
			break;
		default:
	}
})
	/**
	 * CODIFICACION RELACIONADA CON LA CONFIGURACION DE TALONARIOS
	 * No colocar nada debajo de esta linea que no tenga que ver con esto
	 *
	 */


		//Definicion de los Helper del modal de configuracion de los talonarios.
	let helperModConfDocumUbicacion=document.getElementById('helperModConfDocumUbicacion');
	let helperModConfDocumComprobante=document.getElementById('helperModConfDocumComprobante');
	let helpertxtModalDescripcionDocumento = document.getElementById('helpertxtModalDescripcionDocumento');
	let helpertxtModalLetraDocum = document.getElementById('helpertxtModalLetraDocum');
	let helpertxtNumUbic = document.getElementById('helpertxtNumUbic');
	let helpertxtNumInicio = document.getElementById('helpertxtNumInicio');
	let helpertxtNumFin = document.getElementById('helpertxtNumFin');
	let helpertxtNumActual = document.getElementById('helpertxtNumActual');
	let helpertxtCantCopias = document.getElementById('helpertxtCantCopias');
	let helpertxtFechaVtoDoc = document.getElementById('helpertxtFechaVtoDoc');

//Definicion de campos input del modal de configuracion de talonarios
	let txtModalDescripcionDocumento = document.getElementById('txtModalDescripcionDocumento');
	let txtModalLetraDocum = document.getElementById('txtModalLetraDocum');
	let txtNumUbic = document.getElementById('txtNumUbic');
	let txtNumInicio = document.getElementById('txtNumInicio');
	let txtNumFin = document.getElementById('txtNumFin');
	let txtNumActual = document.getElementById('txtNumActual');
	let txtCantCopias = document.getElementById('txtCantCopias');
	let txtFechaVtoDoc = document.getElementById('txtFechaVtoDoc');
	let idConfiguracion = document.getElementById('idConfiguracionModalDet');
	let modConfIdEmpresa = document.getElementById('modConfIdEmpresa');
	let modConfValorConfigurableTalonario = document.getElementById('modConfValorConfigurable');
	let comboUbicacionTalonario = document.getElementById('cmbModConfDocumUbicacion');
	let comboComprobanteTalonario = document.getElementById('cmbModConfDocumComprobante');


	function mostrarBotonGuardar() {
		document.getElementById('submitFichaConfTalonarios').style.display = 'block';
		document.getElementById('modificarFichaConfTalonarios').style.display = 'none';
	}

	function mostrarBotonModificar() {
		document.getElementById('submitFichaConfTalonarios').style.display = 'none';
		document.getElementById('modificarFichaConfTalonarios').style.display = 'block';
	}

	function limpiarCamposFormulario() {
		// Limpiando campos de texto
		txtModalDescripcionDocumento.value = '';
		txtModalLetraDocum.value = '';
		txtNumUbic.value = '';
		txtNumInicio.value = '0';
		txtNumFin.value = '0';
		txtNumActual.value = '0';
		txtCantCopias.value = '0';
		txtFechaVtoDoc.valueAsDate = new Date();
		idConfiguracion.value = '';
		modConfIdEmpresa.value = '';
		modConfValorConfigurable.value = '';

		// Reseteando combos a su primera opción
		comboUbicacionTalonario.selectedIndex = 0;
		comboComprobanteTalonario.selectedIndex = 0;
	}

// Función para ocultar todos los campos
	function ocultarCamposDocumento() {
		// Oculta los helpers
		helperModConfDocumUbicacion.style.display = "none";
		helperModConfDocumComprobante.style.display = "none";
		helpertxtModalDescripcionDocumento.style.display = "none";
		helpertxtModalLetraDocum.style.display = "none";
		helpertxtNumUbic.style.display = "none";
		helpertxtNumInicio.style.display = "none";
		helpertxtNumFin.style.display = "none";
		helpertxtNumActual.style.display = "none";
		helpertxtCantCopias.style.display = "none";
		helpertxtFechaVtoDoc.style.display = "none";
	}

// Función para mostrar todos los campos
	function mostrarCamposDocumento() {
		// Muestra los helpers
		helperModConfDocumUbicacion.style.display = "block";
		helperModConfDocumComprobante.style.display = "block";
		helpertxtModalDescripcionDocumento.style.display = "block";
		helpertxtModalLetraDocum.style.display = "block";
		helpertxtNumUbic.style.display = "block";
		helpertxtNumInicio.style.display = "block";
		helpertxtNumFin.style.display = "block";
		helpertxtNumActual.style.display = "block";
		helpertxtCantCopias.style.display = "block";
		helpertxtFechaVtoDoc.style.display = "block";
	}

// Función para mostrar campos específicos (opcional)
	function mostrarCamposEspecificos(campos) {
		campos.forEach(campo => {
			campo.style.display = "block";
		});
	}

// Función para ocultar campos específicos (opcional)
	function ocultarCamposEspecificos(campos) {
		campos.forEach(campo => {
			campo.style.display = "none";
		});
	}

	async function cargarUbicaciones() {
		const resultado= await fetch('/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + mnuIdUser);

		const ubicaciones = await resultado.json();

		if (ubicaciones!=null){
			ubicaciones.forEach (element => (armarComboUbicacion(element,cmbModConfDocumUbicacion)));

		}
		else{
			console.log("Ya renderizada la lista")
		}
	}

	// Define todas las funciones en el scope global
	window.inicializarFormularioNuevoTalonario = function() {
		console.log('Intentando inicializar formulario');
		ocultarCamposDocumento();
		console.log('Ocultando campos');
		mostrarBotonGuardar();
		console.log('Mostrar los botones');
		limpiarCamposFormulario();
		console.log('Limpiar campos');
		cargarUbicaciones();
		console.log('Cargar Ubicaciones');
	};


	// let botonNuevoTalonario = document.getElementById('btnNuevoTalonario');
	// botonNuevoTalonario.addEventListener('click', () => {
	// 	inicializarFormularioNuevoTalonario();
	// })

	document.addEventListener('DOMContentLoaded', function() {
		let botonNuevoTalonario = document.getElementById('btnNuevoTalonario');

		if (botonNuevoTalonario) {
			botonNuevoTalonario.addEventListener('click', function() {
				console.log('Intentando inicializar formulario');
				try {
					inicializarFormularioNuevoTalonario();
				} catch (error) {
					console.error('Error al inicializar:', error);
				}
			});
		} else {
			console.error('Botón no encontrado');
		}
	});




	/**
	 * FIN DE LA CODIFICACION RELACIONADA CON LA CONFIGURACION DE TALONARIOS
	 * No colocar nada por encima de esta linea que no tenga algo que ver con este bloque.
	 */




	

