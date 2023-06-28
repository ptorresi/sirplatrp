/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

var contFila = 1
var contFilaServ=1
var memorias = [];
var montoParaCalculo = 0;
let idListaSelectPeso;
let idListaSelectValor;
let idListaSelectVolumen;
var mnuIdUser = document.getElementById('idUser').value;
const idEmpresa = document.getElementById('mnuidEmpresa').value;
var idListaSeleccionada = "";
var objOrigen = new Object();
var objDestino = new Object();
//let txtPrecioPeso = document
var valorSeFracciona=false;
let seFracciona = document.getElementById("chkSeFracciona");

function BuscarClienteServicio(btn) {

	let tipobusqueda = document.getElementById('tipoBusqueda');

	switch (btn.id) {
		case "clientedestino":
			tipobusqueda.value = 'D';
			break;
		case "clienteorigen":
			tipobusqueda.value = 'O';
			break;

	}

}


function cargarDataClientes(obj,data){
	obj.idCliente=data['idCliente'];
	obj.nombre=data['nombre'];
	obj.telefono=data['telefono'];
	obj.email=data['email'];
	obj.tipoDoc=data['tipoDoc'];
	obj.nroDoc=data['documento'];
	obj.tipoCliente=data['tipoCliente'];
	obj.apellido = data['apellido'];
	obj.calle = data['calle'];
	obj.numero = data['numero'];
	obj.piso = data['piso'];
	obj.dto = data['dto'];
	obj.codPost = data['codPost'];
	obj.localidad = data['localidad'];
	obj.provincia = data['provincia'];
	obj.pais = data['pais'];
	obj.ubicacion = data['ubicacion'];
	obj.usuario = data['usuario'];
}


function seleccionCliente(data) {
	
	console.log(data);
	
	let tipoBusqueda = document.getElementById('tipoBusqueda').value;

//	let nombre = document.getElementById('mbcdnombreCliente_' + id).innerText;
//	console.log(nombre);
//	let domicilio = document.getElementById('mbcddomicilio_' + id).innerText;
//	let telefono = document.getElementById('mbcdtelefono_' + id).innerText;
//	let documento = document.getElementById('mbcddocumento_' + id).innerText;


	switch (tipoBusqueda) {
		case "D":
			let destino = document.getElementById('nsDestino');
			cargarDataClientes(objDestino,data);		

			destino.innerText = objDestino.nombre + ' ' + data['domicilio'] + ' - ' + objDestino.localidad + ' - '  
			+ objDestino.provincia + ' ' + "Telefono: " + objDestino.telefono + ' ' + objDestino.tipoDoc + ' ' + objDestino.nroDoc;
			break;
		case "O":
			let origen = document.getElementById('nsOrigen');
			cargarDataClientes(objOrigen, data);
			origen.innerText = objOrigen.nombre + ' ' + data['domicilio'] + ' - ' + objOrigen.localidad + ' - '
			 + objOrigen.provincia + ' ' + "Telefono: " + objOrigen.telefono + ' ' + objOrigen.tipoDoc + ' ' + objOrigen.nroDoc;
			break;

	}


}






const calcPrecio = async () => {

	let esFragill = document.getElementById("txtEsFragil").checked ? 1 : 0;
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
	console.log(txtAlto * txtAncho * txtLargo)
	console.log(txtVDeclarado)
	var txtCobrarValor = document.getElementById("txtCobrarValor")
	txtCobrarValor.value = txtVDeclarado
	txtCobrarPeso.value = txtPeso
	txtCobrarVol.value = txtAlto * txtAncho * txtLargo
	txtVolumen.value = txtAlto * txtAncho * txtLargo

	let uno = 1  //Volumen
	let dos = 2 //peso
	let tres = 3 //valor

	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtPeso + "&mgn=2&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {

			let i = 0;
			var datoNombreListaPeso = [];
			var datoFechaListaPeso = [];
			var datoIdListaPeso = [];
			
			txtCobrarPeso.length = 0;
			data.forEach(item => {
				const optionElement = document.createElement('option');
				optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaPeso.push(item.nombreLista);
				datoFechaListaPeso.push(item.fechaCreacion);
				datoIdListaPeso.push(item.idlistaPrecioDet);
				
				console.log(datoNombreListaPeso);
				console.log(datoFechaListaPeso);
				console.log(datoIdListaPeso);
				txtCobrarPeso.appendChild(optionElement);

			}




			);
			descripcionListaPeso.innerText = "Lista: " + datoNombreListaPeso[txtCobrarPeso.selectedIndex] + " -  Fecha: " + datoFechaListaPeso[txtCobrarPeso.selectedIndex];

			if (datoNombreListaPeso.length == 0) {
				ponerDescripcionBlanca(descripcionListaPeso, txtCobrarPeso);

			}
			txtCobrarPeso.addEventListener('change',
				function() {
					idListaSelectPrecio = datoIdListaPeso[txtCobrarPeso.selectedIndex];
					
					if (document.getElementById('checkPeso').checked) {
						idListaSeleccionada = idListaSelectPrecio;
						txtTotal.value = txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
					}
					descripcionListaPeso.innerText = "Lista: " + datoNombreListaPeso[txtCobrarPeso.selectedIndex] + " -  Fecha: " + datoFechaListaPeso[txtCobrarPeso.selectedIndex];

				})


		})
		.catch(error => console.error('Error:', error));






	//Volumen
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtVolumen.value + "&mgn=1&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {

			let i = 0;
			var datoNombreListaVol = [];
			var datoFechaListaVol = [];
			var datoIdListaVol = [];

			txtCobrarVol.length = 0;
			data.forEach(item => {
				const optionElement = document.createElement('option');
				optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaVol.push(item.nombreLista);
				datoFechaListaVol.push(item.fechaCreacion);
				datoIdListaVol.push(item.idlistaPrecioDet)
				console.log(datoNombreListaVol);
				console.log(datoFechaListaVol);
				txtCobrarVol.appendChild(optionElement);

			}




			);
			listaPrecioVol.innerText = "Lista: " + datoNombreListaVol[txtCobrarVol.selectedIndex] + " -  Fecha: " + datoFechaListaVol[txtCobrarVol.selectedIndex];

			if (datoNombreListaVol.length == 0) {
				ponerDescripcionBlanca(listaPrecioVol,txtCobrarVol)
			}
			txtCobrarVol.addEventListener('change',
				function() {
					idListaSelectVolumen = datoIdListaVol[txtCobrarVol.selectedIndex];
					if (document.getElementById('checkPeso').checked) {
						idListaSeleccionada=idListaSelectVolumen;
						txtTotal.value = txtCobrarVol.options[txtCobrarVol.selectedIndex].text
					}
					listaPrecioVol.innerText = "Lista: " + datoNombreListaVol[txtCobrarVol.selectedIndex] + " -  Fecha: " + datoFechaListaVol[txtCobrarVol.selectedIndex];

				})


		})
		.catch(error => console.error('Error:', error));





	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtVDeclarado + "&mgn=3&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {

			let i = 0;
			var datoNombreListaVal = [];
			var datoFechaListaVal = [];
			var datoIdListaVal = [];

			txtCobrarValor.length = 0;
			data.forEach(item => {
				const optionElement = document.createElement('option');
				optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaVal.push(item.nombreLista);
				datoFechaListaVal.push(item.fechaCreacion);
				datoIdListaVal.push(item.idlistaPrecioDet)
				console.log(datoNombreListaVal);
				console.log(datoFechaListaVal);
				txtCobrarValor.appendChild(optionElement);

			}




			);
			listaPrecioValor.innerText = "Lista: " + datoNombreListaVal[txtCobrarValor.selectedIndex] + " -  Fecha: " + datoFechaListaVal[txtCobrarValor.selectedIndex];
			if (datoNombreListaVal.length == 0) {
				ponerDescripcionBlanca(listaPrecioValor,txtCobrarValor);
			}

			txtCobrarValor.addEventListener('change',
				function() {
					idListaSelectValor = datoIdListaValor[txtCobrarVol.selectedIndex];
					if (document.getElementById('checkPeso').checked) {
						idListaSeleccionada=idListaSelectValor;
						txtTotal.value = txtCobrarValor.options[txtCobrarValor.selectedIndex].text
					}
					listaPrecioValor.innerText = "Lista: " + datoNombreListaVal[txtCobrarValor.selectedIndex] + " -  Fecha: " + datoFechaListaVal[txtCobrarValor.selectedIndex];

				})


		})
		.catch(error => console.error('Error:', error));



}


function ponerDescripcionBlanca(campo, lista){
	campo.innerText = "No hay listas de precio con estos datos ";
	const optionElementcero = document.createElement('option');
	optionElementcero.text = 0
	lista.appendChild(optionElementcero);
}



let optPrecio = document.getElementsByName('checkk');
var tm = "";

function seleccionarPrecio() {
	var txtTotal = document.getElementById("txtTotal");

	if (document.getElementById('checkPeso').checked) {
		montoParaCalculo = txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
		txtTotal.value = txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
		txtCobrarPeso.addEventListener('change',
			function() {
				txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text
			})

		tm = "Peso"
		idListaSeleccionada=idListaSelectPeso
		console.log(tm)
	}
	if (document.getElementById('checkVolumen').checked) {
		montoParaCalculo = txtCobrarVol.options[txtCobrarVol.selectedIndex].text

		txtTotal.value = txtCobrarVol.options[txtCobrarVol.selectedIndex].text
		txtCobrarVol.addEventListener('change',
			function() {
				txtCobrarVol.options[txtCobrarVol.selectedIndex].text
			})

		tm = "Volumen"
		idListaSeleccionada=idListaSelectVolumen;
	}
	if (document.getElementById('checkValor').checked) {
		montoParaCalculo = txtCobrarValor.options[txtCobrarValor.selectedIndex].text

		txtTotal.value = txtCobrarValor.options[txtCobrarValor.selectedIndex].text
		txtCobrarValor.addEventListener('change',
			function() {
				txtCobrarValor.options[txtCobrarValor.selectedIndex].text
			})
		tm = "Valor"
		idListaSeleccionada = idListaSelectValor;

	}

}



const btnNuevoServiceModal = () => {
	let txtCantidad = document.getElementById("txtCantidad").value = ""
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value = "1"
	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio").value = ""
	let txtVolumen = document.getElementById("txtVolumen").value = ""
	let txtAlto = document.getElementById("txtAlto").value = ""
	let txtAncho = document.getElementById("txtAncho").value = ""
	let txtLargo = document.getElementById("txtLargo").value = ""
	let txtVDeclarado = document.getElementById("txtVDeclarado").value = ""
	let txtCobrarPeso = document.getElementById("txtCobrarPeso").value = ""
	let txtPeso = document.getElementById("txtPeso").value = ""
	let txtCobrarVol = document.getElementById("txtCobrarVol").value = ""
	let txtDescuento = document.getElementById("txtDescuento").value = ""
	let txtMontoDescuento = document.getElementById("txtMontoDescuento").value = ""
	let txtSeguro = document.getElementById("txtSeguro").value = ""
	let txtMontoSeguro = document.getElementById("txtMontoSeguro").value = ""
	let txtCobrarValor = document.getElementById("txtCobrarValor").value = ""
	let txtTotal = document.getElementById("txtTotal").value = ""
	let txtIva = document.getElementById("txtIva").value=""
	let txtMontoIva = document.getElementById("txtMontoIva").value=""
	ocultarModificacion()
}

const accederAcamposParaGuardar = () => {

	let txtCantidad = document.getElementById("txtCantidad").value
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value
	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio").value
	let txtVDeclarado = document.getElementById("txtVDeclarado").value;
	let txtAlto = document.getElementById("txtAlto").value;
	let txtAncho = document.getElementById("txtAncho").value;
	let txtLargo = document.getElementById("txtLargo").value;
	let txtPeso = document.getElementById("txtPeso").value;
	let txtVolumen = document.getElementById("txtVolumen").value;
	let txtSeguro = document.getElementById('txtSeguro').value;
	let txtMontoSeguro = document.getElementById('txtMontoSeguro').value;
	let txtDescuento =  document.getElementById('txtDescuento').value;
	let txtMontoDescuento =  document.getElementById('txtMontoDescuento').value;
	
	//	let carro = {
	// "color": "rojo",
	// "typo": "cabrio",
	// "registroDia": new Date('2016-05-02'),
	// "capacidad": 2
	//}
	//carros.push(carro);

	let memoria = {
		"idServDet":'',
		"idServicio":'',
		"lineaDetalle":0,
		"cantidad": txtCantidad,
		"descripcionenvio":'',
		"valorDeclarado": txtVDeclarado,
		"peso": txtPeso,
		"largo": txtLargo,
		"ancho": txtAncho,
		"alto": txtAlto,
		"volumen": txtVolumen,
		"idListaPrecio": idListaSeleccionada,
		"precioEnvio":montoParaCalculo,
		"porcentajeSeguro": txtSeguro,
		"montoSeguro": txtMontoSeguro,
		"porcentajeDto": txtDescuento,
		"montoDescuento": txtMontoDescuento,
		"empresa": idEmpresa,
		"bultos": Number(txtCantidadBultos),
		"descripcion": txtDescripcionEnvio,
		"total": Number(txtTotal.value),
		"tmag": tm,
	}
	memorias.push(memoria);
	console.log("el tipo es", tm)

	armarListaDetallePedido(memorias);


}


function armarListaDetallePedido(memo) {

	let tabla = document.getElementById('DetalleService')
	let tbody = document.getElementById('tbodyDetalle');
	let filas = tabla.getElementsByTagName('tr');

	tbody.innerHTML = "";
	let iX = filas.length;


	memo.forEach((item) => {


		let nuevaFila = document.createElement('tr');
		nuevaFila.setAttribute("id", "miElemento_" + iX);

		//Columna Orden
		let nuevoOrden = document.createElement('td')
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
		nuevaTotal.setAttribute("id", "precioTot" + iX)
		nuevaTotal.appendChild(nuevoTextTotal)
		nuevaFila.appendChild(nuevaTotal)

		let botones = document.createElement("td");


		let botonDelete = document.createElement("i");
		botonDelete.setAttribute("class", "btn btn-light");
		botonDelete.setAttribute("id", "btnDeleteDetalle_" + iX);
		botonDelete.setAttribute("name", "btnDeleteDetalle");
		botonDelete.setAttribute("title", "Borrar Detalle");
		botonDelete.setAttribute("onclick", `borrarServiceMem(this)`)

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

const calcTot = () => {
	console.log(txtTotal.value)
	let txtDescuento = document.getElementById("txtDescuento").value
	let txtMontoDescuento = document.getElementById("txtMontoDescuento")
	let txtSeguro = document.getElementById("txtSeguro").value
	let txtMontoSeguro = document.getElementById("txtMontoSeguro")
	let txtCantidadBultos = document.getElementById("txtCantidadBultos").value
	let txtIva = document.getElementById("txtIva").value
	let txtMontoIva = document.getElementById("txtMontoIva")
	// 2000 20% 1.5%
	// 2000 - 2000 - (2000/(1+(20/100))) + (2000 *(1+(1.5/100)))
	// 2000 = 2000 - (2000/1.20) + (2000*1.015)

	let cuentaDesc = (montoParaCalculo * txtDescuento / 100)
	let cuentaSeg = (montoParaCalculo * txtSeguro / 100)
	let cuentaIva = (montoParaCalculo * txtIva / 100)
	console.log(cuentaDesc)
	//let restoDesc = montoParaCalculo - cuentaDesc
	console.log(cuentaSeg)
	//let restoSeguro =montoParaCalculo + txtSeguro

	txtMontoSeguro.value = cuentaSeg
	txtMontoDescuento.value = cuentaDesc
	txtMontoIva.value=cuentaIva
	txtTotal.value = (montoParaCalculo - cuentaDesc + cuentaSeg + cuentaIva) * txtCantidadBultos


	//let cuentaSeguro = (txtTotal.value / 100 * txtSeguro)
	//console.log(cuentaSeguro)
	//let restoSeguro = (txtTotal.value + cuentaSeguro)
	//console.log(restoSeguro)



}

const calcularTotalPantalla = () => {
	let montoParaCalculoPantalla = document.getElementById("txtTotalServicio").value
	let txtTotalCobrar = document.getElementById("txtTotalCobrar")
	let txtDescuento = document.getElementById("txtDescuentoPantalla").value
	let txtMontoDescuento = document.getElementById("txtMontoDescuentoPantalla")
	let txtSeguro = document.getElementById("txtSeguroPantalla").value
	let txtMontoSeguro = document.getElementById("txtMontoSeguroPantalla")
	let txtIva = document.getElementById("txtIvaPantalla").value
	let txtMontoIva = document.getElementById("txtMontoIvaPantalla")
	//t3 llamo q se corto
	let cuentaDesc = (montoParaCalculoPantalla * txtDescuento / 100)
	let cuentaSeg = (montoParaCalculoPantalla * txtSeguro / 100)
	let cuentaIva = (montoParaCalculoPantalla * txtIva / 100)
	
	txtMontoSeguro.value = cuentaSeg.toFixed(2)
	txtMontoDescuento.value = cuentaDesc.toFixed(2)
	txtMontoIva.value=cuentaIva.toFixed(2)
	let finalTotal = (montoParaCalculoPantalla - cuentaDesc + cuentaSeg + cuentaIva)
	txtTotalCobrar.value = finalTotal.toFixed(2)

}

const ocultarModificacion = () => {
	let modificarListaPrecioDetalle = document.getElementById("modificarListaPrecioDetalle")
	modificarListaPrecioDetalle.style.display = "none"
	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.style.display = "block";
}

const ocultarSubmit = () => {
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

function forzarDosDecimales(inputBox){
	const componente = document.getElementById(inputBox.id);
    const valor = parseFloat(componente.value);
    const roundedValue = valor.toFixed(2);
    componente.value = roundedValue;
  	
}

const borrarServiceMem = (btn) => {

	let nameBtn = btn.id;
	let pos = nameBtn.split('_');

	//var elementoAEliminar = document.getElementById('columna1_'+ pos[1]);

	// Elimina el elemento del array
	let indice = pos[1] - 1;
	memorias.splice(indice, 1);


	// Elimina el elemento del DOM

	armarListaDetallePedido(memorias);
	calcularTotales()

}


// Obtén el elemento que deseas eliminar del DOM
const calcularTotales = () => {
	document.getElementById("txtTotalServicio").value = memorias.reduce((acumulador, producto) => acumulador + producto.total, 0);
	document.getElementById("txtTotalBultos").value = memorias.reduce((acumulador, producto) => acumulador + producto.bultos, 0);

}


seFracciona.addEventListener('click', function(){
	if(seFracciona.checked){
		valorSeFracciona=true;
	}
})
	




async function altaNuevoServicio(){
	
	let NuevoServ = new Object();
	let nroServicioAux = "000252";
	
	
//	NuevoServ.idservicio =  ,
	NuevoServ.nroservicio = nroServicioAux,
	NuevoServ.idclienteremite = objOrigen.idCliente,
	NuevoServ.nombreclienteremite = objOrigen.nombre,
	NuevoServ.apellidoclienteremite= objOrigen.apellido,
	NuevoServ.domicilioclienteremite= objOrigen.calle + ' ' + objOrigen.numero + ' ' + objOrigen.piso + objOrigen.dto + ' - ' + objOrigen.localidad + ' - ' + objOrigen.provincia + ' - ' + objOrigen.pais ,
	NuevoServ.emailclienteremite= objOrigen.email,
	NuevoServ.telefonoclienteremite= objOrigen.telefono,
	NuevoServ.idubicacionclienteremite= objOrigen.ubicacion ,
	NuevoServ.idclientedestino = objDestino.idCliente ,
	NuevoServ.nombreclientedestino = objDestino.nombre ,
	NuevoServ.apellidoclientedestino = objDestino.apellido ,
	NuevoServ.domicilioclientedestino = objDestino.calle + ' ' + objDestino.numero + ' ' + objDestino.piso + objDestino.dto + ' - ' + objDestino.localidad + ' - ' + objDestino.provincia + ' - ' + objDestino.pais , 
	NuevoServ.emailclientedestino = objDestino.email, 
	NuevoServ.telefonoclientedestino = objDestino.telefono, 
	NuevoServ.idubicaciondestino = objDestino.ubicacion ,
	NuevoServ.seFracciona = valorSeFracciona ,
	NuevoServ.estadoDespacho = "P",
	NuevoServ.estadoCobro = "0" , 
	NuevoServ.nota="sss",
	NuevoServ.iduser=mnuIdUser,
	NuevoServ.idempresa=idEmpresa ,
	NuevoServ.alicDescuento = document.getElementById('txtDescuentoPantalla').value,
	NuevoServ.montoDescuento = document.getElementById('txtMontoDescuentoPantalla').value,
	NuevoServ.alicSeguro = document.getElementById('txtSeguroPantalla').value,
	NuevoServ.montoSeguro = document.getElementById('txtMontoSeguroPantalla').value,
	NuevoServ.alicIva = document.getElementById('txtIvaPantalla').value,
	NuevoServ.montoIva = document.getElementById('txtMontoIvaPantalla').value,
	NuevoServ.montoServicio = document.getElementById('txtTotalServicio').value,
	NuevoServ.cantidadBultos = document.getElementById('txtTotalBultos').value,
	NuevoServ.montoTotal = document.getElementById('txtTotalCobrar').value,
	NuevoServ.detalle = memorias; 
	
	
	
	let response = await fetch('/sirpla-transporte/sirplaTransporteServletServicio?accion=ALTASERVICIO', {
		method: 'POST',
		headers: {
			'Accept': 'application/json',
			'Content-type': 'application/json'
		},
		body: JSON.stringify(NuevoServ)
	})
	
	let dato = await response.json();
		if (dato) {
			setTimeout(function() {
				window.location.href = "/sirpla-transporte/sirplaTransporteServletServicio?accion=LISTARSERVICIOS&usuario=1"
			}, 2000)
		}
	
	
	
}






