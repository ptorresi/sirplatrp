<input hidden="true" id="tipoAbm" value="${requestScope.tipoABM}" />

<div class="modal" id="modalConfigDocumentos" tabindex="-1" aria-labelledby="modalConfigDocumentosTittle" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalFichaConfigDocumentosTitle">Configuracion de Talonarios</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="frmmodalFichaConfigDocumentos"
					action="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=ALTACONFIGCOMPROBANTES" method="post">
						<input type="hidden" name="tipoABM" id="tipoABM">
                		<input type="hidden" name="idConfiguracion" id="idConfiguracionModalDet">
                		<input type="hidden" name="modConfIdEmpresa" id="modConfidEmpresa">
                		<input type="hidden" name="modConfValorConfigurable" id="modConfValorConfigurable">
		                <div class="row">
		                	<p id="ModConfTextRef"></p>
		                </div>
		                <div class="row">
		                	<div class="col-md-6">
		                		<label for="cmbModConfDocumUbicacion" class="form-label"> Ubicacion:</label>
		                		<select id="cmbModConfDocumUbicacion" name="cmbModConfDocumUbicacion" class="form-select" aria-label="Ubicacion" required>
		                			<option selected> Seleccione una Ubicacion </option>
		                		</select>
		                		<p class="helper" id="helperModConfDocumUbicacion">
		                			* La Ubicacion es un campo requerido
		                		</p>
		                	</div>
		                	<div class="col-md-6">
		                		<label for="cmbModConfDocumComprobante" class="form-label">Tipo Talonario:</label>
		                		<select id="cmbModConfDocumComprobante" name="cmbModConfDocumComprobante" class="form-select" aria-lebel="Comprobante" required>
			                		<option selected>Seleccione un Documento</option>
			                		<option value="DOC_NUEVOSERV">Toma Servicio</option>
			                		<option value="DOC_REMINTERNO">Remito Interno</option>
			                		<option value="DOC_ETIREC">Etiquetas Recepcion</option>
			                		<option value="DOC_REMOFI">Remito Oficial</option>
			                		<option value="DOC_FACT">Factura</option>

		                		</select>
		                		<p class="helper" id="helperModConfDocumComprobante">
	                				* El Tipo de Talonario es requerido
	                			</p>
		                	</div>
		                </div>
		                <div class="row">
		                	<div class="col-md-12">
		                		<label for="txtModalDescripcionDocumento" class="form-label">Descripcion Documento</label>
		                		<input id="txtModalDescripcionDocumento" name="txtModalDescripcionDocumento" maxlength="25" type="text" class="form-control" required/>
			                	<p class="helper" id="helpertxtModalDescripcionDocumento">
		                			La descripcion del talonario es un campo requerido
		                		</p>
		                	</div>
		                </div>
		                <div class="row">
		                	<div class="col-md-3">
		                		<label for="txtModalLetraDocum" class="form-label">Letra Documento</label>
		                		<input id="txtModalLetraDocum" name="txtModalLetraDocum" maxLength="2" type="text" class="form-control" required/>
		                		<p class="helper" id="helpertxtModalLetraDocum">
		                			La letra del talonario es requerida
		                		</p>
		                	</div>
		                	<div class="col-md-3">
		                		<label for="txtNumUbic" class="form-label">Numero Ubicacion</label>
		                		<input id="txtNumUbic" name="txtNumUbic" maxLength="5" type="text" class="form-control" required/>
		                		<p class="helper" id="helpertxtNumUbic">
		                			El numero de ubicacion en el talonario es requerido
		                		</p>
		                	</div>
		                	<div class="col-md-3">
		                		<label for="txtNumInicio" class="form-label">Inicio Talonario</label>
		                		<input id="txtNumInicio" name="txtNumInicio" maxLength="8" type="text" class="form-control" required/>
		                		<p class="helper" id="helpertxtNumInicio">
		                			El inicio del talonario es requerido
		                		</p>
		                	</div>
		                	<div class="col-md-3">
		                		<label for="txtNumFin" class="form-label">Final Talonario</label>
		                		<input id="txtNumFin" name="txtNumFin" maxLength="8" type="text" class="form-control" required/>
		                		<p class="helper" id="helpertxtNumFin">
		                			El final del talonario es requerido
		                		</p>
		                	</div>
		                </div>
		                <div class="row">
		                	<div class="col-md-4">
		                		<label for="txtNumActual" class="form-label">Numeracion Actual</label>
		                		<input id="txtNumActual" name="txtNumActual" maxLength="8" type="text" class="form-control" required/>
		                		<p class="helper" id="helpertxtNumActual">
		                			El numero actual del talonario es requerido
		                		</p>
		                	</div>
		                	<div class="col-md-4">
		                		<label for="txtCantCopias" class="form-label">Copias a Imprimir</label>
		                		<input id="txtCantCopias" name="txtCantCopias" maxLength="8" type="text" class="form-control" required/>
		                		<p class="helper" id="helpertxtCantCopias">
		                			La cantidad de copias a imprimir del comprobante es requerido
		                		</p>
		                	</div>
		                	
		                	<div class="col-md-4">
		                		<label for="txtFechaVtoDoc" class="form-label">Fecha Vto. Talonario</label>
								<input id="txtFechaVtoDoc" type="date" name="txtFechaVtoDoc"
								class="form-control" required />
								<p class="helper" id="helpertxtFechaVtoDoc">
		                			La fecha de vencimiento del talonario es requerida
		                		</p>	
		                	</div>
		                	
		                </div>
		                <div class="modal-footer">
		                	<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
		                	<button type="submit" class="btn btn-primary" id="submitFichaConfTalonarios">Guardar</button>
		                	<button type="submit" class="btn btn-primary" id="modificarFichaConfTalonarios">Modificar</button>
		                	
		                </div>
				</form>
			</div>
		</div>
	</div>
</div>