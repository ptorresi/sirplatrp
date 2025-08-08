<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>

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
    <script>
    	var contFilaServ=1;
    </script>
<title>Servicios</title>
</head>
<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

	<div class="container">
		<div class="header">
			<br>
			<div
				style="display: flex; justify-content: end; margin-bottom: -62px;">
				<a class="btn btn-primary" id="llamadorNuevoServicio" name="llamadorNuevoServicio"
					href="${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=NUEVOSERVICIO&usuario=<%= usuariologin.getIdUsuario()%>">Nuevo Servicio</a>
			</div>
			<div class="m-4">
				<ul class="nav nav-tabs" id="myTab">
					<li class="nav-item"><a href="#home" class="nav-link active"
						data-bs-toggle="tab">Pendiente</a></li>
						<li class="nav-item"><a href="#despachandose" class="nav-link"
						data-bs-toggle="tab">Despachandose</a></li>
					<li class="nav-item"><a href="#profile" class="nav-link"
						data-bs-toggle="tab">En camino</a></li>
					<li class="nav-item"><a href="#messages" class="nav-link"
						data-bs-toggle="tab">Realizado</a></li>
				</ul>
			</div>
		</div>
		<div class="tab-content"> 
			<div class="tab-pane fade show active" id="home">
 				<jsp:include page="/WEB-INF/listas/pendiente.jsp"></jsp:include>

			</div>
			<div class="tab-pane fade" id="profile">

 				<jsp:include page="/WEB-INF/listas/encamino.jsp"></jsp:include> 

			</div>
			<div class="tab-pane fade" id="messages">
 				<jsp:include page="/WEB-INF/listas/echo.jsp"></jsp:include> 
			
			</div>
			<div class="tab-pane fade" id="despachandose">
 				<jsp:include page="/WEB-INF/listas/despachandose.jsp"></jsp:include> 
			</div>
 		</div> 

		<!-- Tabs content -->
	</div>

	<!-- BootsTrap -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>

	<!-- Vinculo al jQuery -->
	<script src="https://code.jquery.com/jquery-3.5.1.js">
		
	</script>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

	<!-- Vinculo de jquery DAtatables -->
	<script
		src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>

	<!-- Vinculo de responsive Datatables -->
	<script
		src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>

	<!-- Inicializacion DataTable -->
	<!--  	<script src="./js/funcionchofer.js"></script> --><script>
	$(document).ready(function() {
	    var table = $('#examplePendiente').DataTable({
	        responsive: true,
	        ajax: {
	            url:'/sirpla-transporte/sirplaTransporteServletServicio?accion=MOSTRARLISTASERVPENDIENTE&uId=' + <%= usuariologin.getIdUsuario()%>,
	            dataSrc: ''
	        },
	        columns: [
	            {
	                data: null,
	                "render": function() { return contFilaServ++ }
	            },
	            { data: 'idServicio', visible: false },
	            { data: 'nroservicio' },
	            { data: 'fecha' },
	            { data: 'idclientedestino', visible: false },
	            { data: 'destino' },
	            { data: 'montoServicio' },
	            { data: 'montoSeguro' },
	            { data: 'montoTotal' },
	            {
	                data: null,
	                render: function(data, type, row) {
	                    var idServicio = row.idServicio; // Obtener el valor del ID del servicio de la fila
	                    var editarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=EDITARSERVICIO&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	                    var borrarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=VERIFICARBULTOSANTESBORRAR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	                    var emitirGuia = "${pageContext.request.contextPath}/sirplaTransporteServletReports?R=0002&ie=<%=usuariologin.getEmpresa().getIdEmpresa()%>&iser=" + idServicio + "&iue=" + <%=usuariologin.getIdUsuario()%>;
						var emitirEtiquetaRecepcion = "${pageContext.request.contextPath}/sirplaTransporteServletReports?R=0004&ie=<%=usuariologin.getEmpresa().getIdEmpresa()%>&iser=" + idServicio + "&iue=" + <%=usuariologin.getIdUsuario()%>;
						var emitirEtiquetas = "${pageContext.request.contextPath}/sirplaTransporteServletReports?R=0003&ie=<%=usuariologin.getEmpresa().getIdEmpresa()%>&iser=" + idServicio + "&iue=" + <%=usuariologin.getIdUsuario()%>;
						return "<button type='button' class='btn btn-light' data-bs-placement='top' data-bs-target='#' title='Editar' id='btnEditarServicio' name='btnEditarServicio' onclick=\"location.href='" + editarHref + "'\"><i class='fa-solid fa-pen-to-square'></i></button>" +
	                           "<button type='button' class='btn btn-light' data-bs-placement='top' title='Borrar' id='btnBorrarServ' name='btnBorrarServ' onclick=\"confirmarBorrarr('" + borrarHref + "', '" + idServicio + "')\"><i class='fa-solid fa-trash-can'></i></button>" +
								"<button type='button' class='btn btn-light' data-bs-placement='top' title='Emitir Guia' id='btnEmitirGuia' name='btnEmitirGuia' onclick=\"location.href='" + emitirGuia + "'\"><i class='fa-solid fa-file-invoice-dollar'></i></button>" +
								"<button type='button' class='btn btn-light' data-bs-placement='top' title='Emitir Etiqueta de Recepcion' id='btnEmitirEtiquetaRecepcion' name='btnEmitirEtiquetaRecepcion' onclick=\"location.href='" + emitirEtiquetaRecepcion + "'\"><i class='fa-solid fa-barcode'></i></button>" +
								"<button type='button' class='btn btn-light' data-bs-placement='top' title='Emitir Etiquetas' id='btnEmitirEtiquetas' name='btnEmitirEtiquetas' onclick=\"location.href='" + emitirEtiquetas + "'\"><i class='fa-solid fa-tags'></i></button>";


	                }
	            }
	        ]
	        
	    });
	});

	// Función para confirmar el borrado y validar el estadodespacho
	function confirmarBorrarr(borrarHref, idServicio) {
	    // Mostrar el modal de confirmación de SweetAlert antes de proceder
	    Swal.fire({
	        title: '¿Estás seguro que deseas borrar este servicio?',
	        text: "Esta acción no se puede deshacer.",
	        icon: 'warning',
	        showCancelButton: true,
	        confirmButtonColor: '#3085d6',
	        cancelButtonColor: '#d33',
	        confirmButtonText: 'Sí, borrar',
	        cancelButtonText: 'Cancelar'
	    }).then((result) => {
	        if (result.isConfirmed) {
	            // Si el usuario confirma, proceder con la llamada AJAX para verificar los bultos
	            $.ajax({
	                url: borrarHref,
	                method: 'GET',
	                success: function(listaBultos) {
	                    console.log(listaBultos); // Imprimir los datos en la consola para verificar

	                    // Verificar si todos los bultos tienen estadodespacho en 'P'
	                    var todosConEstadoP = listaBultos.every(function(bulto) {
	                        return bulto.estadodespacho == 'P';
	                    });

	                    // Mostrar la alerta según el resultado de la validación
	                    if (todosConEstadoP) {
	                        var eliminarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=BORRARSERVICIO&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	                        location.href = eliminarHref;
	                    } else {
	                        Swal.fire({
	                            title: 'No se puede borrar',
	                            text: 'Todos los bultos del servicio no están pendientes.',
	                            icon: 'error',
	                            confirmButtonText: 'Cerrar'
	                        });
	                    }
	                },
	                error: function(err) {
	                    console.error("Error al obtener los bultos:", err);
	                }
	            });
	        }
	    });
	}

</script>


	<script>
  function confirmarBorrar(url) {
      location.href = url;
    
  }
</script>

<script>
    $(document).ready(function() {
        var table = $('#exampleDespach').DataTable({
            responsive: true,
            ajax: {
                url: '/sirpla-transporte/sirplaTransporteServletServicio?accion=MOSTRARLISTASERVDESPACHANDOSE&uId=' + <%= usuariologin.getIdUsuario()%>,
                dataSrc: ''
            },
            columns: [
                {
                    data: null,
                    render: function() { return contFilaServ++; }
                },
                { data: 'idServicio', visible: false },
                { data: 'nroservicio' },
                { data: 'fecha' },
                { data: 'idclientedestino', visible: false },
                { data: 'destino' },
                { data: 'montoServicio' },
                { data: 'montoSeguro' },
                { data: 'montoTotal' },
          
                {
                    data: null,
                    render: function(data, type, row) {
                        var idServicio = row.idServicio; // Obtener el valor del ID del servicio de la fila
                        var editarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=EDITARSERVICIODESPACHANDOSE&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
                        return "<button type='button' class='btn btn-light' data-bs-placement='top' title='Editar' onclick=\"location.href='" + editarHref + "'\"><i class='fa-solid fa-pen-to-square'></i></button>"
                             + "<button type='button' class='btn btn-light' data-bs-toggle='modal' data-bs-target='#detalleModalD' data-id='" + idServicio + "' title='Detalle'><i class='fa-solid fa-list-ol'></i></button>";
                    }
                }
            ]
            

        });

        $('#detalleModalD').on('show.bs.modal', function(event) {
            var button = $(event.relatedTarget);
            var idServicio = button.data('id'); 
            var modal = $(this); 

            $.ajax({
                url: "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=VERSERVICIOD&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio,
                success: function(response) {
                    modal.find('#detalleContenidoD').html(response); 
                },
                error: function() {
                    modal.find('#detalleContenidoD').html("Error al cargar los detalles. Espere unos segundos y vuelva a probar");
                }
            });
        });  
    });
</script>

	<script>
	
		$(document).ready(function() {
		    var table = $('#examplecamino').DataTable( {
		        responsive: true,
		        
		        ajax: {
		        	url:'/sirpla-transporte/sirplaTransporteServletServicio?accion=MOSTRARLISTASERVCAMINO&uId=' + <%= usuariologin.getIdUsuario()%> ,
		        	dataSrc:''		
		        },
		        columns:[
		        	{
		        		data:null,
		        		"render": function(){return contFilaServ++}
		        	},
		        	{ data: 'idServicio', visible:false},
		        	{ data: 'nroservicio'},
		        	{ data: 'fecha'},
		        	{ data: 'destino'},
		        	{ data: 'montoServicio'},
		        	{ data: 'montoSeguro'},
		        	{ data: 'montoTotal'},
		        	{
		        		  data: null,
		        		  render: function(data, type, row) {
		        		    var idServicio = row.idServicio; // Obtener el valor del ID del servicio de la fila
		        		    var editarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=EDITARSERVICIO&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
		        	        return "<button type='button' class='btn btn-light' data-bs-toggle='modal' data-bs-target='#detalleModal' data-id='" + idServicio + "' title='Detalle'><i class='fa-solid fa-list-ol'></i></button>";
		        		  }
		        		}

		        ]
		        

		    } )
		    
		    $('#detalleModal').on('show.bs.modal', function(event) {
			    var button = $(event.relatedTarget); // Botón que activó el modal
			    var idServicio = button.data('id'); // ID del servicio del botón
			    var modal = $(this); // El propio modal

			    // Hacer una solicitud AJAX para cargar los detalles del servicio
			    $.ajax({
			        url: "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=VERSERVICIOC&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio,
			        success: function(response) {
			            modal.find('#detalleContenido').html(response); 
			            
			        },
			        error: function() {
			            modal.find('#detalleContenido').html("Error al cargar los detalles.");
			        }
			    });
			});    
		    
		});
		
		
		


	</script>
	
	
	<script>
	
		$(document).ready(function() {
		    var table = $('#exampleecho').DataTable( {
		        responsive: true,
		        
		        ajax: {
		        	url:'/sirpla-transporte/sirplaTransporteServletServicio?accion=MOSTRARLISTASERVREALIZADO&uId=' + <%= usuariologin.getIdUsuario()%> ,
		        	dataSrc:''		
		        }, columns:[
		        	{
		        		data:null,
		        		"render": function(){return contFilaServ++}
		        	},
		        	{ data: 'idServicio', visible:false},
		        	{ data: 'nroservicio'},
		        	{ data: 'fecha'},
		        	{ data: 'idclientedestino', visible:false},
		        	{ data: 'destino'},
		        	{ data: 'montoServicio'},
		        	{ data: 'montoSeguro'},
		        	{ data: 'montoTotal'},
		        	{
		        		  data: null,
		        		  render: function(data, type, row) {
		        		    var idServicio = row.idServicio; // Obtener el valor del ID del servicio de la fila
		        		    var editarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=EDITARSERVICIO&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
		        		    var borrarHref = "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=BORRARSERVICIO&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
		        	        return "<button type='button' class='btn btn-light' data-bs-toggle='modal' data-bs-target='#detalleModalR' data-id='" + idServicio + "' title='Detalle'><i class='fa-solid fa-list-ol'></i></button>";
		        		  }
		        		}

		        ]
		        

		    } )
		    
		    $('#detalleModalR').on('show.bs.modal', function(event) {
			    var button = $(event.relatedTarget); // Botón que activó el modal
			    var idServicio = button.data('id'); // ID del servicio del botón
			    var modal = $(this); // El propio modal

			    // Hacer una solicitud AJAX para cargar los detalles del servicio
			    $.ajax({
			        url: "${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=VERSERVICIOR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio,
			        success: function(response) {
			            modal.find('#detalleContenidoR').html(response); 
			            
			        },
			        error: function() {
			            modal.find('#detalleContenidoR').html("Error al cargar los detalles. Espere unos segundos y vuelva a probar");
			        }
			    });
			});    
		    
		});
		
		
	</script>
	
	<div class="modal fade" id="detalleModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="exampleModalLabel">Detalles del Servicio</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <div id="detalleContenido">
                    <!-- Aquí se cargarán los detalles del servicio mediante AJAX -->
                </div>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="detalleModalD" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="exampleModalLabel">Detalles del Servicio</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <div id="detalleContenidoD">
                    <!-- Aquí se cargarán los detalles del servicio mediante AJAX -->
                </div>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="detalleModalR" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="exampleModalLabel">Detalles del Servicio</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <div id="detalleContenidoR">
                    <!-- Aquí se cargarán los detalles del servicio mediante AJAX -->
                </div>
            </div>
        </div>
    </div>
</div>
	<script type="application/javascript"
	      src="./js/funcionverservicio.js"></script>
</body>
</html>