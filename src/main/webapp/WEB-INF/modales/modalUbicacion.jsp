<!-- Modal -->
<div class="modal" id="modalUbicacion" tabindex="-1" aria-labelledby="modalFichaUbicacionTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-lg">
	  <div class="modal-content">
		<div class="modal-header">
		  <h5 class="modal-title" id="modalFichaUbicacionTitle">Ficha de ubicaciones</h5>
		  <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
		</div>
		<div class="modal-body">
			<form id="frmFichaUbicacion" action="${pageContext.request.contextPath}/sirplaTransporteServletUbicacion?accion=ALTAUBI" method="post">
				<input type="hidden" name="tipoABM" id="tipoABM">
				<div class="row">
				  <div class="col-md-6">
					  <label for="txtCodUbicacion" class="form-label">Codigo Ubicacion</label> 
					  <input id="txtCodUbicacon" name="txtCodUbicacion" type="text" class="form-control"  required />
				  </div>
				  <div class="col-md-6">
					  <label for="txtNombreUbicacion" class="form-label">Nombre Ubicacion</label> 
					  <input id="txtNombreUbicacion" name="txtNombreUbicacion" type="text" class="form-control" required />
				  </div>
				  
			  </div>
			  	  
			</form>
		  
		</div>
		<div class="modal-footer">
		  <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
		  <button type="button" class="btn btn-primary">Guardar</button>
		</div>
	  </div>
	</div>
  </div>

</div>
