<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Lista de Servicios</title>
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
</head>
<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

<div class="container">
<div class="header">
<div class="mb-1">
		<h5>Listado de Servicios</h5>
	</div>
		<br>
						<div style="display:flex;justify-content: end;margin-top: -14px;"">
				<a class="btn btn-primary" href="${pageContext.request.contextPath}/nuevoservice.jsp" id="btnNuevoServicio">Nuevo Servicio</a> 
				</div>
				<ul class="nav nav-tabs" style="margin-top: -38px;">
				  <li class="nav-item">
				<a href="${pageContext.request.contextPath}/pendiente.jsp" class="nav-link">Pendiente</a> 
				  </li>
				  <li class="nav-item">
				<a href="${pageContext.request.contextPath}/encamino.jsp" class="nav-link">En camino</a> 
				  </li>
				  <li class="nav-item">
				<a href="${pageContext.request.contextPath}/echo.jsp" class="nav-link" >Realizado</a> 
                 </li>
		</ul>
		
	

</div>
	
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idServicio</th>
                <th data-priority="1">Numero de Servicio</th>
                <th data-priority="1">Se Fracciona</th>
                <th data-priority="1">Estado de cobro</th>
                <th data-priority="3">Estado despacho</th>
                <th data-priority="2">Nota</th>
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
			<!--  	<script src="./js/funcionchofer.js"></script> -->
		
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