		let contFila = 1;
	var auxIdListaPrecio = document.getElementById('idListaPrecioListaPrincipal');
	let inputPorcentaje = document.getElementById("inputPorcentaje")
	let inputMonto = document.getElementById("inputMonto")
	let btnPrecioAct = document.getElementById("btnPrecioAct")
	var listaPrecioTipoABM01 = document.getElementById('tipoABMFichaCabecera').value;
	var campoConfirmacion = document.getElementById('campoConfirmacion')
	let precio = document.getElementById('txtPrecio').value;
	console.log(precio)
	
	let auxData = [];
	let auxDataClon = [];
	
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
  
	function manejarCheckboxClick(checkbox) {
    var otroCheckboxId = checkbox.id === 'chkEsFormula' ? 'chkSirveCalculo' : 'chkEsFormula';
    var otroCheckbox = document.getElementById(otroCheckboxId);

    if (checkbox.checked) {
        // Si se marca uno, desmarca el otro
        otroCheckbox.checked = false;
       
    }
}

// Agregar evento onclick a los checkboxes
document.getElementById('chkEsFormula').addEventListener('click', function() {
    manejarCheckboxClick(this);
});

document.getElementById('chkSirveCalculo').addEventListener('click', function() {
    manejarCheckboxClick(this);
});



/**
 * Funcion que actualiza masivamente el precio de la lista de precios detalle
 */
	
  btnPrecioAct.addEventListener("click",async ()=>{
	let tipoActualizacion;
	
	let montoNum = inputMonto.value
	let porcNum = inputPorcentaje.value
//	let indiceLlamador = document.getElementById('mactlpIndice');
//	let btnQueMeInteresa = document.getElementById('btnMostrarDetalle_' + indiceLlamador.value);
//	
	
	let cadena = '';
	let obj ={
		id:auxData.idListaPrecio,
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
			"id": `${auxData.idListaPrecio}`,
			"t":  `${obj.t}`,
			"v":  `${obj.v}`
		}
		let respuesta= await fetch(cadena, {method:'POST', headers:{'Accept':'application/json', 'Content-type':'application/json'},body:JSON.stringify(jsonObj)})
		//linea aabajo no se si bien. 
		dato = await respuesta.json(obj);
		if(dato){ 
			
			mostrarDetalleLista(auxData,usuarioLogin);
			
		}
		
	}
	
	
})

function formatearFecha(fecha) {
    // Intentar formatear la fecha manualmente
    const resultadoFormatoManual = formateo(fecha);
    if (resultadoFormatoManual !== null) {
        return resultadoFormatoManual;
    }
    
    // Si el formato manual falla, intentar con la API de fechas
    const resultadoFormatoApi = formatearFechaApi(fecha);
    if (resultadoFormatoApi !== null) {
        return resultadoFormatoApi;
    }
    
    // Si la API de fechas falla, intentar con la tercera función
    const resultadoFormatoFechaa = formatearFechaa(fecha);
    if (resultadoFormatoFechaa !== null) {
        return resultadoFormatoFechaa;
    }
    
    // Si ninguno de los métodos anteriores tiene éxito, devolver null
    return null;
}


function formatearFechaApi(fecha) {
  const { parse, format } = window.dateFns;

  // Array de formatos aceptados para el mes
  const formatosMes = ['LLL. dd, yyyy', 'LLL dd, yyyy'];

  // Intentar analizar la fecha con cada formato de mes
  let fechaAnalizada;
  for (const formatoMes of formatosMes) {
    fechaAnalizada = parse(fecha, formatoMes, new Date());
    if (fechaAnalizada.toString() !== 'Invalid Date') {
      // Si se pudo analizar la fecha, salir del bucle
      break;
    }
  }

  if (fechaAnalizada.toString() === 'Invalid Date') {
    console.error('No se pudo analizar la fecha:', fecha);
    return null;
  }

  // Formatear la fecha en el formato deseado (YYYY-MM-DD)
  const fechaFormateada = format(fechaAnalizada, 'yyyy-MM-dd');
  return fechaFormateada;
}

	function formatearFechaa(fecha) {
    // Extrae el día, mes y año de la cadena de fecha
    const partesFecha = fecha.split(' ');
    const mesAbreviado = partesFecha[0];
    const dia = partesFecha[1].replace(',', '');
    const anio = partesFecha[2];

    // Mapea los nombres abreviados de los meses a números de mes
    const meses = {
        "ene.": "01",
        "feb.": "02",
        "mar.": "03",
        "abr.": "04",
        "may.": "05",
        "jun.": "06",
        "jul.": "07",
        "ago.": "08",
        "sep.": "09",
        "oct.": "10",
        "nov.": "11",
        "dic.": "12"
    };

    // Verifica si el mes abreviado es válido
    if (!meses.hasOwnProperty(mesAbreviado)) {
        console.log("Mes abreviado no válido: " + mesAbreviado);
        return null;
    }
    dia = dia.padStart(2, '0');

    // Construye la fecha en el formato deseado
    const mes = meses[mesAbreviado];
    const fechaFormateada = `${anio}-${mes}-${dia}`;
    return fechaFormateada;
}

function formateo(fecha) {
    // Mapea los nombres de los meses en español e inglés, tanto completos como abreviados
    const meses = {
        "ene": "01", "ene.": "01", "enero": "01", "enero.": "01",
        "feb": "02", "feb.": "02", "febrero": "02", "febrero.": "02",
        "mar": "03", "mar.": "03", "marzo": "03", "marzo.": "03",
        "abr": "04", "abr.": "04", "abril": "04", "abril.": "04",
        "may": "05", "may.": "05", "mayo": "05", "mayo.": "05",
        "jun": "06", "jun.": "06", "junio": "06", "junio.": "06",
        "jul": "07", "jul.": "07", "julio": "07", "julio.": "07",
        "ago": "08", "ago.": "08", "agosto": "08", "agosto.": "08",
        "sep": "09", "sep.": "09", "sept": "09", "sept.": "09", "septiembre": "09", "septiembre.": "09",
        "oct": "10", "oct.": "10", "octubre": "10", "octubre.": "10",
        "nov": "11", "nov.": "11", "noviembre": "11", "noviembre.": "11",
        "dic": "12", "dic.": "12", "diciembre": "12", "diciembre.": "12",
        "jan": "01", "jan.": "01", "january": "01", "january.": "01",
        "feb": "02", "feb.": "02", "february": "02", "february.": "02",
        "mar": "03", "mar.": "03", "march": "03", "march.": "03",
        "apr": "04", "apr.": "04", "april": "04", "april.": "04",
        "may": "05", "may.": "05", "may": "05", "may.": "05",
        "jun": "06", "jun.": "06", "june": "06", "june.": "06",
        "jul": "07", "jul.": "07", "july": "07", "july.": "07",
        "aug": "08", "aug.": "08", "august": "08", "august.": "08",
        "sep": "09", "sep.": "09", "sept": "09", "sept.": "09", "september": "09", "september.": "09",
        "oct": "10", "oct.": "10", "october": "10", "october.": "10",
        "nov": "11", "nov.": "11", "november": "11", "november.": "11",
        "dec": "12", "dec.": "12", "december": "12", "december.": "12"
    };

    // Extrae el día, mes y año de la cadena de fecha
    const partesFecha = fecha.split(' ');
    let mesAbreviado = partesFecha[0].toLowerCase(); // Convertimos a minúsculas para ser insensibles a mayúsculas y minúsculas
    mesAbreviado = mesAbreviado.replace('.', ''); // Eliminamos cualquier punto al final del mes
    const dia = partesFecha[1].replace(',', '');
    const anio = partesFecha[2];

    // Verifica si el mes abreviado es válido
    if (!meses.hasOwnProperty(mesAbreviado)) {
        console.log("Mes abreviado no válido: " + mesAbreviado);
        return null;
    }

    // Agrega un cero al principio si el día solo tiene un dígito
    const diaFormateado = dia.padStart(2, '0');

    // Construye la fecha en el formato deseado
    const mes = meses[mesAbreviado];
    const fechaFormateada = `${anio}-${mes}-${diaFormateado}`;
    return fechaFormateada;
}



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
	
	function formularioModDetF() {
    let txtFormula = document.getElementById("txtFormula");

    if (txtFormula.value.trim() === '') {
        alert("Por favor, complete el campo de formula antes de continuar.");
        return false;
    }

    let formListaPrecio = document.getElementById('lpformula');
    formListaPrecio.setAttribute("action", "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=EDITARLISTAPRECIODETALLEF");
    formListaPrecio.setAttribute("method", "POST");

    let modificarBtn = document.getElementById('modificarListaPrecioDetalleF');
    modificarBtn.setAttribute('type', 'submit');
}

function formularioAltaDetF() {
    let txtFormula = document.getElementById("txtFormula");

    if (txtFormula.value.trim() === '') {
        alert("Por favor, complete el campo de formula antes de continuar.");
        return false;
    }

    

    let btnformula = document.getElementById('btnformula');
    btnformula.setAttribute('type', 'submit');
}



	let btnSubmitListaPrecioDetalleF = document.getElementById('btnformula');
	if(btnSubmitListaPrecioDetalleF){
		btnSubmitListaPrecioDetalleF.addEventListener('click', e =>{
					
					let ListaPrecioDetalle = new Object();
					AsignarValoresF(ListaPrecioDetalle);
					
					fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE',{
						method:'POST',
						headers: {
							'Accept': 'application/json',
							'Content-type': 'application/json'
						},
						body: JSON.stringify(ListaPrecioDetalle)
					}).then((response)=>response.json()	)
					.then((dato)=>{
						armarListaDetalleFormula(dato);
						}
					)
				
			
			
			
		})	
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
		let chkSirveCalculo = document.getElementById('chkSirveCalculo');
		let chkEsFormula = document.getElementById('chkEsFormula');
		let txtCodLista = document.getElementById('txtCodLista');
		 document.getElementById("valorOperativa").value="0"
 document.getElementById("valorEsFormula").value="0"
    document.getElementById("valorSirveCalculo").value="0"
		txtNombreLista.value='';
		txtFechaCreacion.value = '';
		chkEstado.checked=false;
		chkSirveCalculo.checked=false;
		chkEsFormula.checked=false;
		txtCodLista.value='';
	}
	

	//Funcion que llama al modal de lista de precio cabecera en formato edicion
	function mostrarListaPrecioCabecera(data) {
    console.log(data);

    let idListaPrecioCab = data.idListaPrecio;
    let nombreLista = data.nombreLista;
    let fechaCreacionLista = data.fechaCreacion;
    let estadoLista = data.estado;
    let usuarioLista = data.idUsuario;
    let empresaLista = data.idEmpresa;
    let ubicacionLista = data.idUbicacion;
    let esFormulaChek = data.esformula;
    let sirveCalculoChek = data.sirveCalculo;
    let codLista = data.codListaPrecio ?? "";

    listaPrecioTipoABM01 = document.getElementById('tipoABMFichaCabecera').value;
    listaPrecioTipoABM01 = "M";

    let txtIdListaPrecio = document.getElementById('idListaPrecio');
    let txtNombreLista = document.getElementById('txtNombreLista');
    let txtFechaCreacion = document.getElementById('txtFechaCreacion');
    let txtEstado = document.getElementById('chkEstado');
    let chkEsFormula = document.getElementById("chkEsFormula");
    let chkSirveCalculo = document.getElementById("chkSirveCalculo");
    let txtCodLista = document.getElementById('txtCodLista');
    txtCodLista.value = codLista;

    let valorOperativa = document.getElementById("valorOperativa");
    let valorEsFormula = document.getElementById("valorEsFormula");
    let valorSirveCalculo = document.getElementById("valorSirveCalculo");

    // Convertir los valores booleanos a cadenas "1" o "0"
    valorOperativa.value = estadoLista ? "1" : "0";
    valorEsFormula.value = esFormulaChek ? "1" : "0";
    valorSirveCalculo.value = sirveCalculoChek ? "1" : "0";

    txtIdListaPrecio.value = idListaPrecioCab;
    txtNombreLista.value = nombreLista;
    txtFechaCreacion.value = formatearFecha(fechaCreacionLista);

    if (estadoLista) {
        txtEstado.checked = true;
    } else {
        txtEstado.checked = false;
    }

    if (esFormulaChek) {
        chkEsFormula.checked = true;
    } else {
        chkEsFormula.checked = false;
    }

    if (sirveCalculoChek) {
        chkSirveCalculo.checked = true;
    } else {
        chkSirveCalculo.checked = false;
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
//	const tablaLista = document.getElementById('listaDePrecios');
//	if(tablaLista){
//		tablaLista.addEventListener('click',async (event)=>{
//		
//			if(event.target.parentNode.name == 'btnActualizarPrecio'){
//				let indice = event.target.parentNode.id.split('_');
//				let i=indice[1];
//				///toco funcion yo
//				let idLista=document.getElementById('idListaPrecio'+i);
//				idListaPrecio.value=idLista.innerText;
//			}					
//
// 		})
//	}
	
	
	async function clonarListaDePrecio(data){
		let usuario = document.getElementById('idUser').value;
		//Aqui levanto el id de la lista de precio original
		let idListaOriginal = data.idListaPrecio;
				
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
					
					auxDataClon = data;
				}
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
		
		//Obtener el idListaReceptora
		let idListaReceptora = auxDataClon.idListaPrecio;
		
		//Obtener el idLista origen para clonar
		let selectLista = document.getElementById('selectListaPrecio');	
		
		//Le paso al campo oculto en el formulario el id lista que recibe la clonacion
		let idListaClonada = document.getElementById('idListaClonada');
		idListaClonada.value = idListaReceptora;
		
//		const pos = document.getElementById('posicion');
//		let i = pos.value;
//		
//		//la lista lleva el dato del id que se selecciona de molde.
//		
//		
//		//este recibe el id de la lista cabecera
//		let idListaNueva=document.getElementById('idListaPrecio_'+i).innerText;
//		//este es el campo oculto del modal de clonacion de listas
//		
//
//		


		let formClonar = document.getElementById('frmSelectListaPrecio');
		formClonar.submit();
		
	}

	


/**
 * Funcion que arma la lista del detalle cuando se selecciona el boton de mostrar en la lista cabecera
 */
 
 const detallePreciosTable = document.getElementById('DetallePrecios');
const btnListaPrecioDetNueva = document.getElementById('btnListaPrecioDetNueva');

let originalTableHeader = null; // Variable global para almacenar la cabecera original




function mostrarDetalleLista(data, idUser) {
	restaurarCabeceraOriginal()
    let idLista = data.idListaPrecio;
    let nombreListaCabecera = data.nombreLista;
    let esformula = data.esformula;
	let modIdListaa = document.getElementById('idListaPrecioo');
console.log(idLista)
    let tituloListaDetalle = document.getElementById('tituloDetalle');
    tituloListaDetalle.innerText = "Detalle de " + nombreListaCabecera;

    
    auxIdListaPrecio.value = idLista;
    modIdListaa.value = idLista;
   
    console.log(modIdListaa)
    console.log(idLista)
    
      let retorno = false
	   fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTARDETALLES&idListaPrecio=' + idLista + '&usuario=' + idUser)
            .then((response) => response.json())
            .then((dato) => {
                console.log(dato);
                 dato.forEach((element) => {
          if (element.tipomagnitud == '4') {
	     retorno = true
        }else{
	  retorno = false
      }
    });
})
    
    if (esformula === true) {
        btnListaPrecioDetNueva.setAttribute('data-bs-target', '#modalListaPrecioFormula');
    } else {
        btnListaPrecioDetNueva.setAttribute('data-bs-target', '#modalListaPrecioDetalle');
    }

    if (esformula === false) {
        
        btnListaPrecioDetNueva.disabled = false; // Habilitar el botón

        fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTARDETALLES&idListaPrecio=' + idLista + '&usuario=' + idUser)
            .then((response) => response.json())
            .then((dato) => {
	if(retorno==true){
		            cambiarCabeceraTablaDescripcion();

		                armarListaDetalleDescripcion(dato);

	}else{
                console.log(dato);
                armarListaDetalle(dato);
                }
            });
    } else {
	limpiarCuerpoTabla()
	ocultarBtnModDetFormula()
	        fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTARDETALLES&idListaPrecio=' + idLista + '&usuario=' + idUser)
        .then((response) => response.json())
        .then((dato) => {
            console.log(dato);

            if (dato && dato.length > 0) {
                btnListaPrecioDetNueva.disabled = true;
                armarListaDetalleFormula(dato);
            } else {
                btnListaPrecioDetNueva.disabled = false;
            }

            cambiarCabeceraTabla();
        })
    }
}


function limpiarCabeceraTabla() {
    const tableHeaderRow = detallePreciosTable.querySelector('thead tr');
    tableHeaderRow.innerHTML = '';
}
function cambiarCabeceraTabla() {
    const tableHeaderRow = detallePreciosTable.querySelector('thead tr');

    // Guardar una copia de la cabecera original si aún no se ha guardado
    if (!originalTableHeader) {
        originalTableHeader = tableHeaderRow.cloneNode(true);
    }

    // Limpiar la cabecera actual
    while (tableHeaderRow.children.length > 1) {
        tableHeaderRow.removeChild(tableHeaderRow.lastElementChild);
    }

    // Establecer el texto deseado para la primera columna
    tableHeaderRow.firstElementChild.textContent = 'Descripcion';
}

function cambiarCabeceraTablaDescripcion() {
    const tableHeaderRow = detallePreciosTable.querySelector('thead tr');

    // Guardar una copia de la cabecera original si aún no se ha guardado
    if (!originalTableHeader) {
        originalTableHeader = tableHeaderRow.cloneNode(true);
    }

    // Limpiar la cabecera actual
    while (tableHeaderRow.children.length > 0) {
        tableHeaderRow.removeChild(tableHeaderRow.lastElementChild);
    }

    // Crear nuevas celdas para las columnas adicionales
    const headersToAdd = ['Descripcion', 'Precio Total'];

    headersToAdd.forEach((headerText) => {
        const newHeaderCell = document.createElement('th');
        newHeaderCell.textContent = headerText;
        tableHeaderRow.appendChild(newHeaderCell);
    });
}


// Función para restaurar la cabecera original de la tabla
function restaurarCabeceraOriginal() {

    const tableHeaderRow = detallePreciosTable.querySelector('thead tr');

    // Restaurar la cabecera original si existe una copia guardada
    if (originalTableHeader) {
        // Limpiar la cabecera actual
        while (tableHeaderRow.children.length > 1) {
            tableHeaderRow.removeChild(tableHeaderRow.lastElementChild);
        }

        // Restaurar la cabecera original
        tableHeaderRow.innerHTML = originalTableHeader.innerHTML;
    }
}

	btnNuevoDetalleLista = document.getElementById('btnListaPrecioDetNueva');
	btnNuevoDetalleLista.addEventListener('click', e => {	
		
		idListaPrecioModalDet = document.getElementById('idListaPrecioModalDet');
		idListaPrecioModalDet.value = auxIdListaPrecio.value;
	})
	
	
	//Funcion para el alta de lista de Precio Detalle.
	//Creada por ptorresi
	var btnSubmitListaPrecioDetalle = document.getElementById('submitListaPrecioDetalle');

if (btnSubmitListaPrecioDetalle) {
  btnSubmitListaPrecioDetalle.addEventListener('click', e => {
    e.preventDefault();
    e.stopPropagation();
    
    let tipoABM = document.getElementById('tipoABM').value;

    switch (tipoABM) {
      case "A":
        let ListaPrecioDetalle = {};
        AsignarValores(ListaPrecioDetalle);
        console.log(ListaPrecioDetalle);

        // Realizar la solicitud fetch para validar el tipo de magnitud
        let idListaAverificar = ListaPrecioDetalle.idListaPrecio;
        console.log(idListaAverificar);

        fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTARDETALLES&idListaPrecio=' + idListaAverificar + '&usuario=' + usuarioLogin)
          .then(response => response.json())
          .then(dato => {
            console.log(dato);
            let verificoValor = ListaPrecioDetalle.tipomagnitud;

            if (!dato || dato.length === 0) {
              if (verificoValor == 4) {
                fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE', {
                  method: 'POST',
                  headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                  },
                  body: JSON.stringify(ListaPrecioDetalle)
                })
                .then(response => response.json())
                .then(dato => {
                  cambiarCabeceraTablaDescripcion()
                  armarListaDetalleDescripcion(dato);
                  $('#modalListaPrecioDetalle').modal('hide');
                })
                .catch(error => {
                  console.error('Error al agregar detalle de lista de precios:', error);
                });

                return false;
              } else {
                fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE', {
                  method: 'POST',
                  headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                  },
                  body: JSON.stringify(ListaPrecioDetalle)
                })
                .then(response => response.json())
                .then(dato => {
                  armarListaDetalle(dato);
                  $('#modalListaPrecioDetalle').modal('hide');
                })
                .catch(error => {
                  console.error('Error al agregar detalle de lista de precios:', error);
                });

                return false;
              }
            }

            let hasTipoMagnitud4 = false;

            dato.forEach(element => {
              if (element.tipomagnitud === '4') {
                hasTipoMagnitud4 = true;
              }
            });

            if (hasTipoMagnitud4) {
              if (verificoValor === "4") {
                fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE', {
                  method: 'POST',
                  headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                  },
                  body: JSON.stringify(ListaPrecioDetalle)
                })
                .then(response => response.json())
                .then(dato => {
                  armarListaDetalleDescripcion(dato);
                  $('#modalListaPrecioDetalle').modal('hide');
                })
                .catch(error => {
                  console.error('Error al agregar detalle de lista de precios:', error);
                });
              } else {
                alert("No se puede guardar esta lista");
              }
            } else {
              if (verificoValor === "4") {
                alert("No se puede guardar esta detalle ya que no puede ser descripcion");
              } else {
                fetch('/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE', {
                  method: 'POST',
                  headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                  },
                  body: JSON.stringify(ListaPrecioDetalle)
                })
                .then(response => response.json())
                .then(dato => {
                  armarListaDetalle(dato);
                  $('#modalListaPrecioDetalle').modal('hide');
                })
                .catch(error => {
                  console.error('Error al agregar detalle de lista de precios:', error);
                });
              }
            }
          })
          .catch(error => {
            console.error('Error al obtener detalles de la lista de precios:', error);
          });
        break;

      case "M":
        // Código para el caso "M"
        break;
    }
  });
}


	
	// Función para ocultar elementos
function ocultarElementos() {
    // Ocultar elementos usando clases CSS
    document.getElementById('txtLimiteMinimo').classList.add('oculto');
    document.getElementById('txtLimiteMax').classList.add('oculto');
    document.getElementById('limax').classList.add('oculto');
    document.getElementById('limin').classList.add('oculto');

    // Desmarcar y ocultar campo Es Fragil
    const chkEsFragil = document.getElementById('chkEsFragil');
    chkEsFragil.checked = false;
    chkEsFragil.closest('.col-md-4').classList.add('oculto');

    // Modificar estilos de etiquetas <style> para mostrar elementos ocultos si es necesario
    const etiquetasEstilo = document.getElementsByTagName('style');
    for (let i = 0; i < etiquetasEstilo.length; i++) {
        let estilo = etiquetasEstilo[i];
        let css = estilo.innerHTML;

        // Reemplazar 'display: none;' por 'display: block;' en la clase .nover
        css = css.replace(/\.nover\s*\{\s*display:\s*none;\s*\}/g, '.nover { display: block; }');

        // Actualizar el contenido CSS dentro de la etiqueta <style>
        estilo.innerHTML = css;
    }
}

// Función para ocultar la fórmula y mostrar elementos ocultos
function ocultarFormula() {
    // Ocultar la fórmula y mostrar elementos ocultos
    const txtFormulaInput = document.getElementById('formula');
    txtFormulaInput.classList.add('oculto');

    // Mostrar elementos ocultos usando clases CSS
    const elementosOcultos = document.querySelectorAll('.oculto');
    elementosOcultos.forEach(elemento => {
        elemento.classList.remove('oculto');
    });

    // Modificar estilos de etiquetas <style> para ocultar elementos visibles si es necesario
    const etiquetasEstilo = document.getElementsByTagName('style');
    for (let i = 0; i < etiquetasEstilo.length; i++) {
        let estilo = etiquetasEstilo[i];
        let css = estilo.innerHTML;

        // Reemplazar 'display: block;' por 'display: none;' en la clase .nover
        css = css.replace(/\.nover\s*\{\s*display:\s*block;\s*\}/g, '.nover { display: none; }');

        // Actualizar el contenido CSS dentro de la etiqueta <style>
        estilo.innerHTML = css;
    }
}

	//Funcion que asigna el tipo abm al alta de la lista de precio detalle
	function asignarDetallesDefault(){
		        let txtFormulaInput = document.getElementById('formula');

		   document.getElementById('magnitud').addEventListener('change', function() {
        let descripcionValue = this.value;
        let txtLimiteMinimo = document.getElementById('txtLimiteMinimo');
        let txtLimiteMax = document.getElementById('txtLimiteMax');
        let chkEsFragil = document.getElementById('chkEsFragil');
        let limax = document.getElementById("limax")
        if (descripcionValue === '4') {
ocultarElementos()          
        } else {
	
	ocultarFormula()

            
        }
    }
    
    
    );
                console.log(txtFormulaInput.value)

		let tipoABM = document.getElementById('tipoABM');
		tipoABM.value = "A";
		blanquearDet();
		ocultarBtnModificarDet();
		formularioAgregarDet();
		
	}
	
	
	/**Funcion que blanquea el formulario de lista de precio detalle
	 * 
	 */
	 
	 function mostrarTodasLasOpciones() {
    let magnitud = document.getElementById('magnitud');
    Array.from(magnitud.options).forEach(option => option.hidden = false);
}
	function blanquearDet(){
		     
		     mostrarTodasLasOpciones()

		document.getElementById('idListaPrecioModalDet').value = ""
		document.getElementById('idListaPrecioDet').value = ""
		document.getElementById('txtLimiteMinimo').value = ""
		document.getElementById('txtLimiteMax').value = ""
		document.getElementById('magnitud').value = ""
				document.getElementById('magnitud').disabled = false;
		document.getElementById('txtPrecio').value = ""
		document.getElementById('chkEsFragil').check = false;
		document.getElementById('txtImpuesto1').value = 0
		document.getElementById('txtImpuesto2').value = 0
		document.getElementById('txtPrecioFinal').value = ""
		document.getElementById("formula").value=""
		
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
		let formula = document.getElementById("formula")
		console.log(formula.value)
		Det.idListaPrecioDet = idListaPrecioDet.value;
		Det.idListaPrecio = idListaPrecioModalDet.value;
		Det.limitemin = txtLimiteMinimo.value.trim() === '' ? '1' : txtLimiteMinimo.value;
		Det.limitemax = txtLimiteMaximo.value.trim() === '' ? '1' : txtLimiteMaximo.value;
		Det.tipomagnitud = magnitud.value;
		Det.precio = txtPrecio.value;
		Det.esfragil = esFragil.checked;
		Det.impuesto1 = impuesto1.value;
		Det.impuesto2 = impuesto2.value;
		Det.precioTotal = precioFinal.value;
		Det.formula = formula.value
	}
	
	
	function AsignarValoresF(Det){
		let idListaPrecioModalDet = document.getElementById('idListaPrecioo');
		let idListaPrecioDet = document.getElementById('idListaPrecioDet');
		let txtLimiteMinimo = document.getElementById('txtLimiteMinimo');
		let txtLimiteMaximo = document.getElementById('txtLimiteMax');
		let magnitud = document.getElementById('magnitud');
		let txtPrecio = document.getElementById('txtPrecio');
		let esFragil = document.getElementById('chkEsFragil');
		let impuesto1 = document.getElementById('txtImpuesto1');
		let impuesto2 = document.getElementById('txtImpuesto2');
		let precioFinal = document.getElementById('txtPrecioFinal');
		let formula = document.getElementById("txtFormula")
		
		console.log(formula.value)
		Det.idListaPrecioDet = idListaPrecioDet.value;
		Det.idListaPrecio = idListaPrecioModalDet.value;
		Det.limitemin = 0
		Det.limitemax = 0
		Det.tipomagnitud = 1
		Det.precio = 1
		Det.esfragil = esFragil.checked;
		Det.impuesto1 =1
		Det.impuesto2 = 1
		Det.precioTotal = 1
		Det.formula = formula.value
	}
	
	function limpiarCuerpoTabla() {
    const tableBody = document.getElementById("tbodyDetalle");

    // Eliminar todos los hijos del cuerpo de la tabla
    tableBody.innerHTML = '';
    
}
	function armarListaDetalleFormula(detalle){
		                btnListaPrecioDetNueva.disabled = true;

		limpiarCuerpoTabla()
		let tabla=document.getElementById('DetallePrecios');
		let tbody = document.getElementById('tbodyDetalle');
		let filas = tabla.getElementsByTagName('tr');
		
		tbody.innerHTML="";
		let iX = filas.length ;
		
		detalle.forEach(element=>{
			let nuevaFila = document.createElement('tr');
			
			//columna orden
			let nuevoMinimo = document.createElement('td');
			let textoMinimo = document.createTextNode(element.formula);
			nuevoMinimo.appendChild(textoMinimo);
			nuevoMinimo.setAttribute("data-priority","1");
			nuevoMinimo.setAttribute("id","Min_"+iX);
			nuevaFila.appendChild(nuevoMinimo);
			
			
			
			//columna idListaPrecioDet 
			let nuevoIdDet = document.createElement('td');
			let textIdDet = document.createTextNode(element.idListaPrecioDet);
			nuevoIdDet.appendChild(textIdDet);
			nuevoIdDet.className += " visually-hidden";
			nuevoIdDet.setAttribute("id","IdListaPrecioDet_"+iX);
			nuevaFila.appendChild(nuevoIdDet);
			
			//columna minimo
			
			
			//columna maximo
			
			
			//botones
			
			let botones = document.createElement("td");
			
			let botonEdit = document.createElement("i");
			botonEdit.setAttribute("class", "btn btn-light");
			botonEdit.setAttribute("id", "btnEditDetalleF_" + iX);
			botonEdit.setAttribute("name", "btnEditDetalleF");
			botonEdit.setAttribute("data-bs-toggle", "modal");
			botonEdit.setAttribute("data-bs-placement","top");			
			botonEdit.setAttribute("data-bs-target", "#modalListaPrecioFormula");
			botonEdit.setAttribute("title","Modificar Detalle");
			botonEdit.setAttribute("onclick", "mostrarEdicionDetalleFormula(this)");
			
			let nuevoIconoBotonEdit = document.createElement('i');
			nuevoIconoBotonEdit.setAttribute("class", "fa-solid fa-pen-to-square")
			
			botonEdit.appendChild(nuevoIconoBotonEdit);
			botones.appendChild(botonEdit);
			
			let botonDelete = document.createElement("i");
			botonDelete.setAttribute("class", "btn btn-light");
			botonDelete.setAttribute("id", "btnDeleteDetalle_" + iX);
			botonDelete.setAttribute("name", "btnDeleteDetalle");
			botonDelete.setAttribute("title","Borrar Detalle");
			botonDelete.setAttribute("onclick","borrarListaDetF(this)")
			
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
	
	
	
	function armarListaDetalleDescripcion(detalle){
		
		limpiarCuerpoTabla()
		let tabla=document.getElementById('DetallePrecios');
		let tbody = document.getElementById('tbodyDetalle');
		let filas = tabla.getElementsByTagName('tr');
		
		tbody.innerHTML="";
		let iX = filas.length ;
		
		detalle.forEach(element=>{
			let nuevaFila = document.createElement('tr');
			
			//columna orden
			let nuevoMinimo = document.createElement('td');
			let textoMinimo = document.createTextNode(element.formula);
			nuevoMinimo.appendChild(textoMinimo);
			nuevoMinimo.setAttribute("data-priority","1");
			nuevoMinimo.setAttribute("id","Min_"+iX);
			nuevaFila.appendChild(nuevoMinimo);
			
			let precioo = document.createElement("td")
			 let textoPrecioTotal = document.createTextNode(element.precioTotal)
			precioo.appendChild(textoPrecioTotal)
			precioo.setAttribute("id","precioTotal_"+iX);		
			nuevaFila.appendChild(precioo)
			
			let nuevoPrecio = document.createElement("td")
			let textoPrecio = document.createTextNode(element.precio)
			nuevoPrecio.appendChild(textoPrecio)
			nuevoPrecio.className += "visually-hidden"
			nuevoPrecio.setAttribute("id","precio_"+iX);
			nuevaFila.appendChild(nuevoPrecio)
			
			//columna idListaPrecioDet 
			let nuevoIdDet = document.createElement('td');
			let textIdDet = document.createTextNode(element.idListaPrecioDet);
			nuevoIdDet.appendChild(textIdDet);
			nuevoIdDet.className += " visually-hidden";
			nuevoIdDet.setAttribute("id","IdListaPrecioDet_"+iX);
			nuevaFila.appendChild(nuevoIdDet);
			
			
			
			
			
			
			//columna minimo
			
			
			//columna maximo
			 let nuevoTipo = document.createElement("td")
			let auxTexto
			switch(element.tipomagnitud){
				case '1': //volumen
					auxTexto="Volumen"
				break;
				case '2': //peso
					auxTexto="Peso"
				break;
				case '3': //Valor
					auxTexto="Valor"
				break;
				default:
					auxTexto="Descripcion"
			}
			let textoTipo = document.createTextNode(auxTexto);
			nuevoTipo.appendChild(textoTipo)
			nuevoTipo.className += " visually-hidden";
			nuevoTipo.setAttribute("data-priority","1")
			nuevoTipo.setAttribute("id","Tipo_"+iX);
			nuevaFila.appendChild(nuevoTipo)
			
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
			botonEdit.setAttribute("onclick", "mostrarEdicionDetalleDescripcion(this)");
			
			let nuevoIconoBotonEdit = document.createElement('i');
			nuevoIconoBotonEdit.setAttribute("class", "fa-solid fa-pen-to-square")
			
			botonEdit.appendChild(nuevoIconoBotonEdit);
			botones.appendChild(botonEdit);
			
			let botonDelete = document.createElement("i");
			botonDelete.setAttribute("class", "btn btn-light");
			botonDelete.setAttribute("id", "btnDeleteDetalle_" + iX);
			botonDelete.setAttribute("name", "btnDeleteDetalle");
			botonDelete.setAttribute("title","Borrar Detalle");
			botonDelete.setAttribute("onclick","borrarListaDetD(this)")
			
			let nuevoIconoBotonDelete = document.createElement('i');
			nuevoIconoBotonDelete.setAttribute("class", "fa-solid fa-trash-can cs")
			
			botonDelete.appendChild(nuevoIconoBotonDelete);
			botones.appendChild(botonDelete);
		
			
			nuevaFila.appendChild(botones)
			
			tbody.appendChild(nuevaFila);
			tabla.appendChild(tbody);
			
			iX++;
		})
	}
	
	async function borrarListaDetD(btn){
		let indice = btn.id.split('_');
		let i=indice[1];
		
		let btnListaPrecioDetNueva = document.getElementById("btnListaPrecioDetNueva")
		                btnListaPrecioDetNueva.disabled = false;

		let idListaDet=document.getElementById('IdListaPrecioDet_'+i);
		
		
		const response = await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTAPRECIODET&id=" + idListaDet.innerText + "&usuario=" + usuarioLogin ); 
		const dato = await response.json();
		
		if (dato!=null){
			armarListaDetalleDescripcion(dato);
		}		

	}
	
	
	function mostrarEdicionDetalleDescripcion(btn){
		
		let ind = btn.id.split("_");
		let i = ind[1];
		
		let indice = document.getElementById('indice');
		indice.value = i;
		
		let idDetalle = document.getElementById('IdListaPrecioDet_' + i)
		let idListaPrecio = document.getElementById('idListaPrecioListaPrincipal')
		let min = document.getElementById('Min_' + i)
		let tipomagintud = document.getElementById('Tipo_' + i)
		
		let precioTotal = document.getElementById('precioTotal_' + i)
		let formula = document.getElementById('Min_' + i)
		
		let precio = document.getElementById("precio_" +i)
		let tipoABM = document.getElementById('tipoABM')
		let idListaPrecioModalDet = document.getElementById("idListaPrecioModalDet")
		let idListaPrecioDet = document.getElementById("idListaPrecioDet")
		let txtLimiteMinimo = document.getElementById("txtLimiteMinimo")
		let txtLimiteMax = document.getElementById("txtLimiteMax")
		let txtPrecio = document.getElementById("txtPrecio")
		let chkEsFragil = document.getElementById("chkEsFragil")
		let txtImpuesto1 = document.getElementById("txtImpuesto1")
		let txtImpuesto2 = document.getElementById("txtImpuesto2")
		let txtPrecioFinal = document.getElementById("txtPrecioFinal")
		let txtformula = document.getElementById("formula")
				let magnitud = document.getElementById("magnitud")
		
		magnitud.text = tipomagintud.innerText;
		switch (magnitud.textContent.trim()) {
      default:
      ocultarElementos(); // Llamar a la función para ocultar elementos
      magnitud.disabled = true;
        magnitud.value = "4";
        break;
}
		
		tipoABM.value= "M";
		
		idListaPrecioModalDet.value = idListaPrecio.value;
		idListaPrecioDet.value= idDetalle.innerText;
		txtLimiteMinimo.value=min.innerText;
				txtPrecio.value=precio.innerText;
		
		
				txtformula.value=formula.innerText;

		
		
		txtPrecioFinal.value=precioTotal.innerText;
		
		
		ocultarBtnEnviarDet()
		formularioModificarDet()
		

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
				case '3': //Valor
					auxTexto="Valor"
				break;
				default:
					auxTexto="Descripcion"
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
		
		
		let nuevof = document.createElement("td")
			let textof = document.createTextNode(element.formula)
			nuevof.appendChild(textof)
			nuevof.className += "visually-hidden"
			nuevof.setAttribute("id","formula_"+iX);
			nuevaFila.appendChild(nuevof)
			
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
	function mostrarEdicionDetalleFormula(btn){
		
		let ind = btn.id.split("_");
		let i = ind[1];
		
		let indice = document.getElementById('indice');
		indice.value = i;
		
		let idDetalle = document.getElementById('IdListaPrecioDet_' + i)
		let idListaPrecio = document.getElementById('idListaPrecioListaPrincipal')
		let min = document.getElementById('Min_' + i)
		let max = document.getElementById('Max_' + i)
		let tipomagintud = document.getElementById('Tipo_' + i)
		
		
		let tipoABM = document.getElementById('tipoABM')
		let idListaPrecioModalDet = document.getElementById("idListaPrecioModalDet")
		let idListaPrecioDet = document.getElementById("idListaPrecioDet")
		let txtLimiteMinimo = document.getElementById("txtLimiteMinimo")
		let txtLimiteMax = document.getElementById("txtLimiteMax")
		let magnitud = document.getElementById("magnitud")
		let txtPrecio = document.getElementById("txtPrecio")
		let txtformula = document.getElementById("txtFormula")
		
		txtformula.value=min.innerText
		
		tipoABM.value= "M";
		
		idListaPrecioModalDet.value = idListaPrecio.value;
		idListaPrecioDet.value= idDetalle.innerText;
		txtLimiteMinimo.value=min.innerText;
		
		
		
		
		
	
		
		
		ocultarBtnEnviarDetFormula()
		formularioModificarDet()
	}
	
	
	function ocultarDescripcion(magnitud) {
    let descripcionOption = Array.from(magnitud.options).find(option => option.text === 'Descripcion');
    if (descripcionOption) {
        descripcionOption.hidden = true;
    }
}
	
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
    let formula = document.getElementById('formula_' + i)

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
    let txtformula = document.getElementById("formula")

    magnitud.disabled = false

    tipoABM.value= "M";

    idListaPrecioModalDet.value = idListaPrecio.value;
    idListaPrecioDet.value= idDetalle.innerText;
    txtLimiteMinimo.value=min.innerText;
    txtLimiteMax.value=max.innerText;
    magnitud.text = tipomagintud.innerText;

    // Remove the 'Descripcion' option if the type is 'Volumen', 'Peso', or 'Tamaño'
   
   ocultarDescripcion(magnitud)

    switch(magnitud.text){
        case 'Volumen':
            ocultarFormula();
            magnitud.value="1";
            break;
        case 'Peso':
            ocultarFormula();
            magnitud.value="2";
            break;
        case 'Tamaño':
            ocultarFormula();
            magnitud.value="3";
            break;
        case 'Descripcion':
            ocultarElementos();
            magnitud.value="4";
            break;
    }

    txtPrecio.value=precio.innerText;
    txtformula.value=formula.innerText;

    if(fragil.innerText=="Si"){
        chkEsFragil.checked=true
    }
    txtImpuesto1.value=impuesto1.innerText;
    txtImpuesto2.value=impuesto2.innerText;
    txtPrecioFinal.value=precioTotal.innerText;

    ocultarBtnEnviarDet();
    formularioModificarDet();
}

	
	function ocultarBtnEnviarDetFormula (){
		let btnSubmitLista = document.getElementById('modificarListaPrecioDetalleF');
		let btnSubmitModificarLista = document.getElementById('btnformula');
		btnSubmitModificarLista.style.display="none";
		btnSubmitLista.style.display="block";
	}
	
	function ocultarBtnModDetFormula (){
		let btnSubmitLista = document.getElementById('modificarListaPrecioDetalleF');
		let btnSubmitModificarLista = document.getElementById('btnformula');
		btnSubmitModificarLista.style.display="block";
		btnSubmitLista.style.display="none";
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
		
		let btnListaPrecioDetNueva = document.getElementById("btnListaPrecioDetNueva")
		                btnListaPrecioDetNueva.disabled = false;

		let idListaDet=document.getElementById('IdListaPrecioDet_'+i);
		
		
		const response = await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTAPRECIODET&id=" + idListaDet.innerText + "&usuario=" + usuarioLogin ); 
		const dato = await response.json();
		
		if (dato!=null){
			armarListaDetalle(dato);
		}		

	}
async function borrarListaDetF(btn){
		let indice = btn.id.split('_');
		let i=indice[1];
		

		let idListaDet=document.getElementById('IdListaPrecioDet_'+i);
		
		
		const response = await fetch("/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTAPRECIODET&id=" + idListaDet.innerText + "&usuario=" + usuarioLogin ); 
		const dato = await response.json();
		
		if (dato!=null){
			armarListaDetalleFormula(dato);
		}		
		
				                btnListaPrecioDetNueva.disabled = false;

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

///revisar si esto servia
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
	 let estadoFormula = document.getElementById('valorEsFormula');
     let estadoCalculo = document.getElementById('valorSirveCalculo');

		switch(chk.id){
			case 'chkEstado':
				estadoOperativo = document.getElementById('valorOperativa');
				if(chk.checked){
					estadoOperativo.value="1";
				} else{
					estadoOperativo.value="0";
				}
				break;
			case 'chkEsFormula':
				if(chk.checked){
					estadoFormula.value="1";
					estadoCalculo.value="0"
				} else{
					estadoFormula.value="0";
				}
				break;
			default:
				if(chk.checked){
					estadoCalculo.value="1";
					estadoFormula.value="0"
					
				}else{
					estadoCalculo.value="0";
				}
				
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
		let formula = document.getElementById("formula").value
		
		//Aqui armo el objeto que voy a pasar com json
		let detalleListaPrecio = new Object();
		detalleListaPrecio.idListaPrecioDet=idListaPrecioDet.value;
		detalleListaPrecio.idListaPrecio = idListaPrecioModalDet.value;
		detalleListaPrecio.limitemin=txtLimiteMinimo.value.trim() === '' ? '1' : txtLimiteMinimo.value;
		detalleListaPrecio.limitemax=txtLimiteMax.value.trim() === '' ? '1' : txtLimiteMax.value;
		detalleListaPrecio.tipomagnitud=magnitud.value;
		detalleListaPrecio.precio=txtPrecio.value;
		detalleListaPrecio.esfragil=(chkEsFragil.checked?true:false);
		detalleListaPrecio.impuesto1=txtImpuesto1.value.trim() === '' ? '1' : txtImpuesto1.value
		detalleListaPrecio.impuesto2=txtImpuesto2.value.trim() === '' ? '1' :txtImpuesto2.value
		detalleListaPrecio.precioTotal=txtPrecioFinal.value;
		detalleListaPrecio.formula=formula
		
		
		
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
			
			if(magnitud.value==4){
				armarListaDetalleDescripcion(datoEdit)
			}else{
				
			
			armarListaDetalle(datoEdit)
		}
		}
		

async function enviarModificacionDetalleF(btn){
		
	
		//Aqui vinculo todos los campos de la pantalla
		let tipoABM = document.getElementById('tipoABM')
		let idListaPrecioModalDet = document.getElementById("idListaPrecioModalDet")
		let idListaPrecioDet = document.getElementById("idListaPrecioDet")
		let formula = document.getElementById("txtFormula")
		
		if (formula.value.trim() === '') {
        alert("Por favor, complete el campo de formula antes de continuar.");
        return false;
    }
		
		let detalleListaPrecio = new Object();
		detalleListaPrecio.idListaPrecioDet=idListaPrecioDet.value;
		detalleListaPrecio.idListaPrecio = idListaPrecioModalDet.value;
		detalleListaPrecio.formula = formula.value
		
		detalleListaPrecio.limitemin=0;
		detalleListaPrecio.limitemax=0;
		detalleListaPrecio.tipomagnitud=1;
		detalleListaPrecio.precio=11;
		detalleListaPrecio.esfragil=(chkEsFragil.checked?true:false);
		detalleListaPrecio.impuesto1=11;
		detalleListaPrecio.impuesto2=1
		detalleListaPrecio.precioTotal=1;
		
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
			
			armarListaDetalleFormula(datoEdit)
		}


	

//cambio i por btn de parametro
function pasarIdBoton(data){
	
//	let indiceListaPrecio = document.getElementById('mactlpIdListaPrecio');
//	//let indiceBotonLlamador = document.getElementById('mactlpIndice');
//	let inputMonto = document.getElementById('inputMonto');
//	let inputPorcentaje=document.getElementById('inputPorcentaje');
//	
//	
//	//indiceBotonLlamador.value=i;
//	indiceListaPrecio.value = data.idListaPrecio;

	auxData = data;
	inputMonto.value='';
	inputPorcentaje.value='';
	
}

function borrarListaPrecioCabecera(data){
	//Preguntar confirmacion con un sweet alert
	const swalWithBootstrapButtons = Swal.mixin({
	  	customClass: {
	    	confirmButton: 'btn btn-success',
	    	cancelButton: 'btn btn-danger'
	  	},
	  	buttonsStyling: false
	})

	swalWithBootstrapButtons.fire({
	  title: '¿Desea eliminar la lista de precio? ', 
	  text: data.nombreLista,
	  icon: 'question',
	  showCancelButton: true,
	  confirmButtonText: 'Si, Eliminarla!',
	  cancelButtonText: 'No, aun no!',
	  reverseButtons: true
	}).then(async (result) => {
	  if (result.isConfirmed) {
		
		let cadenaFetchEnvio = '/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=BORRARLISTA&usuario=' + data.usuario.idUsuario + '&id=' + data.idListaPrecio ;
			
		  response = await fetch(cadenaFetchEnvio);
		  dato = await response.json();
			 
		 switch(dato){
			case 0:
				swalWithBootstrapButtons.fire(
			     'Eliminado!',
	      		'La lista de precio ya fue eliminada.'
			    );
			   
			   window.location.href = "/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTARLISTAPRECIO&usuario=" + data.usuario.idUsuario;
			  
			   
				break;
			case -1:
				swalWithBootstrapButtons.fire(
			      'Error al intentar borrar',
			      'Hubo un error al intentar borrar. Pruebe nuevamente.'
			    )
				break;
			default:
				 swalWithBootstrapButtons.fire(	      		
	      		 'Cancelado',
			      'La lista aun se utiliza. No puede eliminarse.'	      
		   		 )	   		 
		   		 
			}
		 
	  } 
	 
})
	//llamar por fetch al borrado
	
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


/**
 * FUNCIONES QUE DEFINEN LAS LISTAS DE LA PANTALLA DE LA LISTA DE PRECIO
 * 
 * (NO ESCRIBIR NADA DEBAJO DE ESTA LINEA)
 */

	



/**
 * FIN DE LAS FUNCIONES QUE DEFINEN LAS LISTAS DE LA PANTALLA DE LISTA DE PRECIOS
 * 
 * (NO COLOCAR NADA ANTES DE ESTA LINEA)
 */

    // Obtener referencia al botón Guardar
    const guardarButton = document.getElementById('btnformula');
    
    // Agregar un evento de clic al botón Guardar
//    guardarButton.addEventListener("click", function(event) {
//        event.preventDefault(); // Prevenir el envío del formulario por defecto
//        
//        // Obtener los valores de los campos del formulario
//        const tipoABM = document.getElementById('tipoABM').value;
//        const idListaPrecioDet = document.getElementById('idListaPrecioDet').value;
//        const precioFinalOculto = document.getElementById('precioFinalOculto').value;
//        const indice = document.getElementById('indice').value;
//        const txtLimiteMinimo = document.getElementById('txtLimiteMinimo').value;
//        const txtLimiteMax = document.getElementById('txtLimiteMax').value;
//
//        const magnitud = 1 // Obtener el valor seleccionado
//        const txtPrecio = document.getElementById('txtPrecio').value;
//        const chkEsFragil = document.getElementById('chkEsFragil').value;
//        const txtImpuesto1 = document.getElementById('txtImpuesto1').value;
//        const txtImpuesto2 = document.getElementById('txtImpuesto2').value;
//        const txtPrecioFinal = document.getElementById('txtPrecioFinal').value;
//        const txtFormula = document.getElementById('txtFormula').value;
//        
//        // Crear un objeto con los datos del formulario
//        const formData = {
//            tipoABM,
//            idListaPrecioModalDet,
//            idListaPrecioDet,
//            precioFinalOculto,
//            indice,
//            txtLimiteMinimo,
//            txtLimiteMax,
//            magnitud,
//            txtPrecio,
//            chkEsFragil,
//            txtImpuesto1,
//            txtImpuesto2,
//            txtPrecioFinal,
//            txtFormula
//        };
//        
//        // Convertir el objeto a JSON
//        const jsonData = JSON.stringify(formData, null, 2); // null y 2 para formato legible
//        
//        // Mostrar el JSON en una alerta
//        alert("Datos a enviar:\n" + jsonData);
//        
//        // Si deseas continuar con el envío del formulario, puedes hacerlo aquí
//        // Ejemplo: document.getElementById('frmFichaListaPrecio').submit();
//    });
//
//
//		