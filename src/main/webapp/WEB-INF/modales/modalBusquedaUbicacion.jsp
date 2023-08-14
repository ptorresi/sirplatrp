
<div class="modal" id="modalBusquedaUbicacion" tabindex="-1"
	aria-labelledby="modalBusquedaUbicacionTitle" aria-hidden="true">
	<input hidden="true" name="modTipoBusquedaUbi" id="modTipoBusquedaUbi"/>
	<div class="modal-dialog modal-dialog-centered  modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Busqueda Ubicacion</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			
			<div class="modal-body">
				<jsp:include page="/WEB-INF/listas/busquedaUbi.jsp"></jsp:include>
				
			</div>
			
			
		</div>
	</div>


</div>

<script>
	$(document).ready(function(){
		var table= $('#findUbicacion').DataTable({
			responsive: true,
			language:{
				url:'//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
			},
			ajax: {
				url:'/sirpla-transporte/sirplaTransporteServletUbicacion?accion=GENERARLISTA&usuario=' + mnuIdUser + '&srh=',
				dataSrc:''
				       
	        },
	        columns: [
	        	{
	        		data: null,
	        		"render": function(){return contFila++ }
	        	},
	        	{ data: 'idUbicacion', visible: false},
	        	{ data: 'nombreUbicacion',
	        		"render": function(data,type,row,meta){
	        			return '<a href="#" id="nombreUbicacion" data-bs-dismiss="modal">' + data + '</a>'
	        		}},
				{ data:'codUbicacion'},
				
	        ]
		});
		 $('#findUbicacion').on('click', 'a', function(e){
			   var data = table.row($(this).parents('tr')).data();
			   switch(e.currentTarget.id){
			   case 'nombreUbicacion':				   
				   seleccionUbicacion(data);
				   break;
			   }
		   })
	});
</script>