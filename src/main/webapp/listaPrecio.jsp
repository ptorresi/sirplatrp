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
	<link rel="stylesheet" href=".css/listaprecio.css">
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
    <style>
    /* Definir la clase 'nover' con display: none; */
    .nover {
        display: none;
    }
    
    .oculto{
    display:none;
        }
    /* Definir la clase 'ver' con display: block; */
    
</style>
<title>Lista de Precios</title>
</head>
<body>

<!-- Para que ande en vscode comentar -->
<!-- Incluyo el menu principal -->
	<jsp:include page="/WEB-INF/comunes/menu.jsp"></jsp:include>

<div class="container">
	<div class="header">
		<span>Listas de Precio</span>
		<button type="button" id="btnListaPrecioNueva" class="btn btn-primary btn-sm"
		data-bs-toggle="modal" data-bs-target="#modalListaPrecio"
		onclick="mostrarAltaListaPrecioCabecera()"">Lista Precio Nueva</button>
		
		
		 
	<%
			if(request.getAttribute("tieneerror") == "si") {
     	%>
     		<div class="alert alert-danger" role="alert">
			  <%= request.getAttribute("mensajeerror") %>
			</div>
 			
     	<%} %>
	
	</div>
	</br>
	<div class="row">
		<div class="col-md-6 col-sm-12 border border-primary"style="overflow-y: scroll;height: 400px;">
		
		<jsp:include page="/WEB-INF/listas/ListaPrecioCabecera.jsp"></jsp:include>
		

<!-- 			<p>Lista de Precio Cabecera</p> -->
			
<!-- 			<table id="listaPrecio" class="display" style="width:100%"> -->
<!-- 				<thead> -->
<!-- 					<tr> -->
<!-- 						<th data-priority="1">#</th> -->
<!-- 						<th class="visually-hidden">id</th> -->
<!-- 						<th data-priority="1">Nombre Lista</th> -->
<!-- 						<th data-priority="2">Fecha Creacion</th> -->
<!-- 						<th data-priority="1">Activada</th> -->
<!-- 						<th class="visually-hidden">Usuario</th> -->
<!-- 						<th class="visually-hidden">Empresa</th> -->
<!-- 						<th class="visually-hidden">Ubicacion</th> -->
<!-- 						<th data-priority="1">Opciones</th> -->
<!-- 					</tr> -->
<!-- 				</thead> -->
<!-- 				<tbody id="tbodyCabecera"> -->
<%-- 					<c:forEach var="listaPrecio" items="${listaPrecios}" varStatus="orderLista"> --%>
<!-- 						<tr> -->
<%-- 							<td>${orderLista.count}</td> --%>
<%-- 							<td id="idListaPrecio_${orderLista.count}"class="visually-hidden">${listaPrecio.idListaPrecio}</td> --%>
<%-- 							<td id="nombrelista_${orderLista.count}"data-priority="1">${listaPrecio.nombreLista}</td> --%>
<%-- 							<td id="fechaCreacion_${orderLista.count}"data-priority="2">${listaPrecio.fechaCreacion}</td> --%>
							
<%-- 							<td id="estado_${orderLista.count}"data-priority="1"> --%>
<%-- 								<c:choose> --%>
								
<%-- 									<c:when test="${listaPrecio.estado == false}"> --%>
<!-- 										No -->
<%-- 									</c:when> --%>
<%-- 									<c:when test="${listaPrecio.estado == true}"> --%>
<!-- 										<b>Si</b> -->
<%-- 									</c:when> --%>
<%-- 								</c:choose>							 --%>
							
<!-- 							</td> -->
							
<%-- 							<td id="usuario_${orderLista.count}"class="visually-hidden">${listaPrecio.usuario.userName}</td> --%>
<%-- 							<td id="empresa_${orderLista.count}"class="visually-hidden">${listaPrecio.empresa.nombre}</td> --%>
<%-- 							<td id="ubicacion_${orderLista.count}"class="visually-hidden">${listaPrecio.ubicacion.codUbicacion}</td> --%>
<!-- 							<td> -->
<!-- 								<div class="btn-group" role="group" aria-label="Basic example"> -->
<!-- 									<button type="button" class="btn btn-light" data-bs-toggle="modal" -->
<!-- 										data-bs-placement="top" data-bs-target="#modalListaPrecio"  title="Editar Lista de Precio" -->
<%-- 										id="btnEditarListaPrecio_${orderLista.count}" name="btnEditarListaPrecio"	 --%>
<!-- 										onclick="mostrarListaPrecioCabecera(this)"><i class="fa-solid fa-pen-to-square"></i></button>	 -->
<!-- 									<a type="button" class="btn btn-light" -->
<!-- 	        				    		data-bs-placement="top"  title="Borrar Lista de Precio" -->
<%-- 	        							id="btnBorrarListaPrecio_${orderLista.count}" name="btnBorrarListaPrecio" --%>
<%-- 	        							href="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=BORRARLISTA&usuario=<%= usuario.getIdUsuario()%>&id=${listaPrecio.idListaPrecio}"> --%>
<!--         								<i class="fa-solid fa-trash-can"></i></a> -->
<!--         							<button type="button" class="btn btn-light" data-bs-placement="top" title="Mostrar Detalle" -->
<%-- 		        						id="btnMostrarDetalle_${orderLista.count}" name="btnMostrarDetalle" --%>
<%-- 		        						onclick="mostrarDetalleLista(this,<%=usuario.getIdUsuario()%>)"><i class="fa-solid fa-list-ol"></i>	</button>	 --%>
<!-- 	        						<button type="button" class="btn btn-light" data-bs-placement="top" title="Clonar Lista" data-bs-toggle="modal" -->
<!-- 										data-bs-placement="top" data-bs-target="#modalSelectListaPrecio" -->
<%-- 	        							id="btnClonarLista_${orderLista.count}"  name="btnClonarLista"><i class="fa-sharp fa-solid fa-clone"></i></button> --%>
<!-- 	        						<button type="button" class="btn btn-light" data-bs-placement="top" title="Actualizar Precio" data-bs-toggle="modal" -->
<!-- 										data-bs-placement="top" data-bs-target="#modalActualizar" onclick="pasarIdBoton(this)" -->
<%--         								id="btnActualizarPrecio_${orderLista.count}"  name="btnActualizarPrecio"><i class="fa-solid fa-dollar-sign"></i></button> --%>
<!--         						</div>				 -->
<!-- 						</tr> -->
<%-- 					</c:forEach> --%>
				
				
				
<!-- 				</tbody> -->
<!-- 			</table> -->



			
		</div>
		<div class="col-md-6 col-sm-12 border border-primary" style="overflow-y: scroll;height: 400px;">
			<p id="tituloDetalle">Lista de Precio Detalle</p>
			<input type="hidden" name="idListaPrecioListaPrincipal" id="idListaPrecioListaPrincipal">
			
			<button id="btnListaPrecioDetNueva" data-bs-toggle="modal" data-bs-target="#modalListaPrecioDetalle"
				onclick="asignarDetallesDefault()" >Nuevo Precio</button> 
			
			<table id="DetallePrecios" class="table col-xs-7 table-bordered table-striped table-condensed table-fixed" style="width:100%">
				<thead>
					<tr>
						<th data-priority="1">#</th>
						<th class="visually-hidden">idListaPrecioDet</th>
						<th class="visually-hidden">idListaPrecio</th>
						<th data-priority="1">Min</th>
						<th data-priority="2">Max</th>
						<th data-priority="1">Tipo</th>
						<th class="visually-hidden">precio</th>
						<th data-priority="1">esfragil</th>
						<th class="visually-hidden">impuesto1</th>
						<th class="visually-hidden">impuesto2</th>
						<th>Precio</th>
						<th data-priority="1">opciones</th>
					</tr>
				</thead>
				<tbody id="tbodyDetalle"> 
					<tr>
					</tr>
											
<%-- 					<c:forEach var="listaPrecioDet" items="${pablo}" varStatus="orderListaDet">	  --%>
<!-- 						<tr> -->
<%-- 							<td>${orderLista.count}</td> --%>
<%-- 							<td id="idListaPrecioDet_${orderListaDet.count}"class="visually-hidden">${listaPrecioDet.idListaPrecioDet}</td> --%>
<%-- 							<td id="idListaPrecio_${orderListaDet.count}"class="visually-hidden">${listaPrecioDet.idListaPrecio}</td> --%>
<%-- 							<td id="Min_${orderListaDet.count}"data-priority="1">${listaPrecioDet.limitemin}</td> --%>
<%-- 							<td id="Max_${orderListaDet.count}"data-priority="2">${listaPrecioDet.limitemax}</td> --%>
<%-- 							<td id="Tipo_${orderListaDet.count}"data-priority="1">${listaPrecioDet.tipomagnitud}</td> --%>
<%-- 							<td id="precio_${orderListaDet.count}"class="visually-hidden">${listaPrecioDet.precio}</td> --%>
<%-- 							<td id="esfragil_${orderListaDet.count}"data-priority="1">${listaPrecioDet.esfragil}</td> --%>
<%-- 							<td id="impuesto1_${orderListaDet.count}"class="visually-hidden">${listaPrecioDet.impuesto1}</td> --%>
<%-- 							<td id="impuesto2_${orderListaDet.count}"class="visually-hidden">${listaPrecioDet.impuesto2}</td> --%>
<%-- 							<td id="precioTotal_${orderListaDet.count}"class="visually-hidden">${listaPrecioDet.precioTotal}</td> --%>
<!-- 							<td> -->
<!-- 								<button type="button" class="btn btn-ligt" data-bs-toggle="modal" -->
<!-- 									data-bs-placement="top" data-bs-target="#modalListaPrecioDetalle"  tittle="Editar Lista de Precio Detalle" -->
<%-- 									id="btnEditarListaPrecioDetalle_${orderLista.count}" name="btnEditarListaPrecioDetalle"	 --%>
<%-- 									onclick="mostrarListaPrecioDetalle(this.<%= usuario.getIdUsuario()%>)"><i class="fa-solid fa-pen-to-square"></i></button>	 --%>
<!-- 								<a type="button" class="btn btn-light" data-bs-toggle="modal"  -->
<!--         				    		data-bs-placement="top" data-bs-target="#modalBorrar"  title="Borrar Lista de Precio Detalle" -->
<%--         							id="btnBorrarListaPrecioDetalle_${orderLista.count}" name="btnBorrarListaPrecioDetalle" --%>
<%--         							onclick="mostrarFuncionAEliminar(this,<%= usuario.getIdUsuario()%>)"> --%>
<!--         							<i class="fa-solid fa-trash-can"></i> -->
<!--         						</a> -->
<!--         					</td> -->
<!--         				</tr> -->
        						
<%-- 					</c:forEach> --%>
				
				
				</tbody>
			</table>
			
			
			
			<p id="prueba">
			</p>
		</div>
	</div>

	

    
    <!-- Para que ande en vscode comentar -->
    <!-- Estructura del Modal de Clientes -->
    <jsp:include page="/WEB-INF/modales/modalListaPrecio.jsp"></jsp:include> 
     <jsp:include page="/WEB-INF/modales/modalListaPrecioFormula.jsp"></jsp:include>  
    <jsp:include page="/WEB-INF/modales/modalSelectListaPrecio.jsp"></jsp:include>
    <jsp:include page="/WEB-INF/modales/actualizarPrecio.jsp"></jsp:include> 
    
</div>


<div class="modal" id="modalListaPrecioDetalle" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Lista Precio Detalle</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecioDet" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idListaPrecioModalDet" id="idListaPrecioModalDet">
                <input type="hidden" name="idListaPrecioDet" id="idListaPrecioDet">
                <input class="d-none" type="number" name="precioFinalOculto" id="precioFinalOculto">
                <input type="hidden" name="indice" id="indice">
                <div class="row">
                  <div class="col-md-4">
                  <label class="nover form-label"> Descripcion</label>
                      <input type="text" id="formula" name="formula" class="nover form-control" />
                 
                      <label for="txtLimiteMinimo" id="limin"class="form-label">LimiteMinimo</label> 
                      <input id="txtLimiteMinimo" name="txtLimiteMinimo" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtLimiteMax" id="limax" class="form-label">LimiteMax</label> 
                      <input id="txtLimiteMax" type="number" name="txtLimiteMax" class="form-control" required />
                      <div class="invalid-feedback">
                        El modelo es requerido
                    </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtMagnitud" class="form-label"> Magnitud</label> 
                      <select id="magnitud" name="magnitud"class="form-select" aria-label="Tipo Maginitud">
						  <option selected>Seleccione la Magnitud</option>
						  <option value="1">Volumen</option>
						  <option value="2">Peso</option>
						  <option value="3">Valor</option>
						  <option value="4">Descripcion</option> 
						</select>
                  </div>
                  
                  
              </div>
              <div class="row">
              <div class="col-md-4">
                      <label for="txtPrecio" class="form-label">Precio</label> 
                      <input id="txtPrecio" name="txtPrecio" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control" required />
                      <div class="invalid-feedback">
                          El precio es requerido
                      </div>
               </div>
                <div class="col-md-4">
                      <div class="form-check">
		  					<input class="form-check-input" type="checkbox" value="" id="chkEsFragil" name="chkEsFragil">
		  					<label class="form-check-label" for="chkEsFragil">
							    Es Fragil?
							</label>
						</div>
               </div>
               
               <c:if test="${sessionScope.ocultarIvaLP == 'SI'}">
               
               
               <div class="col-md-4">
                      <label for="txtImpuesto1" class="form-label d-none">IVA %</label> 
                      <input id="txtImpuesto1" name="txtImpuesto1" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control d-none"  />
                      
               </div>
               
								</c:if>
								
								<c:if test="${sessionScope.ocultarIvaLP == 'NO'}">
               
               
               <div class="col-md-4">
                      <label for="txtImpuesto1" class="form-label">IVA %</label> 
                      <input id="txtImpuesto1" name="txtImpuesto1" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control"  />
                      
               </div>
               
								</c:if>
               
               
                
               
               
                     </div>
                     
                     
                     
                     
                <div class="row">
                								<c:if test="${sessionScope.ocultarSeguroLP == 'SI'}">
                
               <div class="col-md-4">
                      <label for="txtImpuesto2" class="form-label d-none">Seguro %</label> 
                      <input id="txtImpuesto2" name="txtImpuesto2" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control d-none" />
                      
               </div>
               
               								</c:if>
               								
               								
               								<c:if test="${sessionScope.ocultarSeguroLP == 'NO'}">
                
               <div class="col-md-4">
                      <label for="txtImpuesto2" class="form-label">Seguro %</label> 
                      <input id="txtImpuesto2" name="txtImpuesto2" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control" />
                      
               </div>
               
               								</c:if>
               
             
                <div class="col-md-4">             
                      <label for="txtPrecioFinal" class="form-label">PrecioTotal</label>
                  
                      <input id="txtPrecioFinal" name="txtPrecioFinal" value="0" type="number" step=".01" class="form-control" disabled  />
                   	  
               </div>
               </div>


                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <button type="button" class="btn btn-primary" id="submitListaPrecioDetalle" data-bs-dismiss="modal" > Guardar </button>
          
    	   <button type="button" class="btn btn-primary" id="modificarListaPrecioDetalle" data-bs-dismiss="modal" onclick="enviarModificacionDetalle(this)"> Modificar </button>
        
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>
<script src="https://cdn.jsdelivr.net/npm/date-fns@3.6.0/cdn.min.js"></script>

	<!-- SweetAlert 2 -->
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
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
		    var table = $('#listaDePrecios').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        },
		        ajax: {
		        	url:'/sirpla-transporte/sirplaTransporteServletListaPrecio?accion=LISTASPRECIOS&usuario=' + <jsp:getProperty name="usuario" property="idUsuario"></jsp:getProperty> ,
		       		dataSrc:''            
		        },
		        columns:[
		        	{
		        		data: null,
		        		"render": function(){ return contFila++ }
		        	},
		        	{ data: 'idListaPrecio', visible: false },
		        	{ data: 'nombreLista'},
		        	{ data: 'fechaCreacion'},
		        	{ data: null,
						"render": function(data){
							if(data.estado== true){
								return "<i class='fa-solid fa-check'></i>"
							}else{
								return "<i class='fa-solid fa-xmark'></i>"
							}	
						}
		        	},
		        	{ data: null,
						"render": function(data){
							if(data.esformula == true){
								return "<i class='fa-solid fa-check'></i>"
							}else{
								return "<i class='fa-solid fa-xmark'></i>"
							}
						}
					},
		        	{ data: null,
						"render": function(data){
							if(data.sirveCalculo == true){
								return "<i class='fa-solid fa-check'></i>"
							}else{
								return "<i class='fa-solid fa-xmark'></i>"
							}
						}
					},
		        	{ data: 'usuario.idUsuario', visible: false},
		        	{ data: 'usuario.empresa.idEmpresa', visible: false},
		        	{ data: 'usuario.ubicacion.idUbicacion', visible: false},
		        	{ data: null,
		        		"defaultContent":"<button type='button' class='btn btn-light' "
											+ "data-bs-placement='top' title='Editar' data-bs-target='#modalListaPrecio'" 
											+ "name='btnEditarListaPrecio' data-bs-toggle='modal' " 
											+ " ><i class='fa-solid fa-pen-to-square'></i></button>"
											+ "<button type='button' class='btn btn-light' "
											+ "data-bs-placement='top' title='Borrar' "
											+ "name='btnBorrarListaPrecio' id='btnBorrarListaPrecio'"
											+ "><i class='fa-solid fa-trash-can'></i></button> "
											+ "<button type='button' class='btn btn-light' "
											+ "data-bs-placement='top' title='Detalle' "
											+ "name='btnMostrarDetalle' id='btnMostrarDetalle'"
											+ "><i class='fa-solid fa-list-ol'></i></button> "
											+ "<button type='button' class='btn btn-light' "
											+ "data-bs-placement='top' title='Clonar' "
											+ "data-bs-toggle='modal' data-bs-target='#modalSelectListaPrecio' "
											+ "name='btnClonarLista' id='btnClonarLista'" 
											+ "><i class='fa-sharp fa-solid fa-clone'></i></button> "
											+ "<button type='button' class='btn btn-light' "
											+ "data-bs-placement='top' title='Actualizar Precios' "
											+ "data-bs-toggle='modal'  data-bs-target='#modalActualizar' " 
											+ "name='btnActualizarPrecio' id='btnActualizarPrecio'" 
											+ "><i class='fa-solid fa-dollar-sign'></i></button> "
		        	}
		        ]
		    });
 		  
		    $('#listaDePrecios tbody').on('click', 'button' , function(e){
		    	var data = table.row($(this).parents('tr')).data();
		    	switch(e.currentTarget.name){
		    	case 'btnEditarListaPrecio':
		    		mostrarListaPrecioCabecera(data)
		    		break;
		    	case 'btnBorrarListaPrecio':
		    		borrarListaPrecioCabecera(data)
		    		break;
		    	case 'btnMostrarDetalle':
		    		mostrarDetalleLista(data, usuarioLogin)
		    		break;
		    	case 'btnClonarLista':
		    		clonarListaDePrecio(data)
		    		break;
		    	case 'btnActualizarPrecio':
		    		pasarIdBoton(data)
		    		break;
		    	}
		    });		    
		   
		});
		</script>
		<script type="application/javascript"
	      src="./js/funcioneslistaprecio.js"></script>
		
</body>
</html>