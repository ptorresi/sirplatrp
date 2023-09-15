<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="despacho" class="entities.OrdenCarga" scope="request"></jsp:useBean>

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
 
  
	<title>Detalle de Despacho</title>
</head>
<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	<input hidden="true" id="nuevoDespachoTipoABM" name="nuevoDespachoTipoABM" value="${requestScope.nuevoDespachoTipoABM}"></input>
	<div class="container">
		<div class="card" id="">
		  <div class="card-header">
		    <div class="row">
		    	<div class="col-md-6">
		    		<strong>
    					<label class="col-sm-4"># Despacho:</label>
    					<label class="col-sm-8" id="nroEnvio">
	    					<% if (request.getAttribute("nuevoDespachoTipoABM") != "M") { %> 
								 <c:out value="${requestScope.nroDespacho}" />
							<% } else { %> 
								<jsp:getProperty name="despacho" property="codigoordencarga"></jsp:getProperty>
							<%}%>
						</label>
					</strong>
    			
		    	</div>
		    	<div class="col-md-6">
		    		<strong>
    					<label class="col-sm-4">Fecha: </label>
    					<label class="col-sm-8" id="fechaEnvio">
    						<% if (request.getAttribute("nuevoDespachoTipoABM") != "M") { %> 
								 <c:out value="${requestScope.fechaHoy}" />
							<% } else { %> 
								<jsp:getProperty name="despacho" property="fechaapertura"></jsp:getProperty>
							<%}%>
    					
    					
    					</label>
    				</strong>
		    	</div>
		    	<div class="col-md-6">
		    	</div>
		    </div>
		  </div>
		  <div class="card-body">
		    <h5 class="card-title">Detalles del Envio</h5>
		    <div class="row">
		        <div class="col-md-6">
		        	<div class="input-group mb-3">
			    		<input type="text" id="envioOrigen" class="form-control" placeholder="Ubicacion Origen" aria-describedby="btnSelectOrigen">
	  					<button class="btn btn-outline-secondary" type="button" id="btnSelectOrigen"
	  						data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaUbicacion"
							onclick="pasarTipoBusqueda('ORI')"
						>Origen</button>
						<button class="btn btn-outline-secondary" type="button" id="btnBlanquearOrigen"><i class="fa-solid fa-eraser"></i></button>
					</div>	
			    </div>
			    <div class="col-md-6">
			    	<div class="input-group mb-3">
			    		<input type="text" id="envioDestino" class="form-control" placeholder="Ubicacion Destino" aria-describedby="btnSelectDestino">
	  					<button class="btn btn-outline-secondary" type="button" id="btnSelectDestino"
	  					data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaUbicacion"
	  					onclick="pasarTipoBusqueda('DES')"
	  					>Destino</button>
	  					<button class="btn btn-outline-secondary" type="button" id="btnBlanquearDestino"><i class="fa-solid fa-eraser"></i></button>
					</div>	
			    </div>
		    </div>
		    <div class="row">
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" id="txtEnvioCamion" class="form-control" placeholder="Camion" aria-describedby="btnSelectCamion">
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectCamion"
		    			data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaCamion"
		    			onclick="pasarTipoBusquedaCamion('CAM')"
						>Camion</button>
						<button class="btn btn-outline-secondary" type="button" id="btnBlanquearCamion"><i class="fa-solid fa-eraser"></i></button>
		    		</div>
		    		<p class="text-primary" style="display: block ruby;font-size: 13px;" id="datoCamion"></p>
		    	</div>
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" id="txtEnvioAcoplado" class="form-control" placeholder="Semi" aria-describedby="btnSelectSemi">
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectSemi"
		    			data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaCamion"
		    			onclick="pasarTipoBusquedaCamion('ACO')"
		    			>Semi</button>
		    			<button class="btn btn-outline-secondary" type="button" id="btnBlanquearSemi"><i class="fa-solid fa-eraser"></i></button>
		    		</div>
		    		<p class="text-primary" style="display: block ruby;font-size: 13px;" id="datoSemi"></p>
		    	</div>
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" id="txtEnvioChofer" class="form-control" placeholder="Chofer" aria-describedby="btnSelectChofer">
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectChofer"
		    			data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#BusquedaChoferesModal"
		    			>Chofer</button>
		    			<button class="btn btn-outline-secondary" type="button" id="btnBlanquearChofer"><i class="fa-solid fa-eraser"></i></button>
		    		</div>
		    		<p class="text-primary" style="display: block ruby;font-size: 13px;" id="datoChofer"></p>
		    	</div>
		    </div>
		    <div class="row">
		    	
		    	<div class="col-md-3 border border-2 rounded-2 bg-light p-1 mb-1" >
		    		<strong>
    					<label class="col-xxl-12">Carga Max.(Kg):</label>
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: blue;" id="cargaMax"></p>
					</strong>
    			
		    	</div>
		    	<div class="col-md-3 border border-2 rounded-2 bg-light p-1 mb-1">
		    		<strong>
    					<label class="col-xxl-12">Carga Tot.(Kg):</label>
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: green;" id="cargaTot"></p>
					</strong>
    			
		    	</div>
		    	
		    	<div class="col-md-3 border border-2 rounded-2 bg-light p-1 mb-1">
		    		<strong>
    					<label class="col-xxl-12">Tot. Declarado:</label>
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: green;" id="lblTotDeclarado"></p>
					</strong>
    			
		    	</div>
		    	
		    	<div class="col-md-3 border border-2 rounded-2 bg-light p-1 mb-1">
		    		<strong>
    					<label class="col-xxl-12">Tot. Seguro:</label>
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: green;" id="lblTotSeguro"></p>
					</strong>
    			
		    	</div>
			
					  
		    		    	
		    	<div class="d-grid gap-2 d-md-flex justify-content-md-end mt-1">
			    
		    	
	  				<button class="btn btn-primary me-md-1" type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalBusquedaBultos" onclick="armarListaBultos()"><i class="fa-solid fa-dolly"></i></button>
	  				<button class="btn btn-primary me-md-1" type="button"class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalBusquedaServicio" onclick="armarListaServicios()"><i class="fa-solid fa-cart-flatbed"></i></button>
	  				<button class="btn btn-primary me-md-1" type="button" onclick="exportToExcel()"><i class="fa-solid fa-table"></i></button>
					<button class="btn btn-primary me-md-1" type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalCrearNota"><i class="fa-solid fa-note-sticky"></i></button>
			
				</div>
		    </div>
		    <div id='listaEnvioComun' class="row">
		    	<jsp:include page="/WEB-INF/listas/detalleOrden.jsp"></jsp:include>
		    	
		    </div>
		    <div id='listaEnvioRecepcion' class="row d-none">
		    	"Aqui va la lista de recepcion"
		    </div>
		    
		  </div>
		   <div class="card-footer">
   			<div class="row">
		    	<div class="d-grid gap-2 d-md-flex justify-content-md-end">
	  				<button class="btn btn-primary me-md-1" type="button" id="grabarDespacho">Aceptar</button>
	  				<button class="btn btn-primary me-md-1" type="button">Cancelar</button>
	  				
				</div>
		    </div>
  		  </div>
	</div>
	</div>
	
	<jsp:include page="/WEB-INF/modales/modalBusquedaUbicacion.jsp"></jsp:include>
	<jsp:include page="/WEB-INF/modales/modalBusquedaCamion.jsp"></jsp:include>
	<jsp:include page="/WEB-INF/modales/BusquedaChoferesModal.jsp"></jsp:include>
	<jsp:include page="/WEB-INF/modales/modalBusquedaBultos.jsp"></jsp:include>	
	<jsp:include page="/WEB-INF/modales/modalBusquedaServicio.jsp"></jsp:include>
	
	
	  <script src="./js/funcionesenvios.js"></script>

	<!-- Modal -->
	<script
			src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
			integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
			crossorigin="anonymous">
	</script>
	
	<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>
		
		<!-- Vinculo de jquery DAtatables -->
	<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
		
		<!-- Vinculo de responsive Datatables -->
	<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>
	
	<!-- Vinculo de sweetAlert -->
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
			
</body>
</html>