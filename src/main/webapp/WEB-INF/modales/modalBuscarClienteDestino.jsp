<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<div class="modal" id="modalSelectCliente" tabindex="-1"
	aria-labelledby="modalSelectClienteTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered  modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Seleccionar cliente</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			
			<div class="modal-body">
			
				<input hidden="true" name="tipoBusqueda" id="tipoBusqueda">
				<table id="clientesDatatable" style="width: 100%">
					<thead>
						<tr>
							<th data-priority="1">#</th>
							<th hidden=true data-priority="6">idCliente</th>
							<th data-priority="1">Nombre</th>
							<th data-priority="1">Telefono</th>
							<th data-priority="1">Domicilio</th>
							<th data-priority="2">Nro Doc</th>
							

						</tr>
					</thead>
					<tbody>
        	
						
					</tbody>
				</table>				
			</div>
		</div>
	</div>
</div>


