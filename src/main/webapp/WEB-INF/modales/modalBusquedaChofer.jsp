<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<div class="modal" id="modalBusquedaChofer" tabindex="-1"
	aria-labelledby="modalBusquedaChoferTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered  modal-lg">
		<input hidden="true" name="modTipoBusquedaChofer" id="modTipoBusquedaChofer"/>
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Busqueda Chofer</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			
			<div class="modal-body">
				<jsp:include page="/WEB-INF/listas/busquedaChofer.jsp"></jsp:include>
				
			</div>
			
			
		</div>
	</div>


</div>

<script>
	$(document).ready(function(){
		var table=$('#findChofer').Datatable({
			responsive: true,
			language: [
				url:'//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
			],
			ajax:{
				url:'/sirpla-transporte/sirplaTransporteServletChofer?accion=BUSCARCHOFER&usuario=' + mnuIdUser + '&srh=',
				dataSrc:''
			},
			columns:[
				{
					data:null,
					"render": function(){return contFila++}
				},
				{ data: 'idChoferes', visible: false},
				{ data: 'nombre',
					"render": function(data, type, row, meta){
						return '<a href="#" id="nombreChofer" data-bs-dismiss="modal">' + data + '</a>'
					}},
				{ data: 'telefono'},
				{ data: 'email'},
				{ data: 'nroRegistro', visible: false},
				{ data: 'categoria', visible: false},
				{ data: 'vencimiento', visible:false},
				{ data: 'calle', visible: false},
				{ data: 'numero', visible: false},
				{ data: 'piso', visible: false},
				{ data: 'dto', visilble: false},
				{ data: 'codPost', visible: false},
				{ data: 'localidad', visible: false},
				{ data: 'provincia', visible: false},
				{ data: 'pais', visible: false},
				{ data: 'idUbicacion', visible: false},
				{ data: 'userName', visible: false},
				{ data: 'idEmpresa', visible: false},
				
				
			]
		});
		$('#findChofer').on('click', 'a', function(e){
			var data=table.row($(this).parents('tr')).data();
			switch(e.currentTarget.id){
			   case 'nombreChofer':				   
				   seleccionChofer(data);
				   break;
			   }
		})
	});
</script>