//let idMovil = document.getElementById("idMovil_${orderCli.count")
//let nroBien = document.getElementById("nroBien_${orderCli.count")
//let marca = document.getElementById("marca_${orderCli.count")
//let modelo = document.getElementById("modelo_${orderCli.count")
//let descripcion = document.getElementById("descripcion_${orderCli.count")
//let patente = document.getElementById("patente_${orderCli.count")
//let tara = document.getElementById("tara_${orderCli.count")
//let cargaMax = document.getElementById("cargaMax_${orderCli.count")
//let idUbicacion = document.getElementById("idUbicacion_${orderCli.count")
//let username = document.getElementById("username_${orderCli.count")
//let idEmpresa = document.getElementById("idEmpresa_${orderCli.count")
//let btnEditar = document.getElementById("btneditar_${orderCli.count")


var camionTipoABM = document.getElementById('tipoABM').value;
var campoConfirmacion = document.getElementById('campoConfirmacion')
var submitBorrar = document.getElementById("submitBorrar")

function ocultarBtnEnviar (){
	let btnSubmit = document.getElementById("submitCamionAlta");
    let btnModificarCamion = document.getElementById("modalCamionModificar");
	btnSubmit.style.display = "none";
	btnModificarCamion.style.display = "block";
}

function ocultarBtnModificar (){
	let btnSubmit = document.getElementById("submitCamionAlta");
    let btnModificarCamion = document.getElementById("modalCamionModificar");
	btnSubmit.style.display = "block";
	btnModificarCamion.style.display = "none";
}

function formularioAgregar(){
	let formCamion =
	document.getElementById("frmFichaCamiones");
	formCamion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletCamiones?accion=ALTACAMION");
	
	formCamion.setAttribute("method","POST");
}

function formularioModificar(){
	let formCamion =
	document.getElementById("frmFichaCamiones");
	formCamion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletCamiones?accion=EDITARCAMION");
	
	formCamion.setAttribute("method","POST");
}

function formularioEliminar(){
	let formCamion =
	document.getElementById("frmFichaCamiones");
	formCamion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletCamiones?accion=BORRARCAMION");
							
	formCamion.setAttribute("method","POST");
}

const detectarCamion = (idd)  =>{
	let indice = idd.id.split("_");  //boton recibio btneditar_34 obtengo el 34
	
	camionTipoABM = "M";
	
	let txtMarca = document.getElementById("txtMarca");
	txtMarca.value = document.getElementById("marca_" + indice[1]).innerText;
	
	let txtModelo = document.getElementById("txtModelo")
	txtModelo.value = document.getElementById("modelo_" + indice[1]).innerText;
	
	let txtNroBien = document.getElementById("txtNroBien")
	txtNroBien.value = document.getElementById("nroBien_" + indice[1]).innerText;
	
	let txtDescripcion = document.getElementById("txtDescripcion")
	txtDescripcion.value = document.getElementById("descripcion_" + indice[1]).innerText;

	
	let txtPatente = document.getElementById("txtPatente")
	
	txtPatente.value = document.getElementById("patente_" + indice[1]).innerText;

	
	let txtTara = document.getElementById("txtTara")
	txtTara.value = document.getElementById("tara_" + indice[1]).innerText;

	
	let txtCargaMax = document.getElementById("txtCargaMax")
	txtCargaMax.value = document.getElementById("cargaMax_" + indice[1]).innerText;

    let idMovil = document.getElementById("idCamion")
    idMovil.value=  document.getElementById("idMovil_" + indice[1]).innerText;
	
	formularioModificar() 
	ocultarBtnEnviar()
	// modificar
	//const item = idMovil.find((cam)=>cam.id==idd)
//	console.log(indice)
}



const borrarCamion = (idd) =>{
	let indice = idd.id.split("_");
}




function mostrarNuevo(){
	let tipoAbm = document.getElementById("tipoABM");
	
	if(camionTipoABM=="M"){
	
		document.getElementById('txtMarca').value = "";
		document.getElementById('txtModelo').value="";
		document.getElementById('txtCargaMax').value="";
        document.getElementById("txtTara").value="";
        document.getElementById("txtNroBien").value="";
        document.getElementById("txtPatente").value="";
        document.getElementById("txtDescripcion").value="";        


	}
	
	camionTipoABM = "A";
	
	formularioAgregar()
	ocultarBtnModificar()
	// agregar 
}

	function mostrarFuncionAEliminar(btnEliminar){
		
		let indice= btnEliminar.id.split("_");
		let idUbicacion = document.getElementById('idMovil_'+indice[1]).innerText;
		let codigoUbic = document.getElementById('marca_'+indice[1]).innerText;
		let nameUbic = document.getElementById('modelo_'+indice[1]).innerText;
		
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
				let idUbicacionParaBorrar = document.getElementById('idABorrar').value
			
				formularioEliminar()
				
				
						})
		}
	})
	