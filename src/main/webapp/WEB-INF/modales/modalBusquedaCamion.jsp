<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<div class="modal" id="modalBusquedaCamion" tabindex="-1"
	aria-labelledby="modalBusquedaCamionTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered  modal-lg">
		<input hidden="true" name="modTipoBusquedaMovil" id="modTipoBusquedaMovil"/>
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Busqueda Moviles</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			
			<div class="modal-body">
				<jsp:include page="/WEB-INF/listas/busquedaCamion.jsp"></jsp:include>
				
			</div>
			
			
		</div>
	</div>


</div>
<script>
	$(document).ready(function(){
		var table=$('#findUnidad').DataTable({
			responsive: true,
			language:{
				url:'//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
			},
			ajax:{
				url:'/sirpla-transporte/sirplaTransporteServletCamiones?accion=BUSCARCAMION&usuario=' + mnuIdUser + '&srh=',
				dataSrc:''
			},
			columns: [
				{
					data: null,
					"render": function(){return contFila++}
				},
				{ data: 'idMovil', visible: false},
				{ data: 'patente',
					"render": function(data, type, row, meta){
						return '<a href="#" id="patenteMovil" data-bs-dismiss="modal">' + data + '</a>'
					}},
				{ data: 'descripcion'},
				{ data: 'nroBien'},
				{ data: 'marca', visible: false},
				{ data: 'modelo', visible: false},
				{ data: 'tara', visible: false},
				{ data: 'cargaMax', visible: false}, 
				{ data: 'idUbicacion', visible: false},
				{ data: 'userName', visible: false},
				{ data: 'idEmpresa', visible: false},
				
			]
			
			
		});
		$('#findUnidad').on('click', 'a', function(e){
			var data = table.row($(this).parents('tr')).data();
			   switch(e.currentTarget.id){
			   case 'patenteMovil':				   
				   seleccionMovil(data);
				   break;
			   }
		})
	});
</script>