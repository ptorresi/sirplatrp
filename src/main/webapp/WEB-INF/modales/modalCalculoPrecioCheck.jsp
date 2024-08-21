<div class="modal fade" id="modalCalculoPrecioCheck" tabindex="-1"
	aria-hidden="true" aria-labelledby="modalFichaListaPrecioTitle">
	<div class="modal-dialog modal-dialog-centered modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalFichaListaPrecioTitle"> Calculo Multiples Productos
					</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
               <input type="hidden" id="idsAModificar" />
               <div class="row">
						<div class="col-md-12">
							<label for="txtDescripcionEnvio" class="form-label">Descripcion
								Envio</label> <input id="txtDescripcionEnvioCheck" name="txtDescripcionEnvioCheck"
								type="text" class="form-control" />
						</div>

					</div>
					<div class="row">
						<div class="col-md-5">
							<label for="txtCantidad" class="form-label">Cantidad</label> <input
								id="txtCantidadCheck" name="txtCantidadCheck" type="number"
								class="form-control" required />
						</div>
						<div class="col-md-5">
							<label for="txtCantidadBultos" class="form-label">Cantidad
								Bultos</label> <input id="txtCantidadBultosCheck" name="txtCantidadBultos"
								type="number" class="form-control" required />
						</div>
						<div class="col-md-2">
							<label for="txtEsFragil">Es Fragil </label> <input
								id="txtEsFragilCheck" name="txtEsFragil" type="checkbox"
								class="form-check-input" />
						</div>
					</div>
					<div class="row">
						<div class="col-md-3">
							<label for="txtPeso" class="form-label">Peso (kg)</label> <input
								id="txtPesoCheck" name="txtPeso" type="number" class="form-control"
								required />
						</div>
					

						<div class="col-md-3">
							<label for="txtVolumen" class="form-label">Volumen (m3)</label> <input
								id="txtVolumenCheck" name="txtVolumen" class="form-control"  />

						</div>
						
						<div class="col-md-3">
							<label for="txtEmbalaje" class="form-label">Embalaje</label> <input
								id="txtEmbalajeCheck" name="" type="number" value="0"
								class="form-control" />
						</div>
						
						<div class="col-md-3">
							<label for="" class="form-label">V Declarado</label> <input
								id="txtVDeclaradoCheck" name="txtVDeclarado" class="form-control" />

						</div>
					</div>




					<div class="row">

						<div class="mt-3" style="display: flex; justify-content: center;">
							<div class="col-md-2"
								style="display: flex; align-items: center; margin-right: 100px;">
								<input id="txtDesdeFormulaCheck" name="txtDesdeFormula"
									type="checkbox" class="form-check-input"
									onclick="llamadaLPFormula()" /> <label for="txtDesdeFormula"
									style="margin-left: 5px;">Desde Formula</label>
							</div>
							<div class="col-md-3" style="margin-right: 20px;">

								<select id="txtFormulasTraidasFetchCheck"
									name="txtFormulasTraidasFetch" class="form-select">
								</select>
							</div>

							<button class="btn btn-warning" type="button"
								onclick="calcPrecioCheck()" style="margin-left: 10px;">
								Mostrar Precios</button>
						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="" class="form-label">Peso</label>
								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" id="checkPesoCheck"
										name="checkk" onclick="seleccionarPrecio()" value=0>
								</div>
							</div>
							<div class="input-group mb-3">

								<select id="txtCobrarPesoCheck" name="txtCobrarPeso"
									class="form-select">
								</select> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="descripcionListaPesoCheck"></p>
							</div>
						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="" class="form-label">Volumen</label>

								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" id="checkVolumenCheck"
										name="checkk" onclick="seleccionarPrecio()">
								</div>
							</div>

							<div class="input-group mb-3">

								<select id="txtCobrarVolCheck" name="txtCobrarVol"
									class="form-select">
								</select> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="listaPrecioVolCheck"></p>
							</div>




						</div>
						<div class="col-md-2">
							<div class="d-flex">
								<label for="" class="form-label">Valor</label>

								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" name="checkk"
										id="checkValorCheck" onclick="seleccionarPrecio()">
								</div>
							</div>

							<div class="input-group mb-3">

								<select id="txtCobrarValorCheck" name="txtCobrarValor"
									class="form-select">
								</select> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="listaPrecioValorCheck"></p>
							</div>



						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="" class="form-label">Manual</label>

								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" name="checkk"
										id="checkManualCheck" onclick="seleccionarPrecio()">
								</div>
							</div>

							<div class="input-group mb-3">

								<input class="form-control" type="number" id="txtCobrarManCheck" value=0>
							</div>



						</div>

						<div class="col-md-2">
							<div class="d-flex">
								<label for="" class="form-label">Formula</label>
								<div class="form-check form-switch"
									style="margin-left: 10px; margin-top: 1px;">
									<input class="form-check-input" type="radio" id="checkFormulaCheck"
										name="checkk">
								</div>
							</div>
							<div class="input-group mb-3">

								<input id="txtCobrarFormulaCheck" name="txtCobrarFormula" disabled
									class="form-control" style="background-color: silver;" value=0>

								<br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="descripcionListaFormula"></p>
							</div>
						</div>
						<div class="col-md-2">
							<div class="d-flex">
								<label for="txtPrecioCadete" class="form-label">Cadeteria</label>

							</div>
							<div class="input-group mb-3">

								<input type="number" id="txtPrecioCadeteCheck" name="txtPrecioCadete"
									value="0" class="form-control"
									style="background-color: lightgrey;"> <br>
								<p class="text-primary"
									style="display: block ruby; font-size: 13px;"
									id="descripcionListaFormulaCheck"></p>
							</div>
						</div>

					</div>




						

						

					<!-- valdar con javascript q si tocas uno el otro descheckeee ya que no encontre la forma de hacerlo con boostrap -->
					<!-- tambien esto de lista de precio, cuando se agregue javascript agregarle cual es la lista llamada -->
					<div class="row">
						<div class="col-md-2">
							<label for="txtDescuento" class="form-label">Descuento</label> <input
								id="txtDescuentoCheck" name="txtDescuento" type="number" value="0"
								class="form-control" />
						</div>

						<div class="col-md-2">
							<label for="txtMontoDescuento" class="form-label">M
								Descuento</label> <input id="txtMontoDescuentoCheck" name="txtMontoDescuento"
								type="number" class="form-control" value="0" disabled />
						</div>

						<div class="col-md-2">
							<label for="txtSeguro" class="form-label">Seguro</label> <input
								id="txtSeguroCheck" name="txtSeguro" type="number" value="0"
								class="form-control" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoSeguro" class="form-label">M Seguro</label> <input
								id="txtMontoSeguroCheck" name="txtMontoSeguro" type="number"
								class="form-control" disabled value="0" />
						</div>

						<div class="col-md-2">
							<label for="txtIva" class="form-label">Iva</label> <input
								id="txtIvaCheck" name="txtIva" type="number" class="form-control"
								value="0" />
						</div>


						<div class="col-md-2">
							<label for="txtMontoIva" class="form-label">M Iva</label> <input
								id="txtMontoIvaCheck" name="txtMontoIva" type="number"
								class="form-control" disabled value="0" />
						</div>
					</div>

					<div class="row d-flex flex-row-reverse ">

						<div class="col-md-4 ">
							<label for="txtTotal" class="form-label">Total</label> <input
								id="txtTotalCheck" name="txtTotal" class="form-control" value="0"/>

						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Cerrar</button>

						<button type="button" class="btn btn-primary"
							id="submitDetalleServiceCheck">Aceptar</button>





					</div>


		</div>
	</div>
</div>
</div>



<!-- Modal Select Cliente -->