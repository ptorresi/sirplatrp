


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

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">
	
<link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css'
	rel='stylesheet'>
	<link rel="stylesheet" href="https://cdn.datatables.net/1.11.4/css/jquery.dataTables.min.css">
	<!-- Link para el DataTable Responsive -->
	<link rel="stylesheet" href="https://cdn.datatables.net/responsive/2.2.9/css/responsive.dataTables.min.css">

<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="servicioCabecera" class="entities.beans.BeanServicio" scope="request"></jsp:useBean>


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
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
						<input type="hidden" id="tipoAbm"/>
	<div class="container">
		<input hidden="true" name="idUser" id="idUser"
		value=<jsp:getProperty name="usuariologin" property="idUsuario"></jsp:getProperty>>
	
		<input hidden="true" name="userName" id="userName"
		value=<jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>
		
		
			<input hidden="true" name="listaClientes" id="listaClientes">
			<input hidden="true" name="listaServDet" id="listaServDet">
			
			<h5 class="modal-title" id="modalFichaChoferesTitle">Nuevo
				Servicio</h5>
			<br>
			<div class="row">
				<input type="text" id="numeroServicio" name="numeroServicio"
					disabled style="
    border: none;
    background-color: white;
"
				<% if(request.getAttribute("tipoABM")!="M"){ %>	
					hidden="true"
				<%} else { %>
					value= <jsp:getProperty name="servicioCabecera" property="nroservicio"></jsp:getProperty>>		
				<%} %>
				
			</div>
   			<div class="d-grid" style="grid-template-columns: 1fr 1fr 1fr;">
				<div>
					<button class="btn btn-primary" data-bs-toggle="modal" id="clientedestino"
						data-bs-placement="top" data-bs-target="#modalSelectCliente"
						onclick="BuscarClienteServicio(this)">
						Destino</button>
					<button class=" btn btn-primary" data-bs-toggle="modal" id="clienteorigen"
						data-bs-placement="top" data-bs-target="#modalSelectCliente"
						onclick="BuscarClienteServicio(this)">
						Origen</button>
					<div>
						<br> <label class="form-check-label" for="chkSeFracciona">
							Se Fracciona? </label> <input class="form-check-input" type="checkbox"
							value="" id="chkSeFracciona" name="chkSeFracciona">
					</div>
				</div>
				<div class="d-grid" style="justify-content: center;">
					<div class="">
					<div>
					<strong> Destino: </strong>
						<p id="nsDestino" class="destinoParrafo">
				
				
				<% if(request.getAttribute("tipoABM")=="M"){ %>	
				<jsp:getProperty name="servicioCabecera" property="nombreclientedestino"></jsp:getProperty>	
				<jsp:getProperty name="servicioCabecera" property="apellidoclientedestino"></jsp:getProperty>	
				<jsp:getProperty name="servicioCabecera" property="domicilioclientedestino"></jsp:getProperty>	
				Telefono: 
 				<jsp:getProperty name="servicioCabecera" property="telefonoclientedestino"></jsp:getProperty>
 				DNI  <jsp:getProperty name="servicioCabecera" property="idclientedestino"></jsp:getProperty>
				<%} %>
				
						
						</p>
						</div>
						<div>
						<strong> Origen: </strong>
						<p id="nsOrigen" class="origenParrafo">
						
						
						<% if(request.getAttribute("tipoABM")=="M"){ %>	
				<jsp:getProperty name="servicioCabecera" property="nombreclienteremite"></jsp:getProperty>	 
				<jsp:getProperty name="servicioCabecera" property="apellidoclienteremite"></jsp:getProperty>	
				<jsp:getProperty name="servicioCabecera" property="domicilioclienteremite"></jsp:getProperty>	
				Telefono: 
 				<jsp:getProperty name="servicioCabecera" property="telefonoclienteremite"></jsp:getProperty>
 				DNI  <jsp:getProperty name="servicioCabecera" property="idclienteremite"></jsp:getProperty>
<!--  				falta dni. en mysql no hay campo dni -->
				<%} %>
						
						</p>
					</div>
					</div>
				</div>
	
	
				<div class="d-grid" style="justify-content: center;">
					<div class="">
						
	
						<p class="btn" title="Detalles Servicio" data-bs-toggle="modal"
							data-bs-placement="top" data-bs-target="#modalServicioDetalle" onclick="btnNuevoServiceModal()">
							<i class='bx bxs-plus-circle'></i>
						</p>
						<p class=" btn" data-bs-toggle="modal" data-bs-placement="top"
							data-bs-target="#modalNota">
							<i class="bx bx-notepad"></i>
						</p>
					</div>
				</div>
				<br>
			</div>
			<!-- 					otro datatable que contenga la opcion de agregar detalle del servicio -->
	
			<!-- 					dsp me faltaria boton de detalle servicio q es como en la maqueta -->
	
	
			<div class="row">
			
				<table id="DetalleService" >
					<thead>
						<tr>
							<th data-priority="1">#</th>
							<th class="visually-hidden">idServicio</th>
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
       						<th></th>
    						
							<th data-priority="2">Precio</th>
							<th data-priority="5">Acciones</th>
		
						</tr>
					</thead>
					<tbody id="tbodyDetalle">
							<tr >
						    </tr>
						    <% if(request.getAttribute("tipoABM")=="M"){ %>
							      <c:forEach var="servDet" items="${listaServDet}" varStatus="orderServDet">
							        <tr>
							          <td data-priority="1">${orderServDet.count}</td>
							          <td hidden="true" id="idServicioDet_${orderServDet.count}">${servDet.idServDet}</td>
							          <td>${servDet.cantidad}</td>
							          <td>${servDet.cantbultos}</td>
							          <td>${servDet.descripcionenvio}</td>
							          <c:if var= "peso" test="${servDet.idListaPrecio == servDet.idListaPeso}">
							          	<td>Peso</td>
							          	<script>console.log("Peso")</script>
							          </c:if>
							          <c:if var= "volumen" test="${servDet.idListaPrecio == servDet.idListaVol}">
							          	<td>Volumen</td>
							          	<script>console.log("Volumen")</script>
							          </c:if>
							          <c:if var= "declarado" test="${servDet.idListaPrecio == servDet.idListaValor}">
							          	<td>Declarado</td>
							          	  <script>console.log("declarado")</script>
							          </c:if>
							          
							          <td>${servDet.precioEnvio}</td>
							          <td>botones</td>
							        </tr>
							      </c:forEach>
							 <%} %>
							      
					</tbody>
				</table>
			
			
			
			</div>
	
	
	
	
			<div class="modal-footer">
					<div class="row">
								<div class="col-md-2">
									<label for="txtDescuentoPantalla" class="form-label">Descuento</label> <input
										id="txtDescuentoPantalla" name="txtDescuentoPantalla" type="number" onblur='forzarDosDecimales(this)'
										class="form-control"  step="0.01" value="0"/>
								</div>
	
								<div class="col-md-2">
									<label for="txtMontoDescuentoPantalla" class="form-label">M
										Descuento</label> <input id="txtMontoDescuentoPantalla"
										name="txtMontoDescuentoPantalla" type="number" class="form-control"
										disabled  step="0.01" value="0" />
								</div>
	
								<div class="col-md-2">
									<label for="txtSeguroPantalla" class="form-label">Seguro</label> <input
										id="txtSeguroPantalla" name="txtSeguroPantalla" type="number" onblur='forzarDosDecimales(this)'
										class="form-control"  step="0.01"  value="0" />
								</div>
	
	
								<div class="col-md-2">
									<label for="txtMontoSeguroPantalla" class="form-label">M Seguro</label>
									<input id="txtMontoSeguroPantalla" name="txtMontoSeguroPantalla" type="number"
										class="form-control"  disabled value="0"  step="0.01"/>
								</div>
								
								<div class="col-md-2">
									<label for="txtIvaPantalla" class="form-label">Iva</label> <input
										id="txtIvaPantalla" name="txtIvaPantalla" type="number" onblur='forzarDosDecimales(this)'
										class="form-control"  step="0.01" value="0"  />
								</div>
	
	
								<div class="col-md-2">
									<label for="txtMontoIvaPantalla" class="form-label">M Iva</label>
									<input id="txtMontoIvaPantalla" name="txtMontoIvaPantalla" type="number"
										class="form-control"  disabled value="0"  step="0.01"/>
								</div>
							</div>
							<div class="centradoResponsive">
					<br>
						<label for="txtTotal" class="form-label">Total del Servicio</label>
						<input id="txtTotalServicio" name="txtTotalServicio"
							class="form-control" disabled value="0" /> <label
							for="txtTotalBultos" class="form-label">Cantidad Bultos</label> <input
							id="txtTotalBultos" name="txtTotalBultos" class="form-control"
							disabled value="0" />
							
							<label for="txtTotalCobrar" class="form-label">Total a cobrar</label>
						<input id="txtTotalCobrar" name="txtTotalCobrar"
							class="form-control" disabled value="0" step="0.01" /> 
					</div>
					<div style="margin-top: auto;">
												    <% if(request.getAttribute("tipoABM")=="M"){ %>
						<button type="button" onclick="validarQueAllaOrigenDestino()" id="submitNuevoServicio" name="submitModServicio" class="btn btn-primary"						>Modificar</button>
						
													 <%} 					 else { %>
						<button type="button" onclick="validarQueAllaOrigenDestino()" id="submitNuevoServicio" name="submitNuevoServicio" class="btn btn-primary"						>Guardar</button>
									<%} %>
					
					</div>
			</div>


	</div>	
	
	<jsp:include page="/WEB-INF/modales/modalBuscarClienteDestino.jsp"></jsp:include>
	<jsp:include page="/WEB-INF/modales/modalCrearNota.jsp"></jsp:include>
	<jsp:include page="/WEB-INF/modales/modalServicioDet.jsp"></jsp:include>
	
	
	
		<script type="application/javascript"
	      src="./js/funcionservicio.js"></script>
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

		<script >
		$(document).ready(function() {
		    var table = $('#clientesDatatable').DataTable( {
		    	responsive: true,
		    	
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

	
 <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
		
	

</body>

		

</html>