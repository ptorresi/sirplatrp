/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

 
 function BuscarClienteServicio(btn){
	
	let tipobusqueda = document.getElementById('listaClientes');
	
	switch (btn.id){
		case "clientedestino":
			tipobusqueda.value='D';
			break;
		case "clienteorigen":
			tipobusqueda.value='O';
			break;
		
	}
	
 }