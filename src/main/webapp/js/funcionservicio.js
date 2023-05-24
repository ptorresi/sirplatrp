/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

var memorias = [];

 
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
 
 


const calcPrecio = () =>{
	let txtVolumen = document.getElementById("txtVolumen")
	let txtAlto = document.getElementById("txtAlto").value
	let txtAncho = document.getElementById("txtAncho").value
	let txtLargo = document.getElementById("txtLargo").value
	let txtVDeclarado = document.getElementById("txtVDeclarado").value
	var txtCobrarPeso = document.getElementById("txtCobrarPeso")
	let txtPeso = document.getElementById("txtPeso").value
	var txtCobrarVol = document.getElementById("txtCobrarVol")
	console.log(txtAlto*txtAncho*txtLargo)
	console.log(txtVDeclarado)
	var txtCobrarValor = document.getElementById("txtCobrarValor")
	txtCobrarValor.value=txtVDeclarado
	txtCobrarPeso.value=txtPeso
	txtCobrarVol.value=txtAlto*txtAncho*txtLargo
	txtVolumen.value=txtAlto*txtAncho*txtLargo
}
	

let optPrecio = document.getElementsByName('checkk');

function seleccionarPrecio(){
	var txtTotal = document.getElementById("txtTotal");
	var tm 
	if(document.getElementById('checkPeso').checked){
		
		txtTotal.value = txtCobrarPeso.value;
		tm="Peso"
		console.log(tm)
	}
		if(document.getElementById('checkVolumen').checked){
		txtTotal.value = txtCobrarVol.value;
		tm="Volumen"
	}
		if(document.getElementById('checkValor').checked){
		txtTotal.value = txtCobrarValor.value;
		tm="Valor"

	}
	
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
		"tipoMaggg":tm.value,
	}
	memorias.push(memoria);
	
	

	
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
		
		let nuevaM = document.createElement("td")
		let nuevoTextM = document.createTextNode(item.tipoMaggg)
		nuevaM.appendChild(nuevoTextM)
		nuevaFila.appendChild(nuevaM)
		
		
		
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

   let cuentaDesc = txtTotal.value - (txtTotal.value * txtDescuento/100)
   console.log(cuentaDesc)
   let restoDesc = txtTotal.value - cuentaDesc
   console.log(restoDesc)
   
//   let cuentaSeguro = txtTotal.value + (txtTotal.value / txtSeguro/10)
//   console.log(cuentaSeguro)
//   let restoSeguro = txtTotal.value - cuentaSeguro
//   console.log(restoSeguro)

   

}

const guardarEnMemoriaService = () => {

	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.addEventListener("click", accederAcamposParaGuardar())
}
