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
 
  

<title>Entrega</title>
</head>
<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
	<div class="container">
		<div class="header">
			
			<br>
			
			
				
				<div class "m-4">
				<ul class="nav nav-tabs" id="TabOrdenServicio">
				
				
				<li class="nav-item active"						
					><a href="#profile" class="nav-link"
						data-bs-toggle="tab">Entrega</a></li>
						
						
						
					<li class="nav-item"><a href="#home" class="nav-link"
						data-bs-toggle="tab">Estado</a></li>
				
				
					
					
				</ul>
			</div>

						
						
						
			
		</div>
		<div class="tab-content"> 
		
					
		
		
			
			<div class="tab-pane fade " id="home">
 				<jsp:include page="estadobultos.jsp"></jsp:include>
 				

			</div>
			
			<div class="tab-pane fade show active" id="profile">

 				<jsp:include page="entregabulto.jsp"></jsp:include> 

			</div>
			
			
									
			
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
	

</body>
</html>