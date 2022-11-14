<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!-- Para que ande en vscode comentar -->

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
	<jsp:useBean id="usuario" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!-- iconos de borrar y edit -->
    <link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css' rel='stylesheet'>

<title>Lista de Choferes</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

<div class="container">
	<div class="header">
		<span>Listado de Choferes</span>
		<button id="btnNuevoChofer" data-bs-toggle="modal" data-bs-target="#modalChofer">Nuevo Chofer</button> 
	</div>


	
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idChofer</th>
                <th data-priority="1">Nombre</th>
                <th data-priority="1">NroRegistro</th>
                <th data-priority="3">Categoria</th>
                <th data-priority="2">Vencimiento</th>
                <th data-priority="2">Telefono</th>
                <th data-priority="5">Email</th>
				<th data-priority="5">Calle</th>
				<th data-priority="5">Numero</th>
				<th data-priority="5">Piso</th>
				<th data-priority="5">Dto</th>
				<th data-priority="5">CodPost</th>
				<th data-priority="5">Localidad</th>
                <th data-priority="5">Provincia</th>
				<th data-priority="5">Pais</th>
                <th data-priority="5">IdUbicacion</th>
				<th data-priority="5">Username</th>
				<th data-priority="5">IdEmpresa</th>
         </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	 <c:forEach var="choferes" items="${listachoferes}" varStatus="orderCho">
        		<tr>
        			<td>${orderCho.count}</td>
        			<td class="visually-hidden">${choferes.idChofer}</td>
        			<td>${choferes.nombre} ${choferes.apellido}</td>
					<td>${choferes.nroRegistro}</td>
					<td>${choferes.categoria}</td>
					<td>${choferes.vencimiento}</td>
        			<td>${choferes.telefono}</td>
        			<td>${choferes.email}</td>
					<td>${choferes.calle}</td>
					<td>${choferes.numero}</td>
					<td>${choferes.piso}</td>
					<td>${choferes.dto}</td>
					<td>${choferes.codPost}</td>
					<td>${choferes.localidad}</td>
					<td>${choferes.provincia}</td>
					<td>${choferes.pais}</td>
					<td>${choferes.idUbicacion}</td>
					<td>${choferes.username}</td>
					<td>${choferes.idEmpresa}</td>
					<td><i class='bx bx-trash'></i> 
                        <i class='bx bx-edit' ></i>
                    </td>
        			
        		</tr>
        	
        	</c:forEach>
        </tbody>
    </table>
    
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->
    <jsp:include page="/WEB-INF/modales/modalChofer.jsp"></jsp:include> 

</div>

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
</body>
</html>