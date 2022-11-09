<!-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%> -->

<!-- Para que ande en vscode comentar -->
<!-- 
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" /> -->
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

<title>Lista de Choferes</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<!-- <jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include> -->

<div class="container">
	<div class="header">
		<span>Listado de Choferes</span>
		<button id="btnNuevoChofer" data-bs-toggle="modal" data-bs-target="#modalChofer">Nuevo Chofer</button> 
	</div>


	
<table id="example" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idChofer</th>
                <th data-priority="1">Nombre</th>
                <th data-priority="2">Apellido</th>
                <th data-priority="1">NroRegistro</th>
                <th data-priority="3">Categoria</th>
                <th data-priority="2">Vencimiento</th>
                <th data-priority="2">Telefono</th>
                <th data-priority="5">Email</th>
				<th data-priority="5">Calle</th>
				<th data-priority="5">Numero</th>
				<th data-priority="5">Piso</th>
				<th data-priority="5">Dto</th>
				<th data-priority="5">CodPost</th>
				<th data-priority="5">Localidad</th>
                <th data-priority="5">Provincia</th>
				<th data-priority="5">Pais</th>
                <th data-priority="5">IdUbicacion</th>
				<th data-priority="5">Username</th>
				<th data-priority="5">IdEmpresa</th>








            </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	<!-- <c:forEach var="choferes" items="${listachoferes}" varStatus="orderCli">
        		<tr>
        			<td>${orderCli.count}</td>
        			<td class="visually-hidden">${choferes.idChofer}</td>
        			<td>${choferes.nombre} ${choferes.apellido}</td>
					<td>${choferes.nroRegistro}</td>
					<td>${choferes.categoria}</td>
					<td>${choferes.vencimiento}</td>
        			<td>${choferes.telefono}</td>
        			<td>${choferes.email}</td>
					<td>${choferes.calle}</td>
					<td>${choferes.numero}</td>
					<td>${choferes.piso}</td>
					<td>${choferes.dto}</td>
					<td>${choferes.codPost}</td>
					<td>${choferes.localidad}</td>
					<td>${choferes.provincia}</td>
					<td>${choferes.pais}</td>
					<td>${choferes.idUbicacion}</td>
					<td>${choferes.username}</td>
					<td>${choferes.idEmpresa}</td>
					<td><i class='bx bx-trash'></i> 
                        <i class='bx bx-edit' ></i>
                    </td>
        			
        		</tr>
        	
        	</c:forEach> -->
        </tbody>
    </table>
    
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->
    <!-- <jsp:include page="/WEB-INF/modales/modalChoferes.jsp"></jsp:include> -->

</div>
<!-- Modal -->
<div class="modal" id="modalChofer" tabindex="-1" aria-labelledby="modalFichaChoferesTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaChoferesTitle">Ficha de Choferes</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaChoferes" action="${pageContext.request.contextPath}/ServletClientes" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <div class="row">
                  <div class="col-md-6">
                      <label for="txtNombre" class="form-label">Nombre</label> 
                      <input id="txtNombre" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
                  <div class="col-md-6">
                      <label for="txtApellido" class="form-label">Apellido</label> 
                      <input id="txtApellido" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                        El apellido es requerido
                    </div>
                  </div>
              </div>
                <div class="row">
                  <div class="col-md-6">
                      <label for="txtNroRegistro" class="form-label">NroRegistro</label> 
                      <input id="txtNroRegistro" type="text" class="form-control"  required />
                  </div>
                  <div class="col-md-2">
                      <label for="txtCategoria" class="form-label">Categoria</label> 
                      <input id="txtCategoria" type="text" class="form-control" required/>
                  </div>
  
                  <div class="col-md-2">
                      <label for="txtVencimiento" class="form-label">Vencimiento</label> 
                      <input id="txtVencimiento" type="text" class="form-control" />
                  </div>
  
                  <div class="col-md-2">
                      <label for="txtTelefono" class="form-label">Telefono</label> 
                      <input id="txtTelefono" type="text" class="form-control" />
                  </div>
              </div>
              <div class="row">
                  <div class="col-md-4">
                      <label for="txtmail" class="form-label">Email</label> 
                      <input id="txtmail" type="text" class="form-control" required />
                  </div>
                  
                  <div class="col-md-2">
                      <label for="txtCalle" class="form-label">Calle</label> 
                      <input id="txtCalle" type="text" class="form-control" required />
                  </div>
  
                  <div class="col-md-3">
                      <label for="txtNumero" class="form-label">Numero</label> 
                      <input id="txtNumero" type="text"  class="form-control"required />
                  </div>
                  <div class="col-md-3">
                      <label for="txtPiso" class="form-label">Piso</label> 
                      <input id="txtPiso" type="text" class="form-control" required />
                  </div>
 
                  <div class="col-md-3">
                    <label for="txtDto" class="form-label">Dto</label> 
                    <input id="txtDto" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtcodPost" class="form-label">CodPost</label> 
                    <input id="txtcodPost" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtLocalidad" class="form-label">Localidad</label> 
                    <input id="txtLocalidad" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtProvincia" class="form-label">Provincia</label> 
                    <input id="txtProvincia" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtPais" class="form-label">Pais</label> 
                    <input id="txtPais" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtIdUbic" class="form-label">IdUbicacion</label> 
                    <input id="txtIdUbic" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtUsername" class="form-label">Username</label> 
                    <input id="txtUsername" type="text" class="form-control" required />
                </div>
                <div class="col-md-3">
                    <label for="txtIdEmpresa" class="form-label">idempresa</label> 
                    <input id="txtIdEmpresa" type="text" class="form-control" required />
                </div>
              </div>
              
              </div>
                  
                      
                              
            </form>
          ...
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          <button type="button" class="btn btn-primary">Guardar</button>
        </div>
      </div>
    </div>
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
		    var table = $('#example').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        }
		    } )
		});
		</script>
</body>
</html>