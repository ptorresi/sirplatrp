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
	<!-- Bean de Usuario -->
	<jsp:useBean id="usuario" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	<!-- iconos de borrar y edit -->
    <link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css' rel='stylesheet'>
    <!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous">
    </script>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->



<div class="container">
	<div class="header">
		<div class="d-flex" style="justify-content: end;">
	    <button id="" class="btn btn-primary  top-0 end-0 m-2" data-bs-toggle="modal" data-bs-target="#detalleModal" >Entregar</button> 
	</div>
	
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th data-priority="1">NroBulto</th>
                <th data-priority="1">Descripcion</th>
                <th data-priority="1">Orden despacho</th>
                <th data-priority="1">Destino</th>
                <th data-priority="3">Localidad</th>
<!--                 localidad o direccion? diria de poner direccion, para no crear otro bean. lo mismo con la orden despacho, que trae los datos de nrosrvicio -->
				<th data-priority="3">Entregar</th>
			</tr>
        </thead>
        <tbody>
        
   
        <!-- Para que ande en vscode comentar -->
   <c:forEach var="bulto" items="${bultos}" varStatus="orderbultos">
    <tr>
        <td>${orderbultos.count}</td>
        <td>
            <label class="form-check-label" for="${bulto.idBulto}">${bulto.idBulto}</label>
        </td>
        <td>${bulto.descripcion}</td>
        <td>${bulto.codigoEnvio}</td>
        <td>${bulto.nombreClienteDestino}</td>
        <td>${bulto.domicilioClienteDestino}</td>
        <td>
           <input class="form-check-input" type="checkbox" id="${bulto.idBulto}" onclick="checkBulto('${bulto.idBulto}')">
        </td>
    </tr>
</c:forEach>
        </tbody>
    </table>
    
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->

    
</div>

	<!-- BootsTrap -->
	
		
		<!-- ... Resto de tu HTML ... -->

<div class="modal fade" id="detalleModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="exampleModalLabel">Detalles de recepcion</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
    <div id="detalleContenido" class="mb-3">
        <!-- Agrega los 4 inputs aquí -->
        <div class="row align-items-center">
            <div class="col-md-6 mb-2">
                <label for="input2" class="form-label">Documento</label>
                <input type="number" class="form-control" id="dni">
            </div>
            <div class="col-md-6 mb-2">
                <label for="tdp" class="form-label">Tipo documento</label>
                <select id="tdp" name="tdp" class="form-select" aria-label="Default select example" required>
                    <option value="DNI">DNI</option>
                    <option value="CUIT">CUIT</option>
                    <option value="PSP">PASAPORTE</option>
                    <option value="OTR">CI - LE - LC -etc</option>
                </select>
            </div>
            <div class="col-md-12 mb-2">
                <label for="nombre" class="form-label">Persona</label>
                <input type="text" class="form-control" id="nombre">
            </div>
        </div>
        <button class="btn btn-primary my-2" id="btnrecibir">Recibir</button>
    </div>
</div>

            </div>
        </div>
    </div>
</div>

<!-- ... Resto de tu HTML ... -->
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
        $('#detalleModal').on('show.bs.modal', function(event) {
			    var button = $(event.relatedTarget); // Botón que activó el modal
			    var idServicio = button.data('id'); // ID del servicio del botón
			    var modal = $(this); // El propio modal

			    // Hacer una solicitud AJAX para cargar los detalles del servicio
			    $.ajax({
			        url: "",
			        success: function(response) {
			            modal.find('#detalleModal').html(response); 
			            
			        },
			        error: function() {
			            modal.find('#detalleModal').html("Error al cargar los detalles.");
			        }
			    });
			});    
		    
		
		</script>
				<script type="application/javascript" src="./js/funcionentregarbulto.js"></script>
		
</body>
</html>