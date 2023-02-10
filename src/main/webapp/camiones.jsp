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
    <!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous">
    </script>
<title>Lista de Camiones</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

<div class="container">
	<div class="header">
		<span>Listado de Camiones</span>
		<button id="btnNuevoCamion" data-bs-toggle="modal" data-bs-target="#modalCamion" onclick="mostrarNuevo()">Camion nuevo</button> 
	<%
			if(request.getAttribute("tieneerror") == "si") {
     	%>
     			
			<div class="alert alert-danger" role="alert">
			  <%= request.getAttribute("mensajeerror") %>
			</div>
 			
     				
     				
     	<%} %>
	
	</div>


	
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idCamion</th>
                <th data-priority="1">NroBien</th>
                <th data-priority="1">Marca</th>
                <th data-priority="1">Modelo</th>
                <th data-priority="3">Descripcion</th>
                <th data-priority="2">Patente</th>
                <th data-priority="2">Tara</th>
                <th data-priority="2">Carga Max</th>
                <th class="visually-hidden">IdUbicacion</th>
				<th class="visually-hidden">Username</th>
				<th class="visually-hidden">IdEmpresa</th>
				<th data-priority="3">Acciones</th>
			</tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	 <c:forEach var="camiones" items="${listaCamiones}" varStatus="orderCli">
        		<tr>
        			<td>${orderCli.count}</td>
        			<td class="visually-hidden" id="idMovil_${orderCli.count}">${camiones.idMovil}</td>
        			<td id="nroBien_${orderCli.count}">${camiones.nroBien}</td>
        			<td id="marca_${orderCli.count}">${camiones.marca} </td>
					<td id="modelo_${orderCli.count}">${camiones.modelo}</td>
					<td id="descripcion_${orderCli.count}">${camiones.descripcion}</td>
					<td id="patente_${orderCli.count}">${camiones.patente}</td>
        			<td id="tara_${orderCli.count}">${camiones.tara}</td>
        			<td id="cargaMax_${orderCli.count}">${camiones.cargaMax}</td>
        			<td id="idUbicacion_${orderCli.count}" class="visually-hidden">${camiones.idUbicacion}</td>
                    <td id="userName_${orderCli.count}" class="visually-hidden">${camiones.userName}</td>
                    <td id="idEmpresa_${orderCli.count}" class="visually-hidden">${camiones.idEmpresa}</td>
        			<td>
        			
        			<button class="btn" data-bs-toggle="modal" data-bs-target="#modalCamion">
                        <i id="btneditar_${orderCli.count}" class='fa-solid fa-pen-to-square' onclick="detectarCamion(this)" ></i>
                    </button>
                    
                        <a type="button" class="btn btn-light"  data-bs-toggle="modal" 
        				    data-bs-placement="top" data-bs-target="#modalBorrar"
        					id="btnBorrarChofer_${orderCli.count}" 
        					onclick="mostrarFuncionAEliminar(this)"
        					data-bs-placement="top" title="Borrar"><i class="fa-solid fa-trash-can"></i></a>
                    </td>
        			
<!--         									sirpla-transporte/sirplaTransporteServletCamiones?idABorrar=0005&campo1=HELVETICA&campo2=HEL-32&campoConfirmacion=BoRRar -->
        			
        		</tr>
        	
        	</c:forEach> 
        </tbody>
    </table>
    
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->
    <jsp:include page="/WEB-INF/modales/modalCamion.jsp"></jsp:include> 
        <jsp:include page="/WEB-INF/modales/modalConfirmacionBorrar.jsp"></jsp:include>
    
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
		
		<script src="./js/funcioncamion.js"></script>
		
</body>
</html>