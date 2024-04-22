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
				<form id="frmFichaListaPrecio"
					action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO"
					method="post">
					<input type="hidden" name="tipoABMFichaCabecera"
						id="tipoABMFichaCabecera"> <input type="hidden"
						name="idListaPrecio" id="idListaPrecio">
						<input type="hidden" name="valorOperativa" id="valorOperativa">
					<div class="row">
						<div class="col-md-12">
							<label for="txtFormula" class="form-label">Formula</label>
							<input id="txtFormula" name="txtFormula" type="text" class="form-control" 
								style="height: 100px; resize: none;" required>
							<div class="invalid-feedback">La formula es requerida</div>
						</div>
						
						
						
						
					</div>


					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Cerrar</button>

						<input type="submit" class="btn btn-primary" value="Guardar"
							id="submitListaPrecioAlta" name="submitListaPrecioAlta" onclick="altaListaCabecera()">




					</div>

				</form>

			</div>

		</div>
	</div>
</div>