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

	<!-- Link para DataTables -->
	<link rel="stylesheet" href="https://cdn.datatables.net/1.11.4/css/jquery.dataTables.min.css">
	<!-- Link para el DataTable Responsive -->
	<link rel="stylesheet" href="https://cdn.datatables.net/responsive/2.2.9/css/responsive.dataTables.min.css">
	<!-- Propio -->
	<link rel="stylesheet" href="./css/validacionesSirpla.css">
	<!-- Bean de Usuario -->
	<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>
    
    <title> Lista de Configuraciones</title>

</head>
<body>
	<!-- Incluyo el menu principal--> 
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

	<div class="container">
		<div class="header">
			<span>Listado de Configuraciones</span>
			<%
				if(request.getAttribute("tieneerror")=="si"){
			%>
			<div class="alert alert-danger alert-dismissible fade show" role="alert">
			  <strong><%= request.getAttribute("mensajeerror") %></strong> 
			  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
			</div>
			
			<%} %>
			
		</div>
		<div class="m-4">
			<ul class="nav nav-tabs" id="tabServicios">
				<li class="nav-item"><a href="#numeracion" class="nav-link active"
				data-bs-toggle="tab">Numeracion</a></li>
				<li class="nav-item"><a href="#opciones" class="nav-link"
				data-bs-toggle="tab">Opciones</a></li>
				<li class="nav-item"><a href="#documentos" class="nav-link"
				data-bs-toggle="tab">Talonarios</a></li>
			
			</ul>
		
		</div>
		<div class="tab-content">
			<div class="tab-pane fade show active" id="numeracion">
				<button id="btnNuevaConfiguracion" data-bs-toggle="modal" data-bs-target="#modalConfig">Nueva Configuracion</button>
				<table id="lstConfiguraciones" class="display" style="width:100%">
					<thead>
						<tr>
							<th data-priority="1">#</th>
							<th hidden=true>idConfiguracion</th>
							<th data-priority="1">Ubicacion</th>
							<th data-priority="1">Nombre</th>
							<th data-priority="1">Valor</th>
							<th data-priority="2">Descripcion</th>
							<th data-priority="2">Codigo</th>
							<th hidden=true>idEmpresa</th>
							<th hidden=true>idUbicacion</th>
							<th data-priority="1">Opciones</th>
							
						</tr>
					</thead>
					<tbody>
						
					
					</tbody>
				
				</table>
			
			</div>
			<div class="tab-pane fade" id="opciones">
				<jsp:include page="/opcsistema.jsp"></jsp:include>	
			
			</div>
			<div class="tab-pane fade" id="documentos">
				<button id="btnNuevoTalonario" data-bs-toggle="modal" data-bs-target="#modalConfigDocumentos">Nuevo Talonario</button>
				<jsp:include page="/WEB-INF/listas/configTalonarios.jsp"></jsp:include>

			</div>
		</div>
		
			
		
		
		
	</div>
	
	<jsp:include page="/WEB-INF/modales/modalConfig.jsp"></jsp:include>
	
	<jsp:include page="/WEB-INF/modales/modalConfirmacionBorrar.jsp"></jsp:include>
	
	<jsp:include page="/WEB-INF/modales/modalConfigDocumentos.jsp"></jsp:include>

	<!-- Vinculo al jQuery -->
	<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>

	<!-- BootsTrap -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>

	<!-- Vinculo de jquery DAtatables -->
	<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
		
	<!-- Vinculo de responsive Datatables -->
	<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>


		<!-- Inicializacion DataTable -->
		
		<script >


		$(document).ready(function() {
		    var table = $('#lstConfiguraciones').DataTable( {
		        responsive: true,
		        language: { url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        	},
		        ajax: { 
		        	url:'/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=ARMARLISTA' ,
		        	dataSrc:''
		        },
		        columns: [
		        	{
		        		data:null,
						render: function(data, type, row, meta) {
							return meta.row + 1; // Usa el índice de la fila en lugar de una variable
						}
		        	}, 
		        	{ data: 'idConfiguracion', visible:false},
		        	{ data: 'codUbicacion'},
		        	{ data: 'nombreConfiguracion'},
		        	{ data: 'valorConfigurable'},
		        	{ data: 'descripcion'},
		        	{ data: 'codigoConfiguracion'},
		        	{ data: 'idUbicacion', visible:false},
		        	{ data: 'idEmpresa', visible:false},
		        	{
		        		data:null,
		        		"defaultContent": "<button type='button' class='btn btn-light' data-bs-toggle='modal' "
							+ "data-bs-placement='top' data-bs-target='#modalConfig'"  
							+ "title='Editar' id='btnEditarConfig' name='btnEditarConfig'" 
							+ "><i class='fa-solid fa-pen-to-square'></i></button>" 
							+ "<button type='button' class='btn btn-light' data-bs-toggle='modal' "
							+ "data-bs-placement='top' data-bs-target='#modalBorrar' title='Borrar Configuracion' "
							+ "id='btnBorrarConfig' name='btnBorrarConfig'"
							+ "><i class='fa-solid fa-trash-can'></i></button>"
		        	}
		        ]
		    } );
		    $('#lstConfiguraciones tbody').on('click', 'button', function (e) {
		    	var data = table.row($(this).parents('tr')).data();
		    	switch(e.currentTarget.id){
		    	case 'btnEditarConfig':
		    	    mostrarConfiguracionEnModal(data['idConfiguracion'], <%= usuariologin.getIdUsuario()%>);
		    		break;
		    	case 'btnBorrarConfig':
		    		mostrarFuncionAEliminar(data,<%= usuariologin.getIdUsuario()%>);
		    		break;
		    	 
		    	}
		    	
		    	
		        
		    });
		});

		</script>

	<script>
		$(document).ready(function() {
			var table = $('#listOfTalonarios').DataTable({
				responsive: true,
				language: {
					url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
				},
				ajax: {
					url: '/sirpla-transporte/sirplaTransporteServletConfiguracion?accion=ARMARLISTATALONARIOS',
					dataSrc: ''
				},
				columns: [
					{
						data: null,
						render: function(data, type, row, meta) {
							return meta.row + 1; // Usa el índice de la fila en lugar de una variable
						}
					},
					{ data: 'idConfiguracion', visible: false },
					{ data: 'nombreConfiguracion', visible: false },
					{ data: 'codigoConfiguracion', visible: false },
					{ data: 'codUbicacion' },
					{ data: 'valorConfigurable' },
					{ data: 'descripcion' },
					{ data: 'idEmpresa', visible: false },
					{ data: 'idUbicacion', visible: false },
					{ data: 'inicioTalonario' },
					{ data: 'finTalonario' },
					{ data: 'cantCopiasImpre' },
					{ data: 'fechaVtoTalonario' },
					{ data: 'habilitado' },
					{ data: 'numeroSucursalTalonario' },
					{ data: 'letraTalonario' },
					{
						data: null,
						defaultContent: "<button type='button' class='btn btn-light' data-bs-toggle='modal' " +
								"data-bs-placement='top' data-bs-target='#modalConfigDocumentos' " +
								"title='Editar' id='btnEditarTalonario' name='btnEditarTalonario'>" +
								"<i class='fa-solid fa-pen-to-square'></i></button>" +
								"<button type='button' class='btn btn-light' data-bs-toggle='modal' " +
								"data-bs-placement='top' data-bs-target='#modalBorrar' title='Borrar Configuracion' " +
								"id='btnBorrarTalonario' name='btnBorrarTalonario'>" +
								"<i class='fa-solid fa-trash'></i></button>"
					}
				]
			});
		});
	</script>





	<%--	<script>--%>
<%--		document.addEventListener('DOMContentLoaded', function() {--%>
<%--			console.log('DOM cargado completamente');--%>

<%--			let boton = document.getElementById('btnNuevoTalonario');--%>
<%--			console.log('Elemento botón:', boton);--%>

<%--			if(boton) {--%>
<%--				boton.onclick = function(e) {--%>
<%--					console.log('Click detectado');--%>
<%--					e.preventDefault();--%>
<%--					inicializarFormularioNuevoTalonario();--%>
<%--				};--%>

<%--				// Prueba adicional con addEventListener--%>
<%--				boton.addEventListener('click', function(e) {--%>
<%--					console.log('Click detectado mediante addEventListener');--%>
<%--					e.preventDefault();--%>
<%--				});--%>
<%--			} else {--%>
<%--				console.error('No se pudo encontrar el botón');--%>
<%--			}--%>
<%--		});--%>

<%--		// Verificación adicional cuando la ventana esté completamente cargada--%>
<%--		window.onload = function() {--%>
<%--			console.log('Ventana completamente cargada');--%>
<%--		};--%>
<%--	</script>--%>

	<!-- Vinculo de funciones javascript personalizadas -->
	<script src="./js/funcionesconfiguracion.js"></script>
</body>

</html>