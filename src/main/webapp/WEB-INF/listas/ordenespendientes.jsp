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
<title>Insert title here</title>
</head>
<body>
	<h5>Envios Abiertos Pendientes</h5>
	<div class="container">
		<table id="enviosPendientes" class="display" style="width:100%">
			<thead>
				<tr>
					<th data-priority="1">#</th>
					<th hidden="true">idOrdenCarga</th>
					<th data-priority="1"># Orden</th>
					<th data-priority="1">Fecha</th>
					<th hidden="true">idUbicacionOrigen</th>
					<th data-priority="1">Ori.</th>
					<th hidden="true">idUbicacionDestino</th>
					<th data-priority="1">Des.</th>
					<th hidden="true">idmovil</th>
					<th hidden="true">idchofer</th>
					<th hidden="true">marca</th>
					<th hidden="true">modelo</th>
					<th data-priority="2"># Bien</th>
					<th data-priority="2">Patente</th>
					<th hidden="true">idmovilsemi</th>
					<th data-priority="3"># Semi</th>
					<th hidden="true">marcasemi</th>
					<th hidden="true">modelosemi</th>
					<th data-priority="3">Pat. Semi</th>
					<th data-priority="3">Usuario</th>
					<th data-priority="2">$ Declarado</th>
					<th data-priority="2">$ Seguro</th>
					<th data-priority="1">Acciones</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="OrdenesEnvio" items="${listaOrdenes}" varStatus="orderOd">
					<tr>
						<td>${orderOd.count}</td>
						<td id="idOrdenCarga_${orderOd.count}" hidden="True" >${OrdenesEnvio.idordencarga}</td>
						<td id="nroOrden_${orderOd.count}">${OrdenesEnvio.codigoordencarga}</td>
						<td id="fechaApertura_${orderOd.count}">${OrdenesEnvio.fechaapertura}</td>
						<td id="idUbicacionOrigen_${orderOd.count}" hidden="true" >${OrdenesEnvio.idubicacionorigen}</td>
						<td id="CodOrigen_${orderOd.count}">${OrdenesEnvio.codubicacionorigen}</td>
						<td id="idUbicacionDestinio_${OrdenesEnvio.idubicaciondestino}" hidden="true">${OrdenesEnvio.idubicaciondestino}</td>
						<td id="codigoUbicacionDestino_${orderOd.count}">${OrdenesEnvio.codubicaciondestino}</td>
						<td id="idMovil_${orderOd.count}" hidden="true" >${OrdenesEnvio.idmovil}</td>
						<td id="idChofer_${orderOd.count}" hidden="true" >${OrdenesEnvio.idchofer}</td>
						<td id="marca_${orderOd.count}" hidden="true" >${OrdenesEnvio.marca}</td>
						<td id="modelo_${orderOd.count}" hidden="true" >${OrdenesEnvio.modelo}</td>
						<td id="nroBien_${orderOd.count}">${OrdenesEnvio.nrobien}</td>
						<td id="patente_${orderOd.count}">${OrdenesEnvio.patente}</td>
						<td id="idmovilsemi_${orderOd.count}" hidden="true">${OrdenesEnvio.idmovilsemi}</td>
						<td id="nrobienSemi_${orderOd.count}" >${OrdenesEnvio.nrobiensemi}</td>
						<td id="marcasemi_${orderOd.count}" hidden="true">${OrdenesEnvio.marcasemi}</td>
						<td id="modelosemi_${orderOd.count}" hidden="true">${OrdenesEnvio.modelosemi}</td>
						<td id="patentesemi_${orderOd.count}" >${OrdenesEnvio.patentesemi}</td>
						<td id="usuarioAbre_${orderOd.count}"> ${OrdenesEnvio.usernameapertura}</td>
						<td id="valordeclarado_${orderOd.count}">${OrdenesEnvio.preciototaldeclarado}</td>
						<td id="valorseguro_${orderOd.count}">${OrdenesEnvio.preciototalseguro}</td>
						<td>
							<a type="button" class="btn btn-light"
							href="${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=EDIT&usr=<%=usuariologin.getIdUsuario() %>&id=${OrdenesEnvio.idordencarga}"
							id="btnEditOrden_${orderOd.count}"
							data-bs-placement="top" title="Editar"><i class='fa-solid fa-pen-to-square'></i></a>
							<a type="button" class="btn btn-light"
							href="${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=BAJA&usr=<%=usuariologin.getIdUsuario() %>&id=${OrdenesEnvio.idordencarga}"
							id="btnBorrarOrden_${orderOd.count}"
							data-bs-placement="top" title="Borrar"><i class="fa-solid fa-trash-can"></i></a>
						 	<a type="button" class="btn btn-light"
						 	href="${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=ENVIAR&usr=<%=usuariologin.getIdUsuario() %>&id=${OrdenesEnvio.idordencarga}"
							id="btnEnviarOrden_${orderOd.count}"
							data-bs-placement="top" title="Enviar"><i class="fa-solid fa-truck-fast"></i></a>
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
		
	
</body>
</html>