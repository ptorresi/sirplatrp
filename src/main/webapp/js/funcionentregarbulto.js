var entregas = [];
var mnuIdUser = document.getElementById('idUser').value;
function checkBulto(bultoId) {
    var checkbox = document.getElementById(bultoId);

    console.log('ID del bulto:', bultoId);

    if (checkbox.checked) {
        console.log('Checkbox checked. ID: ' + bultoId);

        // Crear objeto de entrega
        var entregaObj = {
            idbulto: bultoId
        };

        entregas.push(entregaObj);
    } else {
        console.log('Checkbox unchecked. ID: ' + bultoId);

        // Encontrar el índice del objeto en el array
        var index = entregas.findIndex(function(entrega) {
            return entrega.idbulto === bultoId;
        });

        // Si se encuentra, eliminar el objeto del array
        if (index !== -1) {
            entregas.splice(index, 1);
        }
    }

    console.log('Array actual de entregas:', entregas);
}
let btnrecibir = document.getElementById("btnrecibir");

btnrecibir.addEventListener("click", async function() {
    // Verificar que haya al menos un bulto seleccionado
    if (entregas.length > 0) {
        // Agregar los campos adicionales a cada objeto en el array entregas
        entregas.forEach(function(entrega) {
            entrega.seentrego = 1;
            entrega.fechaentrega = new Date().toISOString().split('T')[0];
            entrega.recibio = document.getElementById('nombre').value;
            entrega.documento = document.getElementById('dni').value;
            entrega.tipoDni = document.getElementById('tdp').value;
        });

        // Mostrar en consola el array actualizado
        console.log(entregas);
        
        // Definir una función asincrónica para utilizar await
        async function enviarDatos() {
            let response = await fetch('/sirpla-transporte/sirplaTransporteServletEntregas?accion=ALTAENTREGA', {
                method: 'POST',
                headers: {
                    'Accept': 'application/json',
                    'Content-type': 'application/json'
                },
                body: JSON.stringify(entregas)
            });

            // Puedes hacer más aquí, como manejar la respuesta del servidor
            console.log(response);
        }

        // Llamar a la función asincrónica
        await enviarDatos();
    } else {
        alert("No hay bultos seleccionados");
    }
    
    
    setTimeout(function() {
				window.location.href = "/sirpla-transporte/sirplaTransporteServletEntregas?accion=LISTARENTREGAS&usuario=" + mnuIdUser
			}, 2000)
});

document.getElementById('btnBuscar').addEventListener('click', async function() {
    // Obtener los valores seleccionados
    let tipoBusqueda = document.getElementById('tdp').value;
    let busqueda = document.getElementById('busqueda').value;

	let cadena = '/sirpla-transporte/sirplaTransporteServletEntregas?accion=BUSCARBULTOS&usuario=' + mnuIdUser + '&tipobusqueda='+ tipoBusqueda + '&valor=' + busqueda ;

	result = await fetch(cadena);
	resultado = await result.json();
	
	let arrayBusqueda=[];
	
	console.log(resultado)
	
	resultado.forEach(item =>{
		
		
		arrayBusqueda=[
			
		];
	});
	
	//Cargar la lista 


});
