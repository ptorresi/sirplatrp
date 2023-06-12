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




