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

	<!-- Link para DataTables -->
	<link rel="stylesheet" href="https://cdn.datatables.net/1.11.4/css/jquery.dataTables.min.css">
	<!-- Link para el DataTable Responsive -->
	<link rel="stylesheet" href="https://cdn.datatables.net/responsive/2.2.9/css/responsive.dataTables.min.css">
	<!-- Bean de Usuario -->
	<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>
    
<title>Lista de Ubicaciones</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal--> 
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

<div class="container">
	<div class="header">
		<span>Listado de ubicaciones</span>
		<button id="btnNuevaUbicacion" data-bs-toggle="modal" data-bs-target="#modalUbicacion">Nueva ubicacion</button> 
	
	<%
			if(request.getAttribute("tieneerror") == "si") {
     	%>
     		
			
 			<div class="alert alert-danger alert-dismissible fade show" role="alert">
			  <strong><%= request.getAttribute("mensajeerror") %></strong> 
			  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
			</div>
     				
     				
     	<%} %>
	</div>

	<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">IdUbicacion</th>
                <th data-priority="1">CodUbicacion</th>
                <th data-priority="2">NombreUbicacion</th>
                <th class="visually-hidden">IdEmpresa</th>
                <th data-priority="5">Acciones</th>
            </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar--> 
        	<c:forEach var="ubicacion" items="${listaUbicaciones}" varStatus="orderUbicacion">
        		<tr>
        			<td>${orderUbicacion.count}</td>
        			<td class="visually-hidden" id="idUbicacion_${orderUbicacion.count}">${ubicacion.idUbicacion}</td>
        			<td id= "codUbicacion_${orderUbicacion.count}">${ubicacion.codUbicacion}</td>
					<td id= "nombreUbicacion_${orderUbicacion.count}">${ubicacion.nombreUbicacion}</td>
					<td class="visually-hidden">${ubicacion.empresa.idEmpresa}</td>
        			<td>
        				<button type="button" class="btn btn-light" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalUbicacion"  title="Editar Ubicacion"
        					id="btnEditarUbicacion_${orderUbicacion.count}" name="btnEditarUbicacion"
        					onclick="mostrarUbicacion(this,<%= usuariologin.getIdUsuario()%>)"><i class="fa-solid fa-pen-to-square"></i></button>
        				<a type="button" class="btn btn-light" data-bs-toggle="modal" 
        				    data-bs-placement="top" data-bs-target="#modalBorrar"  title="Borrar Ubicacion"
        					id="btnBorrarUbicacion_${orderUbicacion.count}" name="btnBorrarUbicacion"
        					onclick="mostrarFuncionAEliminar(this,<%= usuariologin.getIdUsuario()%>)"
        					><i class="fa-solid fa-trash-can"></i></a>
        					
        			</td>
        			
        		</tr>
        	
        	</c:forEach> 
			
        </tbody>
    </table>
  </div>
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Ubicaciones-->
    <jsp:include page="/WEB-INF/modales/modalUbicacion.jsp"></jsp:include>
    
    <jsp:include page="/WEB-INF/modales/modalConfirmacionBorrar.jsp"></jsp:include>


	<!-- BootsTrap -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>

<!-- Vinculo al jQuery -->
		<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>
		
		<!-- Vinculo de jquery DAtatables -->
		<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
		
		<!-- Vinculo de responsive Datatables -->
		<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>
		
		<!-- Inicializacion DataTable -->
		
		<script >
		$(document).ready(function() {
		    var table = $('#example').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        }
		    } )
		});
		</script>
		<script src="./js/funcionesubicacion.js"></script>
</body>
</html>