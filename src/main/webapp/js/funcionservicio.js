/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */
  let tipoABM = document.getElementById('tipoAbm').value;
var contFila = 1
var contFilaDet = 1
var contFilaServ=1
var memorias = [];
var bultos = []
var montoParaCalculo = 0;
var montoParaCalculoCheck = 0
var idListaSelectPeso;
var idListaSelectPesoCheck;

var idListaSelectValor;
var idListaSelectValorCheck
var idListaSelectVolumen;
var idListaSelectVolumenCheck
var idListaSelectFormula
var datoIdListaVol = [];
var mnuIdUser = document.getElementById('idUser').value;
const idEmpresa = document.getElementById('mnuidEmpresa').value;
var idListaSeleccionada = "";
var objOrigen = new Object();
var objDestino = new Object();

var auxPosArray ; //Variable que se utiliza para indicar la posicion del array de detalle a editar

var datoNombreListaPeso = [];
var datoFechaListaPeso = [];
var datoIdListaPeso = [];

var datoNombreListaPesoCheck = [];
var datoFechaListaPesoCheck = [];
var datoIdListaPesoCheck = [];

var datoNombreListaVol = [];
var datoFechaListaVol = [];
var datoIdListaVol = [];

var datoNombreListaVolCheck = [];
var datoFechaListaVolCheck = [];
var datoIdListaVolCheck = [];

var datoNombreListaVal = [];
var datoFechaListaVal = [];
var datoIdListaVal = [];

var datoNombreListaValCheck = [];
var datoFechaListaValCheck = [];
var datoIdListaValCheck = [];

var datoNombreListaFormula = []
var datoFechaListaFormula = []
var datoIdListaFormula = []
 
//Combo Lista Precio por Peso
var txtCobrarPeso = document.getElementById("txtCobrarPeso");
var txtCobrarVol = document.getElementById("txtCobrarVol")
var txtCobrarValor = document.getElementById("txtCobrarValor")


var txtCobrarPesoCheck = document.getElementById("txtCobrarPesoCheck");
var txtCobrarVolCheck = document.getElementById("txtCobrarVolCheck")
var txtCobrarValorCheck = document.getElementById("txtCobrarValorCheck")


var txtCobrarFormula = document.getElementById("txtCobrarFormula")
//Helper del combo lista Precio por Peso
var descripcionListaPeso = document.getElementById("descripcionListaPeso");
var descripcionListaPrecioValor = document.getElementById("listaPrecioValor")
var descripcionListaPrecioVol = document.getElementById("listaPrecioVol")

var descripcionListaPesoCheck = document.getElementById("descripcionListaPesoCheck");
var descripcionListaPrecioValorCheck = document.getElementById("listaPrecioValorCheck")
var descripcionListaPrecioVolCheck = document.getElementById("listaPrecioVolCheck")


var valorSeFracciona=false;
let seFracciona = document.getElementById("chkSeFracciona");
valorSeFracciona = (seFracciona.checked? true:false) ;

var valorEsMudanza=false;
let esMudanza = document.getElementById("chkEsMudanza");
valorEsMudanza = (esMudanza.checked? true:false);

var valorOrigenIgualDestino = false;
let chkOrigenIgualDestino = document.getElementById("chkMismoRemOrig");
valorOrigenIgualDestino = (chkOrigenIgualDestino.checked? true:false);

var valorValidarVolumen = true;
let chkValidarVolumen = document.getElementById("chkValidoVolumen");
chkValidarVolumen.checked = true;
//valorValidarVolumen = (chkValidarVolumen.checked? true:false);
manejarCambioCheckBoxVolumen();

var txtTotal = document.getElementById("txtTotal");
var tm = "";

var submitDetalleServiceCheck = document.getElementById("submitDetalleServiceCheck")

var contenedornota =""

let tipoAbmModalDetalleServ = document.getElementById('tipoAbmModalDetalleServ');

function generateShortId(length = 8) {
    return Math.random().toString(36).substr(2, length);
}

/**
 *
 *  Nueva busqueda de Origen
 *
 */
const btnBuscar = document.getElementById('btnBuscar');
const btnNuevo = document.getElementById('btnNuevo');
const formNuevoCliente = document.getElementById('formNuevoCliente');
const tablaBusqueda = document.getElementById('tablaBusqueda');
const clienteForm = document.getElementById('clienteForm');
let tipobusqueda = document.getElementById('tipoBusqueda');

function BuscarClienteServicio(btn) {
	switch (btn.id) {
		case "clientedestino":
			tipobusqueda.value = 'D';
			break;
		case "clienteorigen":
			tipobusqueda.value = 'O';
			break;

	}

	if (tipobusqueda.value == 'D') {
		btnBuscar.style.display = 'none';
		btnNuevo.style.display = 'none';
		formNuevoCliente.style.display = 'none';

	} else {
		btnBuscar.style.display = 'block';
		btnNuevo.style.display = 'block';
		formNuevoCliente.style.display = 'block';

	}


}



// Manejador para cambiar entre formulario y búsqueda
btnBuscar.addEventListener('click', function() {
	formNuevoCliente.style.display = 'none';
	tablaBusqueda.style.display = 'block';
	btnBuscar.classList.add('active');
	btnNuevo.classList.remove('active');
});

btnNuevo.addEventListener('click', function() {
	formNuevoCliente.style.display = 'block';
	tablaBusqueda.style.display = 'none';
	btnNuevo.classList.add('active');
	btnBuscar.classList.remove('active');
});

// Manejador del formulario
clienteForm.addEventListener('submit', function(e) {
	e.preventDefault();



	const clienteData = {
		idCliente: "",
		nombre:  document.getElementById('nombre').value,
		telefono: document.getElementById('telefono').value,
		email: "",
		tipoDoc: "",
		nroDoc: "",
		tipoCliente: "",
		apellido: document.getElementById('apellido').value,
		calle : "",
		numero : "",
		piso : "",
		dto : "",
		codPost : "",
		localidad : "",
		provincia : "",
		pais : "",
		ubicacion : "",
		usuario : "",
		barrio : "",
		codUbicacion : ""



	};

	// Aquí puedes agregar la lógica para enviar los datos a la pantalla principal
	cargarClienteEnPantallaPrincipal(clienteData);

	// Cerrar el modal
	const modal = bootstrap.Modal.getInstance(document.getElementById('modalSelectCliente'));
	modal.hide();
});

function cargarClienteEnPantallaPrincipal(clienteData) {
	seleccionCliente(clienteData);
}


//FUNCION QUE ASIGNA LOS DATOS DE CLIENTE AL CAMBIAR EL ORIGIEN
//Y EL DESTINO.
function cargarDataClientes(obj,data){
	obj.idCliente = data['idCliente'];
	obj.nombre = data['nombre'];
	obj.telefono = data['telefono'];
	obj.email = data['email'];
	obj.tipoDoc = data['tipoDoc'];
	obj.nroDoc = data['nroDoc'];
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
	obj.barrio = data['barrio'];
	obj.codUbicacion = data["codUbicacion"]


}
//Funcion que recibe la llamada del datatable. El paramaetro data es todo
//el registro del datatable
function seleccionCliente(data) {

	let tipoBusqueda = document.getElementById('tipoBusqueda').value;


	switch (tipoBusqueda) {
		case "D":
			let destino = document.getElementById('nsDestino');
			cargarDataClientes(objDestino,data);

			destino.innerText = objDestino.nombre + ' ' + data['domicilio'] + ' - ' + objDestino.localidad + ' - '
				+ objDestino.provincia + ' ' + "Telefono: " + objDestino.telefono + ' ' + objDestino.tipoDoc + ' ' + objDestino.nroDoc;

			updateSelectDestino(objDestino.codUbicacion);
			break;
		case "O":
			let origen = document.getElementById('nsOrigen');
			cargarDataClientes(objOrigen, data);

			if(objOrigen.idCliente !== "" ){
				origen.innerText = objOrigen.nombre + ' ' + data['domicilio'] + ' - ' + objOrigen.localidad + ' - '
					+ objOrigen.provincia + ' ' + "Telefono: " + objOrigen.telefono + ' ' + objOrigen.tipoDoc + ' ' + objOrigen.nroDoc;

			} else {
				origen.innerText = objOrigen.nombre + ' ' + objOrigen.apellido + ' - Telofono: ' + objOrigen.telefono ;
			}


			break;

	}


}



/**
 *
 * NO PONER NADA POR ENCIMA
 *
 */


async function fetchUbicaciones() {
            let strCadena = '/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + mnuIdUser;

            try {
                let respuesta = await fetch(strCadena);
                return await respuesta.json();
            } catch (error) {
                console.error('Error al cargar las opciones de ubicación:', error);
                return [];
            }
        }

        function updateSelect(selectId, ubicaciones, selectedId) {
            let selectElement = document.getElementById(selectId);

            // Vacía el select
            selectElement.innerHTML = '';

            // Agrega una opción vacía al principio del select
            let emptyOption = document.createElement('option');
            emptyOption.value = "sin ubicacion";
            emptyOption.textContent = 'sin ubicacion';
            selectElement.appendChild(emptyOption);

            // Agrega las ubicaciones como opciones
            ubicaciones.forEach(item => {
                let option = document.createElement('option');
                option.value = item.idUbicacion;
                option.textContent = `${item.codUbicacion} - ${item.nombreUbicacion}`;
                selectElement.appendChild(option);

                // Verifica si el valor del cliente coincide con el valor actual de la opción
                if (item.idUbicacion === selectedId) {
                    selectElement.value = item.idUbicacion;
                }
            });
             
            selectElement.addEventListener('change', function() {
        		let selectedOption = selectElement.options[selectElement.selectedIndex];
        		if (selectId === 'selectUbicacionClienteOrigen') {
            		document.getElementById('codUbicacionOr').textContent = selectedOption.textContent.split(' - ')[0] + "-";
        		} else if (selectId === 'selectUbicacionClienteDestino') {
            		document.getElementById('codUbicacionDest').textContent = selectedOption.textContent.split(' - ')[0] ;
        	}
    		});
            
        }

		/**
		 * Actualiza el elemento Seleccionar para la ubicación de origen del cliente y establece el código asociado en el documento.
		 *
		 * @param {número | String} Idubicacion: el identificador de la ubicación que se seleccionará en el menú desplegable.
		 * @return {Promise <Void>} Una promesa que se resuelve cuando se ha actualizado el elemento seleccionado y el texto del documento.
		 */
		async function updateSelectOrigen(idUbicacion) {
            let ubicaciones = await fetchUbicaciones();
            updateSelect('selectUbicacionClienteOrigen', ubicaciones, idUbicacion);
             let ubicacionSeleccionada = ubicaciones.find(item => item.idUbicacion === idUbicacion);
		    if (ubicacionSeleccionada) {
		        document.getElementById('codUbicacionOr').textContent = ubicacionSeleccionada.codUbicacion + "-";
		    }
        }

        /**
		 * Actualiza el desplegable de selección de destino y elementos de visualización asociados
		 * Basado en una identificación de ubicación dada.
		 *
		 * @param {número | string} Idubicacion: la ID de la ubicación que se seleccionará.
		 * @return {Promise <Void>} Una promesa que se resuelve cuando se completa la actualización.
		 */
		async function updateSelectDestino(idUbicacion) {
            let ubicaciones = await fetchUbicaciones();
            updateSelect('selectUbicacionClienteDestino', ubicaciones, idUbicacion);
            let ubicacionSeleccionada = ubicaciones.find(item => item.idUbicacion === idUbicacion);
		    if (ubicacionSeleccionada) {
		        document.getElementById('codUbicacionDest').textContent = ubicacionSeleccionada.codUbicacion 
		    }
        }

let idUbicacionUsuario = document.getElementById('idUbicacionUsuario').value;
        
updateSelectOrigen(idUbicacionUsuario);
updateSelectDestino();

async function llamadaLPFormula() {
    const checckbox = document.getElementById('txtDesdeFormula');
    const txtDesdeFormulaCheck = document.getElementById('txtDesdeFormulaCheck');
    const txtFormulasTraidasFetch = document.getElementById('txtFormulasTraidasFetch');
    const txtFormulasTraidasFetchCheck = document.getElementById('txtFormulasTraidasFetchCheck');

    if (checckbox.checked || txtDesdeFormulaCheck.checked) {
        let strCadena = '/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTASPRECIOSFORMULA&usuario=' + mnuIdUser;
        let respuesta = await fetch(strCadena);
        let rtaLista = await respuesta.json();

        console.log(rtaLista);

        let selectElement;

        if (txtDesdeFormulaCheck.checked) {
            selectElement = txtFormulasTraidasFetchCheck;
        } else {
            selectElement = txtFormulasTraidasFetch;
        }

        selectElement.innerHTML = '';

        // Procesar la respuesta JSON y agregar nuevas opciones al select
        rtaLista.forEach((item) => {
            const optionElement = document.createElement('option');
            optionElement.textContent = item.nombreLista;
            optionElement.value = item.idListaPrecio;
            selectElement.appendChild(optionElement);

            datoNombreListaFormula.push(item.nombreLista);
            datoFechaListaFormula.push(item.fechaCreacion);
            datoIdListaFormula.push(item.idListaPrecio);

            console.log(datoIdListaFormula);
        });

        if (rtaLista.length === 0) {
            const optionElementNull = document.createElement('option');
            optionElementNull.textContent = 'No hay resultados';
            optionElementNull.value = '';
            idListaSelectFormula = "";
            selectElement.appendChild(optionElementNull);
        } else {
            idListaSelectFormula = datoIdListaFormula[selectElement.selectedIndex];
            console.log(idListaSelectFormula);
        }
    }
}

let txtFormulasTraidasFetch = document.getElementById("txtFormulasTraidasFetch");
let txtFormulasTraidasFetchCheck = document.getElementById("txtFormulasTraidasFetchCheck");

txtFormulasTraidasFetch.addEventListener('change', (e) => {
    idListaSelectFormula = datoIdListaFormula[txtFormulasTraidasFetch.selectedIndex];
    idListaSeleccionada = idListaSelectFormula;

    //if (document.getElementById('checkPeso').checked) {
    //  seleccionarPrecioParaCalculo(txtCobrarPeso, idListaSelectPeso, 2);
    //}
});

txtFormulasTraidasFetchCheck.addEventListener('change', (e) => {
    idListaSelectFormula = datoIdListaFormula[txtFormulasTraidasFetchCheck.selectedIndex];
    idListaSeleccionada = idListaSelectFormula;

    //if (document.getElementById('checkPeso').checked) {
    //  seleccionarPrecioParaCalculo(txtCobrarPeso, idListaSelectPeso, 2);
    //}
});








//function seleccionarPrecioDeListaDesplegable(comboListaPrecio, nombreIdLista){
//	idListaSeleccionada=nombreIdLista;
//	txtTotal.value = comboListaPrecio.options[comboListaPrecio.selectedIndex].text
//	
//}


/**
 * FUNCION QUE ESCRIBE EL HELPER DE LOS DISTINTOS DESPLEGABLES
 */
function escribirHelperListaPrecios(nombreHelper, nombreLista, vectorNombreLista, vectorFechaLista){
	if(vectorNombreLista.length == 0){
		ponerDescripcionBlanca(nombreHelper, nombreLista);
	} else{
		nombreHelper.innerText="Lista: " 
		+ vectorNombreLista[nombreLista.selectedIndex] + " -  Fecha: " 
		+ vectorFechaLista[nombreLista.selectedIndex];	
	}
}


/**
 * FUNCION QUE ESCRIBE EL HELPER SOLAMENTE CON EL IDLISTAPRECIODET
 */
async function escribirHelperListaPreciosById(nombreHelper, idListaPrecioDet){
	if(idListaPrecioDet==''){
		nombreHelper.innerText = "Sin Datos Disponibles"
	} else {
		let strCadena = '/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=SELECTDETAIL&idDetail=' + idListaPrecioDet 
		let respuesta = await fetch(strCadena);
		let rtaLista =  await respuesta.json(); 
		
		nombreHelper.innerText = "Lista: "
		+ rtaLista.nombreLista + " - Fecha: "
		+ rtaLista.fechaCreacion;
	}
}


/**
 * FUNCION QUE TRAE LOS PRECIOS POR PESO ACTIVOS
 */
async function SeleccionarListaPrecioPeso(idEmpresa, txtPeso, esFragil){
	const optionElementNull = document.createElement('option');
	let respuesta = await fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=' + idEmpresa + '&val=' + txtPeso + '&mgn=2&frg=' + esFragil);

	let data = await respuesta.json();
	let i = 0;
	txtCobrarPeso.length = 0;
	data.forEach(item => {
		
		const optionElement = document.createElement('option');
		optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
		optionElement.value = i++;

		datoNombreListaPeso.push(item.nombreLista);
		datoFechaListaPeso.push(item.fechaCreacion);
		datoIdListaPeso.push(item.idLista);
				
		txtCobrarPeso.appendChild(optionElement);
	})
	
	
	if(i==0){
		optionElementNull.textContent=0;
		optionElementNull.value=i++;
		txtCobrarPeso.appendChild(optionElementNull);
		
		idListaSelectPeso = '';
		escribirHelperListaPrecios(descripcionListaPeso,txtCobrarPeso,datoNombreListaPeso,datoFechaListaPeso);
		
	} else {
		
		idListaSelectPeso = datoIdListaPeso[txtCobrarPeso.selectedIndex]
		escribirHelperListaPrecios(descripcionListaPeso,txtCobrarPeso,datoNombreListaPeso,datoFechaListaPeso);
		
	}

}



/**
 * CADE VEZ QUE EL COMBO DE PRECIO POR PESO CAMBIA
 */
txtCobrarPeso.addEventListener('change', (e)=>{
	
	idListaSelectPeso = datoIdListaPeso[txtCobrarPeso.selectedIndex]
	escribirHelperListaPrecios(descripcionListaPeso,txtCobrarPeso,datoNombreListaPeso,datoFechaListaPeso);
	
	if (document.getElementById('checkPeso').checked) {
						
		seleccionarPrecioParaCalculo(txtCobrarPeso,idListaSelectPeso,2);
	}	
	
})


async function SeleccionarListaPrecioPesoCheck(idEmpresa, txtPeso, esFragil){
	const optionElementNull = document.createElement('option');
	let respuesta = await fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=' + idEmpresa + '&val=' + txtPeso + '&mgn=2&frg=' + esFragil);

	let data = await respuesta.json();
	let i = 0;
	txtCobrarPesoCheck.length = 0;
	data.forEach(item => {
		
		const optionElement = document.createElement('option');
		optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
		optionElement.value = i++;

		datoNombreListaPesoCheck.push(item.nombreLista);
		datoFechaListaPesoCheck.push(item.fechaCreacion);
		datoIdListaPesoCheck.push(item.idLista);
				
		txtCobrarPesoCheck.appendChild(optionElement);
	})
	
	
	if(i==0){
		optionElementNull.textContent=0;
		optionElementNull.value=i++;
		txtCobrarPesoCheck.appendChild(optionElementNull);
		
		idListaSelectPesoCheck = '';
		escribirHelperListaPrecios(descripcionListaPesoCheck,txtCobrarPesoCheck,datoNombreListaPesoCheck,datoFechaListaPesoCheck);
		
	} else {
		
		idListaSelectPesoCheck = datoIdListaPesoCheck[txtCobrarPesoCheck.selectedIndex]
		escribirHelperListaPrecios(descripcionListaPesoCheck,txtCobrarPesoCheck,datoNombreListaPesoCheck,datoFechaListaPesoCheck);
		
	}

}



/**
 * CADE VEZ QUE EL COMBO DE PRECIO POR PESO CAMBIA
 */
txtCobrarPesoCheck.addEventListener('change', (e)=>{
	
	idListaSelectPesoCheck = datoIdListaPesoCheck[txtCobrarPesoCheck.selectedIndex]
	escribirHelperListaPrecios(descripcionListaPesoCheck,txtCobrarPesoCheck,datoNombreListaPesoCheck,datoFechaListaPesoCheck);
	
	if (document.getElementById('checkPesoCheck').checked) {
						
		seleccionarPrecioParaCalculoCheck(txtCobrarPesoCheck,idListaSelectPesoCheck,2);
	}	
	
})


/**
 * FUNCION QUE ARMA EL COMBO DE PRECIO DISPONIBLE POR VOLUMEN
 */
async function SaleccionarListaPrecioVolumen(idEmpresa, txtVolumen, esFragill){
	let i = 0;
	
	const optionElementNull = document.createElement('option');
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtVolumen + "&mgn=1&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {
			txtCobrarVol.length = 0;
			data.forEach(item2 => {
				const optionElement = document.createElement('option');
				
				optionElement.textContent = item2.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaVol.push(item2.nombreLista);
				datoFechaListaVol.push(item2.fechaCreacion);
				datoIdListaVol.push(item2.idLista)
				
				txtCobrarVol.appendChild(optionElement);

			}
		)
		
		if(i==0){
			optionElementNull.textContent=0;
			optionElementNull.value=i++;
			txtCobrarVol.appendChild(optionElementNull);
			
			idListaSelectVolumen = '';
			escribirHelperListaPrecios(descripcionListaPrecioVol,txtCobrarVol,datoNombreListaVol,datoFechaListaVol);
			
		} else {
			
			idListaSelectVolumen=datoIdListaVol[txtCobrarVol.selectedIndex]
			escribirHelperListaPrecios(descripcionListaPrecioVol,txtCobrarVol,datoNombreListaVol,datoFechaListaVol);
			
		}
	
		
})
}



async function SaleccionarListaPrecioVolumenCheck(idEmpresa, txtVolumen, esFragill){
	let i = 0;
	
	const optionElementNull = document.createElement('option');
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtVolumen + "&mgn=1&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {
			txtCobrarVolCheck.length = 0;
			data.forEach(item2 => {
				const optionElement = document.createElement('option');
				
				optionElement.textContent = item2.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaVolCheck.push(item2.nombreLista);
				datoFechaListaVolCheck.push(item2.fechaCreacion);
				datoIdListaVolCheck.push(item2.idLista)
				
				txtCobrarVolCheck.appendChild(optionElement);

			}
		)
		
		if(i==0){
			optionElementNull.textContent=0;
			optionElementNull.value=i++;
			txtCobrarVolCheck.appendChild(optionElementNull);
			
			idListaSelectVolumenCheck = '';
			escribirHelperListaPrecios(descripcionListaPrecioVolCheck,txtCobrarVolCheck,datoNombreListaVolCheck,datoFechaListaVolCheck);
			
		} else {
			
			idListaSelectVolumenCheck=datoIdListaVolCheck[txtCobrarVolCheck.selectedIndex]
			escribirHelperListaPrecios(descripcionListaPrecioVolCheck,txtCobrarVolCheck,datoNombreListaVolCheck,datoFechaListaVolCheck);
			
		}
	
		
})
}

/**
 * CADA VEZ QUE CAMBIA EL COMBO DEL PRECIO POR VOLUMEN
 */
txtCobrarVol.addEventListener('change', (e)=>{

	idListaSelectVolumen=datoIdListaVol[txtCobrarVol.selectedIndex]
	escribirHelperListaPrecios(descripcionListaPrecioVol,txtCobrarVol,datoNombreListaVol,datoFechaListaVol);

	if (document.getElementById('checkVolumen').checked) {

		seleccionarPrecioParaCalculo(txtCobrarVol,idListaSelectVolumen,1);

	}

})

txtCobrarVolCheck.addEventListener('change', (e)=>{

	idListaSelectVolumenCheck=datoIdListaVolCheck[txtCobrarVolCheck.selectedIndex]
	escribirHelperListaPrecios(descripcionListaPrecioVol,txtCobrarVolCheck,datoNombreListaVolCheck,datoFechaListaVolCheck);

	if (document.getElementById('checkVolumenCheck').checked) {

		seleccionarPrecioParaCalculo(txtCobrarVolCheck,idListaSelectVolumenCheck,1);

	}

})

//PRECIO MANUAL

document.getElementById('checkManual').addEventListener('click', () => {
    seleccionarPrecioManual();
});
function seleccionarPrecioManual() {
    if (document.getElementById('checkManual').checked) {
        const txtCobrarMan = document.getElementById('txtCobrarMan');
        montoParaCalculo = parseFloat(txtCobrarMan.value) || 0;
        tm = "Manual";
        
        txtTotal.value = montoParaCalculo.toFixed(2); // Actualizar el valor con dos decimales
        calcTot()
    }
}

document.getElementById('txtCobrarMan').addEventListener('blur', ()=> {
	if(document.getElementById('checkManual').checked){
		 const txtCobrarMan = document.getElementById('txtCobrarMan');
        montoParaCalculo = parseFloat(txtCobrarMan.value) || 0;
        tm = "Manual";
        
        txtTotal.value = montoParaCalculo.toFixed(2); // Actualizar el valor con dos decimales
        calcTot()
	}
})

document.getElementById('checkManualCheck').addEventListener('click', () => {
    seleccionarPrecioManualCheck();
});
function seleccionarPrecioManualCheck() {
    if (document.getElementById('checkManualCheck').checked) {
        const txtCobrarMan = document.getElementById('txtCobrarManCheck');
        montoParaCalculoCheck = parseFloat(txtCobrarMan.value) || 0;
        tm = "Manual";
        
        txtTotalCheck.value = montoParaCalculoCheck.toFixed(2); // Actualizar el valor con dos decimales
        calcTot()
    }
}

document.getElementById('txtCobrarManCheck').addEventListener('blur', ()=> {
	if(document.getElementById('checkManualCheck').checked){
		 const txtCobrarMan = document.getElementById('txtCobrarManCheck');
        montoParaCalculoCheck = parseFloat(txtCobrarMan.value) || 0;
        tm = "Manual";
        
        txtTotalCheck.value = montoParaCalculoCheck.toFixed(2); // Actualizar el valor con dos decimales
        calcTot()
	}
})




document.getElementById('checkFormula').addEventListener('click', () => {
    seleccionarPrecioFormula();
});
function seleccionarPrecioFormula() {
    if (document.getElementById('checkFormula').checked) {
        const txtCobrarFormula = document.getElementById('txtCobrarFormula');
        montoParaCalculo = parseFloat(txtCobrarFormula.value) || 0;
        tm = "Formula";
        
        txtTotal.value = montoParaCalculo.toFixed(2); // Actualizar el valor con dos decimales
        calcTotCheck()
    }
}

document.getElementById('txtCobrarMan').addEventListener('blur', ()=> {
	if(document.getElementById('checkManual').checked){
		 const txtCobrarMan = document.getElementById('txtCobrarMan');
        montoParaCalculo = parseFloat(txtCobrarMan.value) || 0;
        tm = "Manual";
        
        txtTotal.value = montoParaCalculo.toFixed(2); // Actualizar el valor con dos decimales
        calcTotCheck()
	}
})


document.getElementById('checkFormulaCheck').addEventListener('click', () => {
    seleccionarPrecioFormulaCheck();
});
function seleccionarPrecioFormulaCheck() {
    if (document.getElementById('checkFormulaCheck').checked) {
        const txtCobrarFormula = document.getElementById('txtCobrarFormulaCheck');
        montoParaCalculoCheck = parseFloat(txtCobrarFormula.value) || 0;
        tm = "Formula";
        
        txtTotalCheck.value = montoParaCalculoCheck.toFixed(2); // Actualizar el valor con dos decimales
        calcTotCheck()
    }
}

document.getElementById('txtCobrarManCheck').addEventListener('blur', ()=> {
	if(document.getElementById('checkManualCheck').checked){
		 const txtCobrarMan = document.getElementById('txtCobrarManCheck');
        montoParaCalculoCheck = parseFloat(txtCobrarMan.value) || 0;
        tm = "Manual";
        
        txtTotalCheck.value = montoParaCalculo.toFixed(2); // Actualizar el valor con dos decimales
        calcTotCheck()
	}
})



/**
 * FUNCION QUE ARMA EL COMBO DE PRECIO POR VALOR
 */

async function SeleccionarListaPrecioValor(idEmpresa,txtVDeclarado,esFragill){
	
	let i = 0;
	const optionElementNull = document.createElement('option');
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtVDeclarado + "&mgn=3&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {
			txtCobrarValor.length = 0;
			data.forEach(item => {
				const optionElement = document.createElement('option');
				optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaVal.push(item.nombreLista);
				datoFechaListaVal.push(item.fechaCreacion);
				datoIdListaVal.push(item.idLista)
				
				txtCobrarValor.appendChild(optionElement);

			})
			
			if(i==0){
				optionElementNull.textContent=0;
				optionElementNull.value=i++;
				txtCobrarValor.appendChild(optionElementNull);
	
				idListaSelectValor = '';			
				escribirHelperListaPrecios(descripcionListaPrecioValor,txtCobrarValor,datoNombreListaVal,datoFechaListaVal);
	
			} else {
				
				idListaSelectValor=datoIdListaVal[txtCobrarValor.selectedIndex];
				escribirHelperListaPrecios(descripcionListaPrecioValor,txtCobrarValor,datoNombreListaVal,datoFechaListaVal);
				
			}
			
			
	})

}


async function SeleccionarListaPrecioValorCheck(idEmpresa,txtVDeclarado,esFragill){
	
	let i = 0;
	const optionElementNull = document.createElement('option');
	await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=PRECIOACTIVO&iEm=" + idEmpresa + "&val=" + txtVDeclarado + "&mgn=3&frg=" + esFragill)
		.then(response => response.json())
		.then(data => {
			txtCobrarValorCheck.length = 0;
			data.forEach(item => {
				const optionElement = document.createElement('option');
				optionElement.textContent = item.precioTotal; // Establece el valor del option como el id
				optionElement.value = i++;

				datoNombreListaValCheck.push(item.nombreLista);
				datoFechaListaValCheck.push(item.fechaCreacion);
				datoIdListaValCheck.push(item.idLista)
				
				txtCobrarValorCheck.appendChild(optionElement);

			})
			
			if(i==0){
				optionElementNull.textContent=0;
				optionElementNull.value=i++;
				txtCobrarValorCheck.appendChild(optionElementNull);
	
				idListaSelectValorCheck = '';			
				escribirHelperListaPrecios(descripcionListaPrecioValorCheck,txtCobrarValorCheck,datoNombreListaValCheck,datoFechaListaValCheck);
	
			} else {
				
				idListaSelectValorCheck=datoIdListaValCheck[txtCobrarValorCheck.selectedIndex];
				escribirHelperListaPrecios(descripcionListaPrecioValorCheck,txtCobrarValorCheck,datoNombreListaValCheck,datoFechaListaValCheck);
				
			}
			
			
	})

}



/**
 * CADA VEZ QUE CAMBIA EL COMBO DE PRECIO DISPONIBLE POR VALOR
 */
txtCobrarValorCheck.addEventListener('change', (e)=>{
	idListaSelectValorCheck=datoIdListaValCheck[txtCobrarValorCheck.selectedIndex];
	escribirHelperListaPrecios(descripcionListaPrecioValorCheck,txtCobrarValorCheck,datoNombreListaValCheck,datoFechaListaValCheck);
	
	if (document.getElementById('checkVolumenCheck').checked) {
						 - 
		seleccionarPrecioParaCalculo(txtCobrarValor,idListaSelectValorCheck, 3)
	}
})


/**FUNCION QUE SE UTILIZA PARA CARGAR TODOS LOS PRECIOS EN EL DETALLE DEL SERVICIO
 * SE LLAMA DESDE EL BOTON MOSTRAR PRECIO
 * */
const calcPrecio = async () => {
	let usaFormula = document.getElementById("txtDesdeFormula");
	let txtVolumen = document.getElementById("txtVolumen").value;
	let txtAlto = document.getElementById("txtAlto").value;
	let txtAncho = document.getElementById("txtAncho").value;
	let txtLargo = document.getElementById("txtLargo").value;
	let txtVDeclarado = document.getElementById("txtVDeclarado").value;
	let txtPeso = document.getElementById("txtPeso").value;
	let txtCobrarFormula = document.getElementById("txtCobrarFormula");
	let codUbicDest = document.getElementById("codUbicacionDest").textContent; 
	let codUbicOr =  document.getElementById("codUbicacionOr").textContent;
	
	if (chkValidarVolumen.checked ){
		txtVolumen = txtAlto * txtAncho * txtLargo
	}

	
	if(usaFormula.checked){ 
		//FORMULAPRECIO - 
 		let idFormula = document.getElementById("txtFormulasTraidasFetch").value;
 		
		let jsonDato = {};
	
  		jsonDato.idListaPrecio=idFormula,
  		jsonDato.peso= txtPeso,
  		jsonDato.volumen= txtVolumen,
  		jsonDato.valor= txtVDeclarado,
  		jsonDato.codigoRecorrido = codUbicOr + codUbicDest 
  		
  		if (!jsonDato.codigoRecorrido) {
            jsonDato.codigoRecorrido = document.getElementById("codigoRecorrido").textContent; // Asignar valor desde otro elemento HTML
        }
		
		let cadena = "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=FORMULAPRECIO&usuario=" + mnuIdUser
		
		fetch(cadena, {
    		method: 'POST',
		    headers: {
		        'Accept': 'application/json',
		        'Content-Type': 'application/json'
		    },
    		body: JSON.stringify(jsonDato)
		})
		.then((response) => response.json())
		.then((dato) => {
			// Redondear el valor a dos decimales
			const valorRedondeado = parseFloat(dato).toFixed(2);
			txtCobrarFormula.value = valorRedondeado;

		})
		.catch(() => {
		    // Muestra un SweetAlert en caso de error
		    Swal.fire({
		        icon: 'error',
		        title: 'Datos incorrectos',
		        text: 'Con estos codigos de ubicacion no se puede hacer la formula',
		    });
		});

	}
		let esFragill = document.getElementById("txtEsFragil").checked ? 1 : 0;
		//es fragil es checkbox, osea que habria q hacer un .checked o algo asi?
		//Para peso
		
	
		//Para Volumen
	
	
		//Para Valor Declarado
	
		txtCobrarValor.value = txtVDeclarado
		txtCobrarPeso.value = txtPeso
		txtCobrarVol.value = txtAlto * txtAncho * txtLargo
		
	
	//	let uno = 1  //Volumen
	//	let dos = 2 //peso
	//	let tres = 3 //valor
	
		
		SeleccionarListaPrecioPeso(idEmpresa,txtPeso, esFragill)
	
		//Volumen
		SaleccionarListaPrecioVolumen(idEmpresa,txtVolumen, esFragill)
	    //Valor
	    
	    SeleccionarListaPrecioValor(idEmpresa,txtVDeclarado,esFragill)

	
	
	
}


const calcPrecioCheck = async () => {
	let usaFormula = document.getElementById("txtDesdeFormulaCheck");
		let txtVolumen = document.getElementById("txtVolumenCheck").value
		let txtVDeclarado = document.getElementById("txtVDeclaradoCheck").value;
		let txtPeso = document.getElementById("txtPesoCheck").value;
		let txtCobrarFormula = document.getElementById("txtCobrarFormulaCheck");
		let codUbicDest = document.getElementById("codUbicacionDest").textContent; 
		let codUbicOr =  document.getElementById("codUbicacionOr").textContent;
		
		//txtVolumen.value = txtAlto * txtAncho * txtLargo
	if(usaFormula.checked){ 
		//FORMULAPRECIO - 
 		let idFormula = document.getElementById("txtFormulasTraidasFetchCheck").value;
 		
		let jsonDato = {};
	
  		jsonDato.idListaPrecio=idFormula,
  		jsonDato.peso= txtPeso,
  		jsonDato.volumen= txtVolumen,
  		jsonDato.valor= txtVDeclarado,
  		jsonDato.codigoRecorrido =    codUbicOr + codUbicDest
  		
  		if (!jsonDato.codigoRecorrido) {
            jsonDato.codigoRecorrido = document.getElementById("codigoRecorrido").textContent; // Asignar valor desde otro elemento HTML
        }
		
		let cadena = "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=FORMULAPRECIO&usuario=" + mnuIdUser
		
		fetch(cadena, {
    method: 'POST',
    headers: {
        'Accept': 'application/json',
        'Content-Type': 'application/json'
    },
    body: JSON.stringify(jsonDato)
})
.then((response) => response.json())
.then((dato) => {
	// Redondear el valor a dos decimales
	const valorRedondeado = parseFloat(dato).toFixed(2);
	txtCobrarFormula.value = valorRedondeado;

})
.catch(() => {
    // Muestra un SweetAlert en caso de error
    Swal.fire({
        icon: 'error',
        title: 'Datos incorrectos',
        text: 'Con estos codigos de ubicacion no se puede hacer la formula',
    });
});

	}
		let esFragill = document.getElementById("txtEsFragilCheck").checked ? 1 : 0;
		//es fragil es checkbox, osea que habria q hacer un .checked o algo asi?
		//Para peso
		
	
		//Para Volumen
	
	
		//Para Valor Declarado
	
		txtCobrarValorCheck.value = txtVDeclarado
		txtCobrarPesoCheck.value = txtPeso
		txtCobrarVolCheck.value = txtVolumen
		
	
	//	let uno = 1  //Volumen
	//	let dos = 2 //peso
	//	let tres = 3 //valor
	

		
		
		SeleccionarListaPrecioPesoCheck(idEmpresa,txtPeso, esFragill)		

		SaleccionarListaPrecioVolumenCheck(idEmpresa,txtVolumen, esFragill)

	    SeleccionarListaPrecioValorCheck(idEmpresa,txtVDeclarado,esFragill)	
}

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

function seleccionarPrecioParaCalculoCheck(cmbMonto, idSelList, tipo ){
//	let uno = 1  //Volumen
//	let dos = 2 //peso
//	let tres = 3 //valor
	montoParaCalculoCheck = cmbMonto.options[cmbMonto.selectedIndex].text;
	txtTotalCheck.value = cmbMonto.options[cmbMonto.selectedIndex].text;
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
	
	if (document.getElementById('checkPesoCheck').checked) {
//		
		seleccionarPrecioParaCalculoCheck(txtCobrarPesoCheck,idListaSelectPesoCheck,2);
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
	
	if(document.getElementById('checkManual').checked){
		montoParaCalculo = Number(document.getElementById('txtCobrarMan').value);
			txtTotal.value = montoParaCalculo;
			idListaSeleccionada='MANUAL';
			
			tm="Manual";
	}
	
	
	if(document.getElementById('checkFormula').checked){
		montoParaCalculo = Number(document.getElementById('txtCobrarFormula').value);
			txtTotal.value = montoParaCalculo;
			idListaSeleccionada=idListaSelectFormula;
			
			tm="Formula";
	}
	
	if (document.getElementById('checkVolumenCheck').checked) {
		
		seleccionarPrecioParaCalculoCheck(txtCobrarVolCheck,idListaSelectVolumen,1);
					tm = "Volumen";

	}
	if (document.getElementById('checkValorCheck').checked) {

		
		seleccionarPrecioParaCalculoCheck(txtCobrarValorCheck,idListaSelectValor,3);
					tm = "Valor";

	}
	
	if(document.getElementById('checkManualCheck').checked){
		montoParaCalculoCheck = Number(document.getElementById('txtCobrarManCheck').value);
			txtTotalCheck.value = montoParaCalculoCheck;
			idListaSeleccionada='MANUAL';
			
			tm="Manual";
	}
	
	
	if(document.getElementById('checkFormulaCheck').checked){
		montoParaCalculoCheck= Number(document.getElementById('txtCobrarFormulaCheck').value);
			txtTotalCheck.value = montoParaCalculoCheck;
			idListaSeleccionada=idListaSelectFormula;
			
			tm="Formula";
	}
	
	calcTot();
	calcTotCheck()

}

/**
 * btnNuevoServiceModal es una función asignada para manejar la lógica de inicialización
 * de un nuevo modal de servicio. Establece el tipo de operación del modal como "A" (indicativo
 * de agregar un nuevo servicio) y limpia cualquier dato que pudiera haber estado previamente
 * cargado en los campos de detalle.
 *
 * Funcionalidad:
 * - Establece la variable tipoAbmModalDetalleServ como "A", indicando que se está
 *   creando una nueva entrada de servicio.
 * - Invoca la función blanquearDatosDetalle para limpiar/reiniciar los datos de detalle.
 */

const btnNuevoServiceModal = () => {
	tipoAbmModalDetalleServ = "A";
	blanquearDatosDetalle();
	//ocultarModificacion();
	
	
}

let txtVolumen = document.getElementById("txtVolumen");
let txtAlto = document.getElementById("txtAlto");
let txtAncho = document.getElementById("txtAncho");
let txtLargo = document.getElementById("txtLargo");

// Función para calcular el volumen
function calcularVolumen() {
    let alto = parseFloat(txtAlto.value);
    let ancho = parseFloat(txtAncho.value);
    let largo = parseFloat(txtLargo.value);

    if (!isNaN(alto) && !isNaN(ancho) && !isNaN(largo)) {
		txtVolumen.value = (alto * ancho * largo).toFixed(2);
    } else {
        txtVolumen.value = ''; // Limpia el valor si alguno de los inputs no es un número válido
    }
}

// Asignar la función a los eventos blur de los inputs
txtAlto.addEventListener('blur', calcularVolumen);
txtAncho.addEventListener('blur', calcularVolumen);
txtLargo.addEventListener('blur', calcularVolumen);


function blanquearDatosDetalle() {
    // Limpiar valores
    document.getElementById("txtCantidad").value = "";
    document.getElementById("txtCantidadBultos").value = "1";
    document.getElementById("txtDescripcionEnvio").value = "";
    document.getElementById("txtVolumen").value =0;
    document.getElementById("txtAlto").value = 0;
    document.getElementById("txtAncho").value = 0;
    document.getElementById("txtLargo").value = 0;
    document.getElementById("txtVDeclarado").value = "0";
    document.getElementById("txtCobrarPeso").value = "0";
    document.getElementById("txtPeso").value = 0;
    document.getElementById("txtCobrarVol").value = "0";
    document.getElementById("txtDescuento").value = 0;
    document.getElementById("txtMontoDescuento").value = 0;
    document.getElementById("txtSeguro").value = 0;
    document.getElementById("txtMontoSeguro").value = 0;
    document.getElementById("txtCobrarValor").value = "0";
    document.getElementById("txtTotal").value = 0;
    document.getElementById("txtIva").value = 0;
    document.getElementById("txtMontoIva").value = 0;
    document.getElementById("nrorecibo").value = "";
    document.getElementById("txtCobrarMan").value = 0;
    document.getElementById("txtCobrarFormula").value = 0;
    document.getElementById("txtDesdeFormula").checked = false;

    document.getElementById("txtFormulasTraidasFetch").value = "";
    document.getElementById("checkFormula").checked = false;
    document.getElementById("checkManual").checked = false;
    document.getElementById("checkValor").checked = false;
    document.getElementById("checkVolumen").checked = false;
    document.getElementById("checkPeso").checked = false;
    document.getElementById("txtPrecioCadete").value = 0;
    document.getElementById("descripcionListaPeso").value = "";
    document.getElementById("listaPrecioVol").value = "";
    document.getElementById("listaPrecioValor").value = "";
    document.getElementById("txtClienteOrigenSelected").value = "";
    document.getElementById("idClienteOrigen").value = "";
    document.getElementById("txtEmbalaje").value = 0;
	document.getElementById('txtCobrarValor').value = 0;
	document.getElementById("descripcionListaPeso").textContent=""
	document.getElementById("listaPrecioVol").textContent=""
	document.getElementById("listaPrecioValor").textContent=""

	// Eliminar todas las opciones del select
	document.getElementById('txtCobrarValor').options.length = 0;
	
	document.getElementById('txtCobrarVol').value = 0;

	// Eliminar todas las opciones del select
	document.getElementById('txtCobrarVol').options.length = 0;
	
	document.getElementById('txtCobrarPeso').value = 0;

	// Eliminar todas las opciones del select
	document.getElementById('txtCobrarPeso').options.length = 0;
    // Habilitar campos
    document.getElementById("txtCantidad").disabled = false;
    document.getElementById("txtCantidadBultos").disabled = false;
    document.getElementById("txtDescripcionEnvio").disabled = false;
    document.getElementById("nrorecibo").disabled = false;
    document.getElementById("txtEsFragil").disabled = false;
    document.getElementById("txtAlto").disabled = false;
    document.getElementById("txtAncho").disabled = false;
    document.getElementById("txtLargo").disabled = false;
    document.getElementById("txtVDeclarado").disabled = false;
    document.getElementById("txtPeso").disabled = false;
    document.getElementById("txtClienteOrigenSelected").disabled = false;
    document.getElementById("tipoCadete").disabled = false;


	document.getElementById("chkMontoPorBulto").disabled = false;
	document.getElementById("chkMontoPorBulto").checked = false;


}

// let limpiarClienteOrigen = document.getElementById("limpiarClienteOrigen")
// limpiarClienteOrigen.addEventListener("click", ()=>{
//
// document.getElementById("txtClienteOrigenSelected").value=""
// document.getElementById("idClienteOrigen").value=""
// })


const accederAcamposParaGuardar = () => {
	let nrorecibo = document.getElementById("nrorecibo").value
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
	let txtMontoIva = document.getElementById("txtMontoIva").value;
	let txtIva = document.getElementById("txtIva").value;
	let txtPrecioManual = document.getElementById("txtCobrarMan").value;
	let chkesFragil = document.getElementById("txtEsFragil").checked ? 1 : 0;
	let txtDesdeFormula = document.getElementById("txtDesdeFormula").checked ? 1 : 0;
	let chkMontoPorBulto = document.getElementById("chkMontoPorBulto").checked ? 1 : 0;
	let txtPrecioFormula = document.getElementById("txtCobrarFormula").value
	let txtMontoCadete = document.getElementById("txtPrecioCadete").value;
	let txtClienteOrigenSelected = document.getElementById("txtClienteOrigenSelected").value
	let idClienteOrigen = document.getElementById("idClienteOrigen").value
	let txtEmbalaje = document.getElementById("txtEmbalaje").value
	let tipoCadete = document.getElementById("tipoCadete").options[document.getElementById("tipoCadete").selectedIndex].text
		const newIdPosicion = generateShortId();
		const idServDetParaBultos = generateShortId() 
		
	let memoria = {
		"idServDet": (tipoABM == 'D' || tipoABM == 'M') ? idServDetParaBultos : '',
		"idServicio": '',
		"lineaDetalle": 0,
		"cantidad": txtCantidad,
		"descripcionenvio": '',
		"valorDeclarado": txtVDeclarado,
		"peso": txtPeso,
		"largo": txtLargo,
		"ancho": txtAncho,
		"alto": txtAlto,
		"volumen": txtVolumen,
		"idListaPrecio": idListaSeleccionada ?? '',
		"precioEnvio": montoParaCalculo,
		"porcentajeSeguro": txtSeguro,
		"montoSeguro": txtMontoSeguro,
		"porcentajeDto": txtDescuento,
		"montoDescuento": txtMontoDescuento,
		"montoIva": txtMontoIva,
		"porcentajeIva": txtIva,
		"empresa": idEmpresa,
		"bultos": Number(txtCantidadBultos),
		"descripcion": txtDescripcionEnvio,
		"nrorecibo": nrorecibo,
		"total": Number(txtTotal.value),
		"totalcompleto": Number(txtTotal.value) * Number(txtCantidadBultos),
		"tmag": tm,
		"idlistapeso": idListaSelectPeso ?? '',
		"idlistavalor": idListaSelectValor ?? '',
		"idlistavol": idListaSelectVolumen ?? '',
		"idlistaformula": idListaSelectFormula ?? "formula",
		"preciopeso": (txtCobrarPeso.options[txtCobrarPeso.selectedIndex]?.text) ?? (txtCobrarPeso.value = 0),
		"preciovol": (txtCobrarVol.options[txtCobrarVol.selectedIndex]?.text) ?? 0,
		"preciovalor": (txtCobrarValor.options[txtCobrarValor.selectedIndex]?.text) ?? 0,
		"preciomanual": txtPrecioManual,
		"esFragil": chkesFragil,
		"esFormula": txtDesdeFormula,
		"montoporbulto": chkMontoPorBulto,
		"precioformula": txtPrecioFormula,
		"montoCadete": txtMontoCadete,
		"txtClienteOrigenSelected": txtClienteOrigenSelected,
		"idClienteOrigen": idClienteOrigen,
		"montoEmbalaje": txtEmbalaje,
		"tipocadete": tipoCadete,
		"principalGrupo": false,
		"idGrupo": 0,
		"idPosicion": newIdPosicion, // Asignar nuevo ID de posición
		"campoP":0,
		"campoD":0,
		"campoC":0,
		"campoR":0
	}
	

	memorias.push(memoria);
	console.log(memoria)
	
	armarListaDetallePedido(memorias);
	
}

//==========NUEVA FUNCION PARA VERIFICAR BULTOS POR ID SERVDET===================
// **Mejoras implementadas**:
// 1. **Mejor estructura y organización**:
// - Código dividido en funciones más pequeñas y específicas
// - Mejor legibilidad y mantenibilidad
//
// 2. **Manejo de errores**:
// - Try/catch para capturar errores inesperados
// - Validaciones iniciales de datos requeridos
//
// 3. **Retorno estructurado**:
// - Objeto de respuesta con estado y mensaje
// - Permite mejor control de flujo en la función que la llama
//
// 4. **Optimizaciones**:
// - Uso de destructuring para parámetros
// - Eliminación de código duplicado
// - Uso de const donde corresponde



function verificarBultosPorIdServDet(memorias) {
	try {
		// Validación inicial
		if (!Array.isArray(memorias) || memorias.length === 0) {
			console.warn('No hay memorias para procesar');
			return { exitoso: false, mensaje: 'No hay memorias para procesar' };
		}

		const numeroServicio = document.getElementById("numeroServicio")?.textContent?.trim();
		const idServicio = document.getElementById("idServicio")?.value;
		const idEmpresa = document.getElementById("mnuidEmpresa")?.value;
		const idUbicacion = document.getElementById("idUbicacion")?.value;

		// Validar datos requeridos
		if (!numeroServicio || !idServicio || !idEmpresa || !idUbicacion) {
			console.error('Faltan datos requeridos para procesar bultos');
			return { exitoso: false, mensaje: 'Faltan datos requeridos' };
		}

		// Procesar cada memoria
		for (const servicioDetalle of memorias) {
			if (servicioDetalle.principalGrupo) {
				console.log(`El servicio detalle ${servicioDetalle.idServDet} es principal, no se generarán bultos.`);
				continue;
			}

			procesarBultosParaServicio(servicioDetalle, {
				numeroServicio,
				idServicio,
				idEmpresa,
				idUbicacion
			});
		}

		// Limpieza final de bultos no relacionados
		limpiarBultosNoRelacionados(memorias);

		return { exitoso: true, mensaje: 'Proceso completado exitosamente' };

	} catch (error) {
		console.error('Error al procesar bultos:', error);
		return { exitoso: false, mensaje: `Error: ${error.message}` };
	}
}

function procesarBultosParaServicio(servicioDetalle, datosContexto) {
	const bultosExistentes = bultos.filter(bulto => bulto.idservdet === servicioDetalle.idServDet);
	const cantidadActual = bultosExistentes.length;
	const cantidadEsperada = servicioDetalle.bultos;

	const numeroBultoMaximo = obtenerNumeroBultoMaximo();

	if (cantidadActual === 0 && cantidadEsperada > 0) {
		crearNuevosBultos(servicioDetalle, cantidadEsperada, numeroBultoMaximo, datosContexto);
	} else if (cantidadActual < cantidadEsperada) {
		agregarBultosFaltantes(servicioDetalle, cantidadActual, cantidadEsperada, bultosExistentes, datosContexto);
	} else if (cantidadActual > cantidadEsperada) {
		eliminarBultosSobrantes(bultosExistentes, cantidadActual, cantidadEsperada, servicioDetalle);
	}
}

function obtenerNumeroBultoMaximo() {
	if (bultos.length === 0) return 0;

	return Math.max(...bultos.map(bulto => {
		const numeroBulto = parseInt(bulto.idbultos.split("-")[3], 10);
		return isNaN(numeroBulto) ? 0 : numeroBulto;
	}));
}

function crearNuevosBultos(servicioDetalle, cantidad, numeroBultoMaximo, datosContexto) {
	for (let j = 1; j <= cantidad; j++) {
		const nuevoBulto = {
			idbultos: `${datosContexto.numeroServicio}-${numeroBultoMaximo + 1}-${j}`,
			idservicio: datosContexto.idServicio,
			idservdet: servicioDetalle.idServDet,
			idempresa: datosContexto.idEmpresa,
			idubicacion: datosContexto.idUbicacion,
			estadodespacho: "P",
			idordencarga: "",
			idordencargadet: ""
		};
		bultos.push(nuevoBulto);
	}
	console.log(`Se crearon ${cantidad} nuevos bultos para el servicio detalle ${servicioDetalle.idServDet}.`);
}

function agregarBultosFaltantes(servicioDetalle, cantidadActual, cantidadEsperada, bultosExistentes, datosContexto) {
	const diferencia = cantidadEsperada - cantidadActual;
	const ultimoBulto = bultosExistentes[bultosExistentes.length - 1];
	const partes = ultimoBulto.idbultos.split("-");
	const numeroBulto = parseInt(partes[4]);

	for (let j = 1; j <= diferencia; j++) {
		const nuevoBulto = {
			idbultos: `${datosContexto.numeroServicio}-${partes[3]}-${numeroBulto + j}`,
			idservicio: datosContexto.idServicio,
			idservdet: servicioDetalle.idServDet,
			idempresa: datosContexto.idEmpresa,
			idubicacion: datosContexto.idUbicacion,
			estadodespacho: "P",
			idordencarga: "",
			idordencargadet: ""
		};
		bultos.push(nuevoBulto);
	}
	console.log(`Se crearon ${diferencia} nuevos bultos para el servicio detalle ${servicioDetalle.idServDet}.`);
}

function eliminarBultosSobrantes(bultosExistentes, cantidadActual, cantidadEsperada, servicioDetalle) {
	const diferencia = cantidadActual - cantidadEsperada;
	const bultosOrdenados = [...bultosExistentes].sort((a, b) => {
		const numBultoA = parseInt(a.idbultos.split("-")[4]);
		const numBultoB = parseInt(b.idbultos.split("-")[4]);
		return numBultoB - numBultoA;
	});

	for (let j = 0; j < diferencia; j++) {
		const bultoAEliminar = bultosOrdenados[j];
		const indiceEliminar = bultos.indexOf(bultoAEliminar);
		if (indiceEliminar !== -1) {
			bultos.splice(indiceEliminar, 1);
		}
	}
	console.log(`Se eliminaron ${diferencia} bultos sobrantes para el servicio detalle ${servicioDetalle.idServDet}.`);
}

function limpiarBultosNoRelacionados(memorias) {
	const idsMemorias = memorias.map(memoria => memoria.idServDet);
	bultos = bultos.filter(bulto => {
		const mantener = idsMemorias.includes(bulto.idservdet);
		if (!mantener) {
			console.log(`Se eliminó el bulto con idServDet: ${bulto.idservdet}`);
		}
		return mantener;
	});
}

//===============================================================================

// function verificarBultosPorIdServDet(memorias) {
//   for (let i = 0; i < memorias.length; i++) {
//     let servicioDetalle = memorias[i];
// 	if (servicioDetalle.principalGrupo) {
// 	     console.log(`El servicio detalle ${servicioDetalle.idServDet} es principal, no se generarán bultos.`);
// 	     continue;
// 	   }
//     let bultosExistentes = bultos.filter(bulto => bulto.idservdet === servicioDetalle.idServDet);
//
//     let cantidadActualBultos = bultosExistentes.length;
//     let cantidadEsperadaBultos = servicioDetalle.bultos;
//
// 	let numeroBultoMaximo = 0;
// 	  if (bultos.length > 0) {
// 	    bultos.forEach(bulto => {
// 	      let partesBulto = bulto.idbultos.split("-");
// 	      let numeroBulto = parseInt(partesBulto[3], 10);
// 	      if (!isNaN(numeroBulto) && numeroBulto > numeroBultoMaximo) {
// 	        numeroBultoMaximo = numeroBulto;
// 	      }
// 	    });
// 	  }
// 	  let numeroBultoMin = 0;
// 	  	  if (bultos.length > 0) {
// 	  	    bultos.forEach(bulto => {
// 	  	      let partesBulto = bulto.idbultos.split("-");
// 	  	      let numeroBulto = parseInt(partesBulto[3], 10);
// 	  	      if (!isNaN(numeroBulto) && numeroBulto > numeroBultoMin) {
// 	  	        numeroBultoMin = numeroBulto;
// 	  	      }
// 	  	    });
// 	  	  }
// 	if (cantidadActualBultos == 0 && cantidadEsperadaBultos > 0) {
// 	     let numeroServicio = document.getElementById("numeroServicio").textContent.trim();
//
// 	     for (let j = 1; j <= cantidadEsperadaBultos; j++) {
// 	       let nuevoBulto = {
// 			idbultos: `${numeroServicio}-${numeroBultoMaximo + 1}-${j}`,
// 	         idservicio: document.getElementById("idServicio").value,
// 	         idservdet: servicioDetalle.idServDet,
// 	         idempresa: document.getElementById("mnuidEmpresa").value,
// 	         idubicacion: document.getElementById("idUbicacion").value,
// 	         estadodespacho: "P",
// 	         idordencarga: "",
// 	         idordencargadet:""
// 	       };
// 	       bultos.push(nuevoBulto);
// 	     }
// 	     console.log(`Se crearon ${cantidadEsperadaBultos} nuevos bultos para el servicio detalle ${servicioDetalle.idServDet}.`);
// 	   }
//     else if (cantidadActualBultos < cantidadEsperadaBultos) {
//       let diferencia = cantidadEsperadaBultos - cantidadActualBultos;
//
//       let ultimoBulto = bultosExistentes[bultosExistentes.length - 1];
//       let numeroServicio = document.getElementById("numeroServicio").textContent.trim();
//
//       let partes = ultimoBulto.idbultos.split("-");
//       let numeroBulto = parseInt(partes[4]);
//
//       for (let j = 1; j <= diferencia; j++) {
//         let nuevoBulto = {
//           idbultos: `${numeroServicio}-${partes[3]}-${numeroBulto + j}`,
//           idservicio:  document.getElementById("idServicio").value,
//           idservdet: servicioDetalle.idServDet,
//           idempresa: document.getElementById("mnuidEmpresa").value,
//           idubicacion: document.getElementById("idUbicacion").value,
//           estadodespacho: "P",
// 	      idordencarga: "",
// 	      idordencargadet:""
//         };
//         bultos.push(nuevoBulto);
//       }
//       console.log(`Se crearon ${diferencia} nuevos bultos para el servicio detalle ${servicioDetalle.idServDet}.`);
//     }
// 	else if (cantidadActualBultos > cantidadEsperadaBultos) {
// 	      let diferencia = cantidadActualBultos - cantidadEsperadaBultos;
//
// 	      bultosExistentes.sort((a, b) => {
// 	        let numBultoA = parseInt(a.idbultos.split("-")[4]);
// 	        let numBultoB = parseInt(b.idbultos.split("-")[4]);
// 	        return numBultoB - numBultoA;
// 	      });
//
// 	      for (let j = 0; j < diferencia; j++) {
// 	        let bultoAEliminar = bultosExistentes[j];
// 	        let indiceEliminar = bultos.indexOf(bultoAEliminar);
// 	        if (indiceEliminar !== -1) {
// 	          bultos.splice(indiceEliminar, 1);
// 	        }
// 	      }
// 	      console.log(`Se eliminaron ${diferencia} bultos sobrantes para el servicio detalle ${servicioDetalle.idServDet}.`);
// 	    }
// 	  }
// 	  let idsMemorias = memorias.map(memoria => memoria.idServDet);
//
// 	   bultos = bultos.filter(bulto => {
// 	     if (!idsMemorias.includes(bulto.idservdet)) {
// 	       console.log(`Se eliminó el bulto con idServDet: ${bulto.idservdet}`);
// 	       return false; // Eliminar este bulto
// 	     }
// 	     return true; // Mantener este bulto
// 	   });
// 	  return false;
// 	}


function ordenarArrayPorGrupoYPrincipal(array) {
    return array.sort((a, b) => {
        // Asegúrate de que idGrupo sea una cadena de texto
        const idGrupoA = String(a.idGrupo);
        const idGrupoB = String(b.idGrupo);

        // Primero, ordenamos por idGrupo (alfanumérico)
        if (idGrupoA.localeCompare(idGrupoB) !== 0) {
            return idGrupoA.localeCompare(idGrupoB);
        }

        // Si ambos tienen el mismo idGrupo, ponemos primero los que tienen principalGrupo en true
        if (a.principalGrupo && !b.principalGrupo) {
            return -1;
        }
        if (!a.principalGrupo && b.principalGrupo) {
            return 1;
        }

        // Si ambos tienen el mismo idGrupo y la misma condición de principalGrupo, se mantiene el orden
        return 0;
    });
}


/**
 *  FUNCION QUE ARMA LA LISTA DE DETALLE DEL SERVICIO 
 */


function armarListaDetallePedido(memo) {
    let arrayOrdenado = ordenarArrayPorGrupoYPrincipal(memo);
    console.log(arrayOrdenado);

    let tabla = document.getElementById('DetalleService');
    let tbody = document.getElementById('tbodyDetalle');
 let filas = tabla.getElementsByTagName('tr');
 tbody.innerHTML = "";
    let iX = filas.length;
    let checkboxesPorGrupo = {}; // Objeto para almacenar checkboxes por grupo
    let coloresPorGrupo = {}; // Objeto para almacenar colores por grupo
 
    arrayOrdenado.forEach((item, index) => {
        let nuevaFila = document.createElement('tr');
        nuevaFila.setAttribute("id", "miElemento_" + iX);
        nuevaFila.setAttribute("data-id-interno", iX);
		
		
        nuevaFila.classList.add("data-id-grupo-paraCheck", item.idGrupo);
		if (item.principalGrupo) {
			nuevaFila.style.backgroundColor = "lightgray"; 
		            nuevaFila.style.fontWeight = "bold";
		        }
        // Columna Orden
        let nuevoOrden = document.createElement('td');
        let checkbox = document.createElement('input');
        checkbox.setAttribute('type', 'checkbox');
        checkbox.setAttribute('data-peso', item.peso);
        checkbox.setAttribute('data-volumen', item.volumen);
        checkbox.setAttribute('data-valor-declarado', item.valorDeclarado);
        checkbox.setAttribute('data-cantidad', item.cantidad);
        checkbox.setAttribute('data-bultos', item.bultos);
        checkbox.setAttribute('data-embalaje', item.montoEmbalaje);
        checkbox.setAttribute('data-es-fragil', item.esFragil);
        checkbox.setAttribute("data-monto-cadete", item.montoCadete);
        checkbox.setAttribute('data-nuevo-orden-id', item.idPosicion);
        checkbox.setAttribute("data-id-grupo", item.idGrupo);

        checkbox.addEventListener('change', (event) => {
            sumarMagnitudes();
        });
        checkbox.style.marginLeft = "10px";

        // Checkear los checkboxes si el ítem es parte de un grupo con principalGrupo en true
        if (item.total === 0) {
            let esParteDeGrupo = item.principalGrupo || memo.some(grupoItem => grupoItem.idGrupo === item.idGrupo && grupoItem.principalGrupo);
            if (esParteDeGrupo) {
                checkbox.disabled = true;
            }
            nuevoOrden.appendChild(checkbox);

            // Almacenar el checkbox en el objeto por grupo
            if (!checkboxesPorGrupo[item.idGrupo]) {
                checkboxesPorGrupo[item.idGrupo] = [];
            }
            checkboxesPorGrupo[item.idGrupo].push(checkbox);
        }

        nuevaFila.appendChild(nuevoOrden);
        // Columna IdServicioDet
        let nuevoIdServicio = document.createElement("td");
        let nuevoTextIdServicio = document.createTextNode(iX);
        nuevoIdServicio.setAttribute("hidden", "true");
        nuevoIdServicio.appendChild(nuevoTextIdServicio);
        nuevaFila.appendChild(nuevoIdServicio);

        // Columna cantidad
        let nuevaCantidad = document.createElement("td");
        let nuevoTextCantidad = document.createTextNode(item.cantidad);
        nuevaCantidad.appendChild(nuevoTextCantidad);
        nuevaFila.appendChild(nuevaCantidad);

        // Columna cantidad bultos
        let nuevaCantidadBultos = document.createElement("td");
        let nuevoTextCantidadBultos = document.createTextNode(item.bultos);
        nuevaCantidadBultos.appendChild(nuevoTextCantidadBultos);
        nuevaFila.appendChild(nuevaCantidadBultos);

        // Columna Descripcion
        let nuevaDescripcion = document.createElement("td");
        let nuevoTextDesc = document.createTextNode(item.descripcion);
        nuevaDescripcion.appendChild(nuevoTextDesc);
        nuevaFila.appendChild(nuevaDescripcion);

        // Columna mag
        let nuevaMag = document.createElement("td");
        let nuevoTextMag = document.createTextNode(item.tmag);
        nuevaMag.appendChild(nuevoTextMag);
        nuevaFila.appendChild(nuevaMag);

        // Hidden columnas
        let hiddenFields = [
            { key: 'idListaPrecio', value: item.idListaPrecio },
            { key: 'volumen', value: item.volumen },
            { key: 'peso', value: item.peso },
            { key: 'valorDeclarado', value: item.valorDeclarado },
            { key: 'porcentajeDto', value: item.porcentajeDto },
            { key: 'porcentajeSeguro', value: item.porcentajeSeguro },
            { key: 'porcentajeIva', value: item.porcentajeIva },
            { key: 'montoSeguro', value: item.montoSeguro },
            { key: 'montoDescuento', value: item.montoDescuento },
            { key: 'montoIva', value: item.montoIva }
        ];

        hiddenFields.forEach(field => {
            let cell = document.createElement("td");
            cell.setAttribute("hidden", "true");
            let textNode = document.createTextNode(field.value);
            cell.appendChild(textNode);
            nuevaFila.appendChild(cell);
        });

        // Columna total
        let nuevaTotal = document.createElement("td");
        let nuevoTextTotal = document.createTextNode(item.total);
        nuevaTotal.setAttribute("id", "precioTot" + iX);
        nuevaTotal.appendChild(nuevoTextTotal);
        nuevaFila.appendChild(nuevaTotal);

        // Hidden es Fragil
        let nuevoEsFragil = document.createElement("td");
        let nuevoTextoEsFragil = document.createTextNode(item.esFragil);
        nuevoEsFragil.setAttribute("hidden", "true");
        nuevoEsFragil.setAttribute("id", "esFragil" + iX);
        nuevoEsFragil.appendChild(nuevoTextoEsFragil);
        nuevaFila.appendChild(nuevoEsFragil);

          let botones = document.createElement("td");

        // Crear el botón de borrado
        let botonDelete = document.createElement("i");
        botonDelete.setAttribute("class", "btn btn-light");
        botonDelete.setAttribute("id", "btnDeleteDetalle_" + iX);
        botonDelete.setAttribute("name", "btnDeleteDetalle");
        botonDelete.setAttribute("title", "Borrar Detalle");
        botonDelete.setAttribute("data-id-grupo", item.idGrupo);

        botonDelete.addEventListener('click', function() {
            borrarServiceMem(this);
			verificarBultosPorIdServDet(memorias)
            let grupoId = this.getAttribute('data-id-grupo');
            if (checkboxesPorGrupo[grupoId]) {
                checkboxesPorGrupo[grupoId].forEach(cb => {
                    cb.checked = false;
                });
            }
        });

        let nuevoIconoBotonDelete = document.createElement('i');
        nuevoIconoBotonDelete.setAttribute("class", "fa-solid fa-trash-can cs");
        botonDelete.appendChild(nuevoIconoBotonDelete);

        // Ocultar los botones de los ítems secundarios si hay un principal en el grupo
        let hayPrincipalEnGrupo = memo.some(grupoItem => grupoItem.idGrupo === item.idGrupo && grupoItem.principalGrupo);

        if (hayPrincipalEnGrupo && !item.principalGrupo) {
            botonDelete.classList.add('d-none');
        }

        botones.appendChild(botonDelete);

        // Crear y añadir el botón de edición si es necesario
        if (!item.principalGrupo && item.descripcion !== "Calculo multiples servicios") {
            let botonEdit = document.createElement("i");
            botonEdit.setAttribute("class", "btn btn-light");
            botonEdit.setAttribute("id", "btnEditDetalle_" + iX);
            botonEdit.setAttribute("name", "btnEditDetalle");
            botonEdit.setAttribute("title", "Modificar Detalle");
            botonEdit.setAttribute("onclick", 'editarServiceMem(this)');
            botonEdit.setAttribute("data-bs-toggle", "modal");
            botonEdit.setAttribute("data-bs-placement", "top");
            botonEdit.setAttribute("data-bs-target", "#modalServicioDetalle");

            let nuevoIconoBotonEdit = document.createElement('i');
            botonEdit.setAttribute("class", "btn fa-solid fa-pen-to-square cs");
            botonEdit.appendChild(nuevoIconoBotonEdit);

            // Ocultar el botón de edición si es parte de un grupo y hay un principal
            if (hayPrincipalEnGrupo) {
                botonEdit.classList.add('d-none');
            }
			
		
					
			if(item.campoC >= 1 || item.campoR >= 1 || item.campoD >= 1){
				botonDelete.classList.add('d-none');
			}
			
			if(item.campoR>=1 || item.campoC >=1){
				botonEdit.classList.add('d-none');
			}						

            botones.appendChild(botonEdit);
		
        }
		if (hayPrincipalEnGrupo && item.idServDet.length > 10) {
		    // Verificar si algún ítem en el grupo tiene 'encamino' o 'realizados' mayor a 1
		    let tieneEncaminoORealizado = memo.some(grupoItem => 
		        grupoItem.idGrupo === item.idGrupo && 
		        (grupoItem.campoC >= 1 || grupoItem.campoR >= 1 || grupoItem.campoD >= 1)
		    );
		    
		    if (tieneEncaminoORealizado) {
		        // Si el principal en el grupo tiene otros ítems que están encamino o realizados, ocultar botón de borrar
		        botonDelete.classList.add('d-none');
		    }
		}

		sumarMontoSeguro(memorias)
        nuevaFila.appendChild(botones);
        tbody.appendChild(nuevaFila);
        tabla.appendChild(tbody);
                    iX++;
		

    });

}
let totalMontoDeSeguroParaCabecera = 0
function sumarMontoSeguro(memo) {
    let totalMontoSeguro = memo.reduce((total, item) => {
        return total + Number(item.montoSeguro || 0); // Asegurarse de que sea un número y manejar posibles valores nulos o no definidos
    }, 0);

    totalMontoDeSeguroParaCabecera= totalMontoSeguro;
	console.log("Total Monto Seguro: ", totalMontoDeSeguroParaCabecera);

}
function sumarMagnitudes() {
    let checkboxes = document.querySelectorAll('input[type="checkbox"]:checked:not([disabled])'); // Selecciona solo los checkboxes que están marcados y no están deshabilitados
    let pesos = [];
    let volumenes = [];
    let valoresDeclarados = [];
    let cantidades = [];
    let bultos = [];
    let embalajes = [];
    let cadeteria = [];
    let esFragil = false;
    let nuevoOrdenIds = [];
    let idGruposProcesados = new Set(); // Para almacenar los idGrupo procesados

    // Recorrer checkboxes seleccionados y llenar los arrays
    checkboxes.forEach(checkbox => {
        let idGrupo = checkbox.getAttribute('data-id-grupo');
        
        // Verificar si el idGrupo ya ha sido procesado
       

        let peso = parseFloat(checkbox.getAttribute('data-peso')) || 0;
        let volumen = parseFloat(checkbox.getAttribute('data-volumen')) || 0;
        let valorDeclarado = parseFloat(checkbox.getAttribute('data-valor-declarado')) || 0;
        let cantidad = parseInt(checkbox.getAttribute('data-cantidad')) || 0;
        let bulto = parseInt(checkbox.getAttribute('data-bultos')) || 0;
        let embalaje = parseInt(checkbox.getAttribute('data-embalaje')) || 0;
        let fragil = checkbox.getAttribute('data-es-fragil') == 'true' || checkbox.getAttribute('data-es-fragil') == '1';
        let montoCadete = parseFloat(checkbox.getAttribute('data-monto-cadete')) || 0;

        if (fragil) {
            esFragil = true;
        }
        
        let nuevoOrdenId = checkbox.getAttribute('data-nuevo-orden-id');
        if (nuevoOrdenId) {
            nuevoOrdenIds.push(nuevoOrdenId);
        }

        pesos.push(peso);
        volumenes.push(volumen);
        valoresDeclarados.push(valorDeclarado);
        cantidades.push(cantidad);
        bultos.push(bulto);
        embalajes.push(embalaje);
        cadeteria.push(montoCadete);

        // Marcar el idGrupo como procesado
        
    });

    // Sumar valores de los arrays
    let sumaPeso = pesos.reduce((acc, val) => acc + val, 0);
    let sumaVolumen = volumenes.reduce((acc, val) => acc + val, 0);
    let sumaValorDeclarado = valoresDeclarados.reduce((acc, val) => acc + val, 0);
    let sumaCantidad = cantidades.reduce((acc, val) => acc + val, 0);
    let sumaBultos = bultos.reduce((acc, val) => acc + val, 0);
    let embalajeList = embalajes.reduce((acc, val) => acc + val, 0);
    let sumaCadeteria = cadeteria.reduce((acc, val) => acc + val, 0);

    // Devolver los resultados
    return {
        sumaPeso,
        sumaVolumen,
        sumaValorDeclarado,
        sumaCantidad,
        sumaBultos,
        embalajeList,
        esFragil, 
        sumaCadeteria,
        nuevoOrdenIds
    };
}

function mostrarValoresSumados() {
	// Verificar si hay algún checkbox seleccionado que no esté deshabilitado
	let checkBoxesMarcados = 0;
	let hayItemChequeado = false;
	checkBoxesMarcados = document.querySelectorAll('table#DetalleService input[type="checkbox"]:checked:not([disabled])');
	if (checkBoxesMarcados.length > 0) {
		hayItemChequeado = true;
	}
	//const hayItemChequeado = document.querySelector('input[type="checkbox"]:checked:not([disabled])') !== null;

	if (hayItemChequeado) {
		// Mostrar el modal
		const modal = new bootstrap.Modal(document.getElementById('modalCalculoPrecioCheck'));
		modal.show();

		// Obtener los resultados de la función sumarMagnitudes()
		const resultados = sumarMagnitudes();

		// Asignar los valores a los campos del formulario
		document.getElementById('txtCantidadCheck').value = resultados.sumaCantidad;
		document.getElementById('txtCantidadBultosCheck').value = resultados.sumaBultos;
		document.getElementById('txtEsFragilCheck').checked = resultados.esFragil;
		document.getElementById('txtPesoCheck').value = resultados.sumaPeso;
		document.getElementById('txtVolumenCheck').value = resultados.sumaVolumen.toFixed(2);
		document.getElementById('txtEmbalajeCheck').value = resultados.embalajeList;
		document.getElementById('txtVDeclaradoCheck').value = resultados.sumaValorDeclarado;

		// Si hay un valor de cadetería, lo asigna y deshabilita el campo
		if (resultados.sumaCadeteria > 0) {
		    let txtPrecioCadeteCheck = document.getElementById("txtPrecioCadeteCheck");
		    txtPrecioCadeteCheck.value = resultados.sumaCadeteria;
		    txtPrecioCadeteCheck.disabled = true;
		}

		// Asignar los ids ordenados
		document.getElementById("idsAModificar").value = resultados.nuevoOrdenIds;
	} else {
		// Mostrar alerta y esconder el modal si no hay ítems seleccionados
		Swal.fire({
		  icon: 'warning',
		  title: 'Atencion',
		  text: 'No hay items para calcular precio',
		  confirmButtonText: 'Aceptar',
		  confirmButtonColor: '#3085d6',
		});
		let modal = new bootstrap.Modal(document.getElementById('modalCalculoPrecioCheck'));
		modal.hide();

		// Resetear todos los valores del formulario a sus valores predeterminados
		document.getElementById('txtCantidadCheck').value = 0;
		document.getElementById('txtCantidadBultosCheck').value = 0;
		document.getElementById('txtEsFragilCheck').checked = false;
		document.getElementById('txtPesoCheck').value = 0;
		document.getElementById('txtVolumenCheck').value = 0;
		document.getElementById('txtEmbalajeCheck').value = 0;
		document.getElementById('txtVDeclaradoCheck').value = 0;
		document.getElementById("txtPrecioCadeteCheck").value = 0;
		document.getElementById("txtCobrarPesoCheck").value = "";
		document.getElementById("txtCobrarVolCheck").value = "";
		document.getElementById("txtCobrarValorCheck").value = "";
		document.getElementById("checkPesoCheck").checked = false;
		document.getElementById("checkVolumenCheck").checked = false;
		document.getElementById("checkValorCheck").checked = false;
		document.getElementById("checkManualCheck").checked = false;
		document.getElementById("checkFormulaCheck").checked = false;
		document.getElementById("chkMontoPorBulto").checked=false;
		document.getElementById("txtTotalCheck").value = 0;
	}
}

const calcTot = () => {
    console.log(txtTotal.value);
    let txtDescuento = document.getElementById("txtDescuento").value;
    let txtMontoDescuento = document.getElementById("txtMontoDescuento");
    let txtSeguro = document.getElementById("txtSeguro").value;
    let txtMontoSeguro = document.getElementById("txtMontoSeguro");
    //let txtCantidadBultos = document.getElementById("txtCantidadBultos").value;
    let txtIva = document.getElementById("txtIva").value;
    let txtMontoIva = document.getElementById("txtMontoIva");
    let txtVDeclarado = document.getElementById("txtVDeclarado").value
    let txtMontoCadete = document.getElementById("txtPrecioCadete").value;
    let txtEmbalaje = document.getElementById("txtEmbalaje").value
    // 2000 20% 1.5%
    // 2000 - 2000 - (2000/(1+(20/100))) + (2000 *(1+(1.5/100)))
    // 2000 = 2000 - (2000/1.20) + (2000*1.015)
    
    
    let cuentaDesc = (montoParaCalculo * txtDescuento) ;
    let cuentaSeg = (txtVDeclarado * txtSeguro );
    let cuentaIva = (montoParaCalculo * txtIva );

    console.log(cuentaDesc);
    console.log(cuentaSeg);

    txtMontoSeguro.value = cuentaSeg;
    txtMontoDescuento.value = cuentaDesc;
    txtMontoIva.value = cuentaIva;
    let embalajeASumar = (txtTotal.value == 0) ? 0 : Number(txtEmbalaje);
    let cadeteASumar = (txtTotal.value == 0) ? 0 : Number(txtMontoCadete);

    txtTotal.value = (montoParaCalculo - cuentaDesc + cuentaSeg + cuentaIva + Number(cadeteASumar) + Number(embalajeASumar)) ;
    calcularTotalPantalla()
    
};


const calcTotCheck = () => {
    console.log(txtTotalCheck.value);
    let txtDescuento = document.getElementById("txtDescuentoCheck").value;
    let txtMontoDescuento = document.getElementById("txtMontoDescuentoCheck");
    let txtSeguro = document.getElementById("txtSeguroCheck").value;
    let txtMontoSeguro = document.getElementById("txtMontoSeguroCheck");
    //let txtCantidadBultos = document.getElementById("txtCantidadBultos").value;
    let txtIva = document.getElementById("txtIvaCheck").value;
    let txtMontoIva = document.getElementById("txtMontoIvaCheck");
    let txtVDeclarado = document.getElementById("txtVDeclaradoCheck").value
    let txtMontoCadete = document.getElementById("txtPrecioCadeteCheck").value;
    let txtEmbalaje = document.getElementById("txtEmbalajeCheck").value
    // 2000 20% 1.5%
    // 2000 - 2000 - (2000/(1+(20/100))) + (2000 *(1+(1.5/100)))
    // 2000 = 2000 - (2000/1.20) + (2000*1.015)

    let cuentaDesc = (montoParaCalculoCheck * txtDescuento );
    let cuentaSeg = (txtVDeclarado * txtSeguro );
    let cuentaIva = (montoParaCalculoCheck * txtIva);

    console.log(cuentaDesc);
    console.log(cuentaSeg);

  txtMontoSeguro.value = cuentaSeg;

      txtMontoDescuento.value = cuentaDesc;
    txtMontoIva.value = cuentaIva;
    txtTotalCheck.value = (montoParaCalculoCheck - cuentaDesc + cuentaSeg + cuentaIva + Number(txtMontoCadete) + Number(txtEmbalaje));
    calcularTotalPantalla()
    
};

// Asignar el evento change al campo txtDescuento
let txtDescuento = document.getElementById("txtDescuento");
txtDescuento.addEventListener("blur", calcTot);

 let txtCobrarMannn = document.getElementById('txtCobrarMan');
txtCobrarMannn.addEventListener("blur",calcTot)


let txtCobrarForrr = document.getElementById('txtCobrarFormula');
txtCobrarForrr.addEventListener("blur",calcTot)
// Asignar el evento change al campo txtSeguro
let txtSeguro = document.getElementById("txtSeguro");
txtSeguro.addEventListener("blur", calcTot);

// Asignar el evento change al campo txtIva
let txtIva = document.getElementById("txtIva");
txtIva.addEventListener("blur", calcTot);

 let txtCantidadBultos = document.getElementById("txtCantidadBultos")
 txtCantidadBultos.addEventListener("blur", calcTot);

let txtPrecioCadete = document.getElementById("txtPrecioCadete")
txtPrecioCadete.addEventListener("blur", calcTot);

let txtEmbalaje = document.getElementById("txtEmbalaje")
txtEmbalaje.addEventListener("blur",calcTot)


let txtDescuentoCheck = document.getElementById("txtDescuentoCheck");
txtDescuentoCheck.addEventListener("blur", calcTotCheck);

 let txtCobrarMannnCheck = document.getElementById('txtCobrarManCheck');
txtCobrarMannnCheck.addEventListener("blur",calcTotCheck)


let txtCobrarForrrCheck = document.getElementById('txtCobrarFormulaCheck');
txtCobrarForrrCheck.addEventListener("blur",calcTotCheck)
// Asignar el evento change al campo txtSeguro
let txtSeguroCheckk = document.getElementById("txtSeguroCheck");
txtSeguroCheckk.addEventListener("blur", calcTotCheck);

// Asignar el evento change al campo txtIva
let txtIvaCheck = document.getElementById("txtIvaCheck");
txtIvaCheck.addEventListener("blur", calcTotCheck);

 let txtCantidadBultosCheck = document.getElementById("txtCantidadBultosCheck")
 txtCantidadBultosCheck.addEventListener("blur", calcTotCheck);

let txtPrecioCadeteCheck = document.getElementById("txtPrecioCadeteCheck")
txtPrecioCadeteCheck.addEventListener("blur", calcTotCheck);

let txtEmbalajeCheck = document.getElementById("txtEmbalajeCheck")
txtEmbalajeCheck.addEventListener("blur",calcTotCheck)


/**
 * FUNCION QUE ACTUALIZA LOS TOTALES DE LA PANTALLA PRINCIPAL DE UN SERVICIO
 *
 */
const calcularTotalPantalla = () => {
    let montoParaCalculoPantalla = document.getElementById("txtTotalServicio").value;
    let txtTotalCobrar = document.getElementById("txtTotalCobrar");
    let txtDescuento = document.getElementById("txtDescuentoPantalla").value;
    let txtMontoDescuento = document.getElementById("txtMontoDescuentoPantalla");
    let txtSeguro = document.getElementById("txtSeguroPantalla").value;
    let txtMontoSeguro = document.getElementById("txtMontoSeguroPantalla");
    let txtIva = document.getElementById("txtIvaPantalla").value;
    let txtMontoIva = document.getElementById("txtMontoIvaPantalla");

    // Cálculos originales
    
    //cuando pongamos la configuracion correctamente, habra que reemplazar totalcompletomemorias por final total y asi.
     let cuentaDesc = (montoParaCalculoPantalla * txtDescuento );
     let cuentaSeg = (montoParaCalculoPantalla * txtSeguro );
     let cuentaIva = (montoParaCalculoPantalla * txtIva );

     txtMontoSeguro.value = cuentaSeg.toFixed(2);
     txtMontoDescuento.value = cuentaDesc.toFixed(2);
     txtMontoIva.value = cuentaIva.toFixed(2);

    let finalTotal = (montoParaCalculoPantalla - cuentaDesc + cuentaSeg + cuentaIva);
    txtTotalCobrar.value = finalTotal.toFixed(2);

    let totalCompletoMemorias = 0;

	//Esta funcion recorre el array del detalle de servicio y multiplica el monto por la cantidad de bultos
	for (let i = 0; i < memorias.length; i++) {
		if (memorias[i].principalGrupo) {
			totalCompletoMemorias += memorias[i].total;
		} else {
			//AQUI SE MULTIPLICA LA CANTIDAD DE BULTOS POR EL PRECIO TOTAL
			//SI SE AGREGA UNA OPCION QUE PERMITA MULTIPLICAR O NO, AFECTARIA AQUI
			if(memorias[i].montoporbulto){
				totalCompletoMemorias += memorias[i].bultos * memorias[i].total;
			}else{
				totalCompletoMemorias += memorias[i].total;
			}


		}
	}
    console.log("Total Completo Memorias:", totalCompletoMemorias);

    // Actualizar el valor de 'txtTotalCobrar' con la suma total de 'totalcompleto'
    txtTotalCobrar.value = (totalCompletoMemorias).toFixed(2);
};

const txtTotalServicio = document.getElementById("txtTotalServicio");
const txtDescuentoPantalla = document.getElementById("txtDescuentoPantalla");
const txtSeguroPantalla = document.getElementById("txtSeguroPantalla");
const txtIvaPantalla = document.getElementById("txtIvaPantalla");

// Agregar el evento onchange a los campos relevantes
txtTotalServicio.onchange = calcularTotalPantalla;
txtDescuentoPantalla.onchange = calcularTotalPantalla;
txtSeguroPantalla.onchange = calcularTotalPantalla;
txtIvaPantalla.onchange = calcularTotalPantalla;



/**
 * Oculta el elemento "ModificarListapReciodetalle" y muestra el elemento "SubtDetAlService".
 * Esta función ajusta la visibilidad de estos elementos DOM modificando su propiedad 'style.display`.
 */
const ocultarModificacion = () => {
	let modificarListaPrecioDetalle = document.getElementById("modificarListaPrecioDetalle")
	modificarListaPrecioDetalle.style.display = "none"
	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.style.display = "block";
}

/**
* Alterna la visibilidad de elementos específicos en la página.
 *
 * Esta función hace que el elemento "ModificarListapReciodetalle" sea visible por
 * Configuración de su estilo de pantalla en "Bloquear". Simultáneamente, esconde el
 * Elemento "SubtDetallService" configurando su estilo de pantalla en "Ninguno".
 *
 * Está diseñado para ajustar la visibilidad de los elementos típicamente involucrados en
 * Una interfaz de usuario para mostrar u ocultar opciones dinámicamente.
 */
const ocultarSubmit = () => {
	let modificarListaPrecioDetalle = document.getElementById("modificarListaPrecioDetalle")
	modificarListaPrecioDetalle.style.display = "block"
	let submitDetalleService = document.getElementById("submitDetalleService")
	submitDetalleService.style.display = "none";
}


//===== NUEVO CODIGO PARA LA SALIDA DEL MODAL ========
// 1. Se extrajo la constante `MODAL_ID` para evitar cadenas mágicas
// 2. Se simplificó la estructura condicional eliminando la duplicación de código
// 3. Se extrajo la funcionalidad del modal a `cerrarModal()`
// 4. Se extrajo el cálculo de totales a `actualizarTotales()`
// 5. Se mejoró el manejo de flujo usando un retorno temprano con la validación
// 6. Se combinó la lógica de verificación de bultos que estaba duplicada
// 7. El código es ahora más conciso y fácil de mantener
//
// _El código resultante es más modular, más fácil de probar y mantener, y sigue el principio DRY (Don't Repeat Yourself)._

const MODAL_ID = 'modalServicioDetalle';

const guardarEnMemoriaService = () => {
	if (!validarQueHayaDatosModal()){
		return;
	}

	if(tipoAbmModalDetalleServ==='A'){
		accederAcamposParaGuardar();
	}else{
		reemplazarEnMemoriaService();
	}

	//Solo verificamos bultos si NO estamos en alta general del servicio

	if(tipoABM !== 'A'){
		if(tipoABM === 'M' || tipoABM === 'D'){
			const resultadoVerificacion = verificarBultosPorIdServDet(memorias);
			if(!resultadoVerificacion.exitoso){
				console.error(resultadoVerificacion.mensaje);
				return;
			}
		}
	}

	cerrarModal();
	actualizarTotales();
};

const cerrarModal=() => {
	const modal = document.getElementById(MODAL_ID);
	const bootstrapModal = bootstrap.Modal.getInstance(modal);
	bootstrapModal.hide();
};

const actualizarTotales = () => {
	calcularTotales();
	calcularTotalPantalla();
};

//====================================================


// const guardarEnMemoriaService = () => {
//
// 	if(tipoAbmModalDetalleServ=='A'){
// 		if(validarQueHayaDatosModal()){
// 			accederAcamposParaGuardar();
// 			const modal = document.getElementById("modalServicioDetalle");
//     		const bootstrapModal = bootstrap.Modal.getInstance(modal);
// 			bootstrapModal.hide();
// 			if(tipoABM=="M"|| tipoABM=="D"){
// 				verificarBultosPorIdServDet(memorias)
// 			}
//
// 		};
//  	 	calcularTotales()
//   		calcularTotalPantalla()
//
//
//
// 	}else{
// 		if(validarQueHayaDatosModal()){
// 			reemplazarEnMemoriaService()
// 			const modal = document.getElementById("modalServicioDetalle");
//     		const bootstrapModal = bootstrap.Modal.getInstance(modal);
//     		bootstrapModal.hide();
// 			verificarBultosPorIdServDet(memorias)
//
//
//     		calcularTotales()
//   			calcularTotalPantalla()
// 		}
// 	}
//
//
// };

const reemplazarEnMemoriaService = () =>{
	let tipoCadete = document.getElementById("tipoCadete")
	let nrorecibo = document.getElementById("nrorecibo")
	let txtCantidad = document.getElementById("txtCantidad").value;
  	let txtCantidadBultos = document.getElementById("txtCantidadBultos");
  	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio");
  	let txtEsFragil = document.getElementById("txtEsFragil");
  	let txtVolumen = document.getElementById("txtVolumen");
  	let txtAlto = document.getElementById("txtAlto");
  	let txtAncho = document.getElementById("txtAncho");
  	let txtLargo = document.getElementById("txtLargo");
  	let txtVDeclarado = document.getElementById("txtVDeclarado");
  	let txtPeso = document.getElementById("txtPeso");
  	
  	let selectCobrarPeso = document.getElementById('txtCobrarPeso');
  	let selectCobrarVolumen = document.getElementById('txtCobrarVol');
  	let selectCobrarValor = document.getElementById('txtCobrarValor');
  	let selectCobrarManual = document.getElementById('txtCobrarMan');
  	let selectCobrarFormula = document.getElementById("txtCobrarFormula")
  	let helperListaPeso = document.getElementById('descripcionListaPeso');
  	let helperListaVolumen = document.getElementById('listaPrecioVol');
  	let helperListaValor = document.getElementById('listaPrecioValor');
  	
  
  	let txtDescuento = document.getElementById("txtDescuento");
  	let txtMontoDescuento = document.getElementById("txtMontoDescuento");
  	let txtSeguro = document.getElementById("txtSeguro");
  	let txtMontoSeguro = document.getElementById("txtMontoSeguro");
  	let txtTotal = document.getElementById("txtTotal");
  	let txtIva = document.getElementById("txtIva");
  	let txtMontoIva = document.getElementById("txtMontoIva");
  	let txtPrecioCadete = document.getElementById("txtPrecioCadete")
  	let txtEmbalaje = document.getElementById("txtEmbalaje")
  	
  	let chkesFragil = document.getElementById("txtEsFragil").checked ? 1 : 0;
	let chkMontoPorBulto = document.getElementById("chkMontoPorBulto").checked ? 1: 0;
  	let idClienteOrigen = document.getElementById("idClienteOrigen")
  	let txtClienteOrigenSelected = document.getElementById("txtClienteOrigenSelected")
  	let i=auxPosArray;
 	
   	
   	//Aqui empiezo a reemplazar los valores de memoria
   	memorias[i].tipocadete = tipoCadete.options[tipoCadete.selectedIndex].text
   	    memorias[i].montoEmbalaje = txtEmbalaje.value
        memorias[i].montoCadete = txtPrecioCadete.value
		memorias[i].cantidad= txtCantidad,
		memorias[i].descripcionenvio='',
		memorias[i].valorDeclarado= txtVDeclarado.value,
		memorias[i].peso= txtPeso.value,
		memorias[i].largo=txtLargo.value,
		memorias[i].ancho= txtAncho.value,
		memorias[i].alto=txtAlto.value,
		memorias[i].volumen=txtVolumen.value,
		memorias[i].idListaPrecio=idListaSeleccionada,
		memorias[i].precioEnvio=montoParaCalculo,
		memorias[i].porcentajeSeguro= txtSeguro.value,
		memorias[i].montoSeguro= txtMontoSeguro.value,
		memorias[i].porcentajeDto=txtDescuento.value,
		memorias[i].montoDescuento= txtMontoDescuento.value,
		memorias[i].montoIva= txtMontoIva.value,
		memorias[i].porcentajeIva= txtIva.value,
		memorias[i].empresa=idEmpresa,
		memorias[i].bultos= Number(txtCantidadBultos.value),
		memorias[i].descripcion= txtDescripcionEnvio.value,
		memorias[i].nrorecibo = nrorecibo.value
		memorias[i].total= Number(txtTotal.value),
		memorias[i].totalcompleto = memorias[i].bultos * memorias[i].total;
		memorias[i].tmag= tm,
		memorias[i].idlistapeso=idListaSelectPeso,
		memorias[i].idlistavalor=idListaSelectValor,
		memorias[i].idlistavol=idListaSelectVolumen,
//		memorias[i].preciopeso=selectCobrarPeso.value;
//   		memorias[i].preciovalor=selectCobrarValor.value;
//   		memorias[i].preciovol= selectCobrarVolumen.value;
		memorias[i].preciopeso=txtCobrarPeso.options[txtCobrarPeso.selectedIndex].text,
		memorias[i].preciovol=txtCobrarVol.options[txtCobrarVol.selectedIndex].text,
		memorias[i].preciovalor=txtCobrarValor.options[txtCobrarValor.selectedIndex].text,
		memorias[i].preciomanual = selectCobrarManual.value;
		memorias[i].precioformula = selectCobrarFormula.value
		memorias[i].esFragil= chkesFragil	
		memorias[i].txtClienteOrigenSelected = txtClienteOrigenSelected.value
		memorias[i].idClienteOrigen = idClienteOrigen.value
		memorias[i].montoporbulto = chkMontoPorBulto;
   
   	
   	
   	armarListaDetallePedido(memorias);
	
  

	
	
}


/**
 * PARA DAR DE ALTA UN DETALLE
 */
submitDetalleService.addEventListener("click", guardarEnMemoriaService);




const guardarEnMemoriaServiceCheck = () => {
	accederAcamposParaGuardarCheck();
	const modal = document.getElementById("modalCalculoPrecioCheck");
	const bootstrapModal = bootstrap.Modal.getInstance(modal);
	bootstrapModal.hide();

	calcularTotales();
	calcularTotalPantalla();
};

submitDetalleServiceCheck.addEventListener("click", guardarEnMemoriaServiceCheck);

const accederAcamposParaGuardarCheck = () => {
	let txtCantidad = document.getElementById("txtCantidadCheck").value;
	let txtCantidadBultos = document.getElementById("txtCantidadBultosCheck").value;
	let txtVDeclarado = document.getElementById("txtVDeclaradoCheck").value;
	let txtPeso = document.getElementById("txtPesoCheck").value;
	let txtVolumen = document.getElementById("txtVolumenCheck").value;
	let txtSeguro = document.getElementById("txtSeguroCheck").value;
	let txtMontoSeguro = document.getElementById("txtMontoSeguroCheck").value;
	let txtDescuento = document.getElementById("txtDescuentoCheck").value;
	let txtMontoDescuento = document.getElementById("txtMontoDescuentoCheck").value;
	let txtMontoIva = document.getElementById("txtMontoIvaCheck").value;
	let txtIva = document.getElementById("txtIvaCheck").value;
	let txtPrecioManual = document.getElementById("txtCobrarManCheck").value;
	let chkesFragil = document.getElementById("txtEsFragilCheck").checked ? 1 : 0;
	let txtDesdeFormula = document.getElementById("txtDesdeFormulaCheck").checked ? 1 : 0;
    let txtDescripcionEnvioCheck = document.getElementById("txtDescripcionEnvioCheck").value
	let txtPrecioFormula = document.getElementById("txtCobrarFormulaCheck").value;
	let txtMontoCadete = document.getElementById("txtPrecioCadeteCheck").value;
	let txtEmbalaje = document.getElementById("txtEmbalajeCheck").value;
	let txtTotalCheck = document.getElementById("txtTotalCheck");
	let idsAModificar = document.getElementById("idsAModificar").value;
	const shortId = generateShortId(); // Generar un nuevo ID
	if (Number(txtTotalCheck.value) === 0) {
		alert("El valor no puede ser 0")
	       return; // Detener la ejecución si el total es 0
	   }
	let memoria = {
		"idServDet": '',
		"idServicio": '',
		"lineaDetalle": 0,
		"cantidad": txtCantidad,
		"descripcionenvio": txtDescripcionEnvioCheck,
		"valorDeclarado": txtVDeclarado,
		"peso": txtPeso,
		"largo": 0,
		"ancho": 0,
		"alto": 0,
		"volumen": txtVolumen,
		"idListaPrecio":  idListaSeleccionada ?? '',
		"precioEnvio": montoParaCalculoCheck,
		"porcentajeSeguro": txtSeguro,
		"montoSeguro": txtMontoSeguro,
		"porcentajeDto": txtDescuento,
		"montoDescuento": txtMontoDescuento,
		"montoIva": txtMontoIva,
		"porcentajeIva": txtIva,
		"empresa": idEmpresa,
		"bultos": Number(txtCantidadBultos),
		"descripcion":  txtDescripcionEnvioCheck,
		"nrorecibo": "",
		"total": Number(txtTotalCheck.value),
		"totalcompleto": Number(txtTotalCheck.value) * Number(txtCantidadBultos),
		"tmag": tm,
		"idlistapeso": idListaSelectPesoCheck,
		"idlistavalor": idListaSelectValorCheck,
		"idlistavol": idListaSelectVolumenCheck,
		"idlistaformula": idListaSelectFormula ?? "formula",
		"preciopeso": (txtCobrarPesoCheck && txtCobrarPesoCheck.selectedIndex >= 0) ?
			txtCobrarPesoCheck.options[txtCobrarPesoCheck.selectedIndex].text : "0",

		"preciovol": (txtCobrarVolCheck && txtCobrarVolCheck.selectedIndex >= 0) ?
			txtCobrarVolCheck.options[txtCobrarVolCheck.selectedIndex].text : "0",

		"preciovalor": (txtCobrarValorCheck && txtCobrarValorCheck.selectedIndex >= 0) ?
			txtCobrarValorCheck.options[txtCobrarValorCheck.selectedIndex].text : "0",

		"preciomanual": txtPrecioManual,
		"esFragil": chkesFragil,
		"esFormula": txtDesdeFormula,
		"precioformula": txtPrecioFormula,
		"montoCadete": txtMontoCadete,
		"txtClienteOrigenSelected": "",
		"idClienteOrigen": "",
		"montoEmbalaje": txtEmbalaje,
		"tipocadete": "Otro",
		"principalGrupo": true,
		"idGrupo": shortId,
		"idPosicion": "",
		"montoporbulto": 0
	}

	// Actualizar las IDs en el array memorias solo si es el mismo idPosicion
	memorias.forEach(item => {
		if (idsAModificar.includes(item.idPosicion)) {
			// Solo actualiza si el ítem es parte del grupo a modificar
			if (!item.principalGrupo) {
				item.idGrupo = shortId; // Asignar el nuevo ID generado
			}
		}
	});
	
	memorias.push(memoria);
	console.log(memoria);
	armarListaDetallePedido(memorias);
};


/**
* Valida que todos los campos de entrada requeridos en la forma modal tienen valores.
 * Si algún campo está vacío, se mostrará un mensaje de error que indica qué campo falta.
 *
 * @return {boolean} Devuelve verdadero si todos los campos están llenos; de lo contrario, falso.
 */
function validarQueHayaDatosModal() {
	let retorno =false;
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

 if (txtCantidad === "") {
    mostrarMensajeError("cantidad");
  } else if (txtCantidadBultos === "") {
    mostrarMensajeError("cantidad de bultos");
  }
  
   else if (txtDescripcionEnvio === "") {
    mostrarMensajeError("descripcion del envio");
} 
//else if (txtVolumen === "") {
//    mostrarMensajeError("volumen");
// } 
else if (txtAlto === "") {
    mostrarMensajeError("alto");
  } else if (txtAncho === "") {
    mostrarMensajeError("ancho");
  } else if (txtLargo === "") {
    mostrarMensajeError("largo");
  } else if (txtVDeclarado === "") {
    mostrarMensajeError("valor declarado");
  } else if (txtPeso === "") {
    mostrarMensajeError("peso");
  } else if (txtDescuento === "") {
    mostrarMensajeError("descuento");
  } else if (txtMontoDescuento === "") {
    mostrarMensajeError("monto de descuento");
  } else if (txtSeguro === "") {
    mostrarMensajeError("seguro");
  } else if (txtMontoSeguro === "") {
    mostrarMensajeError("monto de seguro");
  } else if (txtTotal === "") {
    mostrarMensajeError("total");
  } else if (txtIva === "") {
    mostrarMensajeError("iva");
  } else if (txtMontoIva === "") {
    mostrarMensajeError("monto de iva");
  } else {
	 retorno = true; 

  }
  
  return retorno;
}

function mostrarMensajeError(campo) {
  Swal.fire({
    icon: "error",
    title: "Faltan datos",
    text: `El campo ${campo} no puede estar vacio.`,
  });
}


function forzarDosDecimales(inputBox){
	const componente = document.getElementById(inputBox.id);
    const valor = parseFloat(componente.value);
    const roundedValue = valor.toFixed(2);
    componente.value = roundedValue;
  	
}

/** 
 * FUNCION QUE BORRA LA LINEA DE DETALLE DEL SERVICIO
 */
const borrarServiceMem = (btn) => {
    let nameBtn = btn.id;
    let pos = nameBtn.split('_');
    let indice = pos[1] - 1;

    // Verifica si el elemento a eliminar es el principal en el grupo
    let itemEliminado = memorias[indice];
    let idGrupoEliminado = itemEliminado.idGrupo;
	
    if (itemEliminado.principalGrupo) {
        // Si es principal en el grupo, busca todos los ítems con el mismo idGrupo y setea su idGrupo a "0"
        memorias.forEach(item => {
            if (item.idGrupo === idGrupoEliminado) {
                item.idGrupo = 0;
				item.idPosicion = generateShortId()
            }
        });
    }

    // Elimina el elemento del array
    memorias.splice(indice, 1);

    // Elimina el elemento del DOM
    armarListaDetallePedido(memorias);
    calcularTotales();
    calcularTotalPantalla();
    
    // Actualiza los checkboxes o cualquier otro estado relacionado con el grupo
    verificarBultosPorIdServDet(memorias);
};


const actualizarCheckboxesEstado = () => {
    let contadorGrupos = {};
    let checkboxesPorGrupo = {};

    // Recontar ítems por grupo
    memorias.forEach(item => {
        if (item.idGrupo) {
            if (contadorGrupos[item.idGrupo]) {
                contadorGrupos[item.idGrupo]++;
            } else {
                contadorGrupos[item.idGrupo] = 1;
                checkboxesPorGrupo[item.idGrupo] = []; // Inicializar array para el grupo
            }
        }
    });

    // Actualizar estado de checkboxes
    Object.keys(checkboxesPorGrupo).forEach(grupoId => {
        // Verificar si queda al menos un ítem principal en el grupo
        const hayPrincipal = memorias.some(item => item.idGrupo === grupoId && item.principalGrupo);

        if (!hayPrincipal && contadorGrupos[grupoId] > 1) {
            // Si no queda ningún ítem principal y hay más de un ítem en el grupo, habilita todos los checkboxes
            checkboxesPorGrupo[grupoId].forEach(cb => {
                cb.disabled = false
                cb.checked = false
                console.log(`Checkbox habilitado para idGrupo: ${grupoId}`);
                                console.log(cb);
            });
        } else if (contadorGrupos[grupoId] >= 1 && grupoId !== "0") {
            // Si queda al menos un ítem principal, asegúrate de que los checkboxes se deshabiliten
            checkboxesPorGrupo[grupoId].forEach(cb => {
                cb.disabled = true;
                console.log(`Checkbox deshabilitado para idGrupo: ${grupoId}`);
            });
        }
    });
}


/**
 * FUNCION QUE SE EJECUTA ANTES QUE SE MUESTRE EL MODAL DE MODIFICACION DE ITEMS
 * DEL SERVICIO
 */
const editarServiceMem=(btn) => {
	let nameBtn = btn.id;
	let pos = nameBtn.split('_');
	let indice = pos[1]-1;

	tipoAbmModalDetalleServ = "M";
		
	
	blanquearDatosDetalle();
	asignarValoresDeMemoria(indice);
	
	if(tipoABM=='A'){
		console.log(memorias[indice]);
	}else{
		console.log(memorias[indice]);
	}
	
	
}


//FUNCION QUE ASIGNA A LA PANTALLA DE EDICION LOS VALORES DESDE LA 
//MEMORIA.
function asignarValoresDeMemoria(i){
	
	let txtCantidad = document.getElementById("txtCantidad");
  	let txtCantidadBultos = document.getElementById("txtCantidadBultos");
  	let txtDescripcionEnvio = document.getElementById("txtDescripcionEnvio");
  	let nrorecibo = document.getElementById("nrorecibo")
  	let txtEsFragil = document.getElementById("txtEsFragil");
  	let txtEsFormula = document.getElementById("txtDesdeFormula");
  	let txtEmbalaje = document.getElementById("txtEmbalaje")
  	let txtVolumen = document.getElementById("txtVolumen");
  	let txtAlto = document.getElementById("txtAlto");
  	let txtAncho = document.getElementById("txtAncho");
  	let txtLargo = document.getElementById("txtLargo");
  	let txtVDeclarado = document.getElementById("txtVDeclarado");
  	let txtPeso = document.getElementById("txtPeso");
  	
  	let selectCobrarPeso = document.getElementById('txtCobrarPeso');
  	let selectCobrarVolumen = document.getElementById('txtCobrarVol');
  	let selectCobrarValor = document.getElementById('txtCobrarValor');
  	let selectCobrarManual = document.getElementById('txtCobrarMan');
  	let txtFormulasTraidasFetch = document.getElementById("txtFormulasTraidasFetch")
  	
  	let helperListaPeso = document.getElementById('descripcionListaPeso');
  	let helperListaVolumen = document.getElementById('listaPrecioVol');
  	let helperListaValor = document.getElementById('listaPrecioValor');
  	
  
  	let txtDescuento = document.getElementById("txtDescuento");
  	let txtMontoDescuento = document.getElementById("txtMontoDescuento");
  	let txtSeguro = document.getElementById("txtSeguro");
  	let txtMontoSeguro = document.getElementById("txtMontoSeguro");
  	let txtTotal = document.getElementById("txtTotal");
  	let txtIva = document.getElementById("txtIva");
  	let txtMontoIva = document.getElementById("txtMontoIva");
  	let txtCobrarFormula = document.getElementById("txtCobrarFormula")
  	let txtPrecioCadete = document.getElementById("txtPrecioCadete")
  	let txtClienteOrigenSelected = document.getElementById("txtClienteOrigenSelected")
 	auxPosArray=i;
 	let tipoCadete = document.getElementById("tipoCadete")
 	let idClienteOrigen = document.getElementById("idClienteOrigen")
   	let chkMontoPorBulto = document.getElementById("chkMontoPorBulto");

   	
   	
   	//Aqui deberia cargar los valores actuales que tiene.
   	let optionElementPeso = document.createElement('option');
   	optionElementPeso.value=memorias[i].preciopeso;
	optionElementPeso.text =memorias[i].preciopeso; 
//   	
	selectCobrarPeso.appendChild(optionElementPeso);
	idListaSelectPeso = memorias[i].idlistapeso;
	escribirHelperListaPreciosById(helperListaPeso, memorias[i].idlistapeso );
//   	
   	let optionElementValor = document.createElement('option');
	 	optionElementValor.value=memorias[i].preciovalor;
	   	optionElementValor.text = memorias[i].preciovalor;
//     	
	   	selectCobrarValor.appendChild(optionElementValor);
	   	idListaSelectValor = memorias[i].idlistavalor;
	   	escribirHelperListaPreciosById(helperListaValor, memorias[i].idlistavalor );
//   	

  	let optionExists = Array.from(txtFormulasTraidasFetch.options).some(option => option.value === memorias[i].precioformula);
  
  	// limpiarClienteOrigen.addEventListener("click", ()=>{
	//
	// 	document.getElementById("txtClienteOrigenSelected").value=""
	// 	document.getElementById("idClienteOrigen").value=""
	// 	memorias[i].idClienteOrigen=""
	// 	memorias[i].txtClienteOrigenSelected=""
	// })

    if (optionExists) {
        let optionElementForm = document.createElement('option');
        optionElementForm.value = memorias[i].precioformula;
        optionElementForm.text = memorias[i].precioformula;
        txtFormulasTraidasFetch.appendChild(optionElementForm);
    }

    idListaSelectFormula = memorias[i].idlistaformula;
    txtFormulasTraidasFetch.value = memorias[i].precioformula;



   	let optionElementVolumen = document.createElement('option');
	   	optionElementVolumen.text = memorias[i].preciovol;
	   	optionElementVolumen.value=i;
//   	
 	  	selectCobrarVolumen.appendChild(optionElementVolumen);
 	  	idListaSelectVolumen = memorias[i].idlistavol
 	  	escribirHelperListaPreciosById(helperListaVolumen, memorias[i].idlistavol);
   	
   		selectCobrarManual.value=memorias[i].preciomanual;
	// Redondear el valor a dos decimales
	txtCobrarFormula.value = parseFloat(memorias[i].precioformula).toFixed(2);

  	txtDescripcionEnvio.value = memorias[i].descripcion;
  	nrorecibo.value = memorias[i].nrorecibo
	if(memorias[i].despachandose >= 1){
		txtCantidad.value = memorias[i].cantidad;
		txtCantidad.disabled = true;
		txtCantidadBultos.value=memorias[i].bultos;
		txtCantidadBultos.disabled = true;

	}
	else{
		txtCantidad.value = memorias[i].cantidad;
		txtCantidadBultos.value=memorias[i].bultos;
	}
  	
  	txtEsFragil.checked = memorias[i].esFragil==1?true:false;
  	txtEsFormula.checked = memorias[i].esFormula==1?true:false;
	chkMontoPorBulto.checked = memorias[i].montoporbulto==1?true:false;

	if(memorias[i].largo==0 && memorias[i].ancho==0 && memorias[i].alto==0 && memorias[i].volumen>0) {
		chkValidarVolumen.checked = false;

	}else{
			chkValidarVolumen.checked = true;
		}

	manejarCambioCheckBoxVolumen();

  	txtEmbalaje.value = memorias[i].montoEmbalaje
  	txtPeso.value = memorias[i].peso;
  	txtLargo.value = memorias[i].largo;
  	txtAncho.value = memorias[i].ancho;
  	txtAlto.value = memorias[i].alto;
  	txtVolumen.value = memorias[i].volumen;
  	txtVDeclarado.value = memorias[i].valorDeclarado;
  	txtClienteOrigenSelected.value=memorias[i].txtClienteOrigenSelected
  	idClienteOrigen.value=memorias[i].idClienteOrigen
  	 tipoCadete.options[document.getElementById("tipoCadete").selectedIndex].text=memorias[i].tipocadete

  	
  	idListaSeleccionada = memorias[i].idListaPrecio;
  	
  	
  	
  	if(idListaSeleccionada=="MANUAL"){
		  if (memorias[i].preciomanual > 0){
		   	let chkManual = document.getElementById('checkManual');
				if(chkManual){
					chkManual.checked = true;
				}
			}
	  } else {
  	
	  	if(idListaSeleccionada==memorias[i].idlistapeso){
			 let chkPeso = document.getElementById('checkPeso');
			  if(chkPeso){
				chkPeso.checked = true;
			  }
			  
		  }else if (idListaSeleccionada == memorias[i].idlistavalor){
			  let chkValor = document.getElementById('checkValor');
			  if(chkValor){
				 chkValor.checked = true;
			  }
		  }else if (idListaSeleccionada == memorias[i].idlistavol){
			  let chkVolumen = document.getElementById('checkVolumen');
			  if(chkVolumen){
				 chkVolumen.checked = true;
			  }
		  }
		  else if (idListaSeleccionada == memorias[i].idlistaformula){
			  let chkfor = document.getElementById('checkFormula');
			  if(chkfor){
				 chkfor.checked = true;
			  }
		  }
	  }
	  
	  seleccionarPrecio();
	  
	  txtDescuento.value=memorias[i].porcentajeDto;
	  txtMontoDescuento.value = memorias[i].montoDescuento;
	  txtSeguro.value = memorias[i].porcentajeSeguro;
	  txtMontoSeguro.value = memorias[i].montoSeguro;
	  txtIva.value = memorias[i].porcentajeIva;
	  txtMontoIva.value=memorias[i].montoIva;
	  txtTotal.value = memorias[i].total;
  	  txtPrecioCadete.value=memorias[i].montoCadete
  	
  	if(memorias[i].campoD >= 1){
		 txtCantidad.disabled = true;
	 	 txtCantidadBultos.disabled = true;
	  	 txtDescripcionEnvio.disabled = true;
	  	 nrorecibo.disabled = true;
	  	 txtEsFragil.disabled = true;
	  	 txtVolumen.disabled = true;
	  	 txtAlto.disabled = true;
	  	 txtAncho.disabled = true;
	  	 txtLargo.disabled = true;
	  	 txtVDeclarado.disabled = true;
	  	 txtPeso.disabled = true;
		 chkMontoPorBulto.disabled = true;

	  	 txtClienteOrigenSelected.disabled = true;
	 	 tipoCadete.disabled = true;
	 	 //document.getElementById("clienteorigen").disabled=true
		 // document.getElementById("limpiarClienteOrigen").disabled=true

	}
  	
}

// Selecciona el input por su id




const calcularTotales = () => {
    let totalServicio = 0;
    let totalBultos = 0;
    let gruposSumados = new Set();

    memorias.forEach((producto) => {
        // Sumar el total del servicio normalmente
        totalServicio += producto.total;

        // Si el producto es principal en su grupo y aún no hemos sumado su grupo
        if (producto.principalGrupo && !gruposSumados.has(producto.idGrupo)) {
            totalBultos += producto.bultos;
            gruposSumados.add(producto.idGrupo);
        } 
        // Si el producto no tiene un grupo o el grupo no es principal
        else if (!producto.principalGrupo && !memorias.some(item => item.idGrupo === producto.idGrupo && item.principalGrupo)) {
            totalBultos += producto.bultos;
        }
    });

    document.getElementById("txtTotalServicio").value = totalServicio.toFixed(2);
    document.getElementById("txtTotalBultos").value = totalBultos;
};


seFracciona.addEventListener('click', function(){
	if(seFracciona.checked){
		valorSeFracciona=true;
	}
})

esMudanza.addEventListener('click', function(){
	if(esMudanza.checked){
		valorEsMudanza=true;
	}else{
		valorEsMudanza=false;
	}
})

// /**
//  * Listener que escucha el tilde de igua destino que remietente, que al tildar
//  * copia los datos de remitente a destino y al destildar los borra.
//  */
// chkOrigenIgualDestino.addEventListener('click', function(){
// 	let destino = document.getElementById('nsDestino');
//
// 	if(chkOrigenIgualDestino.checked){
// 		valorOrigenIgualDestino=true;
//
// 		if (objOrigen !== null){
//
// 			objDestino = objOrigen;
//
// 			destino.innerText = objDestino.nombre + ' ' + objDestino.calle + ' ' + objDestino.numero + ' ' + objDestino.piso +
// 				objDestino.dto + ' ' + objDestino.codPost + ' - ' + objDestino.localidad + ' - '
// 				+ objDestino.provincia + ' ' + "Telefono: " + objDestino.telefono + ' ' + objDestino.tipoDoc + ' ' + objDestino.nroDoc;
//
// 			updateSelectDestino(objDestino.codUbicacion);
// 		}
// 	}else{
// 		valorOrigenIgualDestino=false;
// 		destino.innerText = '';
// 	}
// })

chkValidarVolumen.addEventListener('click', manejarCambioCheckBoxVolumen);

function manejarCambioCheckBoxVolumen(){
	let txtAlto = document.getElementById("txtAlto");
	let txtAncho = document.getElementById("txtAncho");
	let txtLargo = document.getElementById("txtLargo");
	let txtVolumen = document.getElementById("txtVolumen");

	if(chkValidarVolumen.checked){
		valorValidarVolumen = true;
		txtVolumen.value='0';
		txtVolumen.disabled=true;

		txtAlto.disabled=false;
		txtLargo.disabled=false;
		txtAncho.disabled=false;

	}else{
		valorValidarVolumen=false;
		txtVolumen.disabled=false;
		txtAlto.disabled=true;
		txtLargo.disabled=true;
		txtAncho.disabled=true;

		txtAlto.value='0';
		txtLargo.value='0';
		txtAncho.value='0';
	}
}
	
/**
 * FUNCION QUE SE UTILIZA PARA DAR DE ALTA UN NUEVO SERVICIO
 */
function validarQueAllaOrigenDestino() {
 let nsDestino = document.getElementById("nsDestino");
 let selectUbicacionClienteOrigen = document.getElementById("selectUbicacionClienteOrigen")
 let selectUbicacionClienteDestino = document.getElementById("selectUbicacionClienteDestino")
  
  if (nsDestino.innerText == "" ||selectUbicacionClienteOrigen.value=="sin ubicacion"||selectUbicacionClienteDestino.value=="sin ubicacion") {
     Swal.fire({
  icon: 'error',
  title: 'Faltan origen o destino, o sus codigos',
  text: 'Estos datos son obligatorios'
})	
  } else {
    altaNuevoServicio();
  }
}



function validarQueAllaOrigenDestinoMod(){
  let nsDestino = document.getElementById("nsDestino");

  
  if (nsDestino.innerText == "") {
     Swal.fire({
	  icon: 'error',
	  title: 'Falta destino',
	  text: 'Estos datos son obligatorios'
	})	
  } else {
    altaNuevoServicio();
  }
	
}

function obtenerEstadoDespacho() {
    // Selecciona el input por su id
    const inputValue = document.getElementById('listaCabeceraSer').value;
    
    // Usa una expresión regular para encontrar el valor de estadoDespacho
    const estadoDespachoMatch = inputValue.match(/estadoDespacho=([A-Z])/);
    
    // Verifica si encontró el valor y lo retorna
    if (estadoDespachoMatch && estadoDespachoMatch[1]) {
        return estadoDespachoMatch[1]; // Retorna el valor de estadoDespacho
   }
}


/**
 * FUNCION QUE DA DE DALTA LOS SERVICIOS
 */
async function altaNuevoServicio(){
	
	if (tipoABM == 'A') {
		try {
			let NuevoServ = new Object();
			let NuevoDet = [];
			let det = new Object();
			let codUbicDest = document.getElementById("codUbicacionDest").textContent 
			let codUbicOr =  document.getElementById("codUbicacionOr").textContent

			let domicilioArmado = "";
			if(objOrigen.calle != null && objOrigen.calle != "") {
				domicilioArmado = objOrigen.calle;
			}
			if(objOrigen.numero != null && objOrigen.numero != ""){
				domicilioArmado = domicilioArmado +  " " + objOrigen.numero;
			}
			if(objOrigen.piso != null && objOrigen.piso != ""){
				domicilioArmado = domicilioArmado +  " " + objOrigen.piso;
			}
			if(objOrigen.dto != null && objOrigen.dto != ""){
				domicilioArmado = domicilioArmado +  " " + objOrigen.dto;
			}
			if(objOrigen.codPost != null && objOrigen.codPost != ""){
				domicilioArmado = domicilioArmado +  " - " + objOrigen.codPost;
			}
			if(objOrigen.localidad != null && objOrigen.localidad != ""){
				domicilioArmado = domicilioArmado +  " - " + objOrigen.localidad;
			}
			if(objOrigen.barrio != null && objOrigen.barrio != ""){
				domicilioArmado = domicilioArmado +  " - " + objOrigen.barrio;
			}
			if(objOrigen.provincia != null && objOrigen.provincia != ""){
				domicilioArmado = domicilioArmado +  " - " + objOrigen.provincia;
			}
			if(objOrigen.pais != null && objOrigen.pais != ""){
				domicilioArmado = domicilioArmado +  " - " + objOrigen.pais;
			}

			//	if(tipoABM=="A"){
			NuevoServ.idservicio = '',
				NuevoServ.nroservicio = '',
				NuevoServ.idclienteremite = objOrigen.idCliente,
				NuevoServ.nombreclienteremite = objOrigen.nombre,
				NuevoServ.apellidoclienteremite = objOrigen.apellido,
				//Posicion 2 al hacer split por "-" es el barrio
				NuevoServ.domicilioclienteremite = domicilioArmado,
				NuevoServ.emailclienteremite = objOrigen.email,
				NuevoServ.telefonoclienteremite = objOrigen.telefono,
				NuevoServ.idubicacionclienteremite = objOrigen.idubicacion,
				NuevoServ.idclientedestino = objDestino.idCliente,
				NuevoServ.nombreclientedestino = objDestino.nombre,
				NuevoServ.apellidoclientedestino = objDestino.apellido,
				//modificar y poner barrio aca cuando funcione 
				NuevoServ.domicilioclientedestino = objDestino.calle + ' ' + objDestino.numero + ' ' + objDestino.piso + objDestino.dto + ' - ' + objDestino.localidad + ' - ' + objDestino.barrio + ' - ' + objDestino.provincia + ' - ' + objDestino.pais,
				NuevoServ.emailclientedestino = objDestino.email,
				NuevoServ.telefonoclientedestino = objDestino.telefono,
				NuevoServ.idubicaciondestino = objDestino.ubicacion,
				NuevoServ.sefracciona = valorSeFracciona,
				NuevoServ.esmudanza = valorEsMudanza,
				NuevoServ.estadodespacho = "P",
				NuevoServ.estadocobro = "0",
				NuevoServ.nota = document.getElementById("nota").value,
				NuevoServ.iduser = mnuIdUser,
				NuevoServ.idempresa = idEmpresa,
				NuevoServ.alicdescuento = document.getElementById('txtDescuentoPantalla').value,
				NuevoServ.montodescuento = document.getElementById('txtMontoDescuentoPantalla').value,
				NuevoServ.alicseguro = document.getElementById('txtSeguroPantalla').value,
				NuevoServ.montoseguro = totalMontoDeSeguroParaCabecera,
				NuevoServ.aliciva = document.getElementById('txtIvaPantalla').value,
				NuevoServ.montoiva = document.getElementById('txtMontoIvaPantalla').value,
				NuevoServ.montoservicio = document.getElementById('txtTotalServicio').value,
				NuevoServ.cantbultos = document.getElementById('txtTotalBultos').value,
				NuevoServ.montototal = document.getElementById('txtTotalCobrar').value;
				NuevoServ.fecha = "";
				NuevoServ.codigoRecorrido = codUbicOr + codUbicDest 
				
			//	}else{
			//Asignar fecha de pantalla
			//NuevoServ.fecha=document.getElementById
			//		NuevoServ.idservicio = document.getElementById('') ,
			//		NuevoServ.nroservicio = document.getElementById('') ,
			//	}
			
			console.log(memorias);
			
			memorias.forEach((element) => {
				//if(tipoABM == 'A') {
				const det = {}; // Creamos un nuevo objeto en cada iteración

				// Asignamos los valores del elemento actual a det
				det.idServDet = element.idServDet;
				det.idServicio = element.idServicio;
				det.lineaDetalle = element.lineaDetalle;
				det.cantidad = element.cantidad;
				det.referencia = element.tmag;
				det.descripcionenvio = element.descripcion;
				det.valordeclarado = element.valorDeclarado;
				det.peso = element.peso;
				det.largo = element.largo;
				det.ancho = element.ancho;
				det.alto = element.alto;
				det.volumen = element.volumen;
				det.idlistaprecio = element.idListaPrecio;
				det.precioenvio = element.precioEnvio;
				det.porcentajeseguro = element.porcentajeSeguro;
				det.montoseguro = element.montoSeguro;
				det.porcentajedto = element.porcentajeDto;
				det.montodescuento = element.montoDescuento;
				det.porcentajeiva = element.porcentajeIva;
				det.montoiva = element.montoIva;
				det.montototal = element.total;
				det.sedespacho = 0;
				det.secobro = 0;
				det.empresa = element.empresa;
				det.idlistapeso = element.idlistapeso;
				det.idlistaformula = element.idlistaformula
				det.idlistavol = element.idlistavol;
				det.idlistavalor =  element.idlistavalor;
				det.preciopeso = element.preciopeso;
				det.preciovol = element.preciovol;
				det.preciovalor = element.preciovalor;
				det.precioformula = element.precioformula
				det.cantbultos = element.bultos;
				det.preciomanual = element.preciomanual;
				det.esfragil = element.esFragil;
				det.montocadete = element.montoCadete;
				det.nrocomprobante = element.nrorecibo;
				det.totalcompleto = element.totalcompleto;
				det.nombreclienteremite = element.txtClienteOrigenSelected;
				det.idclienteremite = '-';
				det.montoembalaje = element.montoEmbalaje;
				det.tipocadete = element.tipocadete;
				det.principalengrupo = element.principalGrupo;
				det.idgrupo = element.idGrupo;
				det.idposicion = element.idPosicion;
				det.montoporbulto = element.montoporbulto;

				//			} else {
				//				det.idServDet = element.idServDet;
				//			}
				NuevoDet.push(det); // Agregamos el objeto det al array NuevoDet
			});

			let jsonData = {
				servicio: NuevoServ,
				servicioDet: NuevoDet
			};


			//miro el json data y trae mal los datos

			let response = await fetch('/sirpla-transporte/sirplaTransporteServletServicio?accion=ALTASERVICIO', {
				method: 'POST',
				headers: {
					'Accept': 'application/json',
					'Content-type': 'application/json'
				},
				body: JSON.stringify(jsonData)
			})

			let dato = await response.json();
			if (dato) {
				console.log("todo correcto")
			}


		} catch (error) {
			console.error(error);
		}
		finally {
			setTimeout(function() {
				window.location.href = "/sirpla-transporte/sirplaTransporteServletServicio?accion=LISTARSERVICIOS&usuario=" + mnuIdUser
			}, 2000)
		}


	}
	else {
		try {

			let NuevoServ = new Object();
			let NuevoDet = [];
			let det = new Object();
			let numeroServicio = document.getElementById("numeroServicio").innerText
			let fecha = document.getElementById("fecha").innerText
			let idServ = document.getElementById("idServicio").value

			let callemodOri=document.getElementById("callemodOri").value;
			let numeroModOri=document.getElementById("numeromodOri").value;
			let pisomodOri=document.getElementById("pisomodOri").value;
			let dtoModOri=document.getElementById("dtomodOri").value;
			let localidadmodOri=document.getElementById("locmodOri").value;
			let provinciamodOri=document.getElementById("provmodOri").value;
			let barriomodOri=document.getElementById("barrioOri").value;
			let paismodOri=document.getElementById("paismodOri").value;
			
			let callemodDes = document.getElementById("callemodDes").value
			let numeromodDes = document.getElementById("numeromodDes").value
			let pisomodDes = document.getElementById("pisomodDes").value
			let dtomodDes = document.getElementById("dtomodDes").value
			let locmodDes = document.getElementById("locmodDes").value
			let provmodDes = document.getElementById("provmodDes").value
			let paismodDes = document.getElementById("paismodDes").value
			let barrioDes = document.getElementById("barrioDes").value;
			let estd = obtenerEstadoDespacho()
			NuevoServ.idservicio = idServ,
				NuevoServ.nroservicio = numeroServicio,
				NuevoServ.idclienteremite =document.getElementById("idmodOri").value,
				NuevoServ.nombreclienteremite = document.getElementById("nombremodOri").value,
				NuevoServ.apellidoclienteremite = document.getElementById("apellidomodOri").value,
				NuevoServ.domicilioclienteremite = callemodOri + ' ' + numeromodOri + ' ' + pisomodOri + dtomodOri + ' - ' + locmodOri + ' - ' + barrioOri + ' - ' + provmodOri + ' - ' + paismodOri,
				NuevoServ.emailclienteremite = "a",
				NuevoServ.telefonoclienteremite ="a",
				NuevoServ.idubicacionclienteremite ="a",
				NuevoServ.idclientedestino = document.getElementById('idmodDes').value,
				NuevoServ.nombreclientedestino = document.getElementById('nombremodDes').value,
				NuevoServ.apellidoclientedestino = document.getElementById('apellidomodDes').value,
				NuevoServ.domicilioclientedestino = callemodDes + ' ' + numeromodDes + ' ' + pisomodDes + dtomodDes + ' - ' + locmodDes + ' - ' + barrioDes + ' - ' + provmodDes + ' - ' + paismodDes,
				NuevoServ.emailclientedestino = document.getElementById("emailmodDes").value,
				NuevoServ.telefonoclientedestino = document.getElementById("telefmodDes").value,
				NuevoServ.idubicaciondestino = document.getElementById("idUbicacionDestino").value,
				NuevoServ.sefracciona = valorSeFracciona,
				NuevoServ.esmudanza = valorEsMudanza,
				NuevoServ.estadodespacho = "P",
				NuevoServ.estadocobro = "0",
				NuevoServ.nota = document.getElementById("nota").value,
				NuevoServ.iduser = mnuIdUser,
				NuevoServ.idempresa = idEmpresa,
				NuevoServ.alicdescuento = document.getElementById('txtDescuentoPantalla').value,
				NuevoServ.montodescuento = document.getElementById('txtMontoDescuentoPantalla').value,
				NuevoServ.alicseguro = document.getElementById('txtSeguroPantalla').value,
				NuevoServ.montoseguro = totalMontoDeSeguroParaCabecera,
				NuevoServ.aliciva = document.getElementById('txtIvaPantalla').value,
				NuevoServ.montoiva = document.getElementById('txtMontoIvaPantalla').value,
				NuevoServ.montoservicio = document.getElementById('txtTotalServicio').value,
				NuevoServ.cantbultos = document.getElementById('txtTotalBultos').value,
				NuevoServ.montototal = document.getElementById('txtTotalCobrar').value;
				NuevoServ.codigoRecorrido = document.getElementById("codigoRecorrido").textContent
				//NuevoServ.estadodespacho = estd
			NuevoServ.fecha = fecha

			memorias.forEach((element) => {
				const det = {}; // Creamos un nuevo objeto en cada iteración

				// Asignamos los valores del elemento actual a det
				det.idServDet = element.idServDet;
				   det.idServicio = element.idServicio;
				   det.lineaDetalle = element.lineaDetalle;
				   det.cantidad = element.cantidad;
				   det.referencia = element.tmag;
				   det.descripcionenvio = element.descripcion;
				   det.valordeclarado = element.valorDeclarado;
				   det.peso = element.peso;
				   det.largo = element.largo;
				   det.ancho = element.ancho;
				   det.alto = element.alto;
				   det.volumen = element.volumen;
				   det.idlistaprecio = element.idListaPrecio;
				   det.precioenvio = element.precioEnvio !== undefined ? element.precioEnvio : element.total; // Usa precioEnvio si está definido, sino total
				   det.porcentajeseguro = element.porcentajeSeguro;
				   det.montoseguro = element.montoSeguro;
				   det.porcentajedto = element.porcentajeDto;
				   det.montodescuento = element.montoDescuento;
				   det.porcentajeiva = element.porcentajeIva;
				   det.montoiva = element.montoIva;
				   det.montototal = element.total;
				   det.sedespacho = 0;
				   det.secobro = 0;
				   det.empresa = element.empresa;
				   det.idlistapeso = element.idlistapeso;
				   det.idlistaformula = element.idlistaformula;
				   det.idlistavol = element.idlistavol;
				   det.idlistavalor = element.idlistavalor;
				   det.preciopeso = element.preciopeso;
				   det.preciovol = element.preciovol;
				   det.preciovalor = element.preciovalor;
				   det.precioformula = element.precioformula;
				   det.cantbultos = element.bultos;
				   det.preciomanual = element.preciomanual;
				   det.esfragil = element.esFragil;
				   det.montocadete = element.montoCadete;
				   det.nrocomprobante = element.nrorecibo;
				   det.totalcompleto = element.totalcompleto;
				   det.nombreclienteremite = element.txtClienteOrigenSelected;
				   det.idclienteremite = element.idClienteOrigen ?? "-";
				   det.montoembalaje = element.montoEmbalaje;
				   det.tipocadete = element.tipocadete;
				   det.principalengrupo = element.principalGrupo;
				   det.idgrupo = element.idGrupo;
				   det.campoP = element.campoP;
				   det.campoR = element.campoR;
				   det.campoD = element.campoD;
				   det.campoC = element.campoC;
				   det.montoporbulto = element.montoporbulto;


				

				NuevoDet.push(det); // Agregamos el objeto det al array NuevoDet
			});

			let jsonData = {
				servicio: NuevoServ,
				servicioDet: NuevoDet,
				bultos: bultos
			};


			//miro el json data y trae mal los datos

			let response = await fetch('/sirpla-transporte/sirplaTransporteServletServicio?accion=EDICIONERVICIO', {
				method: 'POST',
				headers: {
					'Accept': 'application/json',
					'Content-type': 'application/json'
				},
				body: JSON.stringify(jsonData)
			})

			let dato = await response.json();
			if (dato) {
				console.log("todo correcto")
			}


		} catch (error) {
			console.error(error);
		}
		finally {
			setTimeout(function() {
				window.location.href = "/sirpla-transporte/sirplaTransporteServletServicio?accion=LISTARSERVICIOS&usuario=" + mnuIdUser
			}, 2000)
		}
	}
}

const notanueva = () =>{
	if (tipoABM === "M") {
		if(alf.length>1){
			const notaElement  = document.getElementById("notaAlevantar")
			notaElement.value=alf	
		}else{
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
	}
}

async function alCargar() {
  console.log(tipoABM);

  let datosDesdeServidor;

//  if (tipoABM == "M" || tipoABM=="D") {
//    if (seFracciona.checked) {
      let idServicio = document.getElementById("idServicio").value;
      let strCadena = `/sirpla-transporte/sirplaTransporteServletServicio?accion=MOSTRARBULTOSPORESTADO&id=${idServicio}`;
      let respuesta = await fetch(strCadena);
      datosDesdeServidor = await respuesta.json();
	  
	  let strCadenaB = `/sirpla-transporte/sirplaTransporteServletServicio?accion=TRAERBULTOS&id=${idServicio}`;
	      let respuestaB = await fetch(strCadenaB);
		  let respuestaBultos = respuestaB.json()
		  respuestaBultos		  .then((resultado) => {
		   bultos = resultado
		  });
//    } else {
//		let listaDetServ = document.getElementById('listaServDet').value;
//
//      let listaDetServReemplazada = listaDetServ.replace(/'/g, "\"");
//
//      // Parsear el JSON reemplazado en un array de objetos JavaScript
//      datosDesdeServidor = JSON.parse(listaDetServReemplazada);
//    }

    // Modificar las claves en los objetos obtenidos desde el servidor
    datosDesdeServidor = datosDesdeServidor.map(obj => {
				obj["idPosicion"] = generateShortId();

      if ("cantbultos" in obj) {
        obj["bultos"] = obj["cantbultos"];
        delete obj["cantbultos"];
      }
      
      if ("encamino" in obj) {
        obj["campoC"] = obj["encamino"];
        delete obj["encamino"];
      }
      
      if ("realizados" in obj) {
        obj["campoR"] = obj["realizados"];
        delete obj["realizados"];
      }
      if ("pendientes" in obj) {
        obj["campoP"] = obj["pendientes"];
        delete obj["pendientes"];
      }
      if ("despachandose" in obj) {
        obj["campoD"] = obj["despachandose"];
        delete obj["despachandose"];
      }
      if ("descripcionenvio" in obj) {
        obj["descripcion"] = obj["descripcionenvio"];
        delete obj["descripcionenvio"];
      }
      if ("referencia" in obj) {
        obj["tmag"] = obj["referencia"];
        delete obj["referencia"];
      }
      if ("montoTotal" in obj) {
        obj["total"] = obj["montoTotal"];
        delete obj["montoTotal"];
      }
      if ("precioPeso" in obj) {
        obj["preciopeso"] = obj["precioPeso"];
        delete obj["precioPeso"];
      }
      if ("precioValor" in obj) {
        obj["preciovalor"] = obj["precioValor"];
        delete obj["precioValor"];
      }
      if ("precioVol" in obj) {
        obj["preciovol"] = obj["precioVol"];
        delete obj["precioVol"];
      }
      if ("idListaPeso" in obj) {
        obj["idlistapeso"] = obj["idListaPeso"];
        delete obj["idListaPeso"];
      }
      if ("idListaVol" in obj) {
        obj["idlistavol"] = obj["idListaVol"];
        delete obj["idListaVol"];
      }
      if ("idListaValor" in obj) {
        obj["idlistavalor"] = obj["idListaValor"];
        delete obj["idListaValor"];
      }
      if ("idListaFormula" in obj) {
        obj["idlistaformula"] = obj["idListaFormula"];
        delete obj["idListaFormula"];
      }
      if ("porcentajeiva" in obj) {
        obj["porcentajeIva"] = obj["porcentajeiva"];
        delete obj["porcentajeiva"];
      }
      if ("precioFormula" in obj) {
        obj["precioformula"] = obj["precioFormula"];
        delete obj["precioFormula"];
      }
      if ("montoiva" in obj) {
        obj["montoIva"] = obj["montoiva"];
        delete obj["montoiva"];
      }
      if ("idClienteOrigen" in obj) {
        obj["idClienteRemite"] = obj["idClienteOrigen"];
        delete obj["idClienteOrigen"];
      }
      if ("nombreClienteRemite" in obj) {
        obj["txtClienteOrigenSelected"] = obj["nombreClienteRemite"];
        delete obj["nombreClienteRemite"];
      }
      if ("principalengrupo" in obj) {
        obj["principalGrupo"] = obj["principalengrupo"];
        delete obj["principalengrupo"];
      }
      if ("montoembalaje" in obj) {
        obj["montoEmbalaje"] = obj["montoembalaje"];
        delete obj["montoembalaje"];
      }
      if ("nroComprobante" in obj) {
        obj["nrorecibo"] = obj["nroComprobante"];
        delete obj["nroComprobante"];
      }
	  // if("montoporbulto" in obj){
		//   obj["montoporbulto"] = obj["montoporbulto"];
		//   delete obj["montoporbulto"];
	  // }
      
      return obj;
    });

    if (typeof memorias === 'undefined') {
      // Si `memorias` no tiene datos, asigna el array parseado directamente
      memorias = datosDesdeServidor;
    } else {
      // Si `memorias` ya tiene datos, agrega los nuevos datos al final del array
      memorias.push(...datosDesdeServidor);
    }

    // Llama a la función para armar la lista
    armarListaDetallePedido(memorias);
  }
//}

// Función para inicializar los campos del modal de cálculo de precios check
function initModalCalculoPrecioCheck() {
	// Inicializar los desplegables con valor 0
	if (document.getElementById("txtCobrarPesoCheck")) {
		document.getElementById("txtCobrarPesoCheck").value = "0";
	}
	if (document.getElementById("txtCobrarVolCheck")) {
		document.getElementById("txtCobrarVolCheck").value = "0";
	}
	if (document.getElementById("txtCobrarValorCheck")) {
		document.getElementById("txtCobrarValorCheck").value = "0";
	}
}

// Detectar cuando se abre el modal y llamar a la función de inicialización
document.addEventListener("DOMContentLoaded", function() {
	const modalCalculoPrecioCheck = document.getElementById("modalCalculoPrecioCheck");

	if (modalCalculoPrecioCheck) {
		// Usando el evento 'show.bs.modal' de Bootstrap para detectar cuando se abre el modal
		$(modalCalculoPrecioCheck).on('show.bs.modal', function() {
			initModalCalculoPrecioCheck();
		});
	}
});

