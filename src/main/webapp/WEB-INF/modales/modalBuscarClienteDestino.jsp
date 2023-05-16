<div class="modal" id="modalSelectCliente" tabindex="-1" aria-labelledby="modalSelectClienteTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered  modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">Seleccionar cliente</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
        	<table id="clientesDatatable" class="display" style="width:100%">
        <thead>
            <tr>
                <th data-priority="1">#</th>
                <th class="visually-hidden">idServicio</th>
                <th data-priority="1">Nombre</th>
                <th data-priority="1">Telefono</th>
                <th data-priority="1">Domicilio</th>
                <th data-priority="3">Tipo Doc</th>
                <th data-priority="2">Nro Doc</th>
				<th data-priority="5">Acciones</th>
               
         </tr>
        </thead>
        <tbody>
        <!-- Para que ande en vscode comentar -->
        	 <c:forEach var="choferes" items="${listaChoferes}" varStatus="orderCho">
        		<tr>
        		
        			<td>${orderCho.count}</td>
        			<td class="visually-hidden" id="idChofer_${orderCho.count}"><a>${choferes.idChoferes}</a></td>
        			 <td id="calle_${orderCho.count}" class="visually-hidden"><a>${choferes.calle}</a></td>
        			 <td id="numero_${orderCho.count}" class="visually-hidden"><a>${choferes.numero}</a></td>
        			 <td id="piso_${orderCho.count}" class="visually-hidden"><a>${choferes.piso}</a></td>
        			 <td id="dto_${orderCho.count}" class="visually-hidden"><a>${choferes.dto}</a></td>
        			 <td id="codPost_${orderCho.count}" class="visually-hidden"><a>${choferes.codPost}</a></td>
        			 <td id="provincia_${orderCho.count}" class="visually-hidden"><a>${choferes.provincia}</a></td>
        			 <td id="localidad_${orderCho.count}" class="visually-hidden"><a>${choferes.localidad}</a></td>
        			 <td id="pais_${orderCho.count}" class="visually-hidden"><a>${choferes.pais}</a></td>
        			<td id="nombre_${orderCho.count}"><a>${choferes.nombre}</a></td>
				     <td id="apellido_${orderCho.count}"><a>${choferes.apellido}</a></td>
					<td id="nroRegistro_${orderCho.count}"><a>${choferes.nroRegistro}</a></td>
					<td id="categoria_${orderCho.count}"><a>${choferes.categoria}</a></td>
					<td id="vencimiento_${orderCho.count}"><a>${choferes.vencimiento}</a></td>
					<td>
						<button type="button" class="btn btn-light" data-bs-toggle="modal" 
        					data-bs-placement="top" data-bs-target="#modalChofer"  title="Seleccionar"
        					id="btnEditarChofer_${orderCho.count}" name="btnEditarChofer"
        					onclick="detectarChofer(this)"><i class="fa-solid fa-pen-to-square"></i></button>
        				
        				
                    </td>
<!--         			le mando el usuario arriba. ver dsp si se usa. -->
        		</tr>
        	
        	</c:forEach>
        </tbody>
    </table>
          <script >
		$(document).ready(function() {
		    var table = $('#clientesDatatable').DataTable( {
		        responsive: true,
		        language: {
		            url: '//cdn.datatables.net/plug-ins/1.10.24/i18n/Spanish.json'
		        }
		    } )
		});
		</script>
        </div>
        
      </div>
    </div>
        </div>