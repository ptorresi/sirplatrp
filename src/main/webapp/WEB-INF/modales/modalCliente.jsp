
<!-- Modal -->
<div class="modal" id="modalCliente" tabindex="-1" aria-labelledby="modalFichaClienteTitle" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered modal-lg">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="modalFichaClienteTitle">Ficha de Cliente</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
      	<form id="frmFichaCliente" action="${pageContext.request.contextPath}/sirplaTransporteServletClientes" method="post">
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
					<input id="txtApellido" type="text" class="form-control" />
				</div>
			</div>
      		<div class="row">
				<div class="col-md-6">
					<label for="txtCalle" class="form-label">Calle</label> 
					<input id="txtCalle" type="text" class="form-control"  required />
				</div>
				<div class="col-md-2">
					<label for="txtNum" class="form-label">Num</label> 
					<input id="txtNum" type="text" class="form-control" required/>
				</div>

				<div class="col-md-2">
					<label for="txtPiso" class="form-label">Piso</label> 
					<input id="txtPiso" type="text" class="form-control" />
				</div>

				<div class="col-md-2">
					<label for="txtDepto" class="form-label">Dto</label> 
					<input id="txtDepto" type="text" class="form-control" />
				</div>
			</div>
			<div class="row">
				<div class="col-md-4">
					<label for="txtLocalidada" class="form-label">Ciudad</label> 
					<input id="txtLocalidad" type="text" class="form-control" required />
				</div>
				
				<div class="col-md-2">
					<label for="txtCodigoPostal" class="form-label">Codigo Postal</label> 
					<input id="txtCodigoPostal" type="text" class="form-control" required />
				</div>

				<div class="col-md-3">
					<label for="txtProvincia" class="form-label">Provincia</label> 
					<input id="txtProvincia" type="text"  class="form-control"required />
				</div>
				<div class="col-md-3">
					<label for="txtPais" class="form-label">Pais</label> 
					<input id="txtPais" type="text" class="form-control" required />
				</div>

			</div>
			<div class="row">
				<div class="col-md-6">
	
					<label for="txtTelefono" class="form-label">Telefono</label>
					 <input id="txtTelefono" type="number" class ="form-control"required />
				</div>
	
				<div class="col-md-6">
	
					<label for="txtMail" class= "form-label">Mail</label>
					<input id="txtMail"  type="email" class="form-control" required />
	
				</div>
			</div>
			<div class="row">
				<div class="col-md-6">
					<label> Tipo documento 
					<select id="tdp" class="form-select" aria-label="Default select example" class="form-control" required>
							<option value="DNI">DNI</option>
							<option value="CUIT">CUIT</option>
							<option value="PSP">PASAPORTE</option>
							<option value="OTR">CI - LE - LC -etc </option>
					</select>
					</label>
					</div>
					
					<div class="col-md-6">
						<label for="nroDocumento" class= "form-label" >Documento</label> 
						<input id="nroDocumento" type="number" class="form-control" required />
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