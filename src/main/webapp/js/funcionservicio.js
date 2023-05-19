/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

 
function BuscarClienteServicio(btn){
	
	let tipobusqueda = document.getElementById('tipoBusqueda');
	
	switch (btn.id){
		case "clientedestino":
			tipobusqueda.value='D';
			break;
		case "clienteorigen":
			tipobusqueda.value='O';
			break;
		
	}
	
 }
 
 function seleccionCliente(id){
	 let tipoBusqueda = document.getElementById('tipoBusqueda').value;
	 
	 let nombre = document.getElementById('mbcdnombreCliente_' + id).innerText;
	 console.log(nombre);
	 let domicilio= document.getElementById('mbcddomicilio_' + id).innerText;
	 let telefono= document.getElementById('mbcdtelefono_' + id).innerText;
	 let documento= document.getElementById('mbcddocumento_' + id).innerText;
	 
	 
	 switch(tipoBusqueda){
		case "D":
			let destino = document.getElementById('nsDestino');
			destino.innerText = nombre + ' ' + domicilio + ' ' + "Telefono: "  + telefono + ' ' + documento;
		break;
		case "O":
			let origen = document.getElementById('nsOrigen');
			origen.innerText = nombre + ' ' + domicilio + ' ' +"Telefono: "  + telefono + ' ' + documento;	
		break;
				 
	 }
	 
	 
 }
 
 
 const accederAcamposParaGuardar = () =>{
	let tabla=document.getElementById('DetalleService');
		let tbody = document.getElementById('tbodyDetalle');
		let filas = tabla.getElementsByTagName('tr');
		
		tbody.innerHTML="";
		let iX = filas.length ;
		
	
	
	let txtCantidad = document.getElementById("txtCantidad").value
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value
	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio").value

	tbody.appendChild(nuevaFila);
			tabla.appendChild(tbody);
			iX++;

}
 const guardarEnMemoriaService = () =>{
	
	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.addEventListener("click",accederAcamposParaGuardar())
}







function armarDetalleServicio(){

		
		let tabla=document.getElementById('DetalleService');
		let tbody = document.getElementById('tbodyDetalle');
		let filas = tabla.getElementsByTagName('tr');
		
		tbody.innerHTML="";
		let iX = filas.length ;
		
		forEach(element=>{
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
	