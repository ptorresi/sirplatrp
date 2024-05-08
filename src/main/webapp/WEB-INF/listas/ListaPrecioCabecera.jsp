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
<title>Lista de Precios</title>
</head>
<body>
	<h5>Lista de Precios</h5>
	<div class="container">
		<table id="listaDePrecios" class="display" style="width:100%">
				<thead>
					<tr>
						<th data-priority="1">#</th>
						<th class="visually-hidden">id</th>
						<th data-priority="1">Nombre Lista</th>
						<th data-priority="2">Fecha Creacion</th>
						<th data-priority="1">AC</th>
						<th data-priority="2">EF</th>
						<th data-priority="2">TC</th>
						<th class="visually-hidden">Usuario</th>
						<th class="visually-hidden">Empresa</th>
						<th class="visually-hidden">Ubicacion</th>
						<th data-priority="1">Opciones</th>
					</tr>
				</thead>
		
		
		</table>
	</div>
</body>
</html>