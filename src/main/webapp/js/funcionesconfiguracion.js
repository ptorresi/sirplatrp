/**
 * 
 */
var mnuIdUser = document.getElementById('idUser').value;
var contFila = 1;
let cmbModConfUbicacion = document.getElementById('cmbModConfUbicacion');
let btnNuevaConfiguracion = document.getElementById('btnNuevaConfiguracion');
let tipoABM = document.getElementById('tipoABM');
var campoConfirmacion = document.getElementById('campoConfirmacion')
var submitBorrar = document.getElementById("submitBorrar")
var configObject;
var codUbicacion;
var codMes;

let zero='0';	


function ocultarBtnEnviar (){
	let btnSubmit = document.getElementById("submitFichaConfiguracion");
    let btnModificarUbicacion = document.getElementById("modificarFichaConfiguracion");
	btnSubmit.style.display = "none";
	btnModificarUbicacion.style.display = "block";
}

function ocultarBtnModificar (){
	let btnSubmit = document.getElementById("submitFichaConfiguracion");
    let btnModificarUbicacion = document.getElementById("modificarFichaConfiguracion");
	btnSubmit.style.display = "block";
	btnModificarUbicacion.style.display = "none";
}


btnNuevaConfiguracion.addEventListener('click', async (e)=>{
	tipoABM = "A";
	
	ocultarBtnModificar();
	
	const resultado= await fetch('/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + mnuIdUser);
	
	const ubicaciones = await resultado.json();
	
	if (ubicaciones!=null){
		ubicaciones.forEach (element => (armarComboUbicacion(element,cmbModConfUbicacion)));
			
		
		
	}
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
	
	let txtPruebaMascara = document.getElementById('txtPruebaMascara');
	let txtPruebaNumero = document.getElementById('txtPruebaMascaraValor');
	
	txtPruebaMascara.value = (componente1!=''?componente1 + '-':'') + (componente2!=''?componente2 + '-':'') + (componente3!=''?componente3:'');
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

