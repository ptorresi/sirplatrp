<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>


<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />
	
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

	
	<!-- BootsTrap -->
	<!-- iconos de borrar y edit -->
    <link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css' rel='stylesheet'>
    <!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous">
    </script>
    <script>
    	var contFilaServ=1;
    </script>
<title>Opciones Sistema</title>
</head>
<body>
	
	<div class="container">

		<div class="row">
			<div class="col-md-6">
				<form id="configIva" action="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=ALTACONFIGIVA" method="POST">
					<input type="hidden" id="tipoSelectIva" name="tipoSelectIva"/>
					<p><strong>Cargar Iva:</strong> Seleccione donde desea que se cargue el iva al servicio</p>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionIva" id="roiListaPrecio" value="option1">
					  <label class="form-check-label" for="inlineRadio1">Lista Precio</label>
					</div>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionIva" id="roiDetalle" value="option2">
					  <label class="form-check-label" for="inlineRadio2">Detalle Servicio</label>
					</div>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionIva" id="roiTotal" value="option3" >
					  <label class="form-check-label" for="inlineRadio3">Total del Servicio</label>
					</div>
				</form>
				
			</div>
			<div class="col-md-6">
			<form id="configSeguro" action="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=ALTACONFIGSEGURO" method="POST">
				<input type="hidden" id="tipoSelectSeguro" name="tipoSelectSeguro"/>
				<p><strong>Cargar Seguro:</strong> Seleccione donde desea que se cargue el seguro del servicio</p>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionSeguro" id="rosListaPrecio" value="option1">
					  <label class="form-check-label" for="inlineRadio1">Lista Precio</label>
					</div>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionSeguro" id="rosDetalle" value="option2">
					  <label class="form-check-label" for="inlineRadio2">Detalle Servicio</label>
					</div>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionSeguro" id="rosTotal" value="option3" >
					  <label class="form-check-label" for="inlineRadio3">Total del Servicio</label>
					</div>
					
					
			</form>
			</div>
			
		</div>
		
		<div class="row">
			<div class="col-md-6">
			<form id="ConfigDto" action="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=ALTACONFIGDTO" method="POST">
				<input type="hidden" id="tipoSelectDto" name="tipoSelectDto"/>
				<p><strong>Cargar Descuento:</strong> Seleccione donde desea que se cargue un descuento del servicio</p>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionDescuento" id="rodDetalle" value="option2">
					  <label class="form-check-label" for="inlineRadio2">Detalle Servicio</label>
					</div>
					<div class="form-check form-check-inline">
					  <input class="form-check-input" type="radio" name="radioOptionDescuento" id="rodTotal" value="option3" >
					  <label class="form-check-label" for="inlineRadio3">Total del Servicio</label>
					</div>
			</form>
			</div>
		
		</div>


	</div>

	<!-- BootsTrap -->

	<!-- Vinculo al jQuery -->
	<script src="https://code.jquery.com/jquery-3.5.1.js">
		
	</script>

	<!-- Vinculo de jquery DAtatables -->
	
	
</body>
</html>
	