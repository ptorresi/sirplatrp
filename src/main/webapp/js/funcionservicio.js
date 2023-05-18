/**
 * FUNCIONES RELACIONADAS CON LOS SERVICIOS
 */

 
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
			destino.innerText = nombre + ' ' + domicilio + ' ' + telefono + ' ' + documento;
		break;
		case "O":
			let origen = document.getElementById('nsOrigen');
			origen.innerText = nombre + ' ' + domicilio + ' ' + telefono + ' ' + documento;	
		break;
				 
	 }
	 
	 
 }