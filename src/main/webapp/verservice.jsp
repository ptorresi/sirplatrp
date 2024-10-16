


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
<link href="https://cdn.jsdelivr.net/npm/@sweetalert2/theme-dark@4/dark.css" rel="stylesheet">

	
<link href='https://unpkg.com/boxicons@2.1.1/css/boxicons.min.css'
	rel='stylesheet'>

<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="servicioCabecera" class="entities.beans.BeanServicio" scope="request"></jsp:useBean>
<jsp:useBean id="attribDestino" class="entities.Cliente" scope="request"></jsp:useBean>



<title>Nuevo Servicio</title>
<style>
  /* Estilos base de la tabla */
  table {
    width: 100%;
  }
  
  table td, table th {
    padding: 8px;
  }

  /* Estilos específicos para pantallas pequeñas */
  @media (max-width: 600px) {
    table {
      display: block;
      overflow-x: auto;
    }
    .centradoResponsive{
    margin: auto;
    }
   
</style>

</head>

<body>		
		<div class="container">
			<input hidden="true" name="idUser" id="idUser"
				value=<jsp:getProperty name="usuariologin" property="idUsuario"></jsp:getProperty>>
				
				

			<input hidden="true" name="userName" id="userName"
				value=<jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>


			<input hidden="true" name="listaServDet" id="listaServDet" value = "${requestScope.listaServDet}"/> 
			<input hidden="true" name="listaCabeceraSer" id="listaCabeceraSer" value ="${requestScope.servicioCabecera}"/>
			
			
			<div>
				<div>

					<div>
					 <label class="form-check-label" for="chkSeFracciona">Se
						Fracciona?</label> <input class="form-check-input"
						type="checkbox" id="chkSeFracciona" name="chkSeFracciona"
						value="true" disabled
						${requestScope.servicioCabecera != null && requestScope.servicioCabecera.seFracciona ? 'checked' : ''}>
					
				</div>
				</div>
				<br>
				<div  style="justify-content: center;">
					<div class="">
						<div>
							<strong> Destino: </strong>
							<p id="nsDestino" class="destinoParrafo">

								
							</p>
						</div>
					</div>
				</div>
				<br>
			</div>
			<div class="row">
				<table id="DetalleService">
					<thead>
						<tr>
							<th data-priority="1">#</th>
							<th hidden=true>idServicio</th>
							<th data-priority="1">Nro Bulto</th>
			     			<th data-priority="1">Descripcion</th>
						</tr>
					</thead>
					<tbody id="tbodyDetalle">
						<tr>
						</tr>
						   
					</tbody>
				</table>
			</div>
	</div>	
</body>
    <script>
    // Obtenemos el JSON desde el atributo de la request
    var jsonData = '${jsonData}';
    
    // Parseamos el JSON
    var jsonObj = JSON.parse(jsonData);

    console.log(jsonObj); // Puedes ver el JSON en la consola

    // Seleccionamos el tbody donde agregaremos las filas
    var tbody = document.getElementById("tbodyDetalle");
    tbody.innerHTML = '';

    // Extraemos los valores de destino y seFracciona del primer objeto (puedes ajustarlo según sea necesario)
  
    // Recorremos el objeto JSON y creamos filas dinámicas para la tabla
    jsonObj.forEach(function(item, index) {
        // Creamos una fila
        var row = document.createElement("tr");

        // Columna # (contador)
        var cellIndex = document.createElement("td");
        cellIndex.textContent = index + 1;
        row.appendChild(cellIndex);

        // Columna Nro Bulto
        var cellBulto = document.createElement("td");
        cellBulto.textContent = item.idBulto;
        row.appendChild(cellBulto);

        // Columna Descripción
        var cellDescripcion = document.createElement("td");
        cellDescripcion.textContent = item.descripcion;
        row.appendChild(cellDescripcion);

        // Agregamos la fila al tbody
        tbody.appendChild(row);
    });
</script>
</html>