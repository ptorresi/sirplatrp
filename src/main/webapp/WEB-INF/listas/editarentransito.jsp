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
<title>Agregar Bultos en Transito</title>
</head>
<body>
	<h5>Listado Total de Bultos</h5>
	<div class="container">
		<table id="editarEnTransitoTable" class="tableau table datatable" style="width:100%">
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
					<th hidden='true'>codUbicacionDespacho</th>
					<th hidden='true'>idUbicacionDespacho</th>
					<th hidden='true'>fechadespacho</th>
					<th hidden='true'>usuariodespacho</th>
					<th hidden='true'>codubicacionrecepcion</th>
					<th hidden='true'>idubicacionrecepcion</th>
					<th hidden='true'>fecharecepcion</th>
					<th hidden='true'>usuariorecepcion</th>
					<th hidden='true'>idCliente</th>
					<th>Estado</th>
					<th>Accion</th>
					
				</tr>
			
			</thead>
		
		
		</table>
	</div>
</body>
</html>