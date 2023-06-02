/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

var memorias = [];
var montoParaCalculo=0;

 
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
	
	//Para peso
	let txtPeso = document.getElementById("txtPeso").value
	
	//Para Volumen
	
	fetch()
	
	//Para Valor Declarado
	
	fetch()
	
	let txtVolumen = document.getElementById("txtVolumen")
	let txtAlto = document.getElementById("txtAlto").value
	let txtAncho = document.getElementById("txtAncho").value
	let txtLargo = document.getElementById("txtLargo").value
	let txtVDeclarado = document.getElementById("txtVDeclarado").value
	var txtCobrarPeso = document.getElementById("txtCobrarPeso")
	
	var txtCobrarVol = document.getElementById("txtCobrarVol")
	console.log(txtAlto*txtAncho*txtLargo)
	console.log(txtVDeclarado)
	var txtCobrarValor = document.getElementById("txtCobrarValor")
	txtCobrarValor.value=txtVDeclarado
	txtCobrarPeso.value=txtPeso
	txtCobrarVol.value=txtAlto*txtAncho*txtLargo
	txtVolumen.value=txtAlto*txtAncho*txtLargo
	
	let uno = 1 
	let dos = 2
	let tres = 3
	
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO", {method:'GET', headers:{'Accept':'application/json', 'Content-type':'application/json'},body:txtCobrarPeso.value,tres})
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO", {method:'GET', headers:{'Accept':'application/json', 'Content-type':'application/json'},body:txtCobrarValor.value,dos})
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO", {method:'GET', headers:{'Accept':'application/json', 'Content-type':'application/json'},body:txtCobrarVol.value,uno})

}
	

let optPrecio = document.getElementsByName('checkk');
var tm = "";

function seleccionarPrecio(){
	var txtTotal = document.getElementById("txtTotal");
	
	if(document.getElementById('checkPeso').checked){
		montoParaCalculo = txtCobrarPeso.value
		txtTotal.value = txtCobrarPeso.value;
		tm="Peso"
		console.log(tm)
	}
		if(document.getElementById('checkVolumen').checked){
			montoParaCalculo = txtCobrarVol.value
			txtTotal.value = txtCobrarVol.value;
			tm="Volumen"
	}
		if(document.getElementById('checkValor').checked){
			montoParaCalculo = txtCobrarValor.value
			txtTotal.value = txtCobrarValor.value;
			tm="Valor"

	}
	
}

const btnNuevoServiceModal = () =>{
    let txtCantidad = document.getElementById("txtCantidad").value=""
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value=""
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
		"bultos": txtCantidadBultos,
		"descripcion":txtDescripcionEnvio,
		"total":txtTotal.value,
		"tmag":tm,
	}
	memorias.push(memoria);
	console.log("el tipo es",tm)
	

	
	let tabla = document.getElementById('DetalleService')
	let tbody = document.getElementById('tbodyDetalle');
	let filas = tabla.getElementsByTagName('tr');
	
	tbody.innerHTML="";
	let iX = filas.length;

	console.log(memoria)
	 memorias.forEach((item) => {

		
		let nuevaFila = document.createElement('tr');
		
		//Columna Orden
		let nuevoOrden=document.createElement('td')
		let nuevoOrdenText = document.createTextNode(iX);
		nuevoOrden.appendChild(nuevoOrdenText);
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
			botonDelete.setAttribute("onclick",`borrarServiceMem(${iX})`)
			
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
   txtTotal.value=montoParaCalculo - cuentaDesc + cuentaSeg
   
   
   //let cuentaSeguro = (txtTotal.value / 100 * txtSeguro)
   //console.log(cuentaSeguro)
  //let restoSeguro = (txtTotal.value + cuentaSeguro)
   //console.log(restoSeguro)
   
   

}

const guardarEnMemoriaService = () => {

	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.addEventListener("click", accederAcamposParaGuardar())
}

const borrarServiceMem = (pos) =>{
		let tbody = document.getElementById('tbodyDetalle');
	let elemntBorrado = memorias.splice(1, pos)
	tbody.innerHTML=""
}

const modServiceMem = (pos) =>{
	
}