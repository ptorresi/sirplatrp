<div class="modal" id="modalListaPrecioFormula" tabindex="-1"
	aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalFichaListaPrecioTitle">Ficha
					Lista Precio</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="lpformula"
					action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE"
					method="post">
					 <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idListaPrecioo" id="idListaPrecioo">
                <input type="hidden" name="idListaPrecioDet" id="idListaPrecioDet">
                
					<div class="row">
						<div class="col-md-12">
							<label for="txtFormula" class="form-label">Formula</label>
							<textarea rows="3" id="txtFormula" name="txtFormula" class="form-control" > </textarea>
							
											

						
						</div>
						
						
						
						
					</div>


					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Cerrar</button>

						<input type="button" id="btnformula" class="btn btn-primary" value="Guardar" data-bs-dismiss="modal"
							>
							
			 <button type="button" class="btn btn-primary" id="modificarListaPrecioDetalleF" onclick="enviarModificacionDetalleF(this)"> Modificar </button>
							

					</div>

				</form>

			</div>

		</div>
	</div>
</div>