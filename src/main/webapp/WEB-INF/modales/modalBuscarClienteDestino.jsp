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
				<table id="clientesDatatable" class="display" style="width: 100%">
					<thead>
						<tr>
							<th data-priority="1">#</th>
							<th hidden=true data-priority="6">idCliente</th>
							<th data-priority="1">Nombre</th>
							<th data-priority="4"class="respon">Telefono</th>
							<th data-priority="4"class="respon">Email</th>
                			<th data-priority="1" >Domicilio</th>
                			<th data-priority="4" class="respon">Tipo Doc.</th>
                			<th data-priority="4" class="respon">Nro. Doc.</th>
                			<th hidden=true>TipoCliente</th>
                			<th hidden=true>Apellido</th>
                			<th hidden=true>Calle</th>
                			<th hidden=true>Numero</th>
                			<th hidden=true>Piso</th>
                			<th hidden=true>Dto</th>
                			<th hidden=true>CodPost</th>
                			<th hidden=true>Localidad</th>
                			<th hidden=true>Provincia</th>
                			<th hidden=true>Pais</th>
                			<th hidden=true>Ubicacion</th>
                			<th hidden=true>Usuario</th>
                			<th hidden=true>Barrio</th>
                			
						</tr>
					</thead>
					<tbody>
        	
						
					</tbody>
				</table>				
			</div>
		</div>
	</div>
</div>


