<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />


<!DOCTYPE html>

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
	
<body>


<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
		
<!-- 
	<nav class="navbar navbar-expand-lg navbar-light bg-light">
		<div class="container-fluid">

			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent"
				aria-controls="navbarSupportedContent" aria-expanded="false"
				aria-label="Toggle navigation">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="navbarSupportedContent">
				<ul class="navbar-nav me-auto mb-2 mb-lg-0">
					<li class="nav-item dropdown elqsemueve"><a
						class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
						role="button" data-bs-toggle="dropdown" aria-expanded="false">
							Archivos </a>
						<ul class="dropdown-menu" aria-labelledby="navbarDropdown">
							<li><a class="dropdown-item" href="#">Ubicacion</a></li>
							<li><a class="dropdown-item" href="#">Camiones</a></li>
							<li><a class="dropdown-item" href="#">Choferes</a></li>
							<li><a class="dropdown-item" href="#">Empresa</a></li>

						</ul></li>
					
					<li class="nav-item dropdown"><a
						class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
						role="button" data-bs-toggle="dropdown" aria-expanded="false">
							Servicios </a>
						<ul class="dropdown-menu" aria-labelledby="navbarDropdown">
							<li><a class="dropdown-item" href="#">Clientes</a></li>
							<li><a class="dropdown-item" href="#">Lista Precio</a></li>
							<li><a class="dropdown-item" href="#">Servicios</a></li>
							<li><a class="dropdown-item" href="#">Orden de
									transporte</a></li>
						</ul></li>
					<li class="nav-item dropdown "><a
						class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
						role="button" data-bs-toggle="dropdown" aria-expanded="false">
							Usuario </a>
						<ul class="dropdown-menu" aria-labelledby="navbarDropdown">
							<li><a class="dropdown-item" href="#">Salir</a></li>
							<li><a class="dropdown-item" href="#">Propiedades</a></li>
						</ul></li>
				</ul>
			</div>
		</div>
		</div>
	</nav>

 -->

	<div class="container">

		<div class="header">
			<span>Registro de Clientes</span>
			<button onclick="openModal()" id="new">
				Agregar</i>
			</button>
		</div>

		<div class="row">
			<table id="example" class="display" style="width: 100%">
				<thead>

					<tr>
						<th data-priority="1">#</th>
						<th class="visually-hidden">IdCliente</th>
						<th data-priority="1">Nombre</th>
						<th >Telefono</th>
						<th >Mail</th>
						<th >Calle</th>
						<!-- <th class="acao">Calle</th>
            <th class="acao">Piso y Depto</th>
            <th class="acao">C.P</th>
            <th class="acao">Localidad</th>
            <th class="acao">Provincia</th>
            <th class="acao">Tipo Iva</th>
            <th class="acao">DNI</th>
            <th class="acao">Usuario</th> -->
						
						<th data-priority="1">Acciones</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="cliente" items="${listaclientes}" varStatus="orderCli">
						<tr>
							<td>${orderCli.count}</td>
							<td class="visually-hidden">${cliente.idCliente}</td>
							<td>${cliente.nombre} ${cliente.apellido}</td>
							<td>${cliente.telefono}</td>
							<td>${cliente.email}</td>
							<td>${cliente.calle} ${cliente.numero} ${'-'} ${cliente.localidad}></td> 
							
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
		<div class="modal">
		<div class="centrarmodal">
			<div class="modal-containerr ">
				<div class="modall ">
					<form id="form">
						<div class="container">
							<div class="row">
								<div class="col-md-6">
									<label for="m-nombre">Nombre</label> <input id="m-nombre"
										type="text" required />
								</div>
								<div class="col-md-6">
									<label for="txtListClienteApellido">Apellido</label> <input id="m-apellido"
										type="text" required />
								</div>
							</div>

							<div class="row">
								<div class="col-md-6">
									<label for="m-calle">Calle</label> <input id="m-calle"
										type="text" required />
								</div>
								<div class="col-md-2">
									<label for="m-salario">Num</label> <input id="m-salario"
										type="number" required />
								</div>

								<div class="col-md-2">

									<label for="m-pd">Piso</label> <input id="m-pd" type="text"
										required />
								</div>

								<div class="col-md-2">

									<label for="m-dto">Dto</label> <input id="m-dto" type="text"
										required />
								</div>
							</div>


							<div class="row">
								<div class="col-md-4">
									<label for="m-loc">Ciudad</label> <input id="m-loc" type="text"
										required />
								</div>
								<div class="col-md-3">

									<label for="m-cp">Codigo Postal</label> <input id="m-cp"
										type="text" required />
								</div>

								<div class="col-md-4">

									<label for="m-prov">Provincia</label> <input id="m-prov"
										type="text" required />
								</div>

							</div>

							<div class="row">
								<div class="col-md-6">

									<label for="m-funcao">Telefono</label> <input id="m-funcao"
										type="number" required />
								</div>

								<div class="col-md-6">

									<label for="m-user">Mail</label> <input id="m-user"
										type="email" required />

								</div>

							</div>
							<div class="row">
								<div class="col-md-6">
									<label> Tipo documento <select id="tdp"
										class="form-select" aria-label="Default select example"
										required>
											<option value="" id="noseleccionado"></option>
											<option value="1" id="padrino">DNI</option>
											<option value="2" id="conectar">CUIT</option>
									</select>
									</label>
								</div>
								<div class="col-md-6">
									<label for="m-dni">Documento</label> <input id="m-dni"
										type="number" required />
								</div>
							</div>
							<div class="row">
								<div class="col">
									<label> Tipo Iva <select id="m-ti" class="form-select"
										aria-label="Default select example" required>
											<option value="" id="noseleccionado"></option>
											<option value="1" id="padrino">CF</option>
											<option value="2" id="conectar">RI</option>
											<option value="3" id="conectar">RNI</option>
											<option value="4" id="conectar">MON</option>


									</select>


									</label>
								</div>





								<!-- <label for="m-usuario">Usuario</label>
          <input id="m-usuario" type="text" required /> -->
							</div>
							<div class="centrarbutton">
								<button id="btnSalvar">Agregar</button>
							</div>

						</div>

					</form>
				</div>
			</div>
		</div>
		</div>
	</div>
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