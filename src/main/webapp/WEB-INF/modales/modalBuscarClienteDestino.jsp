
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
							<th class="visually-hidden">idServicio</th>
							<th data-priority="1">Nombre</th>
							<th data-priority="1">Telefono</th>
							<th data-priority="1">Domicilio</th>
							<th data-priority="2">Nro Doc</th>
							<th data-priority="2">Acciones</th>

						</tr>
					</thead>
					<tbody>
        	<c:forEach var="cliente" items="${clientes}" varStatus="orderClii">
        	
        	<tr>
        			<td>${orderClii.count}</td>
        			<td class="visually-hidden" id="idCliente_${orderCli.count}" >${cliente.idCliente}</td>
        			<td id="nombreCliente_${orderCli.count}">${cliente.nombre} ${cliente.apellido}</td>
					<td>${cliente.telefono}</td>
					<td>${cliente.calle} ${cliente.numero} ${'-'} ${cliente.localidad}</td>        			
        			<td>${cliente.documento}</td>
        			<td> <button type="button" class="btn btn-light"
        					data-bs-placement="top" title="Editar Chofer"
        					name="btnEditarChofer"><i class="fa-solid fa-square-check"></i></button> </td>
        			
        		</tr>
        	
        	</c:forEach>
						
					</tbody>
				</table>				
			</div>
		</div>
	</div>
</div>

