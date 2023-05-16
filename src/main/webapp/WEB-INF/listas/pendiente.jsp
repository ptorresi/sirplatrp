<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<!DOCTYPE html>
<html>
<head>
<!-- 	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous"> -->
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h5>Servicios Pendientes</h5>

<div class="container">

<table id="examplePendiente" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idServicio</th>
                <th data-priority="1">Numero de Servicio</th>
                <th data-priority="1">Origen</th>
                <th data-priority="1">Desino</th>
                 <th data-priority="2">Valor D</th>
                 <th data-priority="5">Seguro</th>
                 <th data-priority="2">Precio</th>
				<th data-priority="1">Acciones</th>
               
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
<!-- <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script> -->
	<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>
		
		<!-- Vinculo de jquery DAtatables -->
		<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
		
		<!-- Vinculo de responsive Datatables -->
		<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>
		
		<script >
		$(document).ready(function() {
		    var table = $('#examplePendiente').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        }
		    } )
		});
		</script>
</body>
</html>