<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>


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
	<jsp:useBean id="usuario" class="entities.Usuario" scope="session"></jsp:useBean>	
	<!-- BootsTrap --> 	
 	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous"> 
	
    <!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous">
    </script>
 
  

<title>Ordenes de Despacho</title>
</head>
<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	<div class="container">
		<div class="header">
			
			<br>
			<div style="display: flex; justify-content: end; margin-botton: -62px;">
				<a class="btn btn-primary" id="llamadorNuevaOrdenTransporte" name="llamadorNuevaOrdenTransporte"
				href="${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=NUEVAORDEN&usuario=<%= usuariologin.getIdUsuario()%>">Nuevo Orden</a>
			</div>

<%--		<%if(request.getAttribute("tipoO")=="E") { %>--%>
<%--				--%>
<%--			<div class = m-4">--%>
<%--				<ul class="nav nav-tabs" id="TabOrdenServicio">--%>
<%--				--%>
<%--					<li class="nav-item"><a href="#home" class="nav-link"--%>
<%--						data-bs-toggle="tab">Pendientes</a></li>--%>
<%--				--%>
<%--					<li><a href="#profile" class="nav-link active"--%>
<%--						data-bs-toggle="tab">Ejecutandose</a></li>--%>
<%--					--%>
<%--					<li class="nav-item"><a href="#message" class="nav-link"--%>
<%--						data-bs-toggle="tab">Realizadas</a></li>--%>
<%--				</ul>--%>
<%--			</div>--%>

<%--		<%} else { %>--%>
<%--				<div class = "m-4">--%>
<%--				<ul class="nav nav-tabs" id="TabOrdenServicio">--%>
<%--					<li class="nav-item"><a href="#home" class="nav-link active"--%>
<%--						data-bs-toggle="tab">Pendientes</a></li>--%>
<%--												--%>
<%--					<li 						--%>
<%--					><a href="#profile" class="nav-link"--%>
<%--						data-bs-toggle="tab">Ejecutandose</a></li>--%>
<%--					<li class="nav-item"><a href="#message" class="nav-link"--%>
<%--						data-bs-toggle="tab">Realizadas</a></li>--%>
<%--				</ul>--%>
<%--			</div>--%>
<%--		<%} %>--%>


			<%
				String tipoOrden = (String)request.getAttribute("tipoO");
				String tabActiva = "home"; // Por defecto, "Pendientes" está activa

				if("E".equals(tipoOrden)) {
					tabActiva = "profile"; // Si tipoO es "E", "Ejecutandose" está activa
				}
			%>

			<div class="m-4">
				<ul class="nav nav-tabs" id="TabOrdenServicio">
					<li class="nav-item">
						<a href="#home" class="nav-link <%= tabActiva.equals("home") ? "active" : "" %>"
						   data-bs-toggle="tab">Pendientes</a>
					</li>
					<li class="nav-item">
						<a href="#profile" class="nav-link <%= tabActiva.equals("profile") ? "active" : "" %>"
						   data-bs-toggle="tab">Ejecutandose</a>
					</li>
					<li class="nav-item">
						<a href="#message" class="nav-link <%= tabActiva.equals("message") ? "active" : "" %>"
						   data-bs-toggle="tab">Realizadas</a>
					</li>
				</ul>
			</div>




		</div>
		<div class="tab-content"> 
		
						<%if(request.getAttribute("tipoO")=="E") { %>
		
		
			
			<div class="tab-pane fade" id="home">
 				<jsp:include page="/WEB-INF/listas/ordenespendientes.jsp"></jsp:include>

			</div>
			
			<div class="tab-pane fade show active" id="profile">

 				<jsp:include page="/WEB-INF/listas/ordenesenejecucion.jsp"></jsp:include> 

			</div>
			
			<div class="tab-pane fade" id="message">
 				<jsp:include page="/WEB-INF/listas/ordenesejecutadas.jsp"></jsp:include> 
			
			</div>
			
									<%} else { %>
									<div class="tab-pane fade show active" id="home">
 				<jsp:include page="/WEB-INF/listas/ordenespendientes.jsp"></jsp:include>

			</div>
			<div class="tab-pane fade" id="profile">

 				<jsp:include page="/WEB-INF/listas/ordenesenejecucion.jsp"></jsp:include> 

			</div>
			<div class="tab-pane fade" id="message">
 				<jsp:include page="/WEB-INF/listas/ordenesejecutadas.jsp"></jsp:include> 
			
			</div>
			
															<%} %>
									
			
 		</div> 
	</div>
	<!-- BootsTrap -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>

	<!-- Vinculo al jQuery -->
	<script src="https://code.jquery.com/jquery-3.5.1.js">
		
	</script>

	<!-- Vinculo de jquery DAtatables -->
	<script
		src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>

	<!-- Vinculo de responsive Datatables -->
	<script
		src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>

	<!-- Vinculo de sweetAlert -->
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
	
	<!-- Inicializao los Datatables que se utilizan en este modulo -->
	
	<script>
		$(document).ready(function(){
			var table= $('#enviosPendientes').DataTable({
				responsive: true
			})
			});
		
		$(document).ready(function(){
			var table=$('#enviosEjecutandose').DataTable({
				responsive: true,
				
		        ajax: {
		        	url:'/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARENTRANSITO&usuario=' + <%= usuariologin.getIdUsuario()%> ,
		        	dataSrc:''		
		        },
		        columns:[
		        
					{ data: 'idordencarga', visible:false},
		        	{ data: 'codigoordencarga', visible:true},
		        	{ data: 'fechaapertura', visible:true},
		        	{ data: 'idubicacionorigen', visible:false},
		        	{ data: 'codubicacionorigen', visible:true},
		        	{ data: 'idubicaciondestino', visible:false},
		        	{ data: 'codubicaciondestino', visible:true},
		        	{ data: 'idmovil', visible:false},
		        	{ data: 'idchofer', visible:false},
		        	{ data: 'marca', visible:false},
		        	{ data: 'modelo', visible:false},
		        	{ data: 'nrobien', visible:false},
		        	{ data: 'patente', visible:true},
		        	{ data: 'idmovilsemi', visible:false},
		        	{ data: 'nrobiensemi', visible:false},
		        	{ data: 'marcasemi', visible:false},
		        	{ data: 'modelosemi', visible:false},
		        	{ data: 'patentesemi', visible:true},
		        	{ data: 'usernameapertura', visible:true},
		        	{ data: 'preciototaldeclarado', visible:true},
		        	{ data: 'preciototalseguro', visible:true},
		        	{  data: null,
	        		  render: function(data, type, row) {
	        		    var idServicio = row.idordencarga; // Obtener el valor del ID del servicio de la fila
	        		    var codOrdenCarga = row.codigoordencarga; //obtengo el numero de la orden
 	        		    var exportarHref = "${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=EXPORTAR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio; 
	        		    var recibirHref = "${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=RECEPCIONAR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	        		    var editarHref = "${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=EDITAR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	        		    var imprimirHref = "${pageContext.request.contextPath}/sirplaTransporteServletReports?R=0001&ie=<%= usuariologin.getEmpresa().getIdEmpresa()%>&iot=" + codOrdenCarga ;
	        		    return "<a type='button' class='btn btn-light' data-bs-placement='top' data-bs-target='#' title='Recepcionar' id='btnRecepcionarDespacho' name='btnRecepcionarDespacho' href=" + recibirHref + " ><i class='fa-solid fa-people-carry-box'></i></a>" 
 	        		    + "<a type='button' class='btn btn-light' data-bs-placement='top' data-bs-target='#' title='Exportar a Excel' id='btnExportarAExcel' name='btnExportarAExcel' href=" + exportarHref + "><i class='fa-solid fa-table'></i></a>"	
	        		    + "<a type='button' class='btn btn-light' data-bs-placement='top' data-bs-target='#' title='Editar Envio' id='btnEditarDespacho' name='btnEditarDespacho' href=" + editarHref + "><i class='fa-solid fa-pen-to-square'></i></a>"
	        		    + "<a type='button' class='btn btn-light' data-bs-placement='top' data-bs-target='#' title='Imprimir Carta de Porte' id='btnImprimirCartaPorte' name='btnImprimirCartaPorte' href=" + imprimirHref + "><i class='fa-solid fa-print'></i></a>"
		        	
	        		  }
		        	
		        	
		        	}
		        ]
		        
			})
		});
		
		$(document).ready(function(){
			var table=$('#enviosEjecutados').DataTable({
				responsive: true,
				
		        ajax: {
		        	url:'/sirpla-transporte/sirplaTransporteServletOrdenesEnvio?accion=LISTARREALIZADAS&usuario=' + <%= usuariologin.getIdUsuario()%> ,
		        	dataSrc:''		
		        },
		        columns:[		        	
					{ data: 'idordencarga', visible:false},
		        	{ data: 'codigoordencarga', visible:true},
		        	{ data: 'fechaapertura', visible:true},
		        	{ data: 'idubicacionorigen', visible:false},
		        	{ data: 'codubicacionorigen', visible:true},
		        	{ data: 'idubicaciondestino', visible:false},
		        	{ data: 'codubicaciondestino', visible:true},
		        	{ data: 'idmovil', visible:false},
		        	{ data: 'idchofer', visible:false},
		        	{ data: 'marca', visible:false},
		        	{ data: 'modelo', visible:false},
		        	{ data: 'nrobien', visible:false},
		        	{ data: 'patente', visible:true},
		        	{ data: 'idmovilsemi', visible:false},
		        	{ data: 'nrobiensemi', visible:false},
		        	{ data: 'marcasemi', visible:false},
		        	{ data: 'modelosemi', visible:false},
		        	{ data: 'patentesemi', visible:true},
		        	{ data: 'usernameapertura', visible:false},
		        	{ data: 'preciototaldeclarado', visible:true},
		        	{ data: 'preciototalseguro', visible:true},
		        	{  data: null,
	        		  render: function(data, type, row) {
	        		    var idServicio = row.idordencarga; // Obtener el valor del ID del servicio de la fila
	        		    var recibirHref = "${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=RECEPCIONAR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	        		    var editarHref = "${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=EDITAR&usuario=<%= usuariologin.getIdUsuario()%>&id=" + idServicio;
	        		    return "<a type='button' class='btn btn-light' data-bs-placement='top' data-bs-target='#' title='Recepcionar' id='btnRecepcionarDespacho' name='btnRecepcionarDespacho' href=" + recibirHref + " ><i class='fa-solid fa-people-carry-box'></i></a>" 
	        		         + "<a type='button' class='btn btn-light' data-bs-placement='top' title='Borrar' id='btnEditarDespacho' name='btnEditarDespacho' href=" + editarHref + "><i class='fa-solid fa-boxes-packing'></i></a>";
		        	
	        		  }
		        	
		        	
		        	}
		        ]
		        
			})
		});
	</script>
	
	
	<script src="./js/funcionesenvios.js"></script>
</body>
</html>