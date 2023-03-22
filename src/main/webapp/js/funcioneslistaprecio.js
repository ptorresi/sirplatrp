	var auxIdListaPrecio = document.getElementById('idListaPrecioListaPrincipal');

	var listaPrecioTipoABM01 = document.getElementById('tipoABMFichaCabecera').value;
	var campoConfirmacion = document.getElementById('campoConfirmacion')
	let precio = document.getElementById('txtPrecio').value;
	console.log(precio)
	let impuesto1 = document.getElementById('txtImpuesto1').value;
	console.log(impuesto1)
	let impuesto2 = document.getElementById('txtImpuesto2').value;
	let precioFinal = document.getElementById('txtPrecioFinal').value;
	precioFinal =  precio*1+impuesto1/100*1+impuesto2/100
	var usuarioLogin = document.getElementById('idUser').value;

	
	function ocultarBtnEnviar(){
		let btnSubmitLista = document.getElementById('submitListaPrecioEditar');
		let btnSubmitModificarLista = document.getElementById('submitListaPrecioAlta');
		btnSubmitModificarLista.style.display="none";
		btnSubmitLista.style.display="block";
	}
	
	function ocultarBtnModificar(){
		let btnSubmitLista = document.getElementById('submitListaPrecioAlta');
		let btnSubmitModificarLista = document.getElementById('submitListaPrecioEditar');
		btnSubmitLista.style.display="block";
		btnSubmitModificarLista.style.display="none";
	}
	
	function formularioAgregar(){
		let formListaPrecio = document.getElementById('frmFichaListaPrecio');
		formListaPrecio.setAttribute("action","/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO");
		formListaPrecio.setAttribute("method", "POST");
		
	}
	
	function formularioModificar(){
		let formListaPrecio = document.getElementById('frmFichaListaPrecio');
		formListaPrecio.setAttribute("action", "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=EDITARLISTAPRECIO");
		formListaPrecio.setAttribute("method", "POST");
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
	
	
	function blanquearFormularioDeLista(){
		let txtNombreLista = document.getElementById('txtNombreLista');
		let txtFechaCreacion = document.getElementById('txtFechaCreacion');
		let txtEstado = document.getElementById('txtEstado');
		
		txtNombreLista.value='';
		txtFechaCreacion.value = '';
		txtEstado.check=false;
	}
	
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
		
		listaPrecioTipoABM01 = "M";
		
		let txtIdListaPrecio = document.getElementById('idListaPrecio');
		let txtNombreLista = document.getElementById('txtNombreLista');
		let txtFechaCreacion = document.getElementById('txtFechaCreacion');
		let txtEstado = document.getElementById('txtEstado');
		
		txtIdListaPrecio.value=idListaPrecioCab;
		txtNombreLista.value = nombreLista;
		txtFechaCreacion.value = fechaCreacionLista;
		txtEstado.checked=(estadoLista==true?true:false);
		formularioModificar();
		ocultarBtnEnviar();
		
	}
	



	
	
 const tablaLista = document.getElementById('listaPrecio');
	if(tablaLista){
		tablaLista.addEventListener('click', async (event)=>{
			if(event.target.parentNode.name=='btnClonarLista'){
				let indice = event.target.parentNode.id.split('_');
				let i=indice[1];
				
				let idLista=document.getElementById('idListaPrecio_'+i);
				
			    const response = await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=CLONAR&idLista=" + idLista.innerText ) ;
				const dato = await response.json();
				//.then(response=>response.json())
		
				//.then((dato)=>{
				if(dato!=null){
					console.log(dato)
//                  
					agregarAListaCabecera(dato);
				}
				
			}					

		})
	}
			
		

	
	function agregarAListaCabecera(dato){
		
		let tabla=document.getElementById('listaPrecio');
		let tbody = document.getElementById('tbodylista');
		let filas = tabla.getElementsByTagName('tr');
		let iX = filas.length ;
		
		let nuevaFila = document.createElement('tr');
		
		//columna orden
			let nuevoOrden = document.createElement('td');
			let textoOrden = document.createTextNode(iX);
			nuevoOrden.appendChild(textoOrden);
			nuevaFila.appendChild(nuevoOrden);
			
		//columna idListaPrecio
			let nuevoIdLista = document.createElement('td');
			let textIdLista = document.createTextNode(dato.idListaPrecio);
			nuevoIdLista.appendChild(textIdLista);
			nuevoIdLista.className += " visually-hidden";
			nuevoIdLista.setAttribute("id","idListaPrecio_"+iX);
			nuevaFila.appendChild(nuevoIdLista);
			
			//Columna Nombre Lista
			let nuevoNombre = document.createElement('td');
			let textoNom = document.createTextNode(dato.nombreLista);
			nuevoNombre.appendChild(textoNom);
			nuevoNombre.setAttribute("data-priority","1");
			nuevaFila.appendChild(nuevoNombre);
			
			//Columna FechaCreacion
			let nuevoFecha = document.createElement('td');
			let textoFecha = document.createTextNode(dato.fechaCreacion);
			nuevoFecha.appendChild(txtoFecha);
			nuevoFecha.setAttribute("data-priority","2");
			nuevoFecha.setAttribute("id","fechaCreacion_"+iX);
			nuevoFecha.className += " visually-hidden";
			nuevaFila.appendChild(nuevoFecha);
			
		//Estado
		//Usuario
		//Empresa
		//Ubicacion
		//Botones
		
		
			
			
			
			//columna minimo

			
			//columna maximo
//			let nuevoMax=document.createElement('td');
//			let textoMax=document.createTextNode(element.limitemax)
//			nuevoMax.appendChild(textoMax)
//			nuevoMax.setAttribute("data-priority","1");
//			nuevaFila.appendChild(nuevoMax);
//						
//		//olumna tipo
//		
//		    let nuevoTipo = document.createElement("td")
//			let auxTexto
//			switch(element.tipomagnitud){
//				case '1': //volumen
//					auxTexto="Volumen"
//				break;
//				case '2': //peso
//					auxTexto="Peso"
//				break;
//				case '3': //tamaño
//					auxTexto="Tamaño"
//				break;
//				default:
//					auxTexto="Peso"
//			}
//			let textoTipo = document.createTextNode(auxTexto);
//			nuevoTipo.appendChild(textoTipo)
//			nuevoTipo.setAttribute("data-priority","1")
//			nuevaFila.appendChild(nuevoTipo)
//			
//			//columna precio
//			let nuevoPrecio = document.createElement("td")
//			let textoPrecio = document.createTextNode(element.precio)
//			nuevoPrecio.appendChild(textoPrecio)
//			nuevoPrecio.className += "visually-hidden"
//			nuevaFila.appendChild(nuevoPrecio)
//		
//			
//			//columna fragil(quedo asi ya q tuve un error al escribir, pero igualmente anda perfecto)
//			let tipoMagnitud = document.createElement("td")
//			let textoMagnitud = document.createTextNode(element.esfragil==true?'Si':'No');
//			tipoMagnitud.appendChild(textoMagnitud)
//			tipoMagnitud.setAttribute("data-priority","1")
//			nuevaFila.appendChild(tipoMagnitud)
//			
//			//columna immpuesto uno
//			
//			let impuestoUno = document.createElement("td")
//			let textoImpuestoUno = document.createTextNode(element.impuesto1)
//			impuestoUno.appendChild(textoImpuestoUno)
//			impuestoUno.className += "visually-hidden"
//			nuevaFila.appendChild(impuestoUno)
//			
//			//impuesto 2
//			
//			let impuestoDos = document.createElement("td")
//			let xtoImpuestoDos = document.createTextNode(element.impuesto2)
//			impuestoDos.appendChild(xtoImpuestoDos)
//			impuestoDos.className += "visually-hidden"
//			nuevaFila.appendChild(impuestoDos)
//			
//			//precio 
//			
//			let precioo = document.createElement("td")
//			 let textoPrecioTotal = document.createTextNode(element.precioTotal)
//			precioo.appendChild(textoPrecioTotal)			
//			nuevaFila.appendChild(precioo)
//			
//			//botones
//			
//			let botones = document.createElement("td");
//			
//			let botonEdit = document.createElement("i");
//			botonEdit.setAttribute("class", "btn btn-light");
//			botonEdit.setAttribute("id", "btnEditDetalle_" + iX);
//			botonEdit.setAttribute("name", "btnEditDetalle");
//			botonEdit.setAttribute("data-bs-toggle", "modal");
//			botonEdit.setAttribute("data-bs-placement","top");			
//			botonEdit.setAttribute("data-bs-target", "#modalListaPrecioDetalle");
//			botonEdit.setAttribute("title","Modificar Detalle");
//			botonEdit.setAttribute("onclick", "mostrarEdicionDetalle(this)");
//			
//			let nuevoIconoBotonEdit = document.createElement('i');
//			nuevoIconoBotonEdit.setAttribute("class", "fa-solid fa-pen-to-square")
//			
//			botonEdit.appendChild(nuevoIconoBotonEdit);
//			botones.appendChild(botonEdit);
//			
//			let botonDelete = document.createElement("i");
//			botonDelete.setAttribute("class", "btn btn-light");
//			botonDelete.setAttribute("id", "btnDeleteDetalle_" + iX);
//			botonDelete.setAttribute("name", "btnDeleteDetalle");
//			botonDelete.setAttribute("data-bs-toggle", "modal");
//			botonDelete.setAttribute("data-bs-placement","top");			
//			botonDelete.setAttribute("data-bs-target", "#modalConfirmacionBorrar");
//			botonDelete.setAttribute("title","Borrar Detalle");
//			botonDelete.setAttribute("onclick", "mostrarBorrarDetalle(this)");
//			
//			let nuevoIconoBotonDelete = document.createElement('i');
//			nuevoIconoBotonDelete.setAttribute("class", "fa-solid fa-trash-can")
//			
//			botonDelete.appendChild(nuevoIconoBotonDelete);
//			botones.appendChild(botonDelete);
//		
//			let botonBorrar = document.createElement("i")
//			
//			nuevaFila.appendChild(botones)
			
			tbody.appendChild(nuevaFila);
			tabla.appendChild(tbody);
			
			
		
		
		
		
	}
	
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

	function mostrarDetalleLista(btn, idUser){
		let indice = btn.id.split('_');
		let i=indice[1];
		
		let idLista = document.getElementById('idListaPrecio_'+i);
		
		
		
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
	
	function asignarDetallesDefault(){
		let tipoABM = document.getElementById('tipoABM');
		tipoABM.value = "A";
	}
	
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
		Det.limitemax = txtLimiteMax.value;
		Det.tipomagnitud = magnitud.value;
		Det.precio = txtPrecio.value;
		Det.esfragil = esFragil.checked;
		Det.impuesto1 = impuesto1.value;
		Det.impuesto2 = impuesto2.value;
		Det.precioTotal = precioFinal.value;
	}
	
	
	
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
			nuevaFila.appendChild(nuevoMinimo);
			
			//columna maximo
			let nuevoMax=document.createElement('td');
			let textoMax=document.createTextNode(element.limitemax)
			nuevoMax.appendChild(textoMax)
			nuevoMax.setAttribute("data-priority","1");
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
			nuevaFila.appendChild(nuevoTipo)
			
			//columna precio
			let nuevoPrecio = document.createElement("td")
			let textoPrecio = document.createTextNode(element.precio)
			nuevoPrecio.appendChild(textoPrecio)
			nuevoPrecio.className += "visually-hidden"
			nuevaFila.appendChild(nuevoPrecio)
		
			
			//columna fragil(quedo asi ya q tuve un error al escribir, pero igualmente anda perfecto)
			let tipoMagnitud = document.createElement("td")
			let textoMagnitud = document.createTextNode(element.esfragil==true?'Si':'No');
			tipoMagnitud.appendChild(textoMagnitud)
			tipoMagnitud.setAttribute("data-priority","1")
			nuevaFila.appendChild(tipoMagnitud)
			
			//columna immpuesto uno
			
			let impuestoUno = document.createElement("td")
			let textoImpuestoUno = document.createTextNode(element.impuesto1)
			impuestoUno.appendChild(textoImpuestoUno)
			impuestoUno.className += "visually-hidden"
			nuevaFila.appendChild(impuestoUno)
			
			//impuesto 2
			
			let impuestoDos = document.createElement("td")
			let xtoImpuestoDos = document.createTextNode(element.impuesto2)
			impuestoDos.appendChild(xtoImpuestoDos)
			impuestoDos.className += "visually-hidden"
			nuevaFila.appendChild(impuestoDos)
			
			//precio 
			
			let precioo = document.createElement("td")
			 let textoPrecioTotal = document.createTextNode(element.precioTotal)
			precioo.appendChild(textoPrecioTotal)			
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
	
	function calcularTotal() {
	let precio = document.getElementById('txtPrecio').value;
	let impuesto1 = document.getElementById('txtImpuesto1').value;
	let impuesto2 = document.getElementById('txtImpuesto2').value;
	let precioFinal = document.getElementById('txtPrecioFinal');
	precioFinal.value =  precio*(1+impuesto1/100)*(1+impuesto2/100)
	
    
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


	const tablaDet = document.getElementById('DetallePrecios');
	if(tablaDet){
		tablaDet.addEventListener('click', (event)=>{
			if(event.target.parentNode.name=='btnDeleteDetalle'){
				
				

				
			}
			
		})
	}
	
/* 	function agregarDatoALista(dato){
		let tabla = document.getElementById('novedadesParte');
		let tBody = document.getElementById('tbody'); 
		let filas = tabla.getElementsByTagName('tr');
		let iX = filas.length;
		
		let nuevaFila = document.createElement('tr');
		
		//orden en la lista			
		let nuevoDato = document.createElement('td');
		let nuevoTexto = document.createTextNode(iX);
		nuevoDato.appendChild(nuevoTexto);
		nuevaFila.appendChild(nuevoDato);
					
		let nuevoIdParteDetCondicion = document.createElement('td');
		nuevoIdParteDetCondicion.setAttribute("id", "idParteDetCondicion_" + iX);
		nuevoIdParteDetCondicion.setAttribute("name", "idNovedad");
		nuevoIdParteDetCondicion.setAttribute("class" , "hide");
		let nuevoIdParteDetCondicionTexto=document.createTextNode(dato.idParteDetCondiciones);
		nuevoIdParteDetCondicion.appendChild(nuevoIdParteDetCondicionTexto);
		nuevaFila.appendChild(nuevoIdParteDetCondicion);
					
		let nuevoPdcIdSistema = document.createElement('td');
		nuevoPdcIdSistema.setAttribute("id", "pdcIdSistema_" + iX);
		nuevoPdcIdSistema.setAttribute("class", "hide");
		let nuevoPdcIdSistemaTexto = document.createTextNode(dato.idSistema);
		nuevoPdcIdSistema.appendChild(nuevoPdcIdSistemaTexto);
		nuevaFila.appendChild(nuevoPdcIdSistema);
					
		let nuevoPdcSistema = document.createElement('td');
		nuevoPdcSistema.setAttribute("id", "pdcSistema_" + filas.length);
		let nuevoPdcSistemaTexto = document.createTextNode(dato.descripcionSistema);
		nuevoPdcSistema.appendChild(nuevoPdcSistemaTexto);
		nuevaFila.appendChild(nuevoPdcSistema);
					
		let nuevoPdcReferencia = document.createElement('td');
		nuevoPdcReferencia.setAttribute("id", "pdcReferencia_" + iX);
		let nuevoPdcReferenciaTexto = document.createTextNode(dato.referencia);
		nuevoPdcReferencia.appendChild(nuevoPdcReferenciaTexto);
		nuevaFila.appendChild(nuevoPdcReferencia);
					
		let nuevoPdcIdNotaGral = document.createElement('td');
		nuevoPdcIdNotaGral.setAttribute("id", "pdcIdNotaGral_" + iX);
		nuevoPdcIdNotaGral.setAttribute("class", "hide");
		let nuevoPdcIdNotaGralTexto = document.createTextNode(dato.detalleCondicion);
		nuevoPdcIdNotaGral.appendChild(nuevoPdcIdNotaGralTexto);
		nuevaFila.appendChild(nuevoPdcIdNotaGral);
					
		let nuevoPdcAbreSim = document.createElement('td');
		nuevoPdcAbreSim.setAttribute("id", "pdcAbreSim_" + iX);
		let abreSim = dato.requiereIntervencion == 1? 'Si': 'No';
		let nuevoPdcAbreSimNota = document.createTextNode(abreSim);
		nuevoPdcAbreSim.appendChild(nuevoPdcAbreSimNota);
		nuevaFila.appendChild(nuevoPdcAbreSim);
					
		let nuevoOPC = document.createElement('td');
		var nuevoBotonEdit = document.createElement('a');
		nuevoBotonEdit.setAttribute("class", "btn-floating btn-small waves-effect waves-light green modal-trigger")
		nuevoBotonEdit.setAttribute("id", "pdcBotonAccion_" + iX);
		nuevoBotonEdit.setAttribute("name", "btnModalNovedades");
		nuevoBotonEdit.setAttribute("href", "#modal1");
		
				
		var nuevoIconoBoton = document.createElement('i');
		nuevoIconoBoton.setAttribute("class", "material-icons")
		var nuevoIconoBotonTexto = document.createTextNode("note");
					
		nuevoIconoBoton.appendChild(nuevoIconoBotonTexto);
		nuevoBotonEdit.appendChild(nuevoIconoBoton);
		nuevoOPC.appendChild(nuevoBotonEdit);
		//Boton de borrar
		var nuevoBotonEdit = document.createElement('a');
		nuevoBotonEdit.setAttribute("class", "btn-floating btn-small waves-effect waves-light green modal-trigger")
		nuevoBotonEdit.setAttribute("id", "pdcBotonBorrar_" + iX);
		nuevoBotonEdit.setAttribute("name", "btnBorrarNovedades");
		nuevoBotonEdit.setAttribute("href", "#modalconfirmacion");
		
				
		var nuevoIconoBoton = document.createElement('i');
		nuevoIconoBoton.setAttribute("class", "material-icons")
		var nuevoIconoBotonTexto = document.createTextNode("delete");
					
		nuevoIconoBoton.appendChild(nuevoIconoBotonTexto);
		nuevoBotonEdit.appendChild(nuevoIconoBoton);
		nuevoOPC.appendChild(nuevoBotonEdit);
		
		nuevaFila.appendChild(nuevoOPC);
		
		
		
		tBody.appendChild(nuevaFila);			
		tabla.appendChild(tBody);
		
	} */