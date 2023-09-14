<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>


<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Envios Ejecutandose</title>
</head>
<body>
	<h5>Envios Ejecutandose</h5>
	<div class="container">
		<table id="enviosEjecutandose" class="display" style="width:100%">
			<thead>
				<tr>
					<th data-priority="1">#</th>
					<th hidden="true">idOrdenCarga</th>
					<th data-priority="1"># Orden</th>
					<th data-priority="1">Fecha</th>
					<th hidden="true">idUbicacionOrigen</th>
					<th data-priority="1">Ori.</th>
					<th hidden="true">idUbicacionDestino</th>
					<th data-priority="1">Des.</th>
					<th hidden="true">idmovil</th>
					<th hidden="true">idchofer</th>
					<th hidden="true">marca</th>
					<th hidden="true">modelo</th>
					<th data-priority="2"># Bien</th>
					<th data-priority="2">Patente</th>
					<th hidden="true">idmovilsemi</th>
					<th data-priority="3"># Semi</th>
					<th hidden="true">marcasemi</th>
					<th hidden="true">modelosemi</th>
					<th data-priority="3">Pat. Semi</th>
					<th data-priority="3">Usuario</th>
					<th data-priority="2">$ Declarado</th>
					<th data-priority="2">$ Seguro</th>
					<th data-priority="1">Acciones</th>
				</tr>
			</thead>
			<tbody>
				
			</tbody>
		</table>
	
	</div>
	<!-- <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script> -->
	<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>
		
	<!-- Vinculo de jquery DAtatables -->
	<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
	
	<!-- Vinculo de responsive Datatables -->
	<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>
		
	
</body>
</html>