<div class="modal fade" id="modalServicioDetalle" tabindex="-1"
	aria-hidden="true" aria-labelledby="modalFichaListaPrecioTitle">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalFichaListaPrecioTitle">Servicio
					Detalle</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="frmFichaListaPrecioDet" method="post">

					<input type="hidden" name="tipoAbmModalDetalleServ"	id="tipoAbmModalDetalleServ" /> 
					<input type="hidden" name="posArray" id="posArray" /> 
					<input type="hidden" name="idClienteOrigen" id=idClienteOrigen />
					<input type="hidden" name="campoP" id="campoP"/>
					<input type="hidden" name="campoD" id="campoD"/>
					<input type="hidden" name="campoC" id="campoC"/>
					<input type="hidden" name="campoR" id="campoR"/>

					<div class="row">


<%--					Este es el campo Medio, anteriormente se seleccionaba el Remitente.--%>
						<div class="col-md-12">
							<label for="txtClienteOrigenSelected" class="form-label">Medio:</label>
							<input id="txtClienteOrigenSelected"
								   name="txtClienteOrigenSelected"
								   type="text"
								   class="form-control"
								   required
								   aria-required="true"
								   aria-label="Seleccione el remitente"
								   autocomplete="on">

						</div>


					</div>

					<div class="row">
						<div class="col-md-12">
							<label for="txtDescripcionEnvio" class="form-label">Descripcion
								Envio</label> <input id="txtDescripcionEnvio" name="txtDescripcionEnvio"
								type="text" class="form-control" required />
							<div class="invalid-feedback">Descripcion es requerida</div>
						</div>

					</div>
					<div class="row">
						<div class="col-md-4">
							<label for="txtCantidad" class="form-label">Cantidad</label> <input
								id="txtCantidad" name="txtCantidad" type="number"
								class="form-control" required />
						</div>
						<div class="col-md-4">
							<label for="txtCantidadBultos" class="form-label">Cantidad
								Bultos</label> <input id="txtCantidadBultos" name="txtCantidadBultos"
								type="number" class="form-control" required />
						</div>
						<div class="col-md-2 d-flex align-items-center justify-content-center">
							<label for="txtEsFragil">Es Fragil </label> <input
								id="txtEsFragil" name="txtEsFragil" type="checkbox"
								class="form-check-input" required />
						</div>
						<div class="col-md-2 d-flex align-items-center justify-content-center" >
							<label for="chkValidoVolumen">Validar Volumen</label>
							<input id="chkValidoVolumen" name="chkValidoVolumen" type="checkbox"
								   class="form-check-input" />
						</div>
					</div>
					<div class="row">
						<div class="col-md-2">
							<label for="txtPeso" class="form-label">Peso (kg)</label> <input
								id="txtPeso" name="txtPeso" type="number" class="form-control"
								required />
							<div class="invalid-feedback">Peso es requerido</div>
						</div>
						<div class="col-md-2">
							<label for="txtLargo" class="form-label">Largo (M)</label> <input
								id="txtLargo" name="txtLargo" type="number" class="form-control" />

						</div>
						<div class="col-md-2">
							<label for="txtAncho" class="form-label">Ancho (M)</label> <input
								id="txtAncho" name="txtAncho" type="number" class="form-control" />

						</div>

						<div class="col-md-2">
							<label for="txtAlto" class="form-label">Alto (M)</label> <input
								id="txtAlto" name="txtAlto" type="number" step=".01"
								class="form-control" />

						</div>

						<div class="col-md-2">
							<label for="txtVolumen" class="form-label">Volumen (m3)</label> <input
								id="txtVolumen" name="txtVolumen" class="form-control"  />

						</div>
						<div class="col-md-2">
							<label for="txtVDeclarado" class="form-label">V Declarado</label>
							<input id="txtVDeclarado" name="txtVDeclarado" class="form-control" />

						</div>
					</div>




					<div class="row">

						<div class="mt-3" style="display: flex; justify-content: center;">
							<div class="col-md-2"
								style="display: flex; align-items: center; margin-right: 100px;">
								<input id="txtDesdeFormula" name="txtDesdeFormula"
									type="checkbox" class="form-check-input"
									onclick="llamadaLPFormula()" />
									<label for="txtDesdeFormula"
									style="margin-left: 5px;">Desde Formula</label>
							</div>
							<div class="col-md-3" style="margin-right: 20px;">

								<select id="txtFormulasTraidasFetch"
									name="txtFormulasTraidasFetch" class="form-select">
								</select>
							</div>

							<button class="btn btn-warning" type="button"
								onclick="calcPrecio()" style="margin-left: 10px;">
								Mostrar Precios</button>
						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="checkPeso" class="form-label">Peso</label>
								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" id="checkPeso"
										name="checkk" onclick="seleccionarPrecio()">
								</div>
							</div>
							<div class="input-group mb-3">
								<select id="txtCobrarPeso" name="txtCobrarPeso" class="form-select">
									<option value="0" selected>0</option>
									<!-- Otras opciones -->
								</select> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="descripcionListaPeso"></p>
							</div>
						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="checkVolumen" class="form-label">Volumen</label>

								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" id="checkVolumen"
										name="checkk" onclick="seleccionarPrecio()">
								</div>
							</div>

							<div class="input-group mb-3">
								<select id="txtCobrarVol" name="txtCobrarVol" class="form-select">
									<option value="0" selected>0</option>
									<!-- Otras opciones -->
								</select> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="listaPrecioVol"></p>
							</div>




						</div>
						<div class="col-md-2">
							<div class="d-flex">
								<label for="checkValor" class="form-label">Valor</label>

								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" name="checkk"
										id="checkValor" onclick="seleccionarPrecio()">
								</div>
							</div>

							<div class="input-group mb-3">

								<select id="txtCobrarValor" name="txtCobrarValor" class="form-select">
									<option value="0" selected>0</option>
									<!-- Otras opciones -->
								</select> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="listaPrecioValor"></p>
							</div>



						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="checkManual" class="form-label">Manual</label>

								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" name="checkk"
										id="checkManual" onclick="seleccionarPrecio()">
								</div>
							</div>

							<div class="input-group mb-3">

								<input class="form-control" type="number" id="txtCobrarMan">
							</div>



						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="checkFormula" class="form-label">Formula</label>
								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" id="checkFormula"
										name="checkk">
								</div>
							</div>
							<div class="input-group mb-3">

								<input id="txtCobrarFormula" name="txtCobrarFormula" disabled
									class="form-control" style="background-color: silver;">

								<br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="descripcionListaFormula"></p>
							</div>
						</div>
						<div class="col-md-2">
							<div class="d-flex">
								<label for="txtPrecioCadete" class="form-label">Varios</label>

							</div>
							<div class="input-group mb-3">

								<input type="number" id="txtPrecioCadete" name="txtPrecioCadete"
									value="0" class="form-control"
									style="background-color: lightgrey;"> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="descripcionCadeteria"></p>
							</div>
						</div>

					</div>


					<div class="row">


						<div class="col-md-4">
							<label for="txtEmbalaje" class="form-label">Embalaje</label> <input
								id="txtEmbalaje" name="" type="number" value="0"
								class="form-control" />
						</div>

						<div class="col-md-4">
							<label for="nrorecibo" class="form-label"> Nro comprobante </label> <input
								id="nrorecibo" name="nrorecibo" type="text" class="form-control" maxlength="20"
								autocomplete="off"/>
						</div>

						<div class="col-md-4">
							<label for="tipoCadete" class="form-label">Detalle Varios</label> <select
								class="form-select" id="tipoCadete" name="tipoCadete">
								<option value="moto">Moto</option>
								<option value="camioneta">Camioneta</option>
								<option value="remis">Remis</option>
								<option value="gastos">Gastos Aduaneros</option>
								<option value="otros">Otros</option>
							</select>
						</div>




					</div>

					<!-- validar con javascript que si tocas uno el otro se desmarque, ya que no encontré la forma de hacerlo con boostrap -->
					<!-- también esto de lista de precio, cuando se agregue javascript agregarle cuál es la lista llamada -->
					<div class="row">
						<div class="col-md-2">
							<label for="txtDescuento" class="form-label">Descuento</label> <input
								id="txtDescuento" name="txtDescuento" type="number" value="0"
								class="form-control" />
						</div>

						<div class="col-md-2">
							<label for="txtMontoDescuento" class="form-label">M
								Descuento</label> <input id="txtMontoDescuento" name="txtMontoDescuento"
								type="number" class="form-control" value="0" disabled />
						</div>

						<div class="col-md-2">
							<label for="txtSeguro" class="form-label">Seguro</label> <input
								id="txtSeguro" name="txtSeguro" type="number" value="0"
								class="form-control" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoSeguro" class="form-label">M Seguro</label> <input
								id="txtMontoSeguro" name="txtMontoSeguro" type="number"
								class="form-control" disabled value="0" />
						</div>

						<div class="col-md-2">
							<label for="txtIva" class="form-label">Iva</label> <input
								id="txtIva" name="txtIva" type="number" class="form-control"
								value="0" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoIva" class="form-label">M Iva</label> <input
								id="txtMontoIva" name="txtMontoIva" type="number"
								class="form-control" disabled value="0" />
						</div>
					</div>

					<div class="row d-flex ">
						<div class="col-md-4">
						</div>
						<div class="col-md-4 d-flex align-items-center justify-content-center">

							<div class="form-check">
								<input id="chkMontoPorBulto" name="chkMontoPorBulto" type="checkbox" class="form-check-input">
								<label class="form-check-label" for="chkMontoPorBulto">Monto por Bulto</label>
							</div>



						</div>
						<div class="col-md-4 ">
							<label for="txtTotal" class="form-label">Total</label>
							<input id="txtTotal" name="txtTotal" class="form-control" value="0"/>

						</div>
					</div>

					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Cerrar</button>

						<button type="button" class="btn btn-primary"
							id="submitDetalleService">Aceptar</button>





					</div>
				</form>

			</div>

		</div>
	</div>
</div>



<!-- Modal Select Cliente -->