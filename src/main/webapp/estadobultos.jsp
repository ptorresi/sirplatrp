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
<div class="row">
<h5>Busqueda bultos</h5>
    <div class="col-md-2 mb-2">
        <select id="tdp" name="tdp" class="form-select" aria-label="Default select example" required>
            <option value="bulto">BULTO</option>
            <option value="servicio">SERVICIO</option>
            <option value="ordendespacho">ORDEN DESPACHO</option>
        </select>
    </div>
    
    <div class="col-md-4 mb-2">
        <div class="input-group">
            <input type="text" class="form-control" id="busqueda" placeholder="Ingrese su búsqueda" aria-label="Ingrese su búsqueda">
            <button class="btn btn-primary" type="button" id="btnBuscar">Buscar</button>
        </div>
    </div>
</div>
	
<table id="examplee" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th hidden="true">id</th>
                <th data-priority="1">NroBulto</th>
                <th data-priority="1">Servicio</th>
                <th data-priority="3">Fecha alta</th>
                <th data-priority="1">Orden despacho</th>
                <th data-priority="1">Destino</th>
                <th data-priority="1">Origen</th>
                
				<th data-priority="1">Ver</th>
			</tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	 <c:forEach var="est" items="${listaBultos}" varStatus="orderClii">
        		<tr>
        			<td>${entrega.count}</td>
        			<td hidden="true" id="idMovil_${orderClii.count}">${est.idMovil}</td>
        			<td id="nroBien_${orderClii.count}">${est.nroBulto}</td>
        			<td id="marca_${orderClii.count}">${est.Servicio} </td>
                    <td id="fechaalta_${orderClii.count}">${est.fechaalta} </td>
                    <td id="marca_${orderClii.count}">${est.despacho} </td>
					<td id="modelo_${orderClii.count}">${est.Destino}</td>
					<td id="descripcion_${orderClii.count}">${est.Origen}</td>
					<td>
        			
        			<button class="btn" data-bs-toggle="modal" data-bs-target="#detalleModall" >
                            <i class="fa-solid fa-list-ol"></i>
                    </button>
                    
                    </td>
        			
<!--         									sirpla-transporte/sirplaTransporteServletCamiones?idABorrar=0005&campo1=HELVETICA&campo2=HEL-32&campoConfirmacion=BoRRar -->
        			
        		</tr>
        	
        	</c:forEach> 
        </tbody>
    </table>
    
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->

    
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
		    var table = $('#examplee').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        },
		        searching: false // Desactiva la funcionalidad de búsqueda

		    
		    } )
		});
        $('#detalleModall').on('show.bs.modal', function(event) {
			    var button = $(event.relatedTarget); // Botón que activó el modal
			    var idServicio = button.data('id'); // ID del servicio del botón
			    var modal = $(this); // El propio modal

			    // Hacer una solicitud AJAX para cargar los detalles del servicio
			    $.ajax({
			        url: "",
			        success: function(response) {
			            modal.find('#detalleModall').html(response); 
			            
			        },
			        error: function() {
			            modal.find('#detalleModall').html("Error al cargar los detalles.");
			        }
			    });
			});    
		    
		
		</script>
		
		<!-- ... Resto de tu HTML ... -->

<div class="modal fade" id="detalleModall" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="exampleModalLabel">Detalle de bulto</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <div id="detalleContenido">
                    <!-- Agrega los 4 inputs aquí -->
                    <div class="card">
                        <h5 class="card-header">Servicio</h5>

                        <div class="card-body">
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Nro servicio</h5>
                                    <p class="card-text">00000</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Fecha</h5>
                                    <p class="card-text">24-10-2023</p>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Peso</h5>
                                    <p class="card-text">24 kilos</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Usuario</h5>
                                    <p class="card-text">jcolli</p>
                                </div>
                            </div>
                        </div>
                    </div>
                    <br>

                    <div class="card">
                        <h5 class="card-header">Envio</h5>

                        <div class="card-body">
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Nro Envio</h5>
                                    <p class="card-text">00000</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Fecha</h5>
                                    <p class="card-text">24-10-2023</p>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Camion</h5>
                                    <p class="card-text">bonano</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Monto declarado</h5>
                                    <p class="card-text">$222</p>
                                </div>
                            </div>

                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Seguro</h5>
                                    <p class="card-text">$222</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Estado</h5>
                                    <p class="card-text">En camino</p>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <br>
                    
                    <div class="card">
                        <h5 class="card-header">Recepcion</h5>

                        <div class="card-body">
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Orden transporte</h5>
                                    <p class="card-text">00000</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Usuario</h5>
                                    <p class="card-text">jcolli</p>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Fecha</h5>
                                    <p class="card-text">2/2/2023</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Recepcionado</h5>
                                    <p class="card-text">Si</p>
                                </div>
                            </div>

                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Entregado</h5>
                                    <p class="card-text">No</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Estado</h5>
                                    <p class="card-text">En camino</p>
                                </div>
                            </div>
                        </div>
                    </div>

                    <br>
                    
                    <div class="card">
                        <h5 class="card-header">Entrega</h5>

                        <div class="card-body">
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Cantidad</h5>
                                    <p class="card-text">2</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Valor declarado</h5>
                                    <p class="card-text">15555</p>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col">
                                    <h5 class="card-title">Recibio</h5>
                                    <p class="card-text">julian colli</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">Tipo doc</h5>
                                    <p class="card-text">dni</p>
                                </div>
                                <div class="col">
                                    <h5 class="card-title">N doc</h5>
                                    <p class="card-text">33333333</p>
                                </div>
                            </div>

                        
                        </div>
                    </div>
                    
                </div>
            </div>
        </div>
    </div>
</div>

<!-- ... Resto de tu HTML ... -->

</body>
</html>