<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle de Ordenes</title>
</head>
<body>
	<h5>Lista de Servicios Agregados</h5>
	<div class="container">
		<table id="detalleOrden" class="display" style="width:100%">
			<thead>
				<tr>
					<th data-priority="1">#</th>
					<th data-priority="1"># Servicio</th>
					<th data-priority="1"># Bulto</th>
					<th hidden="true">idServDet</th>
					<th data-priority="2">Descripcion</th>
					<th data-priority="3">Precio</th>
					<th data-priority="3">Seguro</th>
					<th data-priority="1">Opciones</th>
				
				</tr>
			</thead>
		
		</table>
	</div>
</body>
</html>