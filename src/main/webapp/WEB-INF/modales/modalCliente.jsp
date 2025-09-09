<!-- Modal -->

<div class="modal" id="modalCliente" tabindex="-1"
	aria-labelledby="modalFichaClienteTitle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalFichaClienteTitle">Ficha de
					Cliente</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="frmFichaCliente">
					
					<input type="hidden" name="tipoABM" id="tipoABM">
					<input type="hidden" name="idCliente" id="idCliente">
					<div class="row">
						<div class="col-md-6">

							<label for="txtNombre" class="form-label">Nombre</label> <input
							maxlength="60"	id="txtNombre" name="txtNombre" type="text" class="form-control"
								required />
							<p id="helperNombre"></p>



						</div>
						<div class="col-md-6">
							<label for="txtApellido" class="form-label">Apellido</label> <input
							maxlength="45"	id="txtApellido" name="txtApellido" type="text"
								class="form-control" />
						</div>
					</div>
					<div class="row">
						<div class="col-md-6">
							<label for="txtCalle" class="form-label">Calle</label> <input
							maxlength="45"	id="txtCalle" name="txtCalle" type="text" class="form-control"
								required />
                            <p id="helperCalle"></p>
						</div>
						<div class="col-md-2">
							<label for="txtNum" class="form-label">Num</label> <input
							maxlength="20"	id="txtNum" name="txtNum" type="text" class="form-control"
								required />
                            <p id="helperNum"></p>
						</div>

						<div class="col-md-2">
							<label for="txtPiso" class="form-label" >Piso</label> <input
								id="txtPiso" name="txtPiso" maxlength="3" type="text" class="form-control" />
						</div>

						<div class="col-md-2">
							<label for="txtDepto" class="form-label">Dto</label> <input
								id="txtDepto" name="txtDepto" maxlength="3" type="text" class="form-control" />
						</div>
					</div>
					<div class="row">
						<div class="col-md-2">
							<label for="txtLocalidad" class="form-label">Ciudad</label> <input
								id="txtLocalidad" name="txtLocalidad" type="text"
							maxlength="45"	class="form-control" required />
                            <p id="helperLocalidad"></p>
						</div>
						
						<div class="col-md-2">
							<label for="txtBarrio" class="form-label">Barrio
								</label> <input id="txtBarrio" name="txtBarrio"
								type="text" class="form-control"  />
						</div>
						

						<div class="col-md-2">
							<label for="txtCodigoPostal" class="form-label">Codigo
								Postal</label> <input id="txtCodigoPostal" name="txtCodigoPostal"
							maxlength="10"	type="text" class="form-control" required />
                            <p id="helperCodigoPostal"></p>
						</div>

						<div class="col-md-3">
							<label for="txtProvincia" class="form-label">Provincia</label> <input
							maxlength="45"	id="txtProvincia" name="txtProvincia" type="text"
								class="form-control" required />
                            <p id="helperProvincia"></p>
						</div>
						<div class="col-md-3">
							<label for="txtPais" class="form-label">Pais</label> <input
						        maxlength="45"	id="txtPais" name="txtPais" type="text" class="form-control"
							    required />
                            <p id="helperPais"></p>
						</div>

					</div>
					<div class="row">
						<div class="col-md-3">

							<label for="txtTelefono" class="form-label">Telefono</label> <input
								id="txtTelefono" name="txtTelefono" type="number"
							maxlength="45"	class="form-control" autocomplete="off"  />
						</div>
						
						<div class="col-md-3">

							<label for="txtTUbicacionCliente" class="form-label">Ubicacion Cliente</label> <select id="txtTUbicacionCliente" name="txtTUbicacionCliente"
								 aria-label="Default select example" class="form-control" >
									
							</select>
						</div>
						
						<div class="col-md-6">

							<label for="txtMail" class="form-label">Mail</label> <input
							maxlength="60"	id="txtMail" name="txtMail" type="email" class="form-control"
							 />

						</div>
					</div>
					<div class="row">
						<div class="col-md-3">
							<label> Tipo documento <select id="tdp" name="tdp"
								class="form-select" aria-label="Default select example"
								class="form-control" required>
									<option value="DNI">DNI</option>
									<option value="CUIT">CUIT</option>
									<option value="PSP">PASAPORTE</option>
									<option value="OTR">CI - LE - LC -etc</option>
							</select>
							</label>
                            <p id="helperTipoDocumento"></p>
						</div>
						<div class="col-md-3">
							<label> Condicion AFIP <select id="condicionAfip"
								name="condicionAfip" class="form-select"
								aria-label="Default select example" class="form-control"
								required>
									<option value="CF">CONSUMIDOR FINAL</option>
									<option value="RI">RESPONSABLE INSCRIPTO</option>
									<option value="MO">MONOTRIBUTISTA</option>
									<option value="EX">EXENTO</option>
									<option value="NR">NO RESPONSABLE</option>
							</select>
							</label>

						</div>

						<div class="col-md-3">
							<label for="nroDocumento" class="form-label">Documento</label> <input
								id="nroDocumento" name="nroDocumento" type="number"
							maxlength="13"	class="form-control" required />
                            <p id="helperDocumento"></p>
						</div>
						<div class="col-md-3">
							<label> Tipo Cliente <select id="tipoCliente"
								name="tipoCliente" class="form-select"
								aria-label="Default select example" class="form-control"
								required>
									<option value="CHICO">CHICO</option>
									<option value="MEDIANO">MEDIANO</option>
									<option value="GRANDE">GRANDE</option>									
								</select>
							</label>

						</div>
						
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Cerrar</button>
				<input type="Submit" class="btn btn-primary" id="submitAltaNuevoCliente">
					
				<input type="Submit" class="btn btn-primary" id="modalClienteModificarCliente" 
				value="Modificar">
					
					
				
				
			</div>


		</div>
	</div>
</div>