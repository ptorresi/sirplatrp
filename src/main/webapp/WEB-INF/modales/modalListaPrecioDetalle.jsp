<div class="modal" id="modalListaPrecioDetalle" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Lista Precio Detalle</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecioDet" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idListaPrecioModalDet" id="idListaPrecioModalDet">
                <input type="hidden" name="idListaPrecioDet" id="idListaPrecioDet">
                <input class="d-none" type="number" name="precioFinalOculto" id="precioFinalOculto">
                <input type="hidden" name="indice" id="indice">
                <div class="row">
                  <div class="col-md-4">
                      <label for="txtLimiteMinimo" class="form-label">LimiteMinimo</label> 
                      <input id="txtLimiteMinimo" name="txtLimiteMinimo" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtLimiteMax" class="form-label">LimiteMax</label> 
                      <input id="txtLimiteMax" type="number" name="txtLimiteMax" class="form-control" required />
                      <div class="invalid-feedback">
                        El modelo es requerido
                    </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtMagnitud" class="form-label"> Magnitud</label> 
                      <select id="magnitud" name="magnitud"class="form-select" aria-label="Tipo Maginitud">
						  <option selected>Seleccione la Magnitud</option>
						  <option value="1">Volumen</option>
						  <option value="2">Peso</option>
						  <option value="3">Tamaño</option>
						</select>
                  </div>
              </div>
              <div class="row">
              <div class="col-md-4">
                      <label for="txtPrecio" class="form-label">Precio</label> 
                      <input id="txtPrecio" name="txtPrecio" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control" required />
                      <div class="invalid-feedback">
                          El precio es requerido
                      </div>
               </div>
                <div class="col-md-4">
                      <div class="form-check">
		  					<input class="form-check-input" type="checkbox" value="" id="chkEsFragil" name="chkEsFragil">
		  					<label class="form-check-label" for="chkEsFragil">
							    Es Fragil?
							</label>
						</div>
               </div>
               <div class="col-md-4">
                      <label for="txtImpuesto1" class="form-label">IVA %</label> 
                      <input id="txtImpuesto1" name="txtImpuesto1" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control"  />
                      
               </div>
                     </div>
                <div class="row">
               <div class="col-md-4">
                      <label for="txtImpuesto2" class="form-label">Seguro %</label> 
                      <input id="txtImpuesto2" name="txtImpuesto2" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control" />
                      
               </div>
             
                <div class="col-md-4">             
                      <label for="txtPrecioFinal" class="form-label">PrecioTotal</label>
                  
                      <button type="button" onclick="calcularTotal()">Calcular</button>
                      <input id="txtPrecioFinal" name="txtPrecioFinal" value="0" type="number" step=".01" class="form-control" disabled  />
                   	  
               </div>
               </div>


                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <button type="button" class="btn btn-primary" id="submitListaPrecioDetalle" data-bs-dismiss="modal" > Guardar </button>
          
    	   <button type="button" class="btn btn-primary" id="modificarListaPrecioDetalle" data-bs-dismiss="modal" onclick="enviarModificacionDetalle(this)"> Modificar </button>
        
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>