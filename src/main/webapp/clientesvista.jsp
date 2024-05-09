<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!-- Para que ande en vscode comentar -->

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />
<!--   -->
    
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
	<jsp:useBean id="empresaUsuario" class="entities.Empresa" scope="session"></jsp:useBean>	
	<jsp:useBean id="beanConfiguracion" class="entities.beans.BeanConfiguracion" scope="session"></jsp:useBean>
	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>
<title>Lista de Clientes</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	
<div class="container">
	<div class="header">
		<span>Listado de Clientes</span>
		<button id="btnNuevoCliente" data-bs-toggle="modal" data-bs-target="#modalCliente">Nuevo Cliente</button> 
	
		<!-- Mensaje de Error que se muestra en la lista de Clientes -->
		<%
			if(request.getAttribute("tieneerror") == "si") {
     	%>
     			
			
 			<div class="alert alert-danger alert-dismissible fade show" role="alert">
			  <strong><%= request.getAttribute("mensajeerror") %></strong> 
			  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
			</div>
     				
     				
     	<%} %>
	
	</div>

<input type="hidden" id="userId" name="userId" value="<%= usuariologin.getIdUsuario() %>" />


		<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                
                <th data-priority="1">#</th>
                <th hidden=true>idCliente</th>
                <th data-priority="1">Nombre</th>
                <th data-priority="2">Telefono</th>
                <th data-priority="1">Email</th>
                <th data-priority="3">Domicilio</th>
                <th data-priority="2">Tipo Doc.</th>
                <th data-priority="2">Nro. Doc.</th>
                <th data-priority="5">TipoCliente</th>
                <th hidden=true>Apellido</th>
                <th hidden=true>Calle</th>
                <th hidden=true>Numero</th>
                <th hidden=true>Piso</th>
                <th hidden=true>Dto</th>
                <th hidden=true>CodPost</th>
                <th hidden=true>Localidad</th>
                <th hidden=true>Provincia</th>
                <th hidden=true>Pais</th>
                <th data-priority="5">Opciones</th>
                
            </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	
        </tbody>
    </table>

		<!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->
    <jsp:include page="/WEB-INF/modales/modalCliente.jsp"></jsp:include>
      <jsp:include page="/WEB-INF/modales/modalConfirmacionBorrar.jsp"></jsp:include>
    
    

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
					{ data: 'nombre' },
					{ data: 'telefono' },
					{ data: 'email' },
					{ data: 'domicilio' },
					{ data: 'tipoDoc' },
					{ data: 'documento' },
					{ data: 'tipoCliente' },
					{ data:	'apellido', visible: false},
					{ data:	'calle', visible: false},
					{ data:	'numero', visible: false},
					{ data:	'piso', visible: false},
					{ data:	'dto', visible: false},
					{ data:	'codPost', visible: false},
					{ data:	'localidad', visible: false},
					{ data:	'provincia', visible: false},
					{ data:	'pais', visible: false},
					{ data: null,
						"defaultContent": "<button type='button' class='btn btn-light' data-bs-toggle='modal' "
											+ "data-bs-placement='top' data-bs-target='#modalCliente'"  
											+ "title='Editar' id='btnEditarCliente' name='btnEditarCliente'" 
											+ "><i class='fa-solid fa-pen-to-square'></i></button>" 
											+ "<button type='button' class='btn btn-light' data-bs-toggle='modal' "
											+ "data-bs-placement='top' data-bs-target='#modalBorrar' title='Borrar Cliente' "
											+ "id='btnBorrarCliente' name='btnBorrarCliente'"
											+ "><i class='fa-solid fa-trash-can'></i></button>"
					}

				]
		    	
		    });
		    
		    $('#example tbody').on('click', 'button', function (e) {
		    	var data = table.row($(this).parents('tr')).data();
		    	switch(e.currentTarget.id){
		    	case 'btnEditarCliente':
		    		mostrarCliente(data['idCliente'], <%= usuariologin.getIdUsuario()%>);
		    		break;
		    	case 'btnBorrarCliente':
		    		mostrarFuncionAEliminar(data,<%= usuariologin.getIdUsuario()%>);
		    		break;
		    	 
		    	}
		    	
		    	
		        
		    });
		});
		</script>
		
		<script
	      type="application/javascript"
	      src="./js/funcionesclientes.js">
	    </script>
</body>
</html>