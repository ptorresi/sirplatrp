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
 
  
	<title>Detalle de Despacho</title>
</head>
<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	<input hidden="true" id="tipoABM" name="tipoABM"></input>
	<div class="container">
		<div class="card">
		  <div class="card-header">
		    <div class="row">
		    	<div class="col-md-6">
		    	
    					<label class="col-sm-4"># Envio:</label>
    					<label class="col-sm-8" id="nroEnvio"></label>
    			
		    	</div>
		    	<div class="col-md-6">
		    	
    					<label class="col-sm-4">Fecha: </label>
    					<label class="col-sm-8" id="fechaEnvio"></label>
    			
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
			    		<input type="text" class="form-control" placeholder="Ubicacion Origen" aria-describedby="btnSelectOrigen">
	  					<button class="btn btn-outline-secondary" type="button" id="btnSelectOrigen">Origen</button>
					</div>	
			    </div>
			    <div class="col-md-6">
			    	<div class="input-group mb-3">
			    		<input type="text" class="form-control" placeholder="Ubicacion Destino" aria-describedby="btnSelectDestino">
	  					<button class="btn btn-outline-secondary" type="button" id="btnSelectDestino">Destino</button>
					</div>	
			    </div>
		    </div>
		    <div class="row">
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" class="form-control" placeholder="Camion" aria-describedby="btnSelectCamion">
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectCamion">Camion</button>
		    		</div>
		    		<p id="datoCamion">Marca: Mercedes Benz - Modelo: 1114 - Nro.Motor: 123456487864352 - Nro.Chasis: 12345654846 - Patente: AA-542-KB</p>
		    	</div>
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" class="form-control" placeholder="Semi" aria-describedby="btnSelectSemi">
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectSemi">Semi</button>
		    		</div>
		    		<p id="datoSemi">Marca: Torresi - Modelo: ad44 - Tara:5000Kg - Nro.Chasis: 12345654846 - Patente: AA-542-KB</p>
		    	</div>
		    	<div class="col-md-4">
		    		<div class="input-group mb-3">
		    			<input type="text" class="form-control" placeholder="Chofer" aria-describedby="btnSelectChofer">
		    			<button class="btn btn-outline-secondary" type="button" id="btnSelectChofer">Chofer</button>
		    		</div>
		    		<p id="datoChofer">Nombre: Pablo - Apellido: Torresi - cel:01159758893 - mail: pmtorresi@gmail.com </p>
		    	</div>
		    </div>
		    <div class="row">
		    	<div class="d-grid gap-2 d-md-flex justify-content-md-end">
	  				<button class="btn btn-primary me-md-1" type="button"><i class="fa-solid fa-dolly"></i></button>
	  				<button class="btn btn-primary me-md-1" type="button"><i class="fa-solid fa-cart-flatbed"></i></button>
	  				<button class="btn btn-primary me-md-1" type="button"><i class="fa-solid fa-table"></i></button>
				</div>
		    </div>
		    <div class="row">
		    	<jsp:include page="/WEB-INF/listas/detalleOrden.jsp"></jsp:include>
		    	
		    </div>
		    
		  </div>
		   <div class="card-footer">
   			<div class="row">
		    	<div class="d-grid gap-2 d-md-flex justify-content-md-end">
	  				<button class="btn btn-primary me-md-1" type="button">Aceptar</button>
	  				<button class="btn btn-primary me-md-1" type="button">Cancelar</button>
	  				
				</div>
		    </div>
  		  </div>
	</div>
	</div>
</body>
</html>