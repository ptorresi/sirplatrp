	var auxIdListaPrecio = document.getElementById('idListaPrecioListaPrincipal');
	let inputPorcentaje = document.getElementById("inputPorcentaje")
	let inputMonto = document.getElementById("inputMonto")
	let btnPrecioAct = document.getElementById("btnPrecioAct")
	var listaPrecioTipoABM01 = document.getElementById('tipoABMFichaCabecera').value;
	var campoConfirmacion = document.getElementById('campoConfirmacion')
	let precio = document.getElementById('txtPrecio').value;
	console.log(precio)
	
	var usuarioLogin = document.getElementById('idUser').value;
	let flexRadioDefault2 = document.getElementById("flexRadioDefault2")
	let flexRadioDefault1 = document.getElementById("flexRadioDefault1")
	let formcheckinput = document.querySelectorAll(".form-check-input")
//	let idListaPrecio = document.getElementById("mactlpIdListaPrecio")
//	let btnActualizarPrecio = document.getElementsByName("btnActualizarPrecio")
//	//a partir de aca accedo a variables del det
//    let idListaPrecioModalDet = document.getElementById('idListaPrecioModalDet');
//	let idListaPrecioDet = document.getElementById('idListaPrecioDet').value;	
//	let txtLimiteMinimo = document.getElementById('txtLimiteMinimo').value;	
//	let txtLimiteMaximo = document.getElementById('txtLimiteMax').value;	
//	let magnitud = document.getElementById('magnitud').value;	
//	let txtPrecio = document.getElementById('txtPrecio').value;	
//	let esFragil = document.getElementById('chkEsFragil').value;	
//	let impuesto1 = document.getElementById('txtImpuesto1').value;	
//	let impuesto2 = document.getElementById('txtImpuesto2').value;	
//	let precioFinal = document.getElementById('txtPrecioFinal').value;	
//	let precioFinalOcultoEnModal = document.getElementById('precioFinalOculto').value;
	
	// evento para el input radio del "si"
flexRadioDefault1.addEventListener('click', function(e) {
	inputPorcentaje.disabled = true;
	  inputMonto.disabled = false;
		  //como pongo q esto valide q solo se ponga uno
		  
		  
  });
  
  flexRadioDefault1.addEventListener('dblclick', function(e) {
	inputPorcentaje.disabled = false
  });
  
  // evento para el input radio del "no"
  flexRadioDefault2.addEventListener('click', function(e) {
	inputMonto.disabled = true;
	  inputPorcentaje.disabled = false;
  });
	  
  flexRadioDefault2.addEventListener('dblclick', function(e) {
	inputMonto.disabled = false
  });
  
	


/**
 * Funcion que actualiza masivamente el precio de la lista de precios detalle
 */
	
  btnPrecioAct.addEventListener("click",async ()=>{
	let tipoActualizacion;
	
	let montoNum = inputMonto.value
	let porcNum = inputPorcentaje.value
	let indiceLlamador = document.getElementById('mactlpIndice');
	let btnQueMeInteresa = document.getElementById('btnMostrarDetalle_' + indiceLlamador.value);
	
	
	let cadena = '';
	let obj ={
		id:idListaPrecio.value,
		t:"",
		v:0
	}

	if((montoNum.length>0) || (montoNum!=0)){
		
		obj.t="M";
		obj.v=montoNum;
		cadena = "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ACTUALIZARLISTAPRECIO";
		
	}else if((porcNum.length>0) ||(porcNum!=0)){
		obj.t="P";
		obj.v=porcNum;
		cadena = "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ACTUALIZARLISTAPRECIO";
	}
	
	if(cadena!=""){
		let jsonObj = {
			"id": `${idListaPrecio.value}`,
			"t":  `${obj.t}`,
			"v":  `${obj.v}`
		}
		let respuesta= await fetch(cadena, {method:'POST', headers:{'Accept':'application/json', 'Content-type':'application/json'},body:JSON.stringify(jsonObj)})
		//linea aabajo no se si bien. 
		dato = await respuesta.json(obj);
		if(dato){ 
			
			mostrarDetalleLista(btnQueMeInteresa,usuarioLogin);
			
		}
		
	}
	
	
})

	

	function ocultarBtnEnviar(){
		let btnSubmitLista = document.getElementById('submitListaPrecioEditar');
		let btnSubmitModificarLista = document.getElementById('submitListaPrecioAlta');
		btnSubmitModificarLista.style.display="none";
		btnSubmitLista.style.display="block";
	}
	
	function ocultarBtnEnviarDet(){
		let btnSubmitLista = document.getElementById('modificarListaPrecioDetalle');
		let btnSubmitModificarLista = document.getElementById('submitListaPrecioDetalle');
		btnSubmitModificarLista.style.display="none";
		btnSubmitLista.style.display="block";
	}
	function ocultarBtnModificar(){
		let btnSubmitLista = document.getElementById('submitListaPrecioAlta');
		let btnSubmitModificarLista = document.getElementById('submitListaPrecioEditar');
		btnSubmitLista.style.display="block";
		btnSubmitModificarLista.style.display="none";
	}
	function ocultarBtnModificarDet(){
	let btnSubmitLista = document.getElementById('submitListaPrecioDetalle');
		let btnSubmitModificarLista = document.getElementById('modificarListaPrecioDetalle');
		btnSubmitLista.style.display="block";
		btnSubmitModificarLista.style.display="none";
	}
	
	function formularioAgregar(){
		let formListaPrecio = document.getElementById('frmFichaListaPrecio');
		formListaPrecio.setAttribute("action","/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO");
		formListaPrecio.setAttribute("method", "POST");
		
	}
	function formularioAgregarDet(){
		let formListaPrecioDet = document.getElementById('frmFichaListaPrecioDet');
		formListaPrecioDet.setAttribute("action", "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE");
		formListaPrecioDet.setAttribute("method", "POST");
		
	}
	
	function formularioModificar(){
		let formListaPrecio = document.getElementById('frmFichaListaPrecio');
		formListaPrecio.setAttribute("action", "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=EDITARLISTAPRECIO");
		formListaPrecio.setAttribute("method", "POST");
	}
	function formularioModificarDet(){
		let formListaPrecioDet = document.getElementById('frmFichaListaPrecioDet');
		formListaPrecioDet.setAttribute("action", "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=EDITARLISTAPRECIODETALLE");
		formListaPrecioDet.setAttribute("method", "POST");
	}
	
	function formularioEliminar(){
		let formUbicacion =
		document.getElementById("frmConfirmDelete")
		formUbicacion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTA");
		
		formUbicacion.setAttribute("method","POST");
	}
	
	function formularioEliminarDet(){
		let formUbicacion =
		document.getElementById("frmConfirmDelete")
		formUbicacion.setAttribute("action","/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTA");
		
		formUbicacion.setAttribute("method","POST");
	}
	
	//Funcion que blanquea el formulario de lista de precio cabecera
	function blanquearFormularioDeLista(){
		let txtNombreLista = document.getElementById('txtNombreLista');
		let txtFechaCreacion = document.getElementById('txtFechaCreacion');
		let chkEstado = document.getElementById('chkEstado');
		
		txtNombreLista.value='';
		txtFechaCreacion.value = '';
		chkEstado.check=false;
	}
	

	//Funcion que llama al modal de lista de precio cabecera en formato edicion
	function mostrarListaPrecioCabecera(btn)	{
		let indice = btn.id.split("_");
		let i = indice[1];
		


		let idListaPrecioCab = document.getElementById('idListaPrecio_'+i).innerText; 
		let nombreLista= document.getElementById('nombrelista_'+i).innerText;
		let fechaCreacionLista= document.getElementById('fechaCreacion_'+i).innerText;
		let estadoLista= document.getElementById('estado_'+i).innerText;
		let usuarioLista= document.getElementById('usuario_'+i).innerText;
		let empresaLista= document.getElementById('empresa_'+i).innerText;
		let ubicacionLista= document.getElementById('ubicacion_'+i).innerText;
		
		listaPrecioTipoABM01 = document.getElementById('tipoABMFichaCabecera').value;
		listaPrecioTipoABM01 = "M";
		
		let txtIdListaPrecio = document.getElementById('idListaPrecio');
		let txtNombreLista = document.getElementById('txtNombreLista');
		let txtFechaCreacion = document.getElementById('txtFechaCreacion');
		let txtEstado = document.getElementById('chkEstado');
		
		txtIdListaPrecio.value=idListaPrecioCab;
		txtNombreLista.value = nombreLista;
		txtFechaCreacion.value = fechaCreacionLista;
		
		if(estadoLista=="Si"){
			txtEstado.checked = true;
		}


		formularioModificar();
		ocultarBtnEnviar();
		
	}

	//Funcion que llama al modal alta de lista de precio enformato alta
	function mostrarAltaListaPrecioCabecera(){

		blanquearFormularioDeLista();
		
		let listaPrecioTipoABM = document.getElementById('tipoABMFichaCabecera').value;
		listaPrecioTipoABM = "A";

		formularioAgregar();
		ocultarBtnModificar();

	}
	


	

	
	// Funcion que se utiliza para llamar al formulario de seleccionar lista para
	// clonar.
	const tablaLista = document.getElementById('listaPrecio');
	if(tablaLista){
		tablaLista.addEventListener('click',async (event)=>{
			if(event.target.parentNode.name=='btnClonarLista'){

				let indice = event.target.parentNode.id.split('_');
				let i=indice[1];
				let posicion = document.getElementById('posicion');
				posicion.value = i;

				let usuario = document.getElementById('idUser').value;
				//Aqui levanto el id de la lista de precio original
				let idListaOriginal = document.getElementById('idListaPrecio_'+i).innerText;
				
				//Aqui tiene que validar si la lista seleccionada no tiene detalles cargados.
				const rtaCargados = await fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=TIENEDETALLES&idLista=' + idListaOriginal);
				const datoParaValidarCarga = await rtaCargados.json();
				if(datoParaValidarCarga){
					Swal.fire({
						title:'Clonar Lista de Precio',
						icon:'warning',
						text: 'La lista a la que quiere clonarle detalles, ya posee detalles. No se realizara la clonación',
						showDenyButton: false,
						confirmButtonText:'Aceptar'
					}).then((result)=>{
						$('#modalSelectListaPrecio').modal('hide')

					})
				}else{

					const respuesta1 = await fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTASACLONAR&usuario=' + usuario );
					const datoParaLista = await respuesta1.json();
					//console.log(datoParaLista);

					if (datoParaLista != null){
						selectListaPrecio.innerHTML='';
						datoParaLista.forEach( element=> (armarListaSelect(element, selectListaPrecio)))
					}

				}
			}
			if(event.target.parentNode.name == 'btnActualizarPrecio'){
				let indice = event.target.parentNode.id.split('_');
				let i=indice[1];
				let idLista=document.getElementById('idListaPrecio_'+i);
				idListaPrecio.value=idLista.innerText;
			}					

 		})
	}
		

//Funcion que arma el desplegable de lista de precios para clonar
	function armarListaSelect(dato,lista){
		
		const option = document.createElement('option');
		option.value = dato.campoId;
		option.text = dato.campoValor;
		lista.appendChild(option);

	}


//Funcion que se activa al clickear el boton de clonar.
	function enviarAClonar(){
		const pos = document.getElementById('posicion');
		let i = pos.value;
		
		//la lista lleva el dato del id que se selecciona de molde.
		let selectLista = document.getElementById('selectListaPrecio');	
		
		//este recibe el id de la lista cabecera
		let idListaNueva=document.getElementById('idListaPrecio_'+i).innerText;
		//este es el campo oculto del modal de clonacion de listas
		let idListaClonada = document.getElementById('idListaClonada');

		idListaClonada.value = idListaNueva;


		let formClonar = document.getElementById('frmSelectListaPrecio');
		formClonar.submit();
		
	}


	
//	function agregarAListaCabecera(dato){
//		
//		let tabla=document.getElementById('listaPrecio');
//		let tbody = document.getElementById('tbodyCabecera');
//
//		tbody.innerHTML='';
//
//		let filas = tabla.getElementsByTagName('tr');
//		//let pagina = tbody.page();
//		//let filas = tbody.rows.length;
//		let iX = filas.length ;
//
//		//var oTable = $('#tblVentas').DataTable();
//   
//		
//		let nuevaFila = document.createElement('tr');
//		
//		//columna orden
//			let nuevoOrden = document.createElement('td');
//			let textoOrden = document.createTextNode(iX);
//			nuevoOrden.appendChild(textoOrden);
//			nuevaFila.appendChild(nuevoOrden);
//			
//		//columna idListaPrecio
//			let nuevoIdLista = document.createElement('td');
//			let textIdLista = document.createTextNode(dato.idListaPrecio);
//			nuevoIdLista.appendChild(textIdLista);
//			nuevoIdLista.className += " visually-hidden";
//			nuevoIdLista.setAttribute("id","idListaPrecio_"+iX);
//			nuevaFila.appendChild(nuevoIdLista);
//			
//			//Columna Nombre Lista
//			let nuevoNombre = document.createElement('td');
//			let textoNom = document.createTextNode(dato.nombreLista);
//			nuevoNombre.appendChild(textoNom);
//			nuevoNombre.setAttribute("data-priority","1");
//			nuevaFila.appendChild(nuevoNombre);
//			
//			//Columna FechaCreacion
//			let nuevoFecha = document.createElement('td');
//			let textoFecha = document.createTextNode(dato.fechaCreacion);
//			nuevoFecha.appendChild(textoFecha);
//			nuevoFecha.setAttribute("data-priority","2");
//			nuevoFecha.setAttribute("id","fechaCreacion_"+iX);
//			nuevoFecha.className += " visually-hidden";
//			nuevaFila.appendChild(nuevoFecha);
//			
//			//Columna Estado
//			let nuevoEstado = document.createElement('td');
//			let textoEstado = document.createTextNode(dato.estado);
//			nuevoEstado.appendChild(textoEstado);
//			nuevoEstado.setAttribute("data-priority", "1");
//			nuevoEstado.setAttribute("id","estado_"+iX);
//			nuevoEstado.className += " visually-hidden";
//			nuevaFila.appendChild(nuevoEstado);
//
//			//Columna Usuario
//			let nuevoUsuario = document.createElement('td');
//			let textoUsuario = document.createTextNode(dato.usuario.userName);
//			nuevoUsuario.appendChild(textoUsuario);
//			nuevoUsuario.setAttribute("id","usuario_" + iX);
//			nuevoUsuario.className += " visually-hidden";
//			nuevaFila.appendChild(nuevoUsuario);
//
//			//Columna Empresa
//			let nuevaEmpresa = document.createElement('td');
//			let textoEmpresa = document.createTextNode(dato.empresa.nombre);
//			nuevaEmpresa.appendChild(textoEmpresa);
//			nuevaEmpresa.setAttribute("id","empresa_" + iX);
//			nuevaEmpresa.className += " visually-hidden";
//			nuevaFila.appendChild(nuevaEmpresa);
//
//			//Columna Ubicacion
//			let nuevaUbicacion = document.createElement('td');
//			let textoUbicacion = document.createTextNode(dato.ubicacion.codUbicacion);
//			nuevaUbicacion.appendChild(textoUbicacion);
//			nuevaUbicacion.setAttribute("id","ubicacion_" + iX);
//			nuevaUbicacion.className += " visually-hidden";
//			nuevaFila.appendChild(nuevaUbicacion);
//		
//			//Grupo de Botones
//			let botones = document.createElement('td');
//
//			let grupoBotones=document.createElement('div');
//			grupoBotones.className += "btn-group";
//			grupoBotones.setAttribute("role","group");
//			grupoBotones.setAttribute("aria-label", "Basic example");
//
//			
//
//			//Boton Editar
//			let botonEditar=document.createElement("button");
//			botonEditar.setAttribute("type","button");
//			botonEditar.setAttribute("class","btn btn-light");
//			botonEditar.setAttribute("data-bs-toggle","modal");
//			botonEditar.setAttribute("data-bs-placement","top");
//			botonEditar.setAttribute("data-bs-target","#modalListaPrecio");
//			botonEditar.setAttribute("title","Editar Lista de Precio");
//			botonEditar.setAttribute("id","btnEditarListaPrecio_" + iX);
//			botonEditar.setAttribute("name","btnEditarListaPrecio");
//			botonEditar.setAttribute("onclick","mostrarListaPrecioCabecera(this)");
//
//			let nuevoIconoBotonEditar = document.createElement("i");
//			nuevoIconoBotonEditar.setAttribute("class","fa-solid fa-pen-to-square");
//
//			botonEditar.appendChild(nuevoIconoBotonEditar);
//			grupoBotones.appendChild(botonEditar);
//
//			//Boton Borrar
//			let botonBorrar=document.createElement("a");
//			botonBorrar.setAttribute("type","button");
//			botonBorrar.setAttribute("class","btn btn-light");
//			botonBorrar.setAttribute("data-bs-placement","top");
//			botonBorrar.setAttribute("title","Borrar Lista de Precio");
//			botonBorrar.setAttribute("id","btnBorrarListaPrecio_" + iX);
//			botonBorrar.setAttribute("name","btnBorrarListaPrecio");
//			botonBorrar.setAttribute("href","${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=BORRARLISTA&usuario=" + dato.usuario.idUsuario + "&id=" + dato.idListaPrecio);
//
//			let nuevoIconoBotonBorrar = document.createElement("i");
//			nuevoIconoBotonBorrar.setAttribute("class","fa-solid fa-trash-can");
//
//			botonBorrar.appendChild(nuevoIconoBotonBorrar);
//			grupoBotones.appendChild(botonBorrar);
//
//			//Boton MostrarDetalle
//			let botonMostrarDetalle=document.createElement("button");
//			botonMostrarDetalle.setAttribute("type","button");
//			botonMostrarDetalle.setAttribute("class","btn btn-light");
//			botonMostrarDetalle.setAttribute("data-bs-placement","top");
//			botonMostrarDetalle.setAttribute("title","Mostrar Detalle");
//			botonMostrarDetalle.setAttribute("id","btnMostrarDetalle_" + iX);
//			botonMostrarDetalle.setAttribute("name","btnMostrarDetalle");
//			botonMostrarDetalle.setAttribute("onclick","mostrarDetalleLista(this," + dato.usuario.idUsuario + ")");
//
//			let nuevoIconoBotonMostrarDetalle = document.createElement("i");
//			nuevoIconoBotonMostrarDetalle.setAttribute("class","fa-solid fa-list-ol");
//
//			botonMostrarDetalle.appendChild(nuevoIconoBotonMostrarDetalle);
//			grupoBotones.appendChild(botonMostrarDetalle);
//
//			//Boton Clonar
//			let botonClonar=document.createElement("button");
//			botonClonar.setAttribute("type","button");
//			botonClonar.setAttribute("class","btn btn-light");
//			botonClonar.setAttribute("data-bs-placement","top");
//			botonClonar.setAttribute("title","Clonar");
//			botonClonar.setAttribute("id","btnClonarLista_" + iX);
//			botonClonar.setAttribute("name","btnClonarLista");
//			
//			let nuevoIconoBotonClonar = document.createElement("i");
//			nuevoIconoBotonClonar.setAttribute("class","fa-sharp fa-solid fa-clone");
//
//			botonClonar.appendChild(nuevoIconoBotonClonar);
//			grupoBotones.appendChild(botonClonar);
//
//			//Boton Actualizar
//			let botonActualizar=document.createElement("button");
//			botonActualizar.setAttribute("type","button");
//			botonActualizar.setAttribute("class","btn btn-light");
//			botonActualizar.setAttribute("data-bs-placement","top");
//			botonActualizar.setAttribute("data-bs-toggle","modal");
//			botonActualizar.setAttribute("data-bs-target","#modalActualizar");
//			botonActualizar.setAttribute("title","Actualizar Precios");
//			botonActualizar.setAttribute("id","btnActualizarPrecio_" + iX);
//			botonActualizar.setAttribute("name","btnActualizarPrecio");
//			
//			let nuevoIconoBotonActualizar = document.createElement("i");
//			nuevoIconoBotonActualizar.setAttribute("class","fa-solid fa-dollar-sign");
//
//			botonActualizar.appendChild(nuevoIconoBotonActualizar);
//			grupoBotones.appendChild(botonActualizar);
//
//			botones.appendChild(grupoBotones)
//
//			nuevaFila.appendChild(botones);
//			
//			tbody.appendChild(nuevaFila);
//			tabla.appendChild(tbody);
//		
//	}
	
//	function mostrarClonadoLista(id){
//		
//		
//		let i = id;
//		let idListaa =  document.getElementById('idListaPrecio_'+i).innerText;
//		
//		fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=CLONAR&idLista=" + idListaa)
//		
//		//PREGUNTO SI LA DEVOLUCION ES VERDADERO
//		//SI ES VERDADERO RECARGO LA LISTA EN FORMA MANUAL
//		.then(response=>response.json())
//		
//		.then((dato)=>{
//			if(dato){
//				
//				console.log(dato)	
//			}
//
//		})
//		
//		const funcionSinUso = () =>{
//		let palabraClone = "clonado"
//		let diaHoy =  new Date().toLocaleString()
//		
//		let idListaPrecioCab = document.getElementById('idListaPrecio_'+i).innerText; 
//		let nombreLista= document.getElementById('nombrelista_'+i+palabraClone).innerText;
//		let fechaCreacionLista= document.getElementById('fechaCreacion_'+i+diaHoy).innerText;
//		let estadoLista= document.getElementById('estado_'+i).innerText;
//	
//		
//		listaPrecioTipoABM01 = "M";
//		
//		let txtIdListaPrecio = document.getElementById('idListaPrecio');
//		let txtNombreLista = document.getElementById('txtNombreLista');
//		let txtFechaCreacion = document.getElementById('txtFechaCreacion');
//		let txtEstado = document.getElementById('txtEstado');
//		
//		txtIdListaPrecio.value=idListaPrecioCab;
//		txtNombreLista.value = nombreLista;
//		txtFechaCreacion.value = fechaCreacionLista;
//		txtEstado.checked=(estadoLista==true?true:false);
//		formularioModificar();
//		ocultarBtnEnviar();
//		}
//
//	}

/**
 * Funcion que arma la lista del detalle cuando se selecciona el boton de mostrar en la lista cabecera
 */
	function mostrarDetalleLista(btn, idUser){
		let indice = btn.id.split('_');
		let i=indice[1];
		
		let idLista = document.getElementById('idListaPrecio_'+i);
		let nombreListaCabecera = document.getElementById('nombrelista_'+i);
		
		let tituloListaDetalle = document.getElementById('tituloDetalle');
		tituloListaDetalle.innerText = "Detalle de " + nombreListaCabecera.innerText;
		
		auxIdListaPrecio.value=idLista.innerText;
		let aux = idLista.innerText;
		
		fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTARDETALLES&idListaPrecio=' + aux + '&usuario=' + idUser )
		.then((response) => response.json())
		.then((dato) => {
			console.log(dato);
			armarListaDetalle(dato);
		})

	}
	
	btnNuevoDetalleLista = document.getElementById('btnListaPrecioDetNueva');
	btnNuevoDetalleLista.addEventListener('click', e => {	
		
		idListaPrecioModalDet = document.getElementById('idListaPrecioModalDet');
		idListaPrecioModalDet.value = auxIdListaPrecio.value;
	})
	
	
	//Funcion para el alta de lista de Precio Detalle.
	//Creada por ptorresi
	
	var btnSubmitListaPrecioDetalle = document.getElementById('submitListaPrecioDetalle');
	if(btnSubmitListaPrecioDetalle){
		btnSubmitListaPrecioDetalle.addEventListener('click', e =>{
			let tipoABM = document.getElementById('tipoABM').value;
			switch(tipoABM){
				case "A":
					var ListaPrecioDetalle = new Object();
					AsignarValores(ListaPrecioDetalle);
					
					fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE',{
						method:'POST',
						headers: {
							'Accept': 'application/json',
							'Content-type': 'application/json'
						},
						body: JSON.stringify(ListaPrecioDetalle)
					}).then((response)=>response.json()	)
					.then((dato)=>{
						armarListaDetalle(dato);
						}
					)
					
					
				break;
				case "M":
				break;
			}
			
			
		})	
	}
	
	//Funcion que asigna el tipo abm al alta de la lista de precio detalle
	function asignarDetallesDefault(){
		let tipoABM = document.getElementById('tipoABM');
		tipoABM.value = "A";
		blanquearDet();
		ocultarBtnModificarDet();
		formularioAgregarDet();
		
	}
	
	
	/**Funcion que blanquea el formulario de lista de precio detalle
	 * 
	 */
	function blanquearDet(){
		document.getElementById('idListaPrecioModalDet').value = ""
		document.getElementById('idListaPrecioDet').value = ""
		document.getElementById('txtLimiteMinimo').value = ""
		document.getElementById('txtLimiteMax').value = ""
		document.getElementById('magnitud').value = ""
		document.getElementById('txtPrecio').value = ""
		document.getElementById('chkEsFragil').check = false;
		document.getElementById('txtImpuesto1').value = 0
		document.getElementById('txtImpuesto2').value = 0
		document.getElementById('txtPrecioFinal').value = ""
		
	}
	
	/**
	 * Funcion que asigna los valores del formulario modal Detalle Lista de Precio
	 * a un objeto ListaPrecioDetalle
	 */
	function AsignarValores(Det){
		let idListaPrecioModalDet = document.getElementById('idListaPrecioModalDet');
		let idListaPrecioDet = document.getElementById('idListaPrecioDet');
		let txtLimiteMinimo = document.getElementById('txtLimiteMinimo');
		let txtLimiteMaximo = document.getElementById('txtLimiteMax');
		let magnitud = document.getElementById('magnitud');
		let txtPrecio = document.getElementById('txtPrecio');
		let esFragil = document.getElementById('chkEsFragil');
		let impuesto1 = document.getElementById('txtImpuesto1');
		let impuesto2 = document.getElementById('txtImpuesto2');
		let precioFinal = document.getElementById('txtPrecioFinal');
		
		Det.idListaPrecioDet = idListaPrecioDet.value;
		Det.idListaPrecio = idListaPrecioModalDet.value;
		Det.limitemin = txtLimiteMinimo.value;
		Det.limitemax = txtLimiteMaximo.value;
		Det.tipomagnitud = magnitud.value;
		Det.precio = txtPrecio.value;
		Det.esfragil = esFragil.checked;
		Det.impuesto1 = impuesto1.value;
		Det.impuesto2 = impuesto2.value;
		Det.precioTotal = precioFinal.value;
	}
	
	
	
	
	/**
	 * Funcion que recibe una lista de Objetos y la recorre y arma
	 * la tabla correspondiente a Lista de Precios Detalles.
	 */
	function armarListaDetalle(detalle){

		
		let tabla=document.getElementById('DetallePrecios');
		let tbody = document.getElementById('tbodyDetalle');
		let filas = tabla.getElementsByTagName('tr');
		
		tbody.innerHTML="";
		let iX = filas.length ;
		
		detalle.forEach(element=>{
			let nuevaFila = document.createElement('tr');
			
			//columna orden
			let nuevoOrden = document.createElement('td');
			let textoOrden = document.createTextNode(iX);
			nuevoOrden.appendChild(textoOrden);
			nuevaFila.appendChild(nuevoOrden);
			
			//columna idListaPrecioDet 
			let nuevoIdDet = document.createElement('td');
			let textIdDet = document.createTextNode(element.idListaPrecioDet);
			nuevoIdDet.appendChild(textIdDet);
			nuevoIdDet.className += " visually-hidden";
			nuevoIdDet.setAttribute("id","IdListaPrecioDet_"+iX);
			nuevaFila.appendChild(nuevoIdDet);
			
			//columna minimo
			let nuevoMinimo = document.createElement('td');
			let textoMinimo = document.createTextNode(element.limitemin);
			nuevoMinimo.appendChild(textoMinimo);
			nuevoMinimo.setAttribute("data-priority","1");
			nuevoMinimo.setAttribute("id","Min_"+iX);
			nuevaFila.appendChild(nuevoMinimo);
			
			//columna maximo
			let nuevoMax=document.createElement('td');
			let textoMax=document.createTextNode(element.limitemax)
			nuevoMax.appendChild(textoMax)
			nuevoMax.setAttribute("data-priority","1");
			nuevoMax.setAttribute("id","Max_"+iX);
			nuevaFila.appendChild(nuevoMax);
						
		//olumna tipo
		
		    let nuevoTipo = document.createElement("td")
			let auxTexto
			switch(element.tipomagnitud){
				case '1': //volumen
					auxTexto="Volumen"
				break;
				case '2': //peso
					auxTexto="Peso"
				break;
				case '3': //tamaño
					auxTexto="Tamaño"
				break;
				default:
					auxTexto="Peso"
			}
			let textoTipo = document.createTextNode(auxTexto);
			nuevoTipo.appendChild(textoTipo)
			nuevoTipo.setAttribute("data-priority","1")
			nuevoTipo.setAttribute("id","Tipo_"+iX);
			nuevaFila.appendChild(nuevoTipo)
			
			//columna precio
			let nuevoPrecio = document.createElement("td")
			let textoPrecio = document.createTextNode(element.precio)
			nuevoPrecio.appendChild(textoPrecio)
			nuevoPrecio.className += "visually-hidden"
			nuevoPrecio.setAttribute("id","precio_"+iX);
			nuevaFila.appendChild(nuevoPrecio)
		
			
			//columna fragil(quedo asi ya q tuve un error al escribir, pero igualmente anda perfecto)
			let tipoMagnitud = document.createElement("td")
			let textoMagnitud = document.createTextNode(element.esfragil==true?'Si':'No');
			tipoMagnitud.appendChild(textoMagnitud)
			tipoMagnitud.setAttribute("data-priority","1")
			tipoMagnitud.setAttribute("id","esfragil_"+iX);
			nuevaFila.appendChild(tipoMagnitud)
			
			//columna immpuesto uno
			
			let impuestoUno = document.createElement("td")
			let textoImpuestoUno = document.createTextNode(element.impuesto1)
			impuestoUno.appendChild(textoImpuestoUno)
			impuestoUno.className += "visually-hidden"
			impuestoUno.setAttribute("id","impuesto1_"+iX);
			nuevaFila.appendChild(impuestoUno)
			
			//impuesto 2
			
			let impuestoDos = document.createElement("td")
			let xtoImpuestoDos = document.createTextNode(element.impuesto2)
			impuestoDos.appendChild(xtoImpuestoDos)
			impuestoDos.className += "visually-hidden"
			impuestoDos.setAttribute("id","impuesto2_"+iX);
			nuevaFila.appendChild(impuestoDos)
			
			//precio 
			
			let precioo = document.createElement("td")
			 let textoPrecioTotal = document.createTextNode(element.precioTotal)
			precioo.appendChild(textoPrecioTotal)
			precioo.setAttribute("id","precioTotal_"+iX);		
			nuevaFila.appendChild(precioo)
			
			//botones
			
			let botones = document.createElement("td");
			
			let botonEdit = document.createElement("i");
			botonEdit.setAttribute("class", "btn btn-light");
			botonEdit.setAttribute("id", "btnEditDetalle_" + iX);
			botonEdit.setAttribute("name", "btnEditDetalle");
			botonEdit.setAttribute("data-bs-toggle", "modal");
			botonEdit.setAttribute("data-bs-placement","top");			
			botonEdit.setAttribute("data-bs-target", "#modalListaPrecioDetalle");
			botonEdit.setAttribute("title","Modificar Detalle");
			botonEdit.setAttribute("onclick", "mostrarEdicionDetalle(this)");
			
			let nuevoIconoBotonEdit = document.createElement('i');
			nuevoIconoBotonEdit.setAttribute("class", "fa-solid fa-pen-to-square")
			
			botonEdit.appendChild(nuevoIconoBotonEdit);
			botones.appendChild(botonEdit);
			
			let botonDelete = document.createElement("i");
			botonDelete.setAttribute("class", "btn btn-light");
			botonDelete.setAttribute("id", "btnDeleteDetalle_" + iX);
			botonDelete.setAttribute("name", "btnDeleteDetalle");
			botonDelete.setAttribute("title","Borrar Detalle");
			botonDelete.setAttribute("onclick","borrarListaDet(this)")
			
			//botonDelete.setAttribute("href", "/sirplaTransporteServletListaPrecio?accion=BORRARDETALLE&&usuario=<%= usuario.getIdUsuario()%>&id=${listaPrecio.idListaPrecio}");
			let nuevoIconoBotonDelete = document.createElement('i');
			nuevoIconoBotonDelete.setAttribute("class", "fa-solid fa-trash-can cs")
			
			botonDelete.appendChild(nuevoIconoBotonDelete);
			botones.appendChild(botonDelete);
		
			let botonBorrar = document.createElement("i")
			
			nuevaFila.appendChild(botones)
			
			tbody.appendChild(nuevaFila);
			tabla.appendChild(tbody);
			
			iX++;
		})
	}
	
	
	/**
	 * Esta funcion es llamada antes de mostrar el modal de lista precio detalle
	 * y es la encargada de completar el formulario con todos los datos provenientes
	 * de la lista vinculada.
	 */
	function mostrarEdicionDetalle(btn){
		
		let ind = btn.id.split("_");
		let i = ind[1];
		
		let indice = document.getElementById('indice');
		indice.value = i;
		
		let idDetalle = document.getElementById('IdListaPrecioDet_' + i)
		let idListaPrecio = document.getElementById('idListaPrecioListaPrincipal')
		let min = document.getElementById('Min_' + i)
		let max = document.getElementById('Max_' + i)
		let tipomagintud = document.getElementById('Tipo_' + i)
		let precio = document.getElementById('precio_' + i)
		let fragil = document.getElementById('esfragil_' + i);
		let impuesto1 = document.getElementById('impuesto1_' + i)
		let impuesto2 = document.getElementById('impuesto2_' + i)
		let precioTotal = document.getElementById('precioTotal_' + i)
		
		let tipoABM = document.getElementById('tipoABM')
		let idListaPrecioModalDet = document.getElementById("idListaPrecioModalDet")
		let idListaPrecioDet = document.getElementById("idListaPrecioDet")
		let txtLimiteMinimo = document.getElementById("txtLimiteMinimo")
		let txtLimiteMax = document.getElementById("txtLimiteMax")
		let magnitud = document.getElementById("magnitud")
		let txtPrecio = document.getElementById("txtPrecio")
		let chkEsFragil = document.getElementById("chkEsFragil")
		let txtImpuesto1 = document.getElementById("txtImpuesto1")
		let txtImpuesto2 = document.getElementById("txtImpuesto2")
		let txtPrecioFinal = document.getElementById("txtPrecioFinal")
		
		
		
		
		tipoABM.value= "M";
		
		idListaPrecioModalDet.value = idListaPrecio.value;
		idListaPrecioDet.value= idDetalle.innerText;
		txtLimiteMinimo.value=min.innerText;
		txtLimiteMax.value=max.innerText;
		magnitud.text = tipomagintud.innerText;
		switch(magnitud.text){
			case 'Volumen':
				magnitud.value="1"
				break;
			case 'Peso':
				magnitud.value="2"
				break;
			case 'Tamaño':
				magnitud.value="3"
				break;	
		}
		
		
		txtPrecio.value=precio.innerText;
		
		if(fragil.innerText=="Si"){
			chkEsFragil.checked=true
		}
		txtImpuesto1.value=impuesto1.innerText;
		txtImpuesto2.value=impuesto2.innerText;
		txtPrecioFinal.value=precioTotal.innerText;
		
		
		ocultarBtnEnviarDet()
		formularioModificarDet()
	}
	
	
	
	
	function calcularMontoTotal() {
    habilitarBotonEnviar();

    let precio = document.getElementById('txtPrecio').value;
    let impuesto1 = document.getElementById('txtImpuesto1').value;
    let impuesto2 = document.getElementById('txtImpuesto2').value;
    let montoFinal;
    montoFinal = (precio * (1 + impuesto1 / 100)) + (precio * (impuesto2 / 100));

    return Number(montoFinal.toFixed(2));
}

function calcularTotal() {
    let final = document.getElementById('txtPrecioFinal');
    precioFinalOcultoEnModal = calcularMontoTotal();

    final.disabled = false;
    final.value = precioFinalOcultoEnModal;
    final.disabled = true;
}

// Obtener referencias a los elementos input
let txtPrecio = document.getElementById('txtPrecio');
let txtImpuesto1 = document.getElementById('txtImpuesto1');
let txtImpuesto2 = document.getElementById('txtImpuesto2');

// Agregar el evento change a la función calcularTotal para cada input
txtPrecio.addEventListener("change", calcularTotal);
txtImpuesto1.addEventListener("change", calcularTotal);
txtImpuesto2.addEventListener("change", calcularTotal);


/**
	 * Funcion encargada de calcular el precio final del detalle. Es la que
	 * se llama desde el boton calcular en el modal de listraPrecioDetalle
	 */
	function habilitarBotonEnviar() {
		let altaDet = document.getElementById("submitListaPrecioDetalle")
		let modificarDet = document.getElementById("modificarListaPrecioDetalle")
		altaDet.disabled = false
		modificarDet.disabled = false
	}
		
	function deshabilitarBotonEnviar() {
		let altaDet = document.getElementById("submitListaPrecioDetalle")
		let modificarDet = document.getElementById("modificarListaPrecioDetalle")
		altaDet.disabled = true
		modificarDet.disabled = true
	}

	//Funcion que borra el detalle de la lista de precio y rearma la lista
	async function borrarListaDet(btn){
		let indice = btn.id.split('_');
		let i=indice[1];
		
		let idListaDet=document.getElementById('IdListaPrecioDet_'+i);
		
		
		const response = await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTAPRECIODET&id=" + idListaDet.innerText + "&usuario=" + usuarioLogin ); 
		const dato = await response.json();
		
		if (dato!=null){
			armarListaDetalle(dato);

		}		

	}


//	const tablaDet = document.getElementById('DetallePrecios');
//	if(tablaDet){
//		tablaDet.addEventListener('click', (event)=>{
//			if(event.target.parentNode.name=='btnDeleteDetalle'){
//				
//				
//
//				
//			}
//			
//		})
//	}


async function altaListaCabecera(){
	tipoABM.value="A";
	let txtNombreLista = document.getElementById('txtNombreLista').value;
	let txtFechaCreacion = document.getElementById('txtFechaCreacion').value;
	let txtEstado = document.getElementById('chkEstado').checked;
	let cabecera = new Object();


	cabecera.idListaPrecio = "VACIO";
	cabecera.nombreLista=txtNombreLista;
	cabecera.fechaCreacion = txtFechaCreacion;
	if(txtEstado.checked==true){
		cabecera.estado=true;
	}else{
		cabecera.estado=false;
	}
	cabecera.idUsuario = usuarioLogin;

	respuestaAlta = await fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO',{
		method:'POST',
		headers: {
			'Accept': 'application/json',
			'Content-type': 'application/json'
		},
		body: JSON.stringify(cabecera)
	})

	datoAlta=await respuestaAlta.json();


}

function guardarEstado(chk){
		estadoOperativo = document.getElementById('valorOperativa');
		if(chk.checked){
			estadoOperativo.value="1";
		} else{
			estadoOperativo.value="0";
		}
	}
	
	
	
//Funcion que realiza la modificacion de la lista de precio detalle.		
async function enviarModificacionDetalle(btn){
		
	
		//Aqui vinculo todos los campos de la pantalla
		let tipoABM = document.getElementById('tipoABM')
		let idListaPrecioModalDet = document.getElementById("idListaPrecioModalDet")
		let idListaPrecioDet = document.getElementById("idListaPrecioDet")
		let txtLimiteMinimo = document.getElementById("txtLimiteMinimo")
		let txtLimiteMax = document.getElementById("txtLimiteMax")
		let magnitud = document.getElementById("magnitud")
		let txtPrecio = document.getElementById("txtPrecio")
		let chkEsFragil = document.getElementById("chkEsFragil")
		let txtImpuesto1 = document.getElementById("txtImpuesto1")
		let txtImpuesto2 = document.getElementById("txtImpuesto2")
		let txtPrecioFinal = document.getElementById("txtPrecioFinal")
		let indiParaActualizar = document.getElementById("indice").value;
		
		
		//Aqui armo el objeto que voy a pasar com json
		let detalleListaPrecio = new Object();
		detalleListaPrecio.idListaPrecioDet=idListaPrecioDet.value;
		detalleListaPrecio.idListaPrecio = idListaPrecioModalDet.value;
		detalleListaPrecio.limitemin=txtLimiteMinimo.value;
		detalleListaPrecio.limitemax=txtLimiteMax.value;
		detalleListaPrecio.tipomagnitud=magnitud.value;
		detalleListaPrecio.precio=txtPrecio.value;
		detalleListaPrecio.esfragil=(chkEsFragil.checked?true:false);
		detalleListaPrecio.impuesto1=txtImpuesto1.value;
		detalleListaPrecio.impuesto2=txtImpuesto2.value;
		detalleListaPrecio.precioTotal=txtPrecioFinal.value;
		
		
		
		
			//try{
			btn.setAttribute('data-bs-dismiss',"modal" );				
			respuestaEdit = await fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=EDITARLISTAPRECIODETALLE',{
				method:'POST',
				headers: {
					'Accept': 'application/json',
					'Content-type': 'application/json'
				},
				body: JSON.stringify(detalleListaPrecio)
			})
			datoEdit=await respuestaEdit.json();
			
			armarListaDetalle(datoEdit)
		}


	


function pasarIdBoton(btn){
	let indice = btn.id.split('_');
	let i=indice[1];
	
	let indiceBotonLlamador = document.getElementById('mactlpIndice');
	let inputMonto = document.getElementById('inputMonto');
	let inputPorcentaje=document.getElementById('inputPorcentaje');
	
	
	indiceBotonLlamador.value=i;
	inputMonto.value='';
	inputPorcentaje.value='';
	
}


//const campoPrecio = document.getElementById('txtPrecio');
//campoPrecio.addEventListener('input', (event)=>	ocultarBtnEnviar());
//	
//
//
//const campoImpuesto1 = document.getElementById('txtImpuesto1');
//campoImpuesto1.addEventListener('input', (event)=>ocultarBtnEnviar());
//	
//
//const campoImpuesto2 = document.getElementById('txtImpuesto2');
//campoImpuesto2.addEventListener('input', (event)=>ocultarBtnEnviar());
//	
	