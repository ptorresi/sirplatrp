<div class="modal" id="modalBorrar" tabindex="-1"
	aria-labelledby="modalBorrarTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header bg-danger">
				<h5 class="modal-title text-white" id="modalBorrarTitulo">Borrar Dato</h5>
				<button type="button" class="btn-close btn-light" data-bs-dismiss="modal"
				aria-label="Close" id="botonCierraModal"></button>
			</div>
			<div class="modal-body bg-danger">
				<form id="frmConfirmDelete">
					<input type="hidden" name="id" id="id">
					<div class="row">
						<p id="parrafo1" class="text-white"></p>
					</div>
					<div class = "row">
						<div class="col-xs-2">
							<p></p>
						</div>
						<div class="col-xs-8">
							<label for="campoConfirmacion" class="form-label text-center text-white">Para confirmar la eliminarcion del Registro ingrese la palabra <strong> "BoRRar" </strong></label>
							<input type="text" class="align-middle" id="campoConfirmacion" name="campoConfirmacion">
						</div>
					</div>
					<div class="modal-footer bg-light">
						<button type="button" class="btn btn-outline-secondary" id="cerrarModalConfirmBorrar">Cerrar</button>
						<button type="button" class="btn btn-outline-danger" id="submitBorrar">Borrar</button>
					</div>
				</form>
			</div>
		</div>
	</div>	
</div>