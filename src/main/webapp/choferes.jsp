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
	<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!-- iconos de borrar y edit -->
    <link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css' rel='stylesheet'>
<!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>
<title>Lista de Choferes</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

<div class="container">
	<div class="header">
		<span>Listado de Choferes</span>
		<button id="btnNuevoChofer" data-bs-toggle="modal" data-bs-target="#modalChofer" onclick="mostrarNuevo()">Nuevo Chofer</button> 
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
                <th class="visually-hidden">idChofer</th>
                <th data-priority="1">Nombre</th>
                <th data-priority="1">Apellido</th>
                <th data-priority="1">NroRegistro</th>
                <th data-priority="3">Categoria</th>
                <th data-priority="2">Vencimiento</th>
                <th data-priority="2">Telefono</th>
                <th data-priority="5">Email</th>
				<th data-priority="5">Acciones</th>
               
         </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	 <c:forEach var="choferes" items="${listaChoferes}" varStatus="orderCho">
        		<tr>
        			<td>${orderCho.count}</td>
        			<td class="visually-hidden" id="idChofer_${orderCho.count}">${choferes.idChoferes}</td>
        			 <td id="calle_${orderCho.count}" class="visually-hidden">${choferes.calle}</td>
        			 <td id="numero_${orderCho.count}" class="visually-hidden">${choferes.numero}</td>
        			 <td id="piso_${orderCho.count}" class="visually-hidden">${choferes.piso}</td>
        			 <td id="dto_${orderCho.count}" class="visually-hidden">${choferes.dto}</td>
        			 <td id="codPost_${orderCho.count}" class="visually-hidden">${choferes.codPost}</td>
        			 <td id="provincia_${orderCho.count}" class="visually-hidden">${choferes.provincia}</td>
        			 <td id="localidad_${orderCho.count}" class="visually-hidden">${choferes.localidad}</td>
        			 <td id="pais_${orderCho.count}" class="visually-hidden">${choferes.pais}</td>
        			<td id="nombre_${orderCho.count}">${choferes.nombre}</td>
				     <td id="apellido_${orderCho.count}">${choferes.apellido}</td>
					<td id="nroRegistro_${orderCho.count}">${choferes.nroRegistro}</td>
					<td id="categoria_${orderCho.count}">${choferes.categoria}</td>
					<td id="vencimiento_${orderCho.count}">${choferes.vencimiento}</td>
        			<td id="telefono_${orderCho.count}">${choferes.telefono}</td>
        			<td id="mail_${orderCho.count}">${choferes.email}</td>
					<td>
						<button type="button" class="btn btn-light" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalChofer"  title="Editar Chofer"
        					id="btnEditarChofer_${orderCho.count}" name="btnEditarChofer"
        					onclick="detectarChofer(this)"><i class="fa-solid fa-pen-to-square"></i></button>
        				<a type="button" class="btn btn-light" 
        					href="${pageContext.request.contextPath}/sirplaTransporteServletChofer?accion=BAJACHOFER&&usuario=<%= usuariologin.getIdUsuario()%>&id=${choferes.idChoferes}"
        					id="btnBorrarCliente_${orderCho.count}" 
        					data-bs-placement="top" title="Borrar"><i class="fa-solid fa-trash-can"></i></a>
        				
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
				<script src="./js/funcionchofer.js"></script>
		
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