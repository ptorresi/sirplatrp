<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!-- Para que ande en vscode comentar -->

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />
<!--   -->
    
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

	
	<!-- Bean de Usuario -->
	<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>
    <!-- Tabulator -->
    <link href="https://unpkg.com/tabulator-tables@5.5.0/dist/css/tabulator.min.css" rel="stylesheet">
	
    
<title>Lista de Clientes</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	
<div class="container">
	<div class="header">
		<span>Listado de Clientes</span>
		<button id="btnNuevoCliente" data-bs-toggle="modal" data-bs-target="#modalCliente">Nuevo Cliente</button> 
	
		<!-- Mensaje de Error que se muestra en la lista de Clientes -->
		<%
			if(request.getAttribute("tieneerror") == "si") {
     	%>
     			
			
 			<div class="alert alert-danger alert-dismissible fade show" role="alert">
			  <strong><%= request.getAttribute("mensajeerror") %></strong> 
			  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
			</div>
     				
     				
     	<%} %>
	
		<div id="example-table"></div>
	</div>

    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->
    <jsp:include page="/WEB-INF/modales/modalCliente.jsp"></jsp:include>
      <jsp:include page="/WEB-INF/modales/modalConfirmacionBorrar.jsp"></jsp:include>
    
    

</div>

	<!-- BootsTrap -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
	<!-- Tabulator -->
	<script type="text/javascript" src="https://unpkg.com/tabulator-tables@5.5.0/dist/js/tabulator.min.js"></script>
		
		<script
	      type="application/javascript"
	      src="./js/funcionesclientes.js">
	    </script>
</body>
</html>