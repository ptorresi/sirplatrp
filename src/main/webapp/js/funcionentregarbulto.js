var entregas = [];
function formatFecha(fecha) {
    // Si la fecha es "ene. 1, 1900" o es el año 1900, devuelve "-"
    return fecha === "ene. 1, 1900" || fecha.includes("1900") ? "-" : fecha;
}
    
     function mapStatus(letter) {
        switch (letter.toLowerCase()) {
            case 'c':
                return 'En camino';
            case 'p':
                return 'Pendiente';
            case 'r':
                return 'Realizado';
            default:
                return '-';
        }
    }
    
   function formatFechaa(fecha) {
    // Si la fecha es "ene. 1, 1900", devuelve "no"; de lo contrario, devuelve "si"
    return fecha  === "ene. 1, 1900" || fecha.includes("1900") ? "no" : "si";
} 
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
// Asegúrate de incluir esto después de cargar jQuery y DataTables
$(document).ready(function() {
    // Define la variable table en un ámbito accesible
    var table = $('#examplee').DataTable({
        responsive: true,
        language: {
            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
        },
        searching: false // Desactiva la funcionalidad de búsqueda
    });

    // Agrega el evento click al botón
    document.getElementById('btnBuscar').addEventListener('click', async function() {
        // Obtener los valores seleccionados
        let tipoBusqueda = document.getElementById('tdpp').value;
        let busqueda = document.getElementById('busqueda').value;

        let cadena = '/sirpla-transporte/sirplaTransporteServletEntregas?accion=BUSCARBULTOS&usuario=' + mnuIdUser + '&tipobusqueda=' + tipoBusqueda + '&valor=' + busqueda;

        result = await fetch(cadena);
        resultado = await result.json();

        let arrayBusqueda = [];

        console.log(resultado);

        // Limpiar la tabla antes de agregar nuevos datos
        table.clear();

        resultado.forEach(item => {
            arrayBusqueda.push(item);
            // Agregar fila a la tabla
            table.row.add([
                // Puedes ajustar los índices según tu estructura de datos                
                arrayBusqueda.length -1 + 1,
                item.idBulto,
                item.nroServicio,
                item.fechaSolicitud,
                item.codigoOrdenCarga === undefined ||  item.codigoOrdenCarga == null ? "" : item.codigoOrdenCarga,
                item.domicilioClienteDestino,
                item.origen,
            '<button class="btn btn-ver-detalle" data-bs-toggle="modal" data-bs-target="#detalleModall"><i class="fa-solid fa-list-ol"></i></button>'
            ]).draw();
        });

        // Cargar la lista
        
         $(".btn").on("click", function() {
        // Obtén el índice de la fila haciendo clic en el botón
        var rowIndex = table.row($(this).closest("tr")).index();

        // Obtén el elemento correspondiente en el arrayBusqueda
        var selectedItem = arrayBusqueda[rowIndex];

        // Actualiza el contenido del modal con la información del elemento seleccionado
        // Ajusta las siguientes líneas según la estructura de tu modal y datos
        $("#detalleContenido .card-text").eq(0).text(selectedItem.nroServicio|| "-");
        $("#detalleContenido .card-text").eq(1).text(selectedItem.fechaSolicitud|| "-");
        $("#detalleContenido .card-text").eq(2).text(selectedItem.peso|| "-");
        $("#detalleContenido .card-text").eq(3).text(selectedItem.usuarioServicio);
                $("#detalleContenido .card-text").eq(4).text(selectedItem.descripcion);
        $("#detalleContenido .card-text").eq(5).text(selectedItem.cantidadBulto);
        $("#detalleContenido .card-text").eq(6).text(selectedItem.valorDeclarado);
        $("#detalleContenido .card-text").eq(7).text(selectedItem.volumenBulto);
                $("#detalleContenido .card-text").eq(8).text(selectedItem.montoSeguro);

        $("#detalleContenido .card-text").eq(9).text(selectedItem.codigoOrdenCarga|| "-");
        $("#detalleContenido .card-text").eq(10).text(selectedItem.fechaAperturaOrdenCarga|| "-");
        $("#detalleContenido .card-text").eq(11).text(selectedItem.patenteOrdenCarga|| "-");
        $("#detalleContenido .card-text").eq(12).text(selectedItem.nroBien|| "-");
        $("#detalleContenido .card-text").eq(13).text(selectedItem.chofer|| "-");
        $("#detalleContenido .card-text").eq(14).text(selectedItem.patenteSemi|| "-");
    $("#detalleContenido .card-text").eq(15).text(mapStatus(selectedItem.estadoEnvio));

        $("#detalleContenido .card-text").eq(16).text(formatFecha(selectedItem.fecharecepcion) || "-");
        $("#detalleContenido .card-text").eq(17).text(formatFechaa(selectedItem.fecharecepcion))
        $("#detalleContenido .card-text").eq(18).text(selectedItem.usuarioRecepcion|| "-");
        $("#detalleContenido .card-text").eq(19).text(selectedItem.codUbRecepcion|| "-");
        
        
        
        $("#detalleContenido .card-text").eq(20).text(selectedItem.fechaEntrega|| "-");
                $("#detalleContenido .card-text").eq(21).text(selectedItem.recibio|| "-");
        $("#detalleContenido .card-text").eq(22).text(selectedItem.tipoDoc|| "-");
        $("#detalleContenido .card-text").eq(23).text(selectedItem.dni|| "-");
        $("#detalleContenido .card-text").eq(24).text("ndoc"|| "-");


                


        // Muestra el modal
        $("#detalleModall").modal("show");
    });
        
    });
});