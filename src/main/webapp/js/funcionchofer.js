
var choferTipoABM = document.getElementById('tipoABM');

function ocultarBtnEnviar (){
	let btnSubmit = document.getElementById("submitChoferAlta");
    let btnModificarCamion = document.getElementById("modalChoferModificar");
	btnSubmit.style.display = "none";
	btnModificarCamion.style.display = "block";
}

function ocultarBtnModificar (){
	let btnSubmit = document.getElementById("submitChoferAlta");
    let btnModificarCamion = document.getElementById("modalChoferModificar");
	btnSubmit.style.display = "block";
	btnModificarCamion.style.display = "none";
}

function formularioAgregar(){
	let formCamion =
	document.getElementById("frmFichaChoferes");
	formCamion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletChofer?accion=ALTACHOFER");
	
	formCamion.setAttribute("method","POST");
}

function formularioModificar(){
	let formCamion =
	document.getElementById("frmFichaChoferes");
	formCamion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletChofer?accion=EDITARCHOFER");
	
	formCamion.setAttribute("method","POST");
}

const detectarChofer = (idd)  =>{
	let indice = idd.id.split("_");  //boton recibio btneditar_34 obtengo el 34
	
	camionTipoABM = "M";
	
	let idChofer = document.getElementById('idChofer');
	idChofer.value = document.getElementById("idChofer_"+ indice[1]).innerText;
	
	let txtNombre = document.getElementById("txtNombre");
	txtNombre.value = document.getElementById("nombre_" + indice[1]).innerText;
	
	let txtApellido = document.getElementById("txtApellido");
	txtApellido.value = document.getElementById("apellido_" + indice[1]).innerText;
	
	let txtNroRegistro = document.getElementById("txtNroRegistro")
	txtNroRegistro.value = document.getElementById("nroRegistro_" + indice[1]).innerText;
	
	let txtCategoria = document.getElementById("txtCategoria")
	txtCategoria.value = document.getElementById("categoria_" + indice[1]).innerText;

	
	let txtVencimiento = document.getElementById("txtVencimiento")
	
	txtVencimiento.value = document.getElementById("vencimiento_" + indice[1]).innerText;

	
	let txtTelefono = document.getElementById("txtTelefono")
	txtTelefono.value = document.getElementById("telefono_" + indice[1]).innerText;

	
	let txtMail = document.getElementById("txtMail")
	txtMail.value = document.getElementById("mail_" + indice[1]).innerText;

    let txtCalle = document.getElementById("txtCalle")
    txtCalle.value=  document.getElementById("calle_" + indice[1]).innerText;
    
    let txtPiso = document.getElementById("txtPiso")
    txtPiso.value=  document.getElementById("piso_" + indice[1]).innerText;
    
    let txtDto = document.getElementById("txtDto")
    txtDto.value=  document.getElementById("dto_" + indice[1]).innerText;
    
    let txtCodPost = document.getElementById("txtCodPost")
    txtCodPost.value=  document.getElementById("codPost_" + indice[1]).innerText;
	
	let txtLocalidad = document.getElementById("txtLocalidad")
    txtLocalidad.value=  document.getElementById("localidad_" + indice[1]).innerText;
    
    let txtProvincia = document.getElementById("txtProvincia")
    txtProvincia.value=  document.getElementById("provincia_" + indice[1]).innerText;
    
    let txtPais = document.getElementById("txtPais")
    txtPais.value=  document.getElementById("pais_" + indice[1]).innerText;
    
    let txtNumero = document.getElementById("txtNumero")
	 txtNumero.value=  document.getElementById("numero_" + indice[1]).innerText;
	formularioModificar() 
	ocultarBtnEnviar()
	// modificar
	//const item = idMovil.find((cam)=>cam.id==idd)
//	console.log(indice)
}






function mostrarNuevo(){
	
	if(choferTipoABM.value=="M"){
	
		blanquear();


	} else {
		
		
		
		choferTipoABM.value = "A";
		blanquear();
		formularioAgregar()
		ocultarBtnModificar()
	}
	
	
	
	
	// agregar 
}

function blanquear(){
	document.getElementById('txtNombre').value = "";
	document.getElementById('txtApellido').value="";
	document.getElementById('txtNroRegistro').value="";
    document.getElementById("txtVencimiento").value="";
    document.getElementById("txtTelefono").value="";
    document.getElementById("txtMail").value="";
    document.getElementById("txtCalle").value="";
    document.getElementById("txtPiso").value="";        
    document.getElementById("txtDto").value="";        
    document.getElementById("txtCodPost").value="";        
    document.getElementById("txtLocalidad").value="";        
    document.getElementById("txtProvincia").value="";        
    document.getElementById("txtPais").value="";        
    document.getElementById("txtNumero").value=""
    document.getElementById("txtCategoria").value=""
}

