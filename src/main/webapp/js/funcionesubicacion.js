
var ubicacionTipoABM = document.getElementById('tipoABM').value;

function ocultarBtnEnviar (){
	let btnSubmit = document.getElementById("submitUbicacionAlta");
    let btnModificarUbicacion = document.getElementById("submitUbicacionModificar");
	btnSubmit.style.display = "none";
	btnModificarUbicacion.style.display = "block";
}

function ocultarBtnModificar (){
	let btnSubmit = document.getElementById("submitUbicacionAlta");
    let btnModificarUbicacion = document.getElementById("submitUbicacionModificar");
	btnSubmit.style.display = "block";
	btnModificarUbicacion.style.display = "none";
}

function formularioAgregar(){
	let formUbicacion =
	document.getElementById("frmFichaUbicacion");
	formUbicacion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletUbicacion?accion=ALTAUBI");
	
	formUbicacion.setAttribute("method","POST");
}

function formularioModificar(){
	let formUbicacion =
	document.getElementById("frmFichaUbicacion");
	formUbicacion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletUbicacion?accion=EDITARUBI");
	
	formUbicacion.setAttribute("method","POST");
}

function blanquearFormulario(){
	let txtCodigo = document.getElementById('txtCodUbicacon')
	let nombre = document.getElementById('txtNombreUbicacion')
    let idUbicacionform = document.getElementById('idUbicacion')
	txtCodigo.value = ""
	nombre.value = ""
	idUbicacionform = ""
}
 
 function mostrarUbicacion(btn,idUsuario){
	blanquearFormulario
	let indice = btn.id.split("_");
	let idUbicacion = document.getElementById('idUbicacion_'+indice[1]).innerText;
	let codigoUbic = document.getElementById('codUbicacion_'+indice[1]).innerText;
	let nameUbic = document.getElementById('nombreUbicacion_'+indice[1]).innerText;
	
	let tipoABM = document.getElementById('tipoABM')
	let txtCodigo = document.getElementById('txtCodUbicacon')
	let nombre = document.getElementById('txtNombreUbicacion')
	let idUbicacionform = document.getElementById('idUbicacion')
	
	tipoABM.value = "M"
	txtCodigo.value = codigoUbic
	nombre.value = nameUbic
	idUbicacionform.value = idUbicacion
	formularioModificar();
	ocultarBtnEnviar();
	}
	
	var btnNuevaUbicacion= document.getElementById('btnNuevaUbicacion');
	btnNuevaUbicacion.addEventListener('click', e=>{
		ocultarBtnModificar()
		formularioAgregar()
		blanquearFormulario()
	})
	
//function EditarUbicacion (btn,idUsuario){
//	let indice = btn.id.split("_");
//	let btnEditarUbicacion = document.getElementById('btnEditarUbicacion_'+indice[1]).innerText;
//    }	
// function borrarUbicacion (btn,idUsuario){
//		let indice = btn.id.split("_");
//	let btnBorrarUbicacion = document.getElementById('btnBorrarUbicacion_'+indice[1]).innerText;
//	}
//	