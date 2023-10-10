<!-- Bean de Usuario -->
<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>	
<!-- Modal -->
<div class="modal" id="modalChofer" tabindex="-1"
	aria-labelledby="modalFichaChoferesTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalFichaChoferesTitle">Ficha de
					Choferes</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="frmFichaChoferes"
					action="${pageContext.request.contextPath}/sirplaTransporteServletChofer?accion=ALTACHOFER" 
					method="post">
					<input type="hidden" name="tipoABM" id="tipoABM">
					<input type="hidden" name="idChofer" id="idChofer">
					<div class="row">
						<div class="col-md-6">
							<label for="txtNombre" class="form-label">Nombre</label> <input
								id="txtNombre" name="txtNombre" type="text" class="form-control" required />
							<div class="invalid-feedback">El nombre es requerido</div>
						</div>
						<div class="col-md-6">
							<label for="txtApellido" class="form-label">Apellido</label> <input
								id="txtApellido" name="txtApellido" type="text" class="form-control" required />
							<div class="invalid-feedback">El apellido es requerido</div>
						</div>
					</div>
					<div class="row">
						<div class="col-md-6">
							<label for="txtNroRegistro" class="form-label">NroRegistro</label>
							<input id="txtNroRegistro" name="txtNroRegistro" type="text" class="form-control"
								required />
						</div>
						<div class="col-md-2">
							<label for="txtCategoria" class="form-label">Categoria</label> <input
								id="txtCategoria" name="txtCategoria" type="text" class="form-control" required />
						</div>

						<div class="col-md-2">
							<label for="txtVencimiento" class="form-label">Vencimiento</label>
							<input id="txtVencimiento" name="txtVencimiento" type="date" class="form-control" />
						</div>

						<div class="col-md-2">
							<label for="txtTelefono" class="form-label">Telefono</label> <input
								id="txtTelefono" name="txtTelefono" type="text" class="form-control" />
						</div>
					</div>
					<div class="row">
						<div class="col-md-4">
							<label for="txtMail" class="form-label">Email</label> <input
								id="txtMail" name="txtMail" type="email" class="form-control" required />
						</div>

						<div class="col-md-2">
							<label for="txtCalle" class="form-label">Calle</label> <input
								id="txtCalle" name="txtCalle" type="text" class="form-control" required />
						</div>

						<div class="col-md-3">
							<label for="txtNumero" class="form-label">Numero</label> <input
								id="txtNumero" name="txtNumero" type="text" class="form-control" required />
						</div>
						<div class="col-md-3">
							<label for="txtPiso" class="form-label">Piso</label> <input
								id="txtPiso" name="txtPiso" type="text" class="form-control" required />
						</div>

						<div class="row">
							<div class="col-md-3">
								<label for="txtDto" class="form-label">Dto</label> <input
									id="txtDto" name="txtDto" type="text" class="form-control" required />
							</div>
							<div class="col-md-3">
								<label for="txtCodPost" class="form-label">CodPost</label> <input
									id="txtCodPost" name="txtCodPost" type="text" class="form-control" required />
							</div>
							<div class="col-md-3">
								<label for="txtLocalidad" class="form-label">Localidad</label> <input
									id="txtLocalidad" name="txtLocalidad" type="text" class="form-control" required />
							</div>
							<div class="col-md-3">
								<label for="txtProvincia" class="form-label">Provincia</label> <input
									id="txtProvincia" name="txtProvincia" type="text" class="form-control" required />
							</div>
							<div class="col-md-3">
								<label for="txtPais" class="form-label">Pais</label> <input
									id="txtPais" name="txtPais" type="text" class="form-control" required />
							</div>

						</div>

					</div>

					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Cerrar</button>
						<button type="submit" id="submitChoferAlta" class="btn btn-primary">Guardar</button>
					      <input type="submit" value="Modificar" class="btn btn-primary" id="modalChoferModificar">
					
					</div>


				</form>

			</div>

		</div>
	</div>
</div>