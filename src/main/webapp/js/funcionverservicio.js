/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */
var contFila = 1
var contFilaServ=1
var memorias = [];
var montoParaCalculo = 0;
var idListaSelectPeso;
var idListaSelectValor;
var idListaSelectVolumen;
var datoIdListaVol = [];
var mnuIdUser = document.getElementById('idUser').value;
const idEmpresa = document.getElementById('mnuidEmpresa').value;
var idListaSeleccionada = "";
var objOrigen = new Object();
var objDestino = new Object();

var datoNombreListaPeso = [];
var datoFechaListaPeso = [];
var datoIdListaPeso = [];

var datoNombreListaVol = [];
var datoFechaListaVol = [];
var datoIdListaVol = [];

var datoNombreListaVal = [];
var datoFechaListaVal = [];
var datoIdListaVal = [];

//Combo Lista Precio por Peso
var txtCobrarPeso = document.getElementById("txtCobrarPeso");
var txtCobrarVol = document.getElementById("txtCobrarVol")
var txtCobrarValor = document.getElementById("txtCobrarValor")
//Helper del combo lista Precio por Peso
var descripcionListaPeso = document.getElementById("descripcionListaPeso");
var descripcionListaPrecioValor = document.getElementById("listaPrecioValor")
var descripcionListaPrecioVol = document.getElementById("listaPrecioVol")
var submitDetalleService = document.getElementById("submitDetalleService")
			
//let txtPrecioPeso = document
var valorSeFracciona=false;
let seFracciona = document.getElementById("chkSeFracciona");

var txtTotal = document.getElementById("txtTotal");
var tm = "";

var contenedornota =""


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

//FUNCION QUE ASIGNA LOS DATOS DE CLIENTE AL CAMBIAR EL ORIGIEN
//Y EL DESTINO.
function cargarDataClientes(obj,data){
	if (tipoABM != "M") {
		obj.idCliente = data['idCliente'];
		obj.nombre = data['nombre'];
		obj.telefono = data['telefono'];
		obj.email = data['email'];
		obj.tipoDoc = data['tipoDoc'];
		obj.nroDoc = data['documento'];
		obj.tipoCliente = data['tipoCliente'];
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
//	} else {
//		if(tipoBusqueda=="O"){
//			
//			document.getElementById('idmodOr').value = data['idCliente'];
//			document.getElementById('nombremodOr').value = data['nombre'];
//			
//		}else{
//			document.getelmentById('idmodDes').value = data['idCliente'];
//			document.getElementById('nombremodDes').value = data['nombre'];
//		}
//		
//
//	}
}
}
//Funcion que recibe la llamada del datatable. El paramaetro data es todo 
//el registro del datatable



//function seleccionarPrecioDeListaDesplegable(comboListaPrecio, nombreIdLista){
//	idListaSeleccionada=nombreIdLista;
//	txtTotal.value = comboListaPrecio.options[comboListaPrecio.selectedIndex].text
//	
//}


/**
 * FUNCION QUE ESCRIBE EL HELPER DE LOS DISTINTOS DESPLEGABLES
 */


/**FUNCION QUE ESCRIBE EN EL HELPER CADA VEZ QUE NO SE ENCUENTRA NADA. */
function ponerDescripcionBlanca(campo, lista){
	campo.innerText = "No hay listas de precio con estos datos ";
	const optionElementcero = document.createElement('option');
	optionElementcero.text = 0
	lista.appendChild(optionElementcero);
}



let optPrecio = document.getElementsByName('checkk');

/**
 * FUNCION QUE SE EJECUTA CADA VEZ QUE SE SELECCIONA UN PRECIO PARA TRABAJAR.
 */
function seleccionarPrecioParaCalculo(cmbMonto, idSelList, tipo ){
//	let uno = 1  //Volumen
//	let dos = 2 //peso
//	let tres = 3 //valor
	montoParaCalculo = cmbMonto.options[cmbMonto.selectedIndex].text;
	txtTotal.value = cmbMonto.options[cmbMonto.selectedIndex].text;
	idListaSeleccionada=idSelList;
	//SWITCH NO ANDA. ABAJO SI ANDA
	switch(tipo){
		case '2':
			tm = "Peso";
			break;
		case '1':
			tm = "Volumen";
			break;
		case '3':
			tm = "Valor";
			break;
		default:
	}
	
}

//fUNCION QUE SE LLAMA LA TILDAR EL SWITCH DE PRECIO SELECCIONADO
function seleccionarPrecio() {
	

	if (document.getElementById('checkPeso').checked) {
//		
		seleccionarPrecioParaCalculo(txtCobrarPeso,idListaSelectPeso,2);
					tm = "Peso";

	}
	if (document.getElementById('checkVolumen').checked) {
		
		seleccionarPrecioParaCalculo(txtCobrarVol,idListaSelectVolumen,1);
					tm = "Volumen";

	}
	if (document.getElementById('checkValor').checked) {

		
		seleccionarPrecioParaCalculo(txtCobrarValor,idListaSelectValor,3);
					tm = "Valor";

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
	let txtDescuento = document.getElementById("txtDescuento").value = 0
	let txtMontoDescuento = document.getElementById("txtMontoDescuento").value = 0
	let txtSeguro = document.getElementById("txtSeguro").value = 0
	let txtMontoSeguro = document.getElementById("txtMontoSeguro").value = 0
	let txtCobrarValor = document.getElementById("txtCobrarValor").value = ""
	let txtTotal = document.getElementById("txtTotal").value = ""
	let txtIva = document.getElementById("txtIva").value=0
	let txtMontoIva = document.getElementById("txtMontoIva").value=0
	 document.getElementById('txtCobrarMan').value=0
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
	let txtMontoIva = document.getElementById("txtMontoIva").value
	let txtIva = document.getElementById("txtIva").value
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
		"montoIva": txtMontoIva,
		"porcentajeIva": txtIva,
		"empresa": idEmpresa,
		"bultos": Number(txtCantidadBultos),
		"descripcion": txtDescripcionEnvio,
		"total": Number(txtTotal.value),
		"tmag": tm,
		"idlistapeso":idListaSelectPeso,
		"idlistavalor":idListaSelectValor,
		"idlistavol":idListaSelectVolumen,
		"preciopeso":txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text,
		"preciovol":txtCobrarVol.options[txtCobrarVol.selectedIndex].text,
		"preciovalor":txtCobrarValor.options[txtCobrarValor.selectedIndex].text	
		
	}
	memorias.push(memoria);
	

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
		//nuevoIdServicio.className += "visually-hidden"
		nuevoIdServicio.setAttribute("hidden", "true");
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
    console.log(txtTotal.value);
    let txtDescuento = document.getElementById("txtDescuento").value;
    let txtMontoDescuento = document.getElementById("txtMontoDescuento");
    let txtSeguro = document.getElementById("txtSeguro").value;
    let txtMontoSeguro = document.getElementById("txtMontoSeguro");
    let txtCantidadBultos = document.getElementById("txtCantidadBultos").value;
    let txtIva = document.getElementById("txtIva").value;
    let txtMontoIva = document.getElementById("txtMontoIva");

    // 2000 20% 1.5%
    // 2000 - 2000 - (2000/(1+(20/100))) + (2000 *(1+(1.5/100)))
    // 2000 = 2000 - (2000/1.20) + (2000*1.015)

    let cuentaDesc = (montoParaCalculo * txtDescuento / 100);
    let cuentaSeg = (montoParaCalculo * txtSeguro / 100);
    let cuentaIva = (montoParaCalculo * txtIva / 100);

    console.log(cuentaDesc);
    console.log(cuentaSeg);

    txtMontoSeguro.value = cuentaSeg;
    txtMontoDescuento.value = cuentaDesc;
    txtMontoIva.value = cuentaIva;
    txtTotal.value = (montoParaCalculo - cuentaDesc + cuentaSeg + cuentaIva) * txtCantidadBultos;
    calcularTotalPantalla()
    
};



const calcularTotalPantalla = () => {
  let montoParaCalculoPantalla = document.getElementById("txtTotalServicio").value;
  let txtTotalCobrar = document.getElementById("txtTotalCobrar");
  let txtDescuento = document.getElementById("txtDescuentoPantalla").value;
  let txtMontoDescuento = document.getElementById("txtMontoDescuentoPantalla");
  let txtSeguro = document.getElementById("txtSeguroPantalla").value;
  let txtMontoSeguro = document.getElementById("txtMontoSeguroPantalla");
  let txtIva = document.getElementById("txtIvaPantalla").value;
  let txtMontoIva = document.getElementById("txtMontoIvaPantalla");

  //t3 llamo q se corto
  let cuentaDesc = (montoParaCalculoPantalla * txtDescuento / 100);
  let cuentaSeg = (montoParaCalculoPantalla * txtSeguro / 100);
  let cuentaIva = (montoParaCalculoPantalla * txtIva / 100);

  txtMontoSeguro.value = cuentaSeg.toFixed(2);
  txtMontoDescuento.value = cuentaDesc.toFixed(2);
  txtMontoIva.value = cuentaIva.toFixed(2);

  let finalTotal = (montoParaCalculoPantalla - cuentaDesc + cuentaSeg + cuentaIva);
  txtTotalCobrar.value = finalTotal.toFixed(2);
};

// Obtener los elementos relevantes
const txtTotalServicio = document.getElementById("txtTotalServicio");
const txtDescuentoPantalla = document.getElementById("txtDescuentoPantalla");
const txtSeguroPantalla = document.getElementById("txtSeguroPantalla");
const txtIvaPantalla = document.getElementById("txtIvaPantalla");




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
  validarQueHayaDatosModal();
  calcularTotales()
  	calcularTotalPantalla()

};


function validarQueHayaDatosModal() {
  let txtCantidad = document.getElementById("txtCantidad").value;
  let txtCantidadBultos = document.getElementById("txtCantidadBultos").value;
  let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio").value;
  let txtVolumen = document.getElementById("txtVolumen").value;
  let txtAlto = document.getElementById("txtAlto").value;
  let txtAncho = document.getElementById("txtAncho").value;
  let txtLargo = document.getElementById("txtLargo").value;
  let txtVDeclarado = document.getElementById("txtVDeclarado").value;
  let txtPeso = document.getElementById("txtPeso").value;
  let txtDescuento = document.getElementById("txtDescuento").value;
  let txtMontoDescuento = document.getElementById("txtMontoDescuento").value;
  let txtSeguro = document.getElementById("txtSeguro").value;
  let txtMontoSeguro = document.getElementById("txtMontoSeguro").value;
  let txtTotal = document.getElementById("txtTotal").value;
  let txtIva = document.getElementById("txtIva").value;
  let txtMontoIva = document.getElementById("txtMontoIva").value;

  if (
    txtCantidad === "" ||
    txtCantidadBultos === "" ||
    txtDescripcionEnvio === "" ||
    txtVolumen === "" ||
    txtAlto === "" ||
    txtAncho === "" ||
    txtLargo === "" ||
    txtVDeclarado === "" ||
    txtPeso === "" ||
    txtDescuento === "" ||
    txtMontoDescuento === "" ||
    txtSeguro === "" ||
    txtMontoSeguro === "" ||
    txtTotal === "" ||
    txtIva === "" ||
    txtMontoIva === ""
  ) {
    Swal.fire({
      icon: "error",
      title: "Faltan datos",
      text: "No se va a guardar este servicio",
    });
  } else {
    accederAcamposParaGuardar();
    const modal = document.getElementById("modalServicioDetalle");
    const bootstrapModal = bootstrap.Modal.getInstance(modal);
    bootstrapModal.hide();
  }
}



function alCargar() {
  let listaDetServ = document.getElementById('listaServDet').value;
  console.log(tipoABM);

    let listaDetServReemplazada = listaDetServ.replace(/'/g, "\"");

    // Parsear el JSON reemplazado en un array de objetos JavaScript
    let datosDesdeServidor = JSON.parse(listaDetServReemplazada);

    // Modificar las claves "cantbultos" a "bultos" en los objetos obtenidos desde el servidor
    datosDesdeServidor = datosDesdeServidor.map(obj => {
      if ("cantbultos" in obj) {
        obj["bultos"] = obj["cantbultos"];
        delete obj["cantbultos"];
      }
      if ("descripcionenvio" in obj) {
        obj["descripcion"] = obj["descripcionenvio"];
        delete obj["descripcionenvio"];
      }
       if ("referencia" in obj) {
        obj["tmag"] = obj["referencia"];
        delete obj["referencia"];
      }
      if ("precioEnvio" in obj) {
        obj["total"] = obj["precioEnvio"];
        delete obj["precioEnvio"];
      }
      return obj;
    });

    if (typeof memorias === 'undefined') {
      // Si `memorias` no tiene datos, asigna el array parseado directamente
      memorias = datosDesdeServidor;
    } else {
      // Si `memorias` ya tiene datos, agrega los nuevos datos al final del array
      memorias.push(...datosDesdeServidor);
      armarListaDetallePedido(memorias)
    }
  }


const notanueva = () =>{
if (tipoABM === "M") {
 if(alf.length>1){
const notaElement  = document.getElementById("notaAlevantar")
notaElement.value=alf	
}
 else{
 const notaAlevantar  = document.getElementById("notaAlevantar").value
	console.log(notaAlevantar)
	
 const nota = document.getElementById("nota")
 nota.value=notaAlevantar
 }
}
}
var alf = ""
const guardarnotaModificacion = () =>{
	 if (tipoABM === "M") {
	var a =document.getElementById("nota").value
console.log(a)

alf=a
console.log(alf)
}}

 let listaCabServ = document.getElementById('listaCabeceraSer').value;
 
 let listaDetServReemplazadaa = listaCabServ.replace(/'/g, "\"");

    // Parsear el JSON reemplazado en un array de objetos JavaScript
  let datosDesdeServidorr = JSON.parse(listaDetServReemplazadaa);
  console.log(datosDesdeServidorr)  
    