<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<!DOCTYPE html>
<html>
<head>
<!-- 	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous"> -->
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h5>Servicios Pendientes</h5>

<div class="container">

<table id="examplePendiente" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th hidden="true" >idServicio</th>
                <th data-priority="1">Numero de Servicio</th>
                <th data-priority="1">Fecha Servicio</th>
                <th hidden="true">idOrigen</th>
                <th data-priority="1">Origen</th>
                <th hidden="true">idDestino</th>
                <th data-priority="1">Destino</th>
                <th data-priority="3">Precio</th>
                <th data-priority="5">Seguro</th>
                <th data-priority="2">Total</th>
				<th data-priority="1">Acciones</th>
               
         </tr>
        </thead>
        <tbody>
       
        </tbody>
    </table>
    
</div>
<!-- <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script> -->
	<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>
		
		<!-- Vinculo de jquery DAtatables -->
		<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
		
		<!-- Vinculo de responsive Datatables -->
		<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>
		

</body>
</html>