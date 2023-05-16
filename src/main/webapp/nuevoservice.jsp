<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	
<input hidden = "true" name="idUser" id="idUser" value= <jsp:getProperty name="usuariologin" property="idUsuario"></jsp:getProperty>>
<input hidden = "true" name="userName" id="userName" value = <jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
	    <link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css' rel='stylesheet'>
	
<title>Nuevo Servicio</title>
</head>

<body>
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>
           <div class="container">
				<h5 class="modal-title" id="modalFichaChoferesTitle">Nuevo Servicio</h5>
				<br>
				<div class="d-grid" style="grid-template-columns: 1fr 1fr 1fr;"> 
				        <div> 
						<button class="btn btn-primary" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalSelectCliente"> Destino</button>
						<button class=" btn btn-primary" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalSelectCliente" > Origen</button>
        				<div >
        					<br>
        					<label class="form-check-label" for="chkSeFracciona">
							    Se Fracciona?
							</label>
        					<input class="form-check-input" type="checkbox" value="" id="chkSeFracciona" name="chkSeFracciona">
					</div>
        		   </div>
        				   <div class="d-grid" style="justify-content: center;">
        					<div class="" >
        					<p class="destinoParrafo"> Destino: Julian Ariel Colli</p>
        					<p class="origenParrafo"> Origen: Pablo Torresi </p>
        					</div>
        					</div>

        					
						<div class="d-grid" style="justify-content: center;">
                          <div class="">
							<h6>Numero Servicio: </h6>
							<h6> (tabla configuracion) </h6>
							
							<p id="diaHoy"></p>
							<p class="btn" title="Detalles Servicio"data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalServicioDetalle"><i class='bx bxs-plus-circle'></i></p>	
        					<p class=" btn" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalNota" > <i class="bx bx-notepad"></i></p>
						</div>
					</div>
					<br>
					</div>
<!-- 					otro datatable que contenga la opcion de agregar detalle del servicio -->
					
<!-- 					dsp me faltaria boton de detalle servicio q es como en la maqueta -->
					
					 
					




	<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idServicio</th>
                <th data-priority="1">Cantidad</th>
                <th data-priority="1">Cantidad Bultos</th>
                <th data-priority="1">Descripcion</th>
                <th data-priority="3">Magnitud</th>
                <th data-priority="2">Precio</th>
				<th data-priority="5">Acciones</th>
               
         </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	 <c:forEach var="choferes" items="${listaChoferes}" varStatus="orderCho">
        		<tr>
        			<td>${orderCho.count}</td>
        			<td class="visually-hidden" id="idChofer_${orderCho.count}">${choferes.idChoferes}</td>
        			 <td id="calle_${orderCho.count}" class="visually-hidden">${choferes.calle}</td>
        			 <td id="numero_${orderCho.count}" class="visually-hidden">${choferes.numero}</td>
        			 <td id="piso_${orderCho.count}" class="visually-hidden">${choferes.piso}</td>
        			 <td id="dto_${orderCho.count}" class="visually-hidden">${choferes.dto}</td>
        			 <td id="codPost_${orderCho.count}" class="visually-hidden">${choferes.codPost}</td>
        			 <td id="provincia_${orderCho.count}" class="visually-hidden">${choferes.provincia}</td>
        			 <td id="localidad_${orderCho.count}" class="visually-hidden">${choferes.localidad}</td>
        			 <td id="pais_${orderCho.count}" class="visually-hidden">${choferes.pais}</td>
        			<td id="nombre_${orderCho.count}">${choferes.nombre}</td>
				     <td id="apellido_${orderCho.count}">${choferes.apellido}</td>
					<td id="nroRegistro_${orderCho.count}">${choferes.nroRegistro}</td>
					<td id="categoria_${orderCho.count}">${choferes.categoria}</td>
					<td id="vencimiento_${orderCho.count}">${choferes.vencimiento}</td>
					<td>
						<button type="button" class="btn btn-light" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalChofer"  title="Editar Chofer"
        					id="btnEditarChofer_${orderCho.count}" name="btnEditarChofer"
        					onclick="detectarChofer(this)"><i class="fa-solid fa-pen-to-square"></i></button>
        				<a type="button" class="btn btn-light" 
        					href="${pageContext.request.contextPath}/sirplaTransporteServletChofer?accion=BAJACHOFER&&usuario=<%= usuariologin.getIdUsuario()%>&id=${choferes.idChoferes}"
        					id="btnBorrarCliente_${orderCho.count}" 
        					data-bs-placement="top" title="Borrar"><i class="fa-solid fa-trash-can"></i></a>
        				
                    </td>
<!--         			le mando el usuario arriba. ver dsp si se usa. -->
        		</tr>
        	
        	</c:forEach>
        </tbody>
    </table>

					<div class="modal-footer">
					<div>
					     <label for="txtTotal" class="form-label">Total del Servicio</label>
				        <input id="txtTotalServicio" name="txtTotalServicio" class="form-control" disabled value="0" />
						</div>
						<div style="margin-top: auto;">
						<button type="submit" id="submitChoferAlta" class="btn btn-primary">Guardar</button>
					</div>
					</div>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
	<script src="https://code.jquery.com/jquery-3.5.1.js"> </script>
		
		<!-- Vinculo de jquery DAtatables -->
		<script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>
		
		<!-- Vinculo de responsive Datatables -->
		<script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>
		
		<script >
		$(document).ready(function() {
		    var table = $('#example').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        }
		    } )
		});
		</script>
		
		<script type="text/javascript">
		const hoy = new Date();
		const formatoComoQuiero = hoy.toLocaleString();
		  document.getElementById("diaHoy").innerText = formatoComoQuiero;

</script>
	<jsp:include page="/WEB-INF/modales/modalBuscarClienteDestino.jsp"></jsp:include>
		<jsp:include page="/WEB-INF/modales/modalCrearNota.jsp"></jsp:include>
	<jsp:include page="/WEB-INF/modales/modalServicioDet.jsp"></jsp:include>

</div>

</body>

</html>