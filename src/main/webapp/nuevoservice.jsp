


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

    <link rel="stylesheet" href="validacionesSirpla.css">

<jsp:useBean
		id="usuariologin"
		class="entities.Usuario"
		scope="session">

</jsp:useBean>
<jsp:useBean
		id="servicioCabecera"
		class="entities.beans.BeanServicio"
		scope="request">

</jsp:useBean>
<jsp:useBean
		id="attribOrigen"
		class="entities.Cliente"
		scope="request">

</jsp:useBean>
<jsp:useBean
		id="attribDestino"
		class="entities.Cliente"
		scope="request">

</jsp:useBean>

	<c:set var="menuPath" value="/WEB-INF/comunes/menu.jsp"/>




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
<jsp:include page="${menuPath}"/>



<input type="hidden" id="tipoAbm" value="${requestScope.tipoABM}" />

	<div class="container">
		<input type="hidden" name="idUser" id="idUser"
			value=${usuariologin.idUsuario}>

		<input type="hidden" name="idUbicacionUsuario" id="idUbicacionUsuario"
			value = "${requestScope.idUbicacionUsuario}">
			
		<input type="hidden" name="estadoServicio" id="estadoServicio"
			value=<jsp:getProperty name="servicioCabecera" property="estadoDespacho"></jsp:getProperty>>

		<input type="hidden" name="userName" id="userName"
			value=<jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>


		<input type="hidden" name="listaClientes" id="listaClientes">
<!-- 		<input type="hidden" name="listaServDet" id="listaServDet" -->
<%-- 			value="${requestScope.listaServDet}" />  --%>
			<input type="hidden"
			name="listaCabeceraSer" id="listaCabeceraSer"
			value="${requestScope.servicioCabecera}" />
			
		

		<% if ("M".equals(request.getAttribute("tipoABM")) || "D".equals(request.getAttribute("tipoABM"))) { %>
			<input type="hidden" name="notaAlevantar" id="notaAlevantar"
			value="<jsp:getProperty name='servicioCabecera' property='nota'/>">
			<input type="hidden" name="idServicio" id="idServicio"
			value="<jsp:getProperty name='servicioCabecera' property='idServicio'/>">
		<%}	%>


		<% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>

			<h5 class="modal-title" id="modalFichaChoferesTitle">Nuevo Servicio</h5>

		<% } else { %>

			<h5 class="modal-title" id="modalFichaChoferesTitle">Modificacion Servicio</h5>

		<%}	%>

		<br>
		<div class="d-grid">
			<div
				style="justify-content: end; display: grid; margin-right: 103px; margin-top: -14px;">

				<strong id="numeroServicio"> <% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>

					<!-- Si no es de tipo modificación, ocultar el elemento strong -->
					<span hidden></span> <% } else { %>
						${servicioCabecera.nroservicio}
						<input type="hidden" name="notaAlevantar" id="notaAlevantar" value=${servicioCabecera.nota}>
					<%}	%>
				</strong>

			</div>

			<div style="justify-content: end; display: grid; margin-right: 103px">

				<strong id="fecha" name="fechaServicio"><% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>

					<!-- Si no es de tipo modificación, ocultar el elemento strong -->
					<span hidden></span> <% } else { %> <jsp:getProperty
						name="servicioCabecera" property="fecha"></jsp:getProperty> <%}%>
				</strong>

			</div>

		</div>
		<div class="d-grid" style="grid-template-columns: 1fr 1fr 1fr;">
			<div>
				<% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>

						<button class=" btn btn-primary" data-bs-toggle="modal"
								id="clienteorigen" data-bs-placement="top"
								data-bs-target="#modalSelectCliente"
								onclick="BuscarClienteServicio(this)">Origen
						</button>
						<button class="btn btn-primary" data-bs-toggle="modal"
							id="clientedestino" data-bs-placement="top"
							data-bs-target="#modalSelectCliente"
							onclick="BuscarClienteServicio(this)">Destino
						</button>

					<div>
					<%
				} else {
					%>

						<button class="btn btn-primary" disabled id="clientedestino"
							onclick="BuscarClienteServicio(this)">Destino
						</button>
						<button class=" btn btn-primary" id="clienteorigen" disabled
							onclick="BuscarClienteServicio(this)">Origen
						</button>
					 <div>

				<%} %>
				
						
						
<%-- 						 <c:set var="isAlta" value = "${requestScope.tipoAbm == 'A'}" /> --%>
<%-- 						 <c:set var="isChecked" value = "${requestScope.servicioCabecera != null && requestScope.servicioCabecera.seFracciona}" /> --%>
<%-- 						 <c:set var="isDisabled" value = "${estadoServicio != 'P'}" /> --%>
						 
<!-- 						 <br> <label class="form-check-label" for="chkSeFracciona">Se Fracciona? </label>   -->
<!--  						 	  <input class="form-check-input" type="checkbox" id="chkSeFracciona" name="chkSeFracciona" -->
<%--  						 	  value= ${isAlta ? '':'true'} --%>
<%--  						 	  ${isChecked ? 'checked':'' } --%>
<%--  						 	  ${isDisabled ? 'disabled':'' } --%>
<!-- 						 > -->
						 
						<div class ="row">
							<div class="col-md-4">
							
							<% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>
							
								 <br> <label class="form-check-label" for="chkSeFracciona">
								Se Fracciona? </label> <input class="form-check-input" type="checkbox"
								value="" id="chkSeFracciona" name="chkSeFracciona">
							<%
								} else {
							%>
						
								<br> <label class="form-check-label" for="chkSeFracciona">Se Fracciona? </label> 
							 	<input class="form-check-input" type="checkbox" id="chkSeFracciona" name="chkSeFracciona"
								value="true"  
							
					   		
								${requestScope.servicioCabecera != null && requestScope.servicioCabecera.seFracciona ? 'checked' : ''}
								<c:if test="${estadoServicio != 'P'}">
	    							disabled
								</c:if>
							
							
								>
							<%}%> 
							</div>
							<div class="col-md-4">
								<br>
								<label class="form-check-label" for="chkEsMudanza">Es Mudanza? </label> 
							 	<input class="form-check-input" type="checkbox" id="chkEsMudanza" name="chkEsMudanza"

								<c:if test="${servicioCabecera.esMudanza == true}">
									value="true" checked
								</c:if>
								>

							</div>
							<div class="col-md-4">
								<br>
								<label class="form-check-label " for="chkMismoRemOrig" disabled >= Destino </label>
							 	<input class="form-check-input " type="checkbox" id="chkMismoRemOrig" name="chkMismoRemOrig" disabled >
							</div>
						</div>
										
					<% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>
						<div class="row">
					<% } else { %>
						<div class="d-none">
					<% } %>
					
					        <div class="col-md-5">
					            <label for="selectUbicacionClienteOrigen" class="form-label">Cod origen</label>
					            <select id="selectUbicacionClienteOrigen" name="selectUbicacionClienteOrigen" aria-label="Default select example" class="form-select">
					            </select>
					        </div>
							<div class="col-md-5">
					            <label for="selectUbicacionClienteDestino" class="form-label">Cod destino</label>
					            <select id="selectUbicacionClienteDestino" name="selectUbicacionClienteDestino" aria-label="Default select example" class="form-select">
					            </select>
					        </div>
					        
					        
					    </div>
					    <div class="d-flex">
							<% if (!"M".equals(request.getAttribute("tipoABM")) && !"D".equals(request.getAttribute("tipoABM"))) { %>
						        
						        <p id="codUbicacionOr"></p>
						        <p id="codUbicacionDest"></p>
						        
						    <% } else { %>
						    	<p id="codUbicacionOr"></p>
						    	<p id="codUbicacionDest"></p>						        
						        <p id="codigoRecorrido"><jsp:getProperty name='servicioCabecera' property='codigoRecorrido'/></p>
						    <% } %>
						</div>

					</div>
				</div>
				<div class="d-grid" style="justify-content: center;">
					<div class="">
						<div>
							<strong> Origen: </strong>
							<p id="nsOrigen" class="OrigenParrafo">
								<% if ("M".equals(request.getAttribute("tipoABM")) || "D".equals(request.getAttribute("tipoABM"))) { %>

									<input type="hidden" id="idmodOri"
										   value=<jsp:getProperty name="attribOrigen" property="idCliente"></jsp:getProperty>>
									<input type="hidden" id="nombremodOri"
										   value=<jsp:getProperty name="attribOrigen" property="nombre"></jsp:getProperty>>
									<input type="hidden" id="apellidomodOri"
										   value=<jsp:getProperty name="attribOrigen" property="apellido"></jsp:getProperty>>
									<input type="hidden" id="callemodOri"
										   value=<jsp:getProperty name="attribOrigen" property="calle"></jsp:getProperty>>
									<input type="hidden" id="numeromodOri"
										   value=<jsp:getProperty name="attribOrigen" property="numero"></jsp:getProperty>>
									<input type="hidden" id="pisomodOri"
										   value=<jsp:getProperty name="attribOrigen" property="piso"></jsp:getProperty>>
									<input type="hidden" id="dtomodOri"
										   value=<jsp:getProperty name="attribOrigen" property="dto"></jsp:getProperty>>
									<input type="hidden" id="locmodOri"
										   value=<jsp:getProperty name="attribOrigen" property="localidad"></jsp:getProperty>>
									<input type="hidden" id="barrioOri"
										   value=<jsp:getProperty name="attribOrigen" property="barrio"></jsp:getProperty>>
									<input type="hidden" id="provmodOri"
										   value=<jsp:getProperty name="attribOrigen" property="provincia"></jsp:getProperty>>
									<input type="hidden" id="telefmodOri"
										   value=<jsp:getProperty name="attribOrigen" property="telefono"></jsp:getProperty>>
									<input type="hidden" id="docmodOri"
										   value=<jsp:getProperty name="attribOrigen" property="documento"></jsp:getProperty>>
									<input type="hidden" id="paismodOri"
										   value=<jsp:getProperty name="attribOrigen" property="pais"></jsp:getProperty>>
									<input type="hidden" id="emailmodOri"
										   value=<jsp:getProperty name="attribOrigen" property="email"></jsp:getProperty>>
									<input type="hidden" id="idUbicacionOrigen"
										   name="idUbicacionOrigen"
										   value="${requestScope.idUbicacionOrigen}" />


<%--									<jsp:getProperty name="attribOrigen" property="nombre"></jsp:getProperty>--%>
<%--									<jsp:getProperty name="attribOrigen" property="apellido"></jsp:getProperty>--%>
                                    ${attribOrigen.nombre} ${attribOrigen.apellido}

                                    <% if(request.getAttribute("attribOrigen.idCliente") != null &&
                                        !request.getAttribute("attribOrigen.idCliente").toString().isEmpty()) { %>
                                        <jsp:getProperty name="attribOrigen" property="calle"></jsp:getProperty>
                                        <jsp:getProperty name="attribOrigen" property="numero"></jsp:getProperty>
                                        <jsp:getProperty name="attribOrigen" property="piso"></jsp:getProperty>
                                        <jsp:getProperty name="attribOrigen" property="dto"></jsp:getProperty>
                                        -
                                        <jsp:getProperty name="attribOrigen" property="localidad"></jsp:getProperty>
                                        -
                                        <jsp:getProperty name="attribOrigen" property="provincia"></jsp:getProperty>

                                        DNI
                                        <jsp:getProperty name="attribOrigen" property="documento"></jsp:getProperty>

                                    <% } %>

									Telefono:
<%--									<jsp:getProperty name="attribOrigen" property="telefono"></jsp:getProperty>--%>
                                    ${attribOrigen.telefono}
								<%
									}
								%>
							</p>

							<strong> Destino: </strong>
							<p id="nsDestino" class="destinoParrafo">
								<% if ("M".equals(request.getAttribute("tipoABM")) || "D".equals(request.getAttribute("tipoABM"))) { %>

									<input type="hidden" id="idmodDes"
										value=<jsp:getProperty name="attribDestino" property="idCliente"></jsp:getProperty>>
									<input type="hidden" id="nombremodDes"
										value=<jsp:getProperty name="attribDestino" property="nombre"></jsp:getProperty>>
									<input type="hidden" id="apellidomodDes"
										value=<jsp:getProperty name="attribDestino" property="apellido"></jsp:getProperty>>
									<input type="hidden" id="callemodDes"
										value=<jsp:getProperty name="attribDestino" property="calle"></jsp:getProperty>>
									<input type="hidden" id="numeromodDes"
										value=<jsp:getProperty name="attribDestino" property="numero"></jsp:getProperty>>
									<input type="hidden" id="pisomodDes"
										value=<jsp:getProperty name="attribDestino" property="piso"></jsp:getProperty>>
									<input type="hidden" id="dtomodDes"
										value=<jsp:getProperty name="attribDestino" property="dto"></jsp:getProperty>>
									<input type="hidden" id="locmodDes"
										value=<jsp:getProperty name="attribDestino" property="localidad"></jsp:getProperty>>
									<input type="hidden" id="barrioDes"
										value=<jsp:getProperty name="attribDestino" property="barrio"></jsp:getProperty>>
									<input type="hidden" id="provmodDes"
										value=<jsp:getProperty name="attribDestino" property="provincia"></jsp:getProperty>>
									<input type="hidden" id="telefmodDes"
										value=<jsp:getProperty name="attribDestino" property="telefono"></jsp:getProperty>>
									<input type="hidden" id="docmodDes"
										value=<jsp:getProperty name="attribDestino" property="documento"></jsp:getProperty>>
									<input type="hidden" id="paismodDes"
										value=<jsp:getProperty name="attribDestino" property="pais"></jsp:getProperty>>
									<input type="hidden" id="emailmodDes"
										value=<jsp:getProperty name="attribDestino" property="email"></jsp:getProperty>>
									<input type="hidden" id="idUbicacionDestino"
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

						</div>
					</div>
					
				</div>


				<div class="d-grid" style="justify-content: center;">
					<div class="">

						<%  //Codigo para deshabilitar los botones de alta de nuevo detalle de servicio
							String estadoDespacho = servicioCabecera.getEstadoDespacho();
							boolean deshabilitarBoton = estadoDespacho != null && (estadoDespacho.equals("C") || estadoDespacho.equals("R"));
							String estiloDeshabilitado = "style='pointer-events: none; opacity: 0.6;'";
						%>


						<p class="btn" title="Detalles Servicio" data-bs-toggle="modal"
							data-bs-placement="top" data-bs-target="#modalServicioDetalle"
                            id = "btnDetalleServicio"
							onclick="btnNuevoServiceModal()" role="button"
							<%= deshabilitarBoton ? estiloDeshabilitado : "" %>>
							<i style="color: green;" class='bx bxs-plus-circle '></i>
						</p>
						<p class=" btn" data-bs-toggle="modal" data-bs-placement="top"
							id = "btnNotaNueva"
                           onclick="notanueva()" data-bs-target="#modalNota">
							<i style="color: blue;" class="bx bx-notepad"></i>
						</p>
						<p class=" btn" data-bs-placement="top"
                            id = "btnMostrarValoresSumados"
							onclick="mostrarValoresSumados()" data-bs-target="#modalCalculoPrecioCheck"
							<%= deshabilitarBoton ? estiloDeshabilitado : "" %>>
							<i  style="color: green;"  class='bx bx-money-withdraw'></i>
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
							<th hidden>idServicio</th>
							<th data-priority="1">Cantidad</th>
							<th data-priority="1">CantBultos</th>
							<th data-priority="1">Descripcion</th>
							<th data-priority="3">Magnitud</th>
							<th hidden>idLista</th>
							<th hidden>Vol</th>
							<th hidden>Peso</th>
							<th hidden>Valor</th>
							<th hidden>Porcentaje Desc</th>
							<th hidden>porc seg</th>
							<th hidden>porc iva</th>
							<th hidden>m seguro</th>
							<th hidden>m desc</th>
							<th data-priority="2">Precio</th>
							<th data-priority="5">Acciones</th>

						</tr>
					</thead>
					<tbody id="tbodyDetalle">


					</tbody>
				</table>



			</div>



			<div class="modal-footer">


				<% if ("M".equals(request.getAttribute("tipoABM")) || "D".equals(request.getAttribute("tipoABM"))) { %>
	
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

					<% if ("M".equals(request.getAttribute("tipoABM")) || "D".equals(request.getAttribute("tipoABM"))) { %>



					<label for="txtTotalServicio" class="form-label">Total del Servicio</label>
					<input id="txtTotalServicio" name="txtTotalServicio"
						class="form-control" disabled
						value=<jsp:getProperty name="servicioCabecera" property="montoServicio"></jsp:getProperty>>
					<label for="txtTotalBultos" class="form-label">Cantidad
						Bultos</label> <input id="txtTotalBultos" name="txtTotalBultos"
						class="form-control" disabled
						value=<jsp:getProperty name="servicioCabecera" property="cantidadBultos"></jsp:getProperty>>
					<label for="txtTotalCobrar" class="form-label">Total a
						cobrar</label> <input id="txtTotalCobrar" name="txtTotalCobrar"
						class="form-control" disabled step="0.01"
						value=<jsp:getProperty name="servicioCabecera" property="montoTotal"></jsp:getProperty>>

					<%
				} else {
				%>
					<label for="txtTotalServicio" class="form-label">Total del Servicio</label>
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
				<% if ("M".equals(request.getAttribute("tipoABM")) || "D".equals(request.getAttribute("tipoABM"))) { %>

					<button type="button" onclick="validarQueAllaOrigenDestinoMod()"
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
		<jsp:include page="/WEB-INF/modales/modalCrearNota.jsp"></jsp:include>
		<jsp:include page="/WEB-INF/modales/modalServicioDet.jsp"></jsp:include>
 		<jsp:include page="/WEB-INF/modales/modalCalculoPrecioCheck.jsp"></jsp:include> 


	</div>
</div>
				



          
	<div class="modal fade" id="modalSelectCliente" tabindex="-1" aria-labelledby="modalSelectClienteTitle" aria-hidden="true">
	    <div class="modal-dialog modal-dialog-centered modal-lg">
	        <div class="modal-content">
	            <div class="modal-header">
	                <h5 class="modal-title" id="modalSelectClienteTitle">Seleccionar cliente</h5>
	                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
	            </div>
	            <div class="modal-body">
				    <input type="hidden" name="tipoBusqueda" id="tipoBusqueda">


					<!-- Botones para alternar entre búsqueda y formulario -->
					<div class="btn-group mb-3" role="group">
						<button type="button" class="btn btn-outline-primary active" id="btnBuscar">Buscar Origen</button>
						<button type="button" class="btn btn-outline-primary" id="btnNuevo">Origen Manual</button>
					</div>

					<!-- Formulario de nuevo cliente -->
					<div id="formNuevoCliente" style="display: none;">
						<form id="clienteForm" class="row g-3">
							<div class="col-md-4">
								<label for="nombre" class="form-label">Nombre</label>
								<input type="text" class="form-control" id="nombre" required>
							</div>
							<div class="col-md-4">
								<label for="apellido" class="form-label">Apellido</label>
								<input type="text" class="form-control" id="apellido">
							</div>
							<div class="col-md-4">
								<label for="telefono" class="form-label">Teléfono</label>
								<input type="tel" class="form-control" id="telefono">
							</div>

							<div class="col-12">
								<button type="submit" class="btn btn-primary">Asignar Origen</button>
							</div>
						</form>
					</div>






					<table id="clientesDatatable" class="display" style="width: 100%">
	                    <thead>
	                        <tr>
	                            <th data-priority="1">#</th>
	                            <th hidden data-priority="6">idCliente</th>
	                            <th data-priority="1">Nombre</th>
	                            <th data-priority="4" class="respon">Telefono</th>
	                            <th data-priority="4" class="respon">Email</th>
	                            <th data-priority="1">Domicilio</th>
	                            <th data-priority="4" class="respon">Tipo Doc.</th>
	                            <th data-priority="4" class="respon">Nro. Doc.</th>
	                            <th hidden>TipoCliente</th>
	                            <th hidden>Apellido</th>
	                            <th hidden>Calle</th>
	                            <th hidden>Numero</th>
	                            <th hidden>Piso</th>
	                            <th hidden>Dto</th>
	                            <th hidden>CodPost</th>
	                            <th hidden>Localidad</th>
	                            <th hidden>Provincia</th>
	                            <th hidden>Pais</th>
	                            <th hidden>Ubicacion</th>
	                            <th hidden>Usuario</th>
	                            <th hidden>Barrio</th>
	                        </tr>
	                    </thead>
	                    <tbody>
	                        <!-- Datos de clientes aquí -->
	                    </tbody>
	                </table>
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
					{ data: 'barrio', visible:false},
					{ data: "codUbicacion", visible:false},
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