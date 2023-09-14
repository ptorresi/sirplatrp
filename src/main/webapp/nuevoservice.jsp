


<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<fmt:setLocale value="es_AR" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link
	href="https://cdn.jsdelivr.net/npm/@sweetalert2/theme-dark@4/dark.css"
	rel="stylesheet">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

<link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css'
	rel='stylesheet'>
<link rel="stylesheet"
	href="https://cdn.datatables.net/1.11.4/css/jquery.dataTables.min.css">
<!-- Link para el DataTable Responsive -->
<link rel="stylesheet"
	href="https://cdn.datatables.net/responsive/2.2.9/css/responsive.dataTables.min.css">

<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="servicioCabecera" class="entities.beans.BeanServicio"
	scope="request"></jsp:useBean>
<jsp:useBean id="attribOrigen" class="entities.Cliente" scope="request"></jsp:useBean>
<jsp:useBean id="attribDestino" class="entities.Cliente" scope="request"></jsp:useBean>



<title>Nuevo Servicio</title>
<style>
/* Estilos base de la tabla */
table {
	width: 100%;
}

table td, table th {
	padding: 8px;
}

/* Estilos específicos para pantallas pequeñas */
@media ( max-width : 600px) {
	table {
		display: block;
		overflow-x: auto;
	}
	.centradoResponsive {
		margin: auto;
	}
}
</style>

</head>

<body onload="alCargar()">
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

	<input hidden="true" id="tipoAbm" value="${requestScope.tipoABM}" />

	<div class="container">
		<input hidden="true" name="idUser" id="idUser"
			value=<jsp:getProperty name="usuariologin" property="idUsuario"></jsp:getProperty>>



		<input hidden="true" name="userName" id="userName"
			value=<jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>


		<input hidden="true" name="listaClientes" id="listaClientes">
		<input hidden="true" name="listaServDet" id="listaServDet"
			value="${requestScope.listaServDet}" /> <input hidden="true"
			name="listaCabeceraSer" id="listaCabeceraSer"
			value="${requestScope.servicioCabecera}" />

		<% if (request.getAttribute("tipoABM") == "M") { %>
		<input type="hidden" name="notaAlevantar" id="notaAlevantar"
			value="<jsp:getProperty name='servicioCabecera' property='nota'/>">
		<input type="hidden" name="idServicio" id="idServicio"
			value="<jsp:getProperty name='servicioCabecera' property='idServicio'/>">
		<%}	%>


		<% if (request.getAttribute("tipoABM") != "M") { %>

		<h5 class="modal-title" id="modalFichaChoferesTitle">Nuevo
			Servicio</h5>

		<% } else { %>

		<h5 class="modal-title" id="modalFichaChoferesTitle">Modificacion
			Servicio</h5>

		<%}	%>

		<br>
		<div class="d-grid">
			<div
				style="justify-content: end; display: grid; margin-right: 103px; margin-top: -14px;">

				<strong id="numeroServicio"> <% if (request.getAttribute("tipoABM") != "M") { %>
					<!-- Si no es de tipo modificación, ocultar el elemento strong -->
					<span hidden="true"></span> <% } else { %> <jsp:getProperty
						name="servicioCabecera" property="nroservicio"></jsp:getProperty>
					<input hidden="true" name="notaAlevantar" id="notaAlevantar"
					value=<jsp:getProperty name="servicioCabecera" property="nota"></jsp:getProperty>>
					<%}	%>
				</strong>

			</div>

			<div style="justify-content: end; display: grid; margin-right: 103px">

				<strong id="fecha" name="fechaServicio"> <% if (request.getAttribute("tipoABM") != "M") { %>
					<!-- Si no es de tipo modificación, ocultar el elemento strong -->
					<span hidden="true"></span> <% } else { %> <jsp:getProperty
						name="servicioCabecera" property="fecha"></jsp:getProperty> <%}%>
				</strong>

			</div>

		</div>
		<div class="d-grid" style="grid-template-columns: 1fr 1fr 1fr;">
			<div>
				<%
					if (request.getAttribute("tipoABM") != "M") {
					%>
				<button class="btn btn-primary" data-bs-toggle="modal"
					id="clientedestino" data-bs-placement="top"
					data-bs-target="#modalSelectCliente"
					onclick="BuscarClienteServicio(this)">Destino</button>
				<button class=" btn btn-primary" data-bs-toggle="modal"
					id="clienteorigen" data-bs-placement="top"
					data-bs-target="#modalSelectCliente"
					onclick="BuscarClienteServicio(this)">Origen</button>
				<div>
					<%
					} else {
					%>

					<button class="btn btn-primary" disabled id="clientedestino"
						onclick="BuscarClienteServicio(this)">Destino</button>
					<button class=" btn btn-primary" id="clienteorigen" disabled
						onclick="BuscarClienteServicio(this)">Origen</button>
					<div>

						<%} %>
						<%
					if (request.getAttribute("tipoABM") != "M") {
					%>
						<br> <label class="form-check-label" for="chkSeFracciona">
							Se Fracciona? </label> <input class="form-check-input" type="checkbox"
							value="" id="chkSeFracciona" name="chkSeFracciona">
						<%
					} else {
					%>
						<br> <label class="form-check-label" for="chkSeFracciona">Se
							Fracciona?</label> <input class="form-check-input" type="checkbox"
							id="chkSeFracciona" name="chkSeFracciona" value="true"
							${requestScope.servicioCabecera != null && requestScope.servicioCabecera.seFracciona ? 'checked' : ''}>
						<%
					}
					%>
					</div>
				</div>
				<div class="d-grid" style="justify-content: center;">
					<div class="">
						<div>
							<strong> Destino: </strong>
							<p id="nsDestino" class="destinoParrafo">
								<%
								if (request.getAttribute("tipoABM") == "M") {
								%>
								<input hidden="true" id="idmodDes"
									value=<jsp:getProperty name="attribDestino" property="idCliente"></jsp:getProperty>>
								<input hidden="true" id="nombremodDes"
									value=<jsp:getProperty name="attribDestino" property="nombre"></jsp:getProperty>>
								<input hidden="true" id="apellidomodDes"
									value=<jsp:getProperty name="attribDestino" property="apellido"></jsp:getProperty>>
								<input hidden="true" id="callemodDes"
									value=<jsp:getProperty name="attribDestino" property="calle"></jsp:getProperty>>
								<input hidden="true" id="numeromodDes"
									value=<jsp:getProperty name="attribDestino" property="numero"></jsp:getProperty>>
								<input hidden="true" id="pisomodDes"
									value=<jsp:getProperty name="attribDestino" property="piso"></jsp:getProperty>>
								<input hidden="true" id="dtomodDes"
									value=<jsp:getProperty name="attribDestino" property="dto"></jsp:getProperty>>
								<input hidden="true" id="locmodDes"
									value=<jsp:getProperty name="attribDestino" property="localidad"></jsp:getProperty>>
								<input hidden="true" id="provmodDes"
									value=<jsp:getProperty name="attribDestino" property="provincia"></jsp:getProperty>>
								<input hidden="true" id="telefmodDes"
									value=<jsp:getProperty name="attribDestino" property="telefono"></jsp:getProperty>>
								<input hidden="true" id="docmodDes"
									value=<jsp:getProperty name="attribDestino" property="documento"></jsp:getProperty>>
								<input hidden="true" id="paismodDes"
									value=<jsp:getProperty name="attribDestino" property="pais"></jsp:getProperty>>
								<input hidden="true" id="emailmodDes"
									value=<jsp:getProperty name="attribDestino" property="email"></jsp:getProperty>>
								<input hidden="true" id="idUbicacionDestino"
									name="idUbicacionDestino"
									value="${requestScope.idUbicacionDestino}" />


								<jsp:getProperty name="attribDestino" property="nombre"></jsp:getProperty>
								<jsp:getProperty name="attribDestino" property="apellido"></jsp:getProperty>
								<jsp:getProperty name="attribDestino" property="calle"></jsp:getProperty>
								<jsp:getProperty name="attribDestino" property="numero"></jsp:getProperty>
								<jsp:getProperty name="attribDestino" property="piso"></jsp:getProperty>
								<jsp:getProperty name="attribDestino" property="dto"></jsp:getProperty>
								-
								<jsp:getProperty name="attribDestino" property="localidad"></jsp:getProperty>
								-
								<jsp:getProperty name="attribDestino" property="provincia"></jsp:getProperty>


								Telefono:
								<jsp:getProperty name="attribDestino" property="telefono"></jsp:getProperty>
								DNI
								<jsp:getProperty name="attribDestino" property="documento"></jsp:getProperty>
								<%
								}
								%>
							</p>
						</div>
						<div>
							<strong> Origen: </strong>
							<p id="nsOrigen" class="origenParrafo">
								<%
								if (request.getAttribute("tipoABM") == "M") {
								%>
								<input hidden="true" id="idmodOr"
									value=<jsp:getProperty name="attribOrigen" property="idCliente"></jsp:getProperty>>
								<input hidden="true" id="nombremodOr"
									value=<jsp:getProperty name="attribOrigen" property="nombre"></jsp:getProperty>>
								<input hidden="true" id="apellidomodOr"
									value=<jsp:getProperty name="attribOrigen" property="apellido"></jsp:getProperty>>
								<input hidden="true" id="callemodOr"
									value=<jsp:getProperty name="attribOrigen" property="calle"></jsp:getProperty>>
								<input hidden="true" id="numeromodOr"
									value=<jsp:getProperty name="attribOrigen" property="numero"></jsp:getProperty>>
								<input hidden="true" id="pisomodOr"
									value=<jsp:getProperty name="attribOrigen" property="piso"></jsp:getProperty>>
								<input hidden="true" id="dtomodOr"
									value=<jsp:getProperty name="attribOrigen" property="dto"></jsp:getProperty>>
								<input hidden="true" id="locmodOr"
									value=<jsp:getProperty name="attribOrigen" property="localidad"></jsp:getProperty>>
								<input hidden="true" id="provmodOr"
									value=<jsp:getProperty name="attribOrigen" property="provincia"></jsp:getProperty>>
								<input hidden="true" id="paismodOr"
									value=<jsp:getProperty name="attribOrigen" property="pais"></jsp:getProperty>>
								<input hidden="true" id="emailmodOr"
									value=<jsp:getProperty name="attribOrigen" property="email"></jsp:getProperty>>
								<input hidden="true" id="telefmodOr"
									value=<jsp:getProperty name="attribOrigen" property="telefono"></jsp:getProperty>>
								<input hidden="true" id="docmodOr"
									value=<jsp:getProperty name="attribOrigen" property="documento"></jsp:getProperty>>
								<input hidden="true" id="idUbicacionOrigen"
									name="idUbicacionOrigen"
									value="${requestScope.idUbicacionOrigen}" />

								<jsp:getProperty name="attribOrigen" property="nombre"></jsp:getProperty>
								<jsp:getProperty name="attribOrigen" property="apellido"></jsp:getProperty>
								<jsp:getProperty name="attribOrigen" property="calle"></jsp:getProperty>
								<jsp:getProperty name="attribOrigen" property="numero"></jsp:getProperty>
								<jsp:getProperty name="attribOrigen" property="piso"></jsp:getProperty>
								<jsp:getProperty name="attribOrigen" property="dto"></jsp:getProperty>
								-
								<jsp:getProperty name="attribOrigen" property="localidad"></jsp:getProperty>
								-
								<jsp:getProperty name="attribOrigen" property="provincia"></jsp:getProperty>


								Telefono:
								<jsp:getProperty name="attribOrigen" property="telefono"></jsp:getProperty>
								DNI
								<jsp:getProperty name="attribOrigen" property="documento"></jsp:getProperty>
								<%
								}
								%>
							</p>
						</div>
					</div>
				</div>


				<div class="d-grid" style="justify-content: center;">
					<div class="">


						<p class="btn" title="Detalles Servicio" data-bs-toggle="modal"
							data-bs-placement="top" data-bs-target="#modalServicioDetalle"
							onclick="btnNuevoServiceModal()">
							<i style="color: green;" class='bx bxs-plus-circle '></i>
						</p>
						<p class=" btn" data-bs-toggle="modal" data-bs-placement="top"
							onclick="notanueva()" data-bs-target="#modalNota">
							<i style="color: blue;" class="bx bx-notepad"></i>
						</p>
					</div>
				</div>
				<br>
			</div>
			<!-- 					otro datatable que contenga la opcion de agregar detalle del servicio -->

			<!-- 					dsp me faltaria boton de detalle servicio q es como en la maqueta -->


			<div class="row">

				<table id="DetalleService">
					<thead>
						<tr>
							<th data-priority="1">#</th>
							<th hidden=true>idServicio</th>
							<th data-priority="1">Cantidad</th>
							<th data-priority="1">CantBultos</th>
							<th data-priority="1">Descripcion</th>
							<th data-priority="3">Magnitud</th>
							<th hidden=true>idLista</th>
							<th hidden=true>Vol</th>
							<th hidden=true>Peso</th>
							<th hidden=true>Valor</th>
							<th hidden=true>Porcentaje Desc</th>
							<th hidden=true>porc seg</th>
							<th hidden=true>porc iva</th>
							<th hidden=true>m seguro</th>
							<th hidden=true>m desc</th>
							<th data-priority="2">Precio</th>
							<th data-priority="5">Acciones</th>

						</tr>
					</thead>
					<tbody id="tbodyDetalle">
						<tr>
						</tr>
						<%-- 						    <% if(request.getAttribute("tipoABM")=="M"){ %> --%>
						<%-- 							      <c:forEach var="servDet" items="${listaServDet}" varStatus="orderServDet"> --%>
						<!-- 							        <tr> -->
						<%-- 							          <td data-priority="1">${orderServDet.count}</td> --%>
						<%-- 							          <td hidden="true" id="idServicioDet_${orderServDet.count}">${servDet.idServDet}</td> --%>
						<%-- 							          <td>${servDet.cantidad}</td> --%>
						<%-- 							          <td>${servDet.cantbultos}</td> --%>
						<%-- 							          <td>${servDet.descripcionenvio}</td> --%>
						<%-- 							          <td>${servDet.referencia}</td> --%>


						<%-- 							          <td>${servDet.precioEnvio}</td> --%>
						<!-- 							          <td><button class="btn fa-solid fa-trash-can cs"></button></td> -->
						<!-- 							        </tr> -->
						<%-- 							      </c:forEach> --%>
						<%-- 							 <%} %> --%>

					</tbody>
				</table>



			</div>



			<div class="modal-footer">


				<% if(request.getAttribute("tipoABM")=="M"){ %>

				<div class="row">
					<c:if test="${sessionScope.ocultarDto == 'SI'}">
					

						<div class="col-md-2">
							<input id="txtDescuentoPantalla" name="txtDescuentoPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control d-none" disabled step="0.01" value="0" />
						</div>

						<div class="col-md-2">
							<input id="txtMontoDescuentoPantalla"
								name="txtMontoDescuentoPantalla" type="number"
								class="form-control d-none" disabled step="0.01" value="0" />
						</div>
					
					</c:if>

					<c:if test="${sessionScope.ocultarDto == 'NO'}">
						<div class="col-md-2">
							<label for="txtDescuentoPantalla" class="form-label">Descuento</label>
							<input id="txtDescuentoPantalla" name="txtDescuentoPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control" step="0.01" value="0" />
						</div>

						<div class="col-md-2">
							<label for="txtMontoDescuentoPantalla" class="form-label">M
								Descuento</label> <input id="txtMontoDescuentoPantalla"
								name="txtMontoDescuentoPantalla" type="number"
								class="form-control" disabled step="0.01" value="0" />
						</div>

					</c:if>

					<c:if test="${sessionScope.ocultarSeguro == 'SI'}">

						<div class="col-md-2">
							<input id="txtSeguroPantalla" name="txtSeguroPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control d-none" step="0.01"
								value=<jsp:getProperty name="servicioCabecera" property="alicSeguro"></jsp:getProperty>>
						</div>


						<div class="col-md-2">
							<input id="txtMontoSeguroPantalla" name="txtMontoSeguroPantalla"
								type="number" class="form-control d-none" step="0.01" disabled
								value=<jsp:getProperty name="servicioCabecera" property="montoSeguro"></jsp:getProperty>>
						</div>

					</c:if>
					<c:if test="${sessionScope.ocultarSeguro == 'NO'}">
						<div class="col-md-2">
							<label for="txtSeguroPantalla" class="form-label">Seguro</label>
							<input id="txtSeguroPantalla" name="txtSeguroPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control" step="0.01"
								value=<jsp:getProperty name="servicioCabecera" property="alicSeguro"></jsp:getProperty>>
						</div>


						<div class="col-md-2">
							<label for="txtMontoSeguroPantalla" class="form-label">M
								Seguro</label> <input id="txtMontoSeguroPantalla"
								name="txtMontoSeguroPantalla" type="number" class="form-control"
								step="0.01" disabled
								value=<jsp:getProperty name="servicioCabecera" property="montoSeguro"></jsp:getProperty>>
						</div>

					</c:if>

					<c:if test="${sessionScope.ocultarIva == 'SI'}">
						<input id="txtIvaPantalla" name="txtIvaPantalla" type="number"
							onblur='forzarDosDecimales(this)' class="form-control d-none"
							step="0.01" value="0" />

						<input id="txtMontoIvaPantalla" name="txtMontoIvaPantalla"
							type="number" class="form-control d-none" disabled value="0"
							step="0.01" />
					</c:if>

					<c:if test="${sessionScope.ocultarIva == 'NO'}">

						<div class="col-md-2">
							<label for="txtIvaPantalla" class="form-label">Iva</label> <input
								id="txtIvaPantalla" name="txtIvaPantalla" type="number"
								onblur='forzarDosDecimales(this)' class="form-control"
								step="0.01" value="0" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoIvaPantalla" class="form-label">M Iva</label>
							<input id="txtMontoIvaPantalla" name="txtMontoIvaPantalla"
								type="number" class="form-control" disabled value="0"
								step="0.01" />
						</div>
					</c:if>
				</div>


				<%}	 else { %>


				<div class="row">

					<c:if test="${sessionScope.ocultarDto == 'SI'}">

						<div class="col-md-2">
							<input id="txtDescuentoPantalla" name="txtDescuentoPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control d-none" disabled step="0.01" value="0" />
						</div>

						<div class="col-md-2">
							<input id="txtMontoDescuentoPantalla"
								name="txtMontoDescuentoPantalla" type="number"
								class="form-control d-none" disabled step="0.01" value="0" />
						</div>

					</c:if>

					<c:if test="${sessionScope.ocultarDto == 'NO'}">
						<div class="col-md-2">
							<label for="txtDescuentoPantalla" class="form-label">Descuento</label>
							<input id="txtDescuentoPantalla" name="txtDescuentoPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control" step="0.01" value="0" />
						</div>

						<div class="col-md-2">
							<label for="txtMontoDescuentoPantalla" class="form-label">M
								Descuento</label> <input id="txtMontoDescuentoPantalla"
								name="txtMontoDescuentoPantalla" type="number"
								class="form-control" disabled step="0.01" value="0" />
						</div>

					</c:if>



					<c:if test="${sessionScope.ocultarSeguro == 'SI'}">

						<div class="col-md-2">
							<input id="txtSeguroPantalla" name="txtSeguroPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control d-none" step="0.01" value="0" />
						</div>


						<div class="col-md-2">
							<input id="txtMontoSeguroPantalla" name="txtMontoSeguroPantalla"
								type="number" class="form-control d-none" step="0.01" disabled
								value="0" />
						</div>

					</c:if>
					<c:if test="${sessionScope.ocultarSeguro == 'NO'}">
						<div class="col-md-2">
							<label for="txtSeguroPantalla" class="form-label">Seguro</label>
							<input id="txtSeguroPantalla" name="txtSeguroPantalla"
								type="number" onblur='forzarDosDecimales(this)'
								class="form-control" step="0.01" value="0" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoSeguroPantalla" class="form-label">M
								Seguro</label> <input id="txtMontoSeguroPantalla"
								name="txtMontoSeguroPantalla" type="number" class="form-control"
								step="0.01" disabled value="0" />
						</div>

					</c:if>
					<c:if test="${sessionScope.ocultarIva == 'SI'}">
						<input id="txtIvaPantalla" name="txtIvaPantalla" type="number"
							onblur='forzarDosDecimales(this)' class="form-control d-none"
							step="0.01" value="0" />

						<input id="txtMontoIvaPantalla" name="txtMontoIvaPantalla"
							type="number" class="form-control d-none" disabled value="0"
							step="0.01" />
					</c:if>

					<c:if test="${sessionScope.ocultarIva == 'NO'}">

						<div class="col-md-2">
							<label for="txtIvaPantalla" class="form-label">Iva</label> <input
								id="txtIvaPantalla" name="txtIvaPantalla" type="number"
								onblur='forzarDosDecimales(this)' class="form-control"
								step="0.01" value="0" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoIvaPantalla" class="form-label">M Iva</label>
							<input id="txtMontoIvaPantalla" name="txtMontoIvaPantalla"
								type="number" class="form-control" disabled value="0"
								step="0.01" />
						</div>
					</c:if>
				</div>
				<%} %>





				<div class="centradoResponsive">
					<br>

					<%
				if (request.getAttribute("tipoABM") == "M") {
				%>


					<label for="txtTotal" class="form-label">Total del Servicio</label>
					<input id="txtTotalServicio" name="txtTotalServicio"
						class="form-control" disabled
						value=<jsp:getProperty name="servicioCabecera" property="montoServicio"></jsp:getProperty>>
					<label for="txtTotalBultos" class="form-label">Cantidad
						Bultos</label> <input id="txtTotalBultos" name="txtTotalBultos"
						class="form-control" disabled
						value=<jsp:getProperty name="servicioCabecera" property="cantidadBultos"></jsp:getProperty>>
					<label for="txtTotalCobrar" class="form-label">Total a
						cobrar</label> <input id="txtTotalCobrar" name="txtTotalCobrar"
						class="form-control" disabled " step="0.01"
						value=<jsp:getProperty name="servicioCabecera" property="montoTotal"></jsp:getProperty>>

					<%
				} else {
				%>
					<label for="txtTotal" class="form-label">Total del Servicio</label>
					<input id="txtTotalServicio" name="txtTotalServicio"
						class="form-control" disabled value="0" /> <label
						for="txtTotalBultos" class="form-label">Cantidad Bultos</label> <input
						id="txtTotalBultos" name="txtTotalBultos" class="form-control"
						disabled value="0" /> <label for="txtTotalCobrar"
						class="form-label">Total a cobrar</label> <input
						id="txtTotalCobrar" name="txtTotalCobrar" class="form-control"
						disabled value="0" step="0.01" />


					<%
				}
				%>


				</div>
				<div style="margin-top: auto;">
					<%
						if (request.getAttribute("tipoABM") == "M") {
						%>
					<button type="button" onclick="validarQueAllaOrigenDestino()"
						id="submitModServicio" name="submitModServicio"
						class="btn btn-primary">Modificar</button>
					<%}	 else { %>
					<button type="button" onclick="validarQueAllaOrigenDestino()"
						id="submitNuevoServicio" name="submitNuevoServicio"
						class="btn btn-primary">Guardar</button>
					<%} %>

				</div>
			</div>


		</div>

		<jsp:include page="/WEB-INF/modales/modalBuscarClienteDestino.jsp"></jsp:include>
		<jsp:include page="/WEB-INF/modales/modalCrearNota.jsp"></jsp:include>


		<div class="modal" id="modalServicioDetalle" tabindex="-1"
			aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
			<div class="modal-dialog modal-dialog-centered modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title" id="modalFichaListaPrecioTitle">Servicio
							Detalle</h5>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Close"></button>
					</div>
					<div class="modal-body">
						<form id="frmFichaListaPrecioDet" method="post">
							<input type="hidden" id="tipoAbm" />
							<div class="row">
								<div class="col-md-12">
									<label for="txtDescripcionEnvio" class="form-label">Descripcion
										Envio</label> <input id="txtDescripcionEnvio"
										name="txtDescripcionEnvio" type="text" class="form-control"
										required />
									<div class="invalid-feedback">Descripcion es requerida</div>
								</div>

							</div>
							<div class="row">
								<div class="col-md-5">
									<label for="txtCantidad" class="form-label">Cantidad</label> <input
										id="txtCantidad" name="txtCantidad" type="number"
										class="form-control" required />
								</div>
								<div class="col-md-5">
									<label for="txtCantidadBultos" class="form-label">Cantidad
										Bultos</label> <input id="txtCantidadBultos" name="txtCantidadBultos"
										type="number" class="form-control" required />
								</div>
								<div class="col-md-2">
									<label for="txtEsFragil">Es Fragil </label> <input
										id="txtEsFragil" name="txtEsFragil" type="checkbox"
										class="form-check-input" required />
								</div>
							</div>
							<div class="row">
								<div class="col-md-2">
									<label for="txtPeso" class="form-label">Peso (kg)</label> <input
										id="txtPeso" name="txtPeso" type="number" class="form-control"
										required />
									<div class="invalid-feedback">Peso es requreida</div>
								</div>
								<div class="col-md-2">
									<label for="txtLargo" class="form-label">Largo (M)</label> <input
										id="txtLargo" name="txtLargo" type="number"
										class="form-control" />

								</div>
								<div class="col-md-2">
									<label for="txtAncho" class="form-label">Ancho (M)</label> <input
										id="txtAncho" name="txtAncho" type="number"
										class="form-control" />

								</div>

								<div class="col-md-2">
									<label for="txtAlto" class="form-label">Alto (M)</label> <input
										id="txtAlto" name="txtAlto" type="number" step=".01"
										class="form-control" />

								</div>

								<div class="col-md-2">
									<label for="txtVolumen" class="form-label">Volumen (m3)</label>

									<input id="txtVolumen" name="txtVolumen" class="form-control"
										disabled />

								</div>
								<div class="col-md-2">
									<label for="" class="form-label">V Declarado</label> <input
										id="txtVDeclarado" name="txtVDeclarado" class="form-control" />

								</div>
							</div>

							<div class="row">
								<div class="mt-3"
									style="display: flex; justify-content: center;">
									<button class="btn btn-warning" type="button"
										onclick="calcPrecio()"
										style="display: grid; justify-content: center;">Mostrar
										Precios</button>
								</div>
								<div class="col-md-3">
									<div class="d-flex">
										<label for="" class="form-label">Peso</label>
										<div class="form-check form-switch"
											style="margin-left: 10px; margin-top: 1px;">
											<input class="form-check-input" type="radio" id="checkPeso"
												name="checkk" onclick="seleccionarPrecio()">
										</div>
									</div>
									<div class="input-group mb-3">

										<span class="input-group-text">$</span> <select
											id="txtCobrarPeso" name="txtCobrarPeso" class="form-select">
										</select> <br>
										<p class="text-primary"
											style="display: block ruby; font-size: 13px;"
											id="descripcionListaPeso"></p>
									</div>
								</div>

								<div class="col-md-3">
									<div class="d-flex">
										<label for="" class="form-label">Volumen</label>

										<div class="form-check form-switch"
											style="margin-left: 10px; margin-top: 1px;">
											<input class="form-check-input" type="radio"
												id="checkVolumen" name="checkk"
												onclick="seleccionarPrecio()">
										</div>
									</div>

									<div class="input-group mb-3">

										<span class="input-group-text">$</span> <select
											id="txtCobrarVol" name="txtCobrarVol" class="form-select">
										</select> <br>
										<p class="text-primary"
											style="display: block ruby; font-size: 13px;"
											id="listaPrecioVol"></p>
									</div>




								</div>
								<div class="col-md-3">
									<div class="d-flex">
										<label for="" class="form-label">Valor</label>

										<div class="form-check form-switch"
											style="margin-left: 10px; margin-top: 1px;">
											<input class="form-check-input" type="radio" name="checkk"
												id="checkValor" onclick="seleccionarPrecio()">
										</div>
									</div>

									<div class="input-group mb-3">

										<span class="input-group-text">$</span> <select
											id="txtCobrarValor" name="txtCobrarValor" class="form-select">
										</select> <br>
										<p class="text-primary"
											style="display: block ruby; font-size: 13px;"
											id="listaPrecioValor"></p>
									</div>



								</div>

								<div class="col-md-3">
									<div class="d-flex">
										<label for="" class="form-label">Manual</label>

										<div class="form-check form-switch"
											style="margin-left: 10px; margin-top: 1px;">
											<input class="form-check-input" type="radio" name="checkk"
												id="checkManual">
										</div>
									</div>

									<div class="input-group mb-3">

										<input class="form-control" type="number" id="txtCobrarMan">
									</div>



								</div>
							</div>
							<!-- valdar con javascript q si tocas uno el otro descheckeee ya que no encontre la forma de hacerlo con boostrap -->
							<!-- tambien esto de lista de precio, cuando se agregue javascript agregarle cual es la lista llamada -->
							<div class="row">

<%-- 								<c:if test="${sessionScope.ocultarDtoD == 'SI'}"> --%>

<!-- 									<div class="col-md-2"> -->
<!-- 										<label for="txtDescuento" class="form-label d-none">Descuento</label> -->
<!-- 										<input id="txtDescuento" name="txtDescuento" type="number" -->
<!-- 											value="0" class="form-control d-none" /> -->
<!-- 									</div> -->

<!-- 									<div class="col-md-2"> -->
<!-- 										<label for="txtMontoDescuento" class="form-label d-none">M -->
<!-- 											Descuento</label> <input id="txtMontoDescuento" -->
<!-- 											name="txtMontoDescuento" type="number" class="form-control d-none" -->
<!-- 											value="0"/> -->
<!-- 									</div> -->

<%-- 								</c:if> --%>


<%-- 								<c:if test="${sessionScope.ocultarDtoD == 'NO'}"> --%>

									<div class="col-md-2">
								<label for="txtDescuento" class="form-label">Descuento</label> <input
									id="txtDescuento" name="txtDescuento" type="number" value="0"
									class="form-control"/>
							</div>

							<div class="col-md-2">
								<label for="txtMontoDescuento" class="form-label">M
									Descuento</label> <input id="txtMontoDescuento"
									name="txtMontoDescuento" type="number" class="form-control" disabled value="0"/>
							</div>

<%-- 								</c:if> --%>


<%-- 								<c:if test="${sessionScope.ocultarSeguroD == 'SI'}"> --%>


<!-- 									<div class="col-md-2"> -->
<!-- 										<label for="txtSeguro" class="d-none form-label">Seguro</label> -->
<!-- 										<input id="txtSeguro" name="txtSeguro" type="number" value="0" -->
<!-- 											class="form-control d-none" /> -->
<!-- 									</div> -->


<!-- 									<div class="col-md-2"> -->
<!-- 										<label for="txtMontoSeguro" class="d-none form-label ">M -->
<!-- 											Seguro</label> <input id="txtMontoSeguro" name="txtMontoSeguro" -->
<!-- 											type="number" class="d-none form-control" disabled value="0" /> -->
<!-- 									</div> -->


<%-- 								</c:if> --%>


<%-- 								<c:if test="${sessionScope.ocultarSeguroD == 'NO'}"> --%>


									<div class="col-md-2">
										<label for="txtSeguro" class="form-label">Seguro</label> <input
											id="txtSeguro" name="txtSeguro" type="number" value="0"
											class="form-control" />
									</div>


									<div class="col-md-2">
										<label for="txtMontoSeguro" class="form-label">M
											Seguro</label> <input id="txtMontoSeguro" name="txtMontoSeguro"
											type="number" class="form-control" disabled value="0" />
									</div>


<%-- 								</c:if> --%>

<%-- 								<c:if test="${sessionScope.ocultarIvaD == 'SI'}"> --%>


<!-- 									<div class="col-md-2"> -->
<!-- 										<label for="txtIva" class="form-label d-none">Iva</label> <input -->
<!-- 											id="txtIva" name="txtIva" type="number" class="d-none form-control" -->
<!-- 											value="0" /> -->
<!-- 									</div> -->


<!-- 									<div class="col-md-2"> -->
<!-- 										<label for="txtMontoIva" class="form-label d-none">M -->
<!-- 											Iva</label> <input id="txtMontoIva" name="txtMontoIva" type="number" -->
<!-- 											class="form-control d-none" disabled value="0" /> -->
<!-- 									</div> -->
<%-- 								</c:if> --%>

<%-- 								<c:if test="${sessionScope.ocultarIvaD == 'NO'}"> --%>


									<div class="col-md-2">
										<label for="txtIva" class="form-label">Iva</label> <input
											id="txtIva" name="txtIva" type="number" class="form-control"
											value="0" />
									</div>


									<div class="col-md-2">
										<label for="txtMontoIva" class="form-label">M Iva</label> <input
											id="txtMontoIva" name="txtMontoIva" type="number"
											class="form-control" disabled value="0" />
									</div>
<%-- 								</c:if> --%>


							</div>

							<div class="row d-flex flex-row-reverse ">

								<div class="col-md-4 ">
									<label for="txtTotal" class="form-label">Total</label> <input
										id="txtTotal" name="txtTotal" class="form-control" />

								</div>
							</div>
							<div class="modal-footer">
								<button type="button" class="btn btn-secondary"
									data-bs-dismiss="modal">Cerrar</button>

								<button type="button" class="btn btn-primary"
									id="submitDetalleService">Guardar</button>

								<button type="button" class="btn btn-primary"
									id="modificarListaPrecioDetalle" data-bs-dismiss="modal">
									Modificar</button>



							</div>
						</form>

					</div>

				</div>
			</div>
		</div>



		<script type="application/javascript" src="./js/funcionservicio.js"></script>



		<script
			src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
			integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
			crossorigin="anonymous"></script>
		<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>

		<!-- Vinculo de jquery DAtatables -->
		<script
			src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>

		<!-- Vinculo de responsive Datatables -->
		<script
			src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>

		<script>
		$(document).ready(function() {
		    var table = $('#clientesDatatable').DataTable( {
		    	responsive: true,
		    	  scrollX: true,
				language: { url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
				        },
		        ajax: {
					url:'/sirpla-transporte/sirplaTransporteServletClientes?accion=BUSCARCLIENTESERVICE&uId=' + mnuIdUser + '&srh=',
					dataSrc:''
					       
		        },
		        columns: [
					{
						data: null,
						"render": function() { return contFila++ }
					},
					{ data: 'idCliente', visible: false },
					{ data: 'nombre',
						"render": function ( data, type, row, meta ) {
					      return '<a href="#" id="nombreCliente" data-bs-dismiss="modal">'+ data + '</a>';
				    } },
					{ data: 'telefono',className: 'respon'},
					{ data: 'email',className: 'respon'},
					{ data: 'domicilio' },
					{ data: 'tipoDoc',className: 'respon'},
					{ data: 'documento',className:'respon'},
					{ data: 'tipoCliente', visible: false},
					{ data:	'apellido', visible: false},
					{ data:	'calle', visible: false},
					{ data:	'numero', visible: false},
					{ data:	'piso', visible: false},
					{ data:	'dto', visible: false},
					{ data:	'codPost', visible: false},
					{ data:	'localidad', visible: false},
					{ data:	'provincia', visible: false},
					{ data:	'pais', visible: false},
					{ data: 'ubicacion', visible: false},
					{ data: 'usuario', visible: false},
					
					
				]
		    	
		    });
		    
		   $('#clientesDatatable').on('click', 'a', function(e){
			   var data = table.row($(this).parents('tr')).data();
			   switch(e.currentTarget.id){
			   case 'nombreCliente':				   
				   seleccionCliente(data);
				   break;
			   }
		   })
		});
		</script>


		<!-- // 		function mandarJsonDesdeMiJsp() { -->
		<%-- //             var jsonData = ${new Gson().toJson(listaServDet)}; --%>
		<!-- //             console.log(jsonData); -->
		<!-- //             // Puedes acceder a los datos en 'jsonData' desde JavaScript -->
		<!-- //             // Por ejemplo: -->
		<!-- //             for (var i = 0; i < jsonData.length; i++) { -->
		<!-- //                 var cantidad = jsonData[i].cantidad; -->
		<!-- //                 var cantbultos = jsonData[i].cantbultos; -->
		<!-- //                 // Y así sucesivamente... -->
		<!-- //             } -->
		<!-- //         } -->




		<script src="https://kit.fontawesome.com/bd12a30214.js"
			crossorigin="anonymous"></script>
		<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
</body>



</html>