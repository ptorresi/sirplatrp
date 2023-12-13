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
		<table id="principalTabla" class="tableau table datatable" style="width:100%">
			<thead>
				<tr>
					<th>Bulto</th>
					<th>Cantidad</th>
					<th>Descripcion</th>
					<th>Peso</th>
					<th hidden='true'>Volumen</th>
					<th hidden='true'>idServicio</th>
					<th hidden='true'>SeDespacho</th>
					<th>Servicio</th>
					<th>Fecha</th>
					<th hidden='true'>nombre</th>
					<th hidden='true'>apellido</th>
					<th hidden='true'>domicilio</th>
					<th hidden='true'>seFracciona</th>
					<th>Valor</th>
					<th hidden='true'>Monto</th>
					<th>Seguro</th>
					<th hidden='true'>idServicioDet</th>
					<th hidden='true'>idCliente</th>
					<th hidden='true'>destino</th>
					<th>Acciones</th>
					
				</tr>
			
			</thead>
		
		
		</table>
	</div>
</body>
</html>