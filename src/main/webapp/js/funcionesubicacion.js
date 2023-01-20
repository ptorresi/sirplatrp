
var ubicacionTipoABM = document.getElementById('tipoABM').value;
var campoConfirmacion = document.getElementById('campoConfirmacion')
var submitBorrar = document.getElementById("submitBorrar")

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
 function formularioEliminar(){
	let formUbicacion =
	document.getElementById("frmConfirmDelete")
	formUbicacion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletUbicacion?accion=BORRARUBI");
	
	formUbicacion.setAttribute("method","POST");
}
function blanquearFormulario(){
	let txtCodigo = document.getElementById('txtCodUbicacon')
	let nombre = document.getElementById('txtNombreUbicacion')
    let idUbicacionform = document.getElementById('idUbicacion')
	txtCodigo.value = ""
	nombre.value = ""
	idUbicacionform.value = ""
}
 
 function mostrarUbicacion(btn){
	
	let indice = btn.id.split("_");
	let codigoUbic = document.getElementById('codUbicacion_'+indice[1]).innerText;
	let idUbicacion = document.getElementById('idUbicacion_'+indice[1]).innerText;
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
	
	function mostrarFuncionAEliminar(btnEliminar,idUsuario){
		
		let indice= btnEliminar.id.split("_");
		let idUbicacion = document.getElementById('idUbicacion_'+indice[1]).innerText;
		let codigoUbic = document.getElementById('codUbicacion_'+indice[1]).innerText;
		let nameUbic = document.getElementById('nombreUbicacion_'+indice[1]).innerText;
		
		let campo1 = document.getElementById("campo1")
		campo1.value=codigoUbic;
		console.log(codigoUbic);
		console.log(campo1.value)
		
		let campo2 = document.getElementById("campo2")
     	campo2.value=nameUbic;
     	console.log(nameUbic)
		console.log(campo2.value)
		
		let etiqueta1 = document.getElementById("etiqueta1")
		etiqueta1.innerText="Codigo Ubicacion"
		let etiqueta2 = document.getElementById("etiqueta2")
		etiqueta2.innerText="Nombre Ubicacion"
		
		let idABorrar = document.getElementById('idABorrar');
		idABorrar.value = idUbicacion;
		
		//		else{
//		  mostrarFuncionAEliminar(btnEliminar,idUsuario)
//		}
	}
	
	
	
	let onchhange= campoConfirmacion.addEventListener("change",()=>{
		if(campoConfirmacion.value==="BoRRar"){
			submitBorrar.classList.remove("disabled")
			submitBorrar.addEventListener("click",()=>{
				let idUbicacionParaBorrar = document.getElementById('idUbicacion').value
				
				formularioEliminar()
				
						})
		}
	})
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