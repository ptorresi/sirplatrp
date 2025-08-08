
    
   

	var contFila = 1;
	var mnuIdUser = document.getElementById('idUser').value;
	var campoConfirmacion = document.getElementById('campoConfirmacion')
	var submitBorrar = document.getElementById("submitBorrar")
	var userId = document.getElementById("userId").value
	
	// Función para cargar las ubicaciones y seleccionar automáticamente la ubicación del cliente
// Función para cargar las ubicaciones y seleccionar una específica
async function fetchAUbicacion(clienteId) {
    let strCadena = '/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + userId;

    try {
        let respuesta = await fetch(strCadena);
        let rtaLista = await respuesta.json();
        console.log(rtaLista);

        let selectElement = document.getElementById('txtTUbicacionCliente');
        selectElement.innerHTML = '';
        
        let emptyOption = document.createElement('option');
        emptyOption.value = "sin ubicacion"; // Valor vacío
        emptyOption.textContent = 'sin ubicacion'; // Texto vacío
        selectElement.appendChild(emptyOption);

        // Agregar una opción vacía al principio del select
        
        // Agregar las ubicaciones como opciones
        rtaLista.forEach(item => {
            let option = document.createElement('option');
            option.value = item.idUbicacion;
            option.textContent = `${item.codUbicacion} - ${item.nombreUbicacion}`;
            selectElement.appendChild(option);

            // Verifica si el valor del cliente coincide con el valor actual de la opción
            if (item.idUbicacion === clienteId) {
                selectElement.value = item.idUbicacion;
            }
        });

    } catch (error) {
        console.error('Error al cargar las opciones de ubicación:', error);
    }
}

// Función para mostrar los datos del cliente en el modal
function mostrarCliente(idCli, idUser) {
    let idCliente = idCli;
    OcultarSubmit();
    formularioModificar();
    blanquearFormularioModal();

    let cliente = new Object();
    let cadena = "/sirpla-transporte/sirplaTransporteServletClientes?accion=MOSTRARCLIENTE&usuario=" + idUser + "&id=" + idCliente;

    clienteRequest = new XMLHttpRequest();
    clienteRequest.open('GET', cadena);

    clienteRequest.setRequestHeader('Content-type', 'application/json; charset=UTF-8');

    clienteRequest.addEventListener('load', e => {
        if (clienteRequest.status >= 200 && clienteRequest.status <= 299) {
            let dato = JSON.parse(clienteRequest.responseText);
            console.log(dato);

            // Asignar datos del cliente al objeto
            cliente.id = dato.idCliente;
            cliente.nombre = dato.nombre;
            cliente.apellido = dato.apellido;
            cliente.telefono = dato.telefono;
            cliente.email = dato.email;
            cliente.calle = dato.calle;
            cliente.numero = dato.numero;
            cliente.piso = dato.piso;
            cliente.dto = dato.dto;
            cliente.codPost = dato.codPost;
            cliente.localidad = dato.localidad;
            cliente.provincia = dato.provincia;
            cliente.pais = dato.pais;
            cliente.condicionIva = dato.condicionIva;
            cliente.documento = dato.documento;
            cliente.tipoDoc = dato.tipoDoc;
            cliente.idUbicacion = dato.idUbicacion;
            cliente.idEmpresa = dato.idEmpresa;
            cliente.userName = dato.userName;
            cliente.tipoCliente = dato.tipoCliente;
            cliente.barrio = dato.barrio;
            cliente.codUbicacionCliente = dato.codUbicacionCliente;

            // Asignar datos al modal
            asignarDatosAModal(cliente);

            // Cargar ubicaciones y seleccionar automáticamente la ubicación del cliente
            fetchAUbicacion(cliente.codUbicacionCliente);
        }
    });

    clienteRequest.addEventListener('error', e => {

    });

    clienteRequest.addEventListener('timeout', e => {

    });

    clienteRequest.send();
}

// Función para asignar datos del cliente al modal
function asignarDatosAModal(cliente) {
    console.log(cliente);

    // Asignar valores a los campos del formulario modal
    document.getElementById('tipoABM').value = "M";
    document.getElementById('idCliente').value = cliente.id;
    document.getElementById('txtNombre').value = cliente.nombre;
    document.getElementById('txtApellido').value = cliente.apellido;
    document.getElementById('txtCalle').value = cliente.calle;
    document.getElementById('txtNum').value = cliente.numero;
    document.getElementById('txtPiso').value = cliente.piso;
    document.getElementById('txtDepto').value = cliente.dto;
    document.getElementById('txtLocalidad').value = cliente.localidad;
    document.getElementById('txtCodigoPostal').value = cliente.codPost;
    document.getElementById('txtProvincia').value = cliente.provincia;
    document.getElementById('txtPais').value = cliente.pais;
    document.getElementById('txtTelefono').value = cliente.telefono;
    document.getElementById('txtMail').value = cliente.email;
    document.getElementById('tdp').value = cliente.tipoDoc;
    document.getElementById('condicionAfip').value = cliente.condicionIva;
    document.getElementById('nroDocumento').value = cliente.documento;
    document.getElementById('tipoCliente').value = cliente.tipoCliente;
    document.getElementById("txtBarrio").value = cliente.barrio || "-";
    document.getElementById("txtTUbicacionCliente").value = cliente.codUbicacionCliente || "-";
}


//	document.addEventListener('DOMContentLoaded', function () {
//   	
//   		
//		   
//		let table = new DataTable('#example', {
//		responsive: true,		
//		language: { url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
//		        },
//        ajax: {
//			url:'/sirpla-transporte/sirplaTransporteServletClientes?accion=BUSCARCLIENTESERVICE&uId=' + mnuIdUser + '&srh=',
//			dataSrc:''
//			       
//        },
//		columns: [
//			{
//				data: null,
//				"render": function() { return contFila++ }
//			},
//			{ data: 'idCliente', visible: false },
//			{ data: 'nombre' },
//			{ data: 'telefono' },
//			{ data: 'email' },
//			{ data: 'domicilio' },
//			{ data: 'tipoDoc' },
//			{ data: 'documento' },
//			{ data: 'tipoCliente' },
//			{
//				data: null,
//				"defaultContent": "<button type='button' class='btn btn-light' data-bs-toggle='modal' data-bs-placement='top' data-bs-target='#modalCliente'  title='Editar' id='btnEditarCliente_${orderCli.count}' name='btnEditarCliente' onclick='mostrarCliente(this,<%= usuariologin.getIdUsuario()%>)'><i class='fa-solid fa-pen-to-square'></i></button>"
//			}
//
//		]
//    	} );
//	  
//   
//    
//    	
//	} );
	
	var idClienteABorrar;
	
	function OcultarModificacion(){
		
		document.getElementById('modalClienteModificarCliente').style.display="none";
		document.getElementById('submitAltaNuevoCliente').style.display="block";
	}
	
	function OcultarSubmit(){
		document.getElementById('modalClienteModificarCliente').style.display="block";
		document.getElementById('submitAltaNuevoCliente').style.display="none";
	}
	
	function formularioAgregar(){
		let formCliente = document.getElementById('frmFichaCliente');
		formCliente.setAttribute('action', '/sirpla-transporte/sirplaTransporteServletClientes?accion=ALTACLIENTE');
		formCliente.setAttribute('method','POST');
	}
	
	function formularioModificar(){
		let formCliente = document.getElementById('frmFichaCliente');
		formCliente.setAttribute('action', '/sirpla-transporte/sirplaTransporteServletClientes?accion=EDITARCLIENTE');
		formCliente.setAttribute('method', 'POST');
	}
	
	function formularioEliminar(idCliente){
		let formUbicacion =
		document.getElementById("frmConfirmDelete")
		formUbicacion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletClientes?accion=BAJACLIENTE");
		
		formUbicacion.setAttribute("method","POST");
	}

	/**
		Funcion que carga los datos del cliente mediante la llamada de ajax y un json, pasando el idUser logineado y el idCliente 
		que quiere cargar el usuario
	*/

	
	/**
		Escuchador de evento del boton Nuevo Cliente
	*/
	let btnNuevoCliente = document.getElementById('btnNuevoCliente');
	if(btnNuevoCliente){
		btnNuevoCliente.addEventListener('click', (e)=>{
			fetchAUbicacion()
			OcultarModificacion();
			formularioAgregar();
			document.getElementById('tipoABM').value="A";
			blanquearFormularioModal();
		})
	}
	
	/**
		Funcion que blanquea el formulario Modal de Cliente
	*/
	function blanquearFormularioModal(){
			document.getElementById('txtNombre').value="";
			document.getElementById('txtApellido').value="";
			document.getElementById('txtCalle').value="";
			document.getElementById('txtNum').value="";
			document.getElementById('txtPiso').value="";
			document.getElementById('txtDepto').value="";
			document.getElementById('txtLocalidad').value="";
			document.getElementById('txtCodigoPostal').value="";
			document.getElementById('txtProvincia').value="";
			document.getElementById('txtPais').value="";
			document.getElementById('txtTelefono').value="";
			document.getElementById('txtMail').value="";
			document.getElementById('tdp').value="";
			document.getElementById('condicionAfip').value="";
			document.getElementById('nroDocumento').value="";
			document.getElementById('tipoCliente').value="CHICO";
			document.getElementById("txtBarrio").value=""
			document.getElementById("txtTUbicacionCliente").value=""
			
	}


	btnGrabarCliente = document.getElementById('submitAltaNuevoCliente');
	btnGrabarCliente.addEventListener('click', (e)=>{

		let abm = document.getElementById('tipoABM').value;
		let formulario = document.getElementById('frmFichaCliente');
		switch(abm){
			case "A":

				if(validarDatos()){
					formulario.submit();
				}

		}
	})

	btnModificarCliente = document.getElementById('modalClienteModificarCliente');
	btnModificarCliente.addEventListener('click', (e)=>{
		let abm = document.getElementById('tipoABM').value;
		let formulario = document.getElementById('frmFichaCliente');
		switch(abm){
			case "M":
				if(validarDatos()){
					formulario.submit();
				}
		}
	})


	
	/**
		Funcion que valida los datos obligatorios
	*/
	function validarDatos(){
		let seGraba = true;
		let nombre = document.getElementById('txtNombre').value;
		let hNombre = document.getElementById('helperNombre');
		let calle = document.getElementById('txtCalle').value;
		let hCalle = document.getElementById('helperCalle');
		let numero = document.getElementById('txtNum').value;
		let hNumero = document.getElementById('helperNumero');
		let localidad = document.getElementById('txtLocalidad').value;
		let hLocalidad = document.getElementById('helperLocalidad');
		let codigoPostal = document.getElementById('txtCodigoPostal').value;
		let hCodigoPostal = document.getElementById('helperCodigoPostal');
		let provincia = document.getElementById('txtProvincia').value;
		let hProvincia = document.getElementById('helperProvincia');
		let pais = document.getElementById('txtPais').value;
		let hPais = document.getElementById('helperPais');
		let tipoDoc = document.getElementById('tdp').value;
		let hTipoDoc = document.getElementById('helperTipoDocumento');
		let documento = document.getElementById('nroDocumento').value;
		let hDocumento = document.getElementById('helperDocumento');
		// let email = document.getElementById('txtMail').value;
		// let hEmail = document.getElementById('helperMail');
		
		if(nombre===""){
			helper(hNombre,"El nombre no puede estar vacio");			
			seGraba=false;
		}
		if(calle===""){
			helper(hCalle,"La calle no puede estar vacio");
			seGraba=false;
		}
		if(numero===""){
			helper(hNumero,"El numero no puede estar vacio");
			seGraba=false;
		}
		if(localidad===""){
			helper(hLocalidad,"La localidad no puede estar vacio");
			seGraba=false;
		}
		if(codigoPostal===""){
			helper(hCodigoPostal,"El codigo postal no puede estar vacio");
			seGraba=false;
		}
		if(provincia===""){
			helper(hProvincia,"La provincia no puede estar vacio");
			seGraba=false;
		}
		if(pais===""){
			helper(hPais,"El pais no puede estar vacio");
			seGraba=false;
		}
		if(tipoDoc===""){
			helper(hTipoDoc,"El tipo de documento no puede estar vacio");
			seGraba=false;
		}
		if(documento==""){
			helper(hDocumento,"El documento no puede estar vacio");
			seGraba=false;
		}
//		
//		let eregEmail = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
//		
//		if(!eregEmail.test(email)){
//			helper(hEmail, "La direccion de email debe ser una direccion valida");	
//			seGraba=false;
//		}
		
		return seGraba;
	}
	
	
	/**
		Funcion que activa el texto de la ayuda en los campos obligatorios.
	*/
	function helper(control, mensaje){
		if (!control) return;

		control.innerText = mensaje || "No puede ser Vacio"; // Usa un valor predeterminado si mensaje es null
		control.style.color = "red";
		control.style.fontSize = "10px";

		
	}

	document.addEventListener('DOMContentLoaded', function () {
		document.getElementById('frmFichaCliente').addEventListener('input', e=>{
			//Determina cual es el elemento que esta cambiando
			const elementoEnCambio = event.target;

			switch(elementoEnCambio.id){
				case "txtNombre":
					let hNombre = document.getElementById('helperNombre');
					hNombre.innerText="";
					break;
				case "txtCalle":
					let hCalle = document.getElementById('helperCalle');
					hCalle.innerText="";
					break;
				case "txtNum":
					let hNumero = document.getElementById('helperNumero');
					hNumero.innerText="";
					break;
				case "txtLocalidad":
					let hLocalidad = document.getElementById('helperLocalidad');
					hLocalidad.innerText="";
					break;
				case "txtCodigoPostal":
					let hCodigoPostal = document.getElementById('helperCodigoPostal');
					hCodigoPostal.innerText="";
					break;
				case "txtProvincia":
					let hProvincia = document.getElementById('helperProvincia');
					hProvincia.innerText="";
					break;
				case "txtPais":
					let hPais = document.getElementById('helperPais');
					hPais.innerText="";
					break;
				case "tdp":
					let hTipoDoc = document.getElementById('helperTipoDocumento');
					hTipoDoc.innerText="";
					break;
				case "nroDocumento":
					let hDocumento = document.getElementById('helperDocumento');
					hDocumento.innerText="";
					break;


			}

		})
	})


	// let txtNombre = document.getElementById('txtNombre');
	// if(txtNombre){
	// 	txtNombre.addEventListener('change', e=>{
	// 		let hNombre = document.getElementById('helperNombre');
	// 		hNombre.innerText = "";
	// 	})
	// }
	
	// let txtMail = document.getElementById('txtMail');
	// if(txtMail){
	// 	txtMail.addEventListener('change', e=>{
	// 		let hMail = document.getElementById('helperMail');
	// 		hMail.innerText="";
	// 	})
	// }
	
	// let txtNroDocumento = document.getElementById('nroDocumento');
	// if(txtNroDocumento){
	// 	txtNroDocumento.addEventListener('change', e=>{
	// 		let hNroDocumento = document.getElementById('helperNroDocumento');
	// 		hNroDocumento.innerText="";
	// 	})
	// }
	
	
	/**
	codigo que controla el formulario modal de borrado
	*/
//	function borrarCliente(btn, idUsuario){
//		let indice = btn.id.split("_");
//		idClienteABorrar = document.getElementById('idCliente_'+indice[1]).innerText;
//		
//		let idClienteModal = document.getElementById('id').value;
//		idClienteModal=idClienteABorrar;
//		
//		let parrafo1 = document.getElementById('parrafo1').innerText;
//		parrafo1=document.getElementById('nombreCliente_' + indice[1]).innerText;
//	}
//	
//	
//	btnBorrarModal = document.getElementById('submitBorrar');
//	btnBorrarModal.addEventListener('click', (e)=>{
//		e.preventDefault;
//		let frmBaja = document.getElementById('frmConfirmDelete');
//		frmBaja.setAttribute('action', '/sirpla-transporte/sirplaTransporteServletClientes?accion=BAJACLIENTE');
//		frmBaja.setAttribute('method','POST');
//		frmBaja.submit();
//	})
	
	
	function mostrarFuncionAEliminar(dato,idUsuario){
//		
//		
		let idClienteABorrar = dato['idCliente'];
		let nombreCliente = dato['nombre'];
		let email = dato['email'];
		let documento = dato['documento'];
		let tipoDoc = dato['tipoDoc'];
		
		campoConfirmacion.value = "";

		let campo1 = document.getElementById('campo1')
		campo1.value=nombreCliente;
//		console.log(codigoUbic);
//		console.log(campo1.value)
//		
		let campo2 = document.getElementById('campo2')
     	campo2.value=tipoDoc + ' ' + documento;
//     	console.log(nameUbic)
//		console.log(campo2.value)
//		
		let etiqueta1 = document.getElementById("etiqueta1")
		etiqueta1.innerText="Nombre Cliente"
		let etiqueta2 = document.getElementById("etiqueta2")
		etiqueta2.innerText="Documento";
//		
		let idABorrar = document.getElementById('idABorrar');
		idABorrar.value = idClienteABorrar;
		
		//		else{
//		  mostrarFuncionAEliminar(btnEliminar,idUsuario)
//		}
	}


	let onchhange= campoConfirmacion.addEventListener("change",()=>{
		if(campoConfirmacion.value==="BoRRar"){
			submitBorrar.classList.remove("disabled")
			submitBorrar.addEventListener("click",()=>{
				let idClienteParaBorrar = document.getElementById('idABorrar').value
				
				formularioEliminar(idClienteParaBorrar);
				
						})
		}
	})
	
	
	