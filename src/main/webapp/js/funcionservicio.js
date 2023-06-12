/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

var memorias = [];
var montoParaCalculo=0;
const idEmpresa = document.getElementById('mnuidEmpresa').value;
let txtPrecioPeso = document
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
 
 


 const calcPrecio = async () =>{
	
	let esFragill = document.getElementById("txtEsFragil").checked?	1:0;
	//es fragil es checkbox, osea que habria q hacer un .checked o algo asi?
	//Para peso
	let txtPeso = document.getElementById("txtPeso").value
	
	//Para Volumen
	
	
	//Para Valor Declarado
	
	
	let txtVolumen = document.getElementById("txtVolumen")
	let txtAlto = document.getElementById("txtAlto").value
	let txtAncho = document.getElementById("txtAncho").value
	let txtLargo = document.getElementById("txtLargo").value
	let txtVDeclarado = document.getElementById("txtVDeclarado").value
	var txtCobrarPeso = document.getElementById("txtCobrarPeso")
	let descripcionListaPeso = document.getElementById("descripcionListaPeso")
	let listaPrecioVol = document.getElementById("listaPrecioVol")
	let listaPrecioValor = document.getElementById("listaPrecioValor")
	var txtCobrarVol = document.getElementById("txtCobrarVol")
	console.log(txtAlto*txtAncho*txtLargo)
	console.log(txtVDeclarado)
	var txtCobrarValor = document.getElementById("txtCobrarValor")
	txtCobrarValor.value=txtVDeclarado
	txtCobrarPeso.value=txtPeso
	txtCobrarVol.value=txtAlto*txtAncho*txtLargo
	txtVolumen.value=txtAlto*txtAncho*txtLargo
	
	let uno = 1  //Volumen
	let dos = 2 //peso
	let tres = 3 //valor
	
	
	 await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtPeso + "&mgn=2&frg=" + esFragill)
		 .then(response => response.json())
		 .then(data => {
			
			 let i = 0;
			 var datoNombreListaPeso = [];
			 var datoFechaListaPeso = [];
			
			txtCobrarPeso.length = 0;
			 data.forEach(item => {
				 const optionElement = document.createElement('option');
				 optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				 optionElement.value = i++;

				 datoNombreListaPeso.push(item.nombreLista);
				 datoFechaListaPeso.push(item.fechaCreacion);
				 console.log(datoNombreListaPeso);
				 console.log(datoFechaListaPeso);
				 txtCobrarPeso.appendChild(optionElement);

			 }
			 



			 );
			 descripcionListaPeso.innerText="Lista: " + datoNombreListaPeso[txtCobrarPeso.selectedIndex] + " -  Fecha: " + datoFechaListaPeso[txtCobrarPeso.selectedIndex] ;
			

			 txtCobrarPeso.addEventListener('change',
				 function() {
					if(document.getElementById('checkPeso').checked){
						txtTotal.value = txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
					}
					 descripcionListaPeso.innerText="Lista: " + datoNombreListaPeso[txtCobrarPeso.selectedIndex] + " -  Fecha: " + datoFechaListaPeso[txtCobrarPeso.selectedIndex] ;
					 
				 })
  

		 })
		 .catch(error => console.error('Error:', error));


	
	 
	//Volumen
		await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm="+ idEmpresa +"&val="+ txtVolumen.value + "&mgn=1&frg=" + esFragill)	
		.then(response => response.json())
		 .then(data => {
			
			 let i = 0;
			 var datoNombreListaVol = [];
			 var datoFechaListaVol = [];
			
			txtCobrarVol.length = 0;
			 data.forEach(item => {
				 const optionElement = document.createElement('option');
				 optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				 optionElement.value = i++;

				 datoNombreListaVol.push(item.nombreLista);
				 datoFechaListaVol.push(item.fechaCreacion);
				 console.log(datoNombreListaVol);
				 console.log(datoFechaListaVol);
				 txtCobrarVol.appendChild(optionElement);

			 }
			 



			 );
			 listaPrecioVol.innerText="Lista: " + datoNombreListaVol[txtCobrarVol.selectedIndex] + " -  Fecha: " + datoFechaListaVol[txtCobrarVol.selectedIndex] ;
			

			 txtCobrarPeso.addEventListener('change',
				 function() {
					if(document.getElementById('checkPeso').checked){
						txtTotal.value = txtCobrarVol.options[txtCobrarVol.selectedIndex].text
					}
					 listaPrecioVol.innerText="Lista: " + datoNombreListaVol[txtCobrarVol.selectedIndex] + " -  Fecha: " + datoFechaListaVol[txtCobrarVol.selectedIndex] ;
					 
				 })
  

		 })
		 .catch(error => console.error('Error:', error));

		
	
		await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm="+ idEmpresa +"&val="+ txtVDeclarado + "&mgn=3&frg=" + esFragill)
		.then(response => response.json())
		 .then(data => {
			
			 let i = 0;
			 var datoNombreListaVal = [];
			 var datoFechaListaVal = [];
			
			txtCobrarValor.length = 0;
			 data.forEach(item => {
				 const optionElement = document.createElement('option');
				 optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				 optionElement.value = i++;

				 datoNombreListaVal.push(item.nombreLista);
				 datoFechaListaVal.push(item.fechaCreacion);
				 console.log(datoNombreListaVal);
				 console.log(datoFechaListaVal);
				 txtCobrarValor.appendChild(optionElement);

			 }
			 



			 );
			 listaPrecioValor.innerText="Lista: " + datoNombreListaVal[txtCobrarValor.selectedIndex] + " -  Fecha: " + datoFechaListaVal[txtCobrarValor.selectedIndex] ;
			

			 txtCobrarValor.addEventListener('change',
				 function() {
					if(document.getElementById('checkPeso').checked){
						txtTotal.value = txtCobrarValor.options[txtCobrarValor.selectedIndex].text
					}
					 listaPrecioValor.innerText="Lista: " + datoNombreListaVal[txtCobrarValor.selectedIndex] + " -  Fecha: " + datoFechaListaVal[txtCobrarValor.selectedIndex] ;
					 
				 })
  

		 })
		 
		 .catch(error => ('Error:', error));
	

}
	




let optPrecio = document.getElementsByName('checkk');
var tm = "";

function seleccionarPrecio(){
	var txtTotal = document.getElementById("txtTotal");
	
	if (document.getElementById('checkPeso').checked) {
		montoParaCalculo = txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
		txtTotal.value = txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
		txtCobrarPeso.addEventListener('change',
			function() {
				txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
			})

		tm = "Peso"
		console.log(tm)
	}
		if(document.getElementById('checkVolumen').checked){
			montoParaCalculo = txtCobrarVol.options[txtCobrarVol.selectedIndex].text
			
			txtTotal.value = txtCobrarVol.options[txtCobrarVol.selectedIndex].text
		txtCobrarVol.addEventListener('change',
			function() {
				txtCobrarVol.options[txtCobrarVol.selectedIndex].text
			})

			tm="Volumen"
	}
		if(document.getElementById('checkValor').checked){
			montoParaCalculo = txtCobrarValor.options[txtCobrarValor.selectedIndex].text
			
			txtTotal.value = txtCobrarValor.options[txtCobrarValor.selectedIndex].text
		txtCobrarValor.addEventListener('change',
			function() {
				txtCobrarValor.options[txtCobrarValor.selectedIndex].text
			})
			tm="Valor"

	}
	
}



const btnNuevoServiceModal = () =>{
    let txtCantidad = document.getElementById("txtCantidad").value=""
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value="1"
	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio").value=""
    let txtVolumen = document.getElementById("txtVolumen").value=""
	let txtAlto = document.getElementById("txtAlto").value=""
	let txtAncho = document.getElementById("txtAncho").value=""
	let txtLargo = document.getElementById("txtLargo").value=""
	let txtVDeclarado = document.getElementById("txtVDeclarado").value=""
	let txtCobrarPeso = document.getElementById("txtCobrarPeso").value=""
	let txtPeso = document.getElementById("txtPeso").value=""
	let txtCobrarVol = document.getElementById("txtCobrarVol").value=""
	let txtDescuento = document.getElementById("txtDescuento").value=""
	let txtMontoDescuento = document.getElementById("txtMontoDescuento").value=""
	let txtSeguro = document.getElementById("txtSeguro").value=""
	let txtMontoSeguro = document.getElementById("txtMontoSeguro").value=""
	let txtCobrarValor = document.getElementById("txtCobrarValor").value=""
	let txtTotal = document.getElementById("txtTotal").value=""
	ocultarModificacion()
}

const accederAcamposParaGuardar = () => {
	
	let txtCantidad = document.getElementById("txtCantidad").value
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value
	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio").value
	
//	let carro = {
// "color": "rojo",
// "typo": "cabrio",
// "registroDia": new Date('2016-05-02'),
// "capacidad": 2
//}
//carros.push(carro);
	
	let memoria = {
		"cantidad": txtCantidad,
		"bultos": Number(txtCantidadBultos),
		"descripcion":txtDescripcionEnvio,
		"total":Number(txtTotal.value),
		"tmag":tm,
	}
	memorias.push(memoria);
	console.log("el tipo es",tm)
	
	armarListaDetallePedido(memorias);
	
	
}


function armarListaDetallePedido(memo){
	
	let tabla = document.getElementById('DetalleService')
	let tbody = document.getElementById('tbodyDetalle');
	let filas = tabla.getElementsByTagName('tr');
	
	tbody.innerHTML="";
	let iX = filas.length;

	
	 memo.forEach((item) => {

		
		let nuevaFila = document.createElement('tr');
		nuevaFila.setAttribute("id", "miElemento_" + iX);

		//Columna Orden
		let nuevoOrden=document.createElement('td')
		let nuevoOrdenText = document.createTextNode(iX);
		nuevoOrden.appendChild(nuevoOrdenText);
		nuevoOrden.setAttribute("id", 'columna1_' + iX)
		nuevaFila.appendChild(nuevoOrden);
		
		//Columna IdServicioDet
		let nuevoIdServicio = document.createElement("td")
		let nuevoTextIdServicio = document.createTextNode(iX);
		nuevoIdServicio.className += "visually-hidden"
		nuevoIdServicio.appendChild(nuevoTextIdServicio)
		nuevaFila.appendChild(nuevoIdServicio)
		
		// Columna cantidad
		
		let nuevaCantidad = document.createElement("td")
		let nuevoTextCantidad = document.createTextNode(item.cantidad)
		nuevaCantidad.appendChild(nuevoTextCantidad)
		nuevaFila.appendChild(nuevaCantidad)
		
		// Columna cantidad bultos
		
		let nuevaCantidadBultos = document.createElement("td")
		let nuevoTextCantidadBultos = document.createTextNode(item.bultos)
		nuevaCantidadBultos.appendChild(nuevoTextCantidadBultos)
		nuevaFila.appendChild(nuevaCantidadBultos)
		
		// Columna Descripcion
		
		let nuevaDescripcion = document.createElement("td")
		let nuevoTextDesc = document.createTextNode(item.descripcion)
		nuevaDescripcion.appendChild(nuevoTextDesc)
		nuevaFila.appendChild(nuevaDescripcion)
		
		
		// Columna mag
		
		let nuevaMag = document.createElement("td")
		let nuevoTextMag = document.createTextNode(item.tmag)
		nuevaMag.appendChild(nuevoTextMag)
		nuevaFila.appendChild(nuevaMag)
		
		
		
		// Columna total
		
		let nuevaTotal = document.createElement("td")
		let nuevoTextTotal = document.createTextNode(item.total)
		nuevaTotal.setAttribute("id","precioTot"+iX)
		nuevaTotal.appendChild(nuevoTextTotal)
		nuevaFila.appendChild(nuevaTotal)
		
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
			botonDelete.setAttribute("onclick",`borrarServiceMem(this)`)
			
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
		
		
//		const th = document.createElement("th")
//		th.textContent = item
//		tbody.appendChild(th)
//		iX++
//
//		let nuevoIdDet = document.createElement('td');
//		nuevoIdDet.setAttribute("id", "Id_" + iX);
//		tbody.appendChild(nuevoIdDet);
	})

}

const calcTot = () =>{
	console.log(txtTotal.value)
	let txtDescuento = document.getElementById("txtDescuento").value
	let txtMontoDescuento = document.getElementById("txtMontoDescuento")
	let txtSeguro = document.getElementById("txtSeguro").value
	let txtMontoSeguro = document.getElementById("txtMontoSeguro")
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value
	// 2000 20% 1.5%
	// 2000 - 2000 - (2000/(1+(20/100))) + (2000 *(1+(1.5/100)))
	// 2000 = 2000 - (2000/1.20) + (2000*1.015)

   let cuentaDesc = (montoParaCalculo * txtDescuento/100)
   let cuentaSeg =  (montoParaCalculo * txtSeguro/100)
   console.log(cuentaDesc)
   //let restoDesc = montoParaCalculo - cuentaDesc
   console.log(cuentaSeg)
   //let restoSeguro =montoParaCalculo + txtSeguro
   
   txtMontoSeguro.value=cuentaSeg
   txtMontoDescuento.value= cuentaDesc
   txtTotal.value=(montoParaCalculo - cuentaDesc + cuentaSeg)*txtCantidadBultos
   
   
   //let cuentaSeguro = (txtTotal.value / 100 * txtSeguro)
   //console.log(cuentaSeguro)
  //let restoSeguro = (txtTotal.value + cuentaSeguro)
   //console.log(restoSeguro)
   
   

}

const ocultarModificacion = () =>{
	let modificarListaPrecioDetalle = document.getElementById("modificarListaPrecioDetalle")
	modificarListaPrecioDetalle.style.display = "none"
		let submitDetalleService = document.getElementById("submitDetalleService")
		submitDetalleService.style.display = "block";
}

const ocultarSubmit = () =>{
	let modificarListaPrecioDetalle = document.getElementById("modificarListaPrecioDetalle")
	modificarListaPrecioDetalle.style.display = "block"
		let submitDetalleService = document.getElementById("submitDetalleService")
		submitDetalleService.style.display = "none";
}
const guardarEnMemoriaService = () => {

	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.addEventListener("click", accederAcamposParaGuardar())
	
	calcularTotales()
}

const borrarServiceMem = (btn) =>{
	
	let nameBtn = btn.id;
	let pos = nameBtn.split('_');
	
	//var elementoAEliminar = document.getElementById('columna1_'+ pos[1]);

	// Elimina el elemento del array
	let indice = pos[1]-1;
	  memorias.splice(indice, 1);
	
	
	// Elimina el elemento del DOM
	
	  armarListaDetallePedido(memorias);
	calcularTotales()

}

const mostrarEdicionDetalle = (idd) =>{
	let indice = idd.id.split("_");  //boton recibio btneditar_34 obtengo el 34
	
	let txtAlto = document.getElementById("txtAlto").value=""
	let txtAncho = document.getElementById("txtAncho").value=""
	let txtLargo = document.getElementById("txtLargo").value=""
	let txtVDeclarado = document.getElementById("txtVDeclarado").value=""
	let txtCobrarPeso = document.getElementById("txtCobrarPeso").value=""
	let txtPeso = document.getElementById("txtPeso").value=""
	let txtCobrarVol = document.getElementById("txtCobrarVol").value=""
	let txtDescuento = document.getElementById("txtDescuento").value=""
	let txtMontoDescuento = document.getElementById("txtMontoDescuento").value=""
	let txtSeguro = document.getElementById("txtSeguro").value=""
	let txtMontoSeguro = document.getElementById("txtMontoSeguro").value=""
	let txtCobrarValor = document.getElementById("txtCobrarValor").value=""
	let txtTotal = document.getElementById("txtTotal").value=""
	
	
	
	
		
	let txtCantidad = document.getElementById("txtCantidad");
	txtCantidad.value = document.getElementById("cantidad_" + indice[1]).innerText;
	
	let txtCantidadBultos = document.getElementById("txtCantidadBultos")
	txtCantidadBultos.value = document.getElementById("cantidadBultos_" + indice[1]).innerText;
	
	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio")
	txtDescripcionEnvio.value = document.getElementById("nroBien_" + indice[1]).innerText;
	
	let txtVolumen = document.getElementById("txtVolumen")
	txtVolumen.value = document.getElementById("volumen_" + indice[1]).innerText;

	
	let txtPatente = document.getElementById("txtPatente")
	
	txtPatente.value = document.getElementById("patente_" + indice[1]).innerText;

	
	let txtTara = document.getElementById("txtTara")
	txtTara.value = document.getElementById("tara_" + indice[1]).innerText;

	
	let txtCargaMax = document.getElementById("txtCargaMax")
	txtCargaMax.value = document.getElementById("cargaMax_" + indice[1]).innerText;

    let idMovil = document.getElementById("idCamion")
    idMovil.value=  document.getElementById("idMovil_" + indice[1]).innerText;
	
	
	
	ocultarSubmit()
}

// Obtén el elemento que deseas eliminar del DOM
const calcularTotales = () =>{
	document.getElementById("txtTotalServicio").value= memorias.reduce((acumulador, producto) => acumulador +  producto.total, 0);
	document.getElementById("txtTotalBultos").value= memorias.reduce((acumulador, producto) => acumulador +  producto.bultos, 0);
	
}


