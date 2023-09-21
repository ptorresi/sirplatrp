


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
<link href="https://cdn.jsdelivr.net/npm/@sweetalert2/theme-dark@4/dark.css" rel="stylesheet">

	
<link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css'
	rel='stylesheet'>

<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="servicioCabecera" class="entities.beans.BeanServicio" scope="request"></jsp:useBean>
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
  @media (max-width: 600px) {
    table {
      display: block;
      overflow-x: auto;
    }
    .centradoResponsive{
    margin: auto;
    }
   
</style>

</head>

<body>

		<input hidden="true" id="tipoAbm" value="${requestScope.tipoABM}" />
		
		<div class="container">
			<input hidden="true" name="idUser" id="idUser"
				value=<jsp:getProperty name="usuariologin" property="idUsuario"></jsp:getProperty>>
				
				

			<input hidden="true" name="userName" id="userName"
				value=<jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>


			<input hidden="true" name="listaServDet" id="listaServDet" value = "${requestScope.listaServDet}"/> 
			<input hidden="true" name="listaCabeceraSer" id="listaCabeceraSer" value ="${requestScope.servicioCabecera}"/>
			
			<%
					if (request.getAttribute("tipoABM") == "R") {
					%>
					<p> entregaod </p>

                       <%
					} else {
					%>
					<%} %>
					
			
			<div>
				<div>
				
					<div>
					
					
					
					<br> <label class="form-check-label" for="chkSeFracciona">Se
						Fracciona?</label> <input class="form-check-input"
						type="checkbox" id="chkSeFracciona" name="chkSeFracciona"
						value="true" disabled
						${requestScope.servicioCabecera != null && requestScope.servicioCabecera.seFracciona ? 'checked' : ''}>
					
				</div>
				</div>
				<div class="d-grid" style="justify-content: center;">
					<div class="">
						<div>
							<strong> Destino: </strong>
							<p id="nsDestino" class="destinoParrafo">
								
		<input hidden="true" id="idmodDes" value=<jsp:getProperty name="attribDestino" property="idCliente"></jsp:getProperty>>								
		<input hidden="true" id="nombremodDes" value=<jsp:getProperty name="attribDestino" property="nombre"></jsp:getProperty>>
		<input hidden="true" id="apellidomodDes" value=<jsp:getProperty name="attribDestino" property="apellido"></jsp:getProperty>>
		<input hidden="true" id="callemodDes" value=<jsp:getProperty name="attribDestino" property="calle"></jsp:getProperty>>
		<input hidden="true" id="numeromodDes" value=<jsp:getProperty name="attribDestino" property="numero"></jsp:getProperty>>
		<input hidden="true" id="pisomodDes" value=<jsp:getProperty name="attribDestino" property="piso"></jsp:getProperty>>
		<input hidden="true" id="dtomodDes" value=<jsp:getProperty name="attribDestino" property="dto"></jsp:getProperty>>
		<input hidden="true" id="locmodDes" value=<jsp:getProperty name="attribDestino" property="localidad"></jsp:getProperty>>
		<input hidden="true" id="provmodDes" value=<jsp:getProperty name="attribDestino" property="provincia"></jsp:getProperty>>
		<input hidden="true" id="telefmodDes" value=<jsp:getProperty name="attribDestino" property="telefono"></jsp:getProperty>>
		<input hidden="true" id="docmodDes" value=<jsp:getProperty name="attribDestino" property="documento"></jsp:getProperty>>
	    <input hidden="true" id="paismodDes" value=<jsp:getProperty name="attribDestino" property="pais"></jsp:getProperty>>
		<input hidden="true" id="emailmodDes" value=<jsp:getProperty name="attribDestino" property="email"></jsp:getProperty>>							
		<input hidden="true" id="idUbicacionDestino" name="idUbicacionDestino" value="${requestScope.idUbicacionDestino}"/>
		
								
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
								
							</p>
						</div>
						<div>
							<strong> Origen: </strong>
							<p id="nsOrigen" class="origenParrafo">
								
		<input hidden="true" id="idmodOr" value=<jsp:getProperty name="attribOrigen" property="idCliente"></jsp:getProperty>>								
		<input hidden="true" id="nombremodOr" value=<jsp:getProperty name="attribOrigen" property="nombre"></jsp:getProperty>>
		<input hidden="true" id="apellidomodOr" value=<jsp:getProperty name="attribOrigen" property="apellido"></jsp:getProperty>>
		<input hidden="true" id="callemodOr" value=<jsp:getProperty name="attribOrigen" property="calle"></jsp:getProperty>>
		<input hidden="true" id="numeromodOr" value=<jsp:getProperty name="attribOrigen" property="numero"></jsp:getProperty>>
		<input hidden="true" id="pisomodOr" value=<jsp:getProperty name="attribOrigen" property="piso"></jsp:getProperty>>
		<input hidden="true" id="dtomodOr" value=<jsp:getProperty name="attribOrigen" property="dto"></jsp:getProperty>>
		<input hidden="true" id="locmodOr" value=<jsp:getProperty name="attribOrigen" property="localidad"></jsp:getProperty>>
		<input hidden="true" id="provmodOr" value=<jsp:getProperty name="attribOrigen" property="provincia"></jsp:getProperty>>
		<input hidden="true" id="paismodOr" value=<jsp:getProperty name="attribOrigen" property="pais"></jsp:getProperty>>
		<input hidden="true" id="emailmodOr" value=<jsp:getProperty name="attribOrigen" property="email"></jsp:getProperty>>
		<input hidden="true" id="telefmodOr" value=<jsp:getProperty name="attribOrigen" property="telefono"></jsp:getProperty>>
		<input hidden="true" id="docmodOr" value=<jsp:getProperty name="attribOrigen" property="documento"></jsp:getProperty>>
		<input hidden="true" id="idUbicacionOrigen" name="idUbicacionOrigen" value="${requestScope.idUbicacionOrigen}"/>
								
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
								
							</p>
						</div>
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
							<th data-priority="1">Bultos</th>
							<th data-priority="1">Descripcion</th>
					
						</tr>
					</thead>
					<tbody id="tbodyDetalle">
						<tr>
						</tr>
						     <c:forEach var="servDet" items="${listaServDet}" varStatus="orderServDet">
							        <tr>
							          <td data-priority="1">${orderServDet.count}</td>
							          <td hidden="true" id="idServicioDet_${orderServDet.count}">${servDet.idServDet}</td>
							          <td>${servDet.cantidad}</td>
							          <td>${servDet.cantbultos}</td>
							          <td>${servDet.descripcionenvio}</td>
							          
							        </tr>
							      </c:forEach>

					</tbody>
				</table>



			</div>
	
<!-- <p> Va en el despacho :3333</p> -->



	</div>	
	
					
							
						
	
		
		

		<!-- Vinculo de jquery DAtatables -->
		<!-- Vinculo de responsive Datatables -->
		
		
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

       

	
		
	

</body>

		

</html>