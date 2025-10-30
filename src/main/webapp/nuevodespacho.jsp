<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="despacho" class="entities.OrdenCarga" scope="request"></jsp:useBean>
<jsp:useBean id="origen" class="entities.Ubicacion" scope="request"></jsp:useBean>
<jsp:useBean id="destino" class="entities.Ubicacion" scope="request"></jsp:useBean>
<jsp:useBean id="camion" class="entities.Movil" scope="request"></jsp:useBean>
<jsp:useBean id="semi" class="entities.Movil" scope="request"></jsp:useBean>
<jsp:useBean id="chofer" class="entities.Chofer" scope="request"></jsp:useBean>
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
	<style>
  /* Agrega este código en la sección <head> o en tu archivo de estilos */
  .overlay {
      position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background-color: rgba(0, 0, 0, 0.7);
            justify-content: center;
            align-items: center;
            z-index: 9999;
            display:none;
            
    }

    /* Estilo del spinner */
    .spinner {
      border: 4px solid rgba(255, 255, 255, 0.3);
            border-radius: 50%;
            border-top: 4px solid #007BFF; /* Color del spinner */
            width: 69px;
            height: 69px;
            animation: spin 5s linear infinite; /* Animación de rotación */
            display:none;
            justify-content: center;
            align-items: center;
    }
    @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }

</style>
	
</head>
<body>
<!-- Agrega este código al final del body -->

<div class="overlay" id="overlay">
        <div class="spinner" id="spinner"></div>
    </div>
 

	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	<input type="hidden" id="nuevoDespachoTipoABM" name="nuevoDespachoTipoABM" value="${requestScope.nuevoDespachoTipoABM}"></input>
	<input type="hidden" id="idDespacho" name="idDespacho" value="${requestScope.idDespacho}"></input>
	<input type="hidden" id="idOrigen" name="idOrigen" value="${requestScope.idOrigen}"></input>
	<input type="hidden" id="idDestino" name="idDestino" value="${requestScope.idDestino}"></input>
	<input type="hidden" id="idCamion" name="idCamion" value="${requestScope.idCamion}"></input>
	<input type="hidden" id="idSemi" name="idSemi" value="${requestScope.idSemi}"></input>
	<input type="hidden" id="idChofer" name="idChofer" value="${requestScope.idchofer}"></input>
	<input type="hidden" id="codigoOrigen" name="codigoOrigen" value="${origen.codUbicacion}"></input>
	<input type="hidden" id="codigoDestino" name="codigoDestino" value="${destino.codUbicacion}"></input>
	<input type="hidden" id="nombreOrigen" name="nombreOrigen" value="${origen.nombreUbicacion}"></input>
	<input type="hidden" id="nombreDestino" name="nombreDestino" value="${destino.nombreUbicacion}"></input>
	<input type="hidden" id="auxNota" name="auxNota" value="${despacho.nota}"></input>
	
	<div class="container">
		<div class="card" id="">
		  <div class="card-header">
		    <div class="row">
		    	<div class="col-md-6">
		    		<strong>
    					<label class="col-sm-4"># Despacho:</label>
    					<label class="col-sm-8" id="nroEnvio">
	    					<% if (request.getAttribute("nuevoDespachoTipoABM") == "A") { %> 
								 <c:out value="${requestScope.nroDespacho}" />
							<% } else {%>
								<jsp:getProperty name="despacho" property="codigoordencarga"></jsp:getProperty>
							<%} %> 
								
						</label>
					</strong>
    			
		    	</div>
		    	<div class="col-md-6">
		    		<strong>
    					<label class="col-sm-4">Fecha: </label>
    					<label class="col-sm-8" id="fechaEnvio">
    						<% if (request.getAttribute("nuevoDespachoTipoABM") == "A") { %> 
								 <c:out value="${requestScope.fechaHoy}" />
							<% } else { %>
								<jsp:getProperty name="despacho" property="fechaapertura"></jsp:getProperty>
							<%} %>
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
			    		<input type="text" id="envioOrigen" class="form-control" placeholder="Ubicacion Origen" aria-describedby="btnSelectOrigen"
	  						<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
								value="<c:out value="${origen.codUbicacion}"/> - <c:out value="${origen.nombreUbicacion}"/>"							
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									readonly 
								<%} %>
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									readonly 
								<%} %>
							<%} %>
						/>						
	  					<button class="btn btn-outline-secondary" type="button" id="btnSelectOrigen"
	  						data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaUbicacion"
							onclick="pasarTipoBusqueda('ORI')"
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									disabled
								<%} %>
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									disabled 
								<%} %>
							>Origen</button>
						<button class="btn btn-outline-secondary" type="button" id="btnBlanquearOrigen"
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									disabled 
								<%} %>
						><i class="fa-solid fa-eraser"></i></button>
					</div>	
			    </div>
			    <div class="col-md-6">
			    	<div class="input-group mb-3">
			    		<input type="text" id="envioDestino" class="form-control" placeholder="Ubicacion Destino" aria-describedby="btnSelectDestino"
	  						<%if(request.getAttribute("nuevoDespachoTipoABM")!="A") { %>
	  							value="<c:out value="${destino.codUbicacion}"/> - <c:out value="${destino.nombreUbicacion}"/>"
	  							<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									readonly 
								<%} %>
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									readonly 
								<%} %>
	  						<%} %>
	  					/>
	  					<button class="btn btn-outline-secondary" type="button" id="btnSelectDestino"
	  					data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaUbicacion"
	  					onclick="pasarTipoBusqueda('DES')"
	  						<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
								disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
								disabled
							<%} %>
	  					>Destino</button>
	  					<button class="btn btn-outline-secondary" type="button" id="btnBlanquearDestino"
	  						<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
								disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
								disabled
							<%} %>
	  					><i class="fa-solid fa-eraser"></i></button>
					</div>	
			    </div>
		    </div>
		    <div class="row">
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" id="txtEnvioCamion" class="form-control" placeholder="Camion" aria-describedby="btnSelectCamion"
		    				<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
		    					value="<c:out value="${camion.descripcion}"/>"
		    					<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									readonly 
								<%} %>
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									readonly 
								<%} %>
		    				<%} %>
		    			>
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectCamion"
		    			data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaCamion"
		    			onclick="pasarTipoBusquedaCamion('CAM')"		    			
		    			<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
							disabled
						<%} %>
		    			<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
							disabled
						<%} %>
						>Camion</button>
						<button class="btn btn-outline-secondary" type="button" id="btnBlanquearCamion"
						<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
							disabled
						<%} %>
						<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
							disabled
						<%} %>
						><i class="fa-solid fa-eraser"></i></button>
		    		</div>
		    		<p class="text-primary" style="display: block ruby;font-size: 13px;" id="datoCamion">
		    			<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
		    				"Marca: <c:out value="${camion.marca}"/> - Modelo: <c:out value="${camion.modelo}" /> - Patente: <c:out value="${camion.patente}" />   
		    				- Tara: <c:out value="${camion.tara}"/> - Carga.Max: <c:out value="${camion.cargaMax}"/>"
		    			<%} %>
		    		</p>
		    	</div>
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" id="txtEnvioAcoplado" class="form-control" placeholder="Semi" aria-describedby="btnSelectSemi"
		    				<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
		    					value="<c:out value="${semi.descripcion}"/>"
		    					<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									readonly 
								<%} %>
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									readonly 
								<%} %>
		    				<%} %>
		    			>
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectSemi"
		    			data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#modalBusquedaCamion"
		    			onclick="pasarTipoBusquedaCamion('ACO')"
			    			<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
								disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
								disabled
							<%} %>
		    			>Semi</button>
		    			<button class="btn btn-outline-secondary" type="button" id="btnBlanquearSemi"
			    			<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
								disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
								disabled
							<%} %>
		    			><i class="fa-solid fa-eraser"></i></button>
		    		</div>
		    		<p class="text-primary" style="display: block ruby;font-size: 13px;" id="datoSemi">
		    			<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
		    				"Marca: <c:out value="${semi.marca}"/> - Modelo: <c:out value="${semi.modelo}" /> - Patente: <c:out value="${semi.patente}" />   
		    				- Tara: <c:out value="${semi.tara}"/> - Carga.Max: <c:out value="${semi.cargaMax}"/>"
		    			<%} %>
		    		</p>
		    	</div>
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" id="txtEnvioChofer" class="form-control" placeholder="Chofer" aria-describedby="btnSelectChofer"
		    				<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
		    					value="<c:out value="${chofer.nombre}" />  <c:out value="${chofer.apellido}" />"
		    					<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
									readonly 
								<%} %>
								<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
									readonly 
								<%} %>
		    				<%} %>
		    			>
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectChofer"
		    			data-bs-toggle="modal" data-bs-placement="top" data-bs-target="#BusquedaChoferesModal"
		    				<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
								disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
								disabled
							<%} %>
		    			>Chofer</button>
		    			<button class="btn btn-outline-secondary" type="button" id="btnBlanquearChofer"
		    				<% if(request.getAttribute("nuevoDespachoTipoABM")=="E"){ %>
								disabled
							<%} %>
							<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
								disabled
							<%} %>
		    			><i class="fa-solid fa-eraser"></i></button>
		    		</div>
		    		<p class="text-primary" style="display: block ruby;font-size: 13px;" id="datoChofer">
		    			<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
		    				"Nro. Registro: <c:out value="${chofer.nroRegistro }"/> - Categoria: <c:out value="${chofer.categoria}" /> 
							vto: <c:out value="${chofer.vencimiento}" />"
		    			<%} %>
		    		</p>
		    	</div>
		    </div>
		    <div class="row">
		    	
		    	<div class="col-md-3 border border-2 rounded-2 bg-light p-1 mb-1" >
		    		<strong>
    					<label class="col-xxl-12">Carga Max.(Kg):</label>
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: blue;" id="cargaMax">
    						<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
    							
    							<c:set var="valor1" value="${camion.cargaMax}" />
    							<c:set var="valor2" value="${semi.cargaMax}" />
    							<c:set var="resultado" value="${valor1 + valor2 }" />
    							
    							<fmt:formatNumber value="${resultado}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
    							
    						<%} %>
    					</p>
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
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: green;" id="lblTotDeclarado">
    						<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
    							<fmt:formatNumber value="${despacho.preciototaldeclarado}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
    						<%} %>
    					</p>
					</strong>
    			
		    	</div>
		    	
		    	<div class="col-md-3 border border-2 rounded-2 bg-light p-1 mb-1">
		    		<strong>
    					<label class="col-xxl-12">Tot. Seguro:</label>
    					<p style="display: block ruby; font-size: 16px; font-weight: bold; color: green;" id="lblTotSeguro">
    						<%if(request.getAttribute("nuevoDespachoTipoABM")!="A"){ %>
    							<fmt:formatNumber value="${despacho.preciototalseguro}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
    						<%} %>
    					</p>
					</strong>
    			
		    	</div>
			
					  
		    		    	
		    	<div class="d-grid gap-2 d-md-flex justify-content-md-end mt-1">
			    
		    	
	  				<button class="btn btn-primary me-md-1" type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalBusquedaBultos" onclick="armarListaBultos()"
		  				<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
							disabled
						<%} %>
	  				><i class="fa-solid fa-dolly"></i></button>
	  				<button class="btn btn-primary me-md-1" type="button"class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalBusquedaServicio" onclick="armarListaServicios()"
		  				<% if(request.getAttribute("nuevoDespachoTipoABM")=="R"){ %>
							disabled
						<%} %>
	  				><i class="fa-solid fa-cart-flatbed"></i></button>	  				
					<button class="btn btn-primary me-md-1" type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalNota"><i class="fa-solid fa-note-sticky"></i></button>
			
				</div>
		    </div>
		    <div id='listaEnvioComun' class="row">
		    	<jsp:include page="/WEB-INF/listas/detalleOrden.jsp"></jsp:include>
		    	
		    </div>
		    <div id='listaEnvioRecepcion' class="row d-none">
		    	<jsp:include page="/WEB-INF/listas/recepcionbultos.jsp"></jsp:include>
		    </div>
		    <div id='editarEnTransito' class="row d-none">
		    	<jsp:include page="/WEB-INF/listas/editarentransito.jsp"></jsp:include>
		    </div>
		    <div id='editarListaPrincipal' class="row d-none">
		    	<jsp:include page="/WEB-INF/listas/editarDetalleOrden.jsp"></jsp:include>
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
	<jsp:include page="/WEB-INF/modales/modalCrearNota.jsp"></jsp:include>
	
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