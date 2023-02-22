<div class="modal" id="modalListaPrecioDetalle" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Ficha de Camion</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idListaPrecio" id="idListaPrecio">
                <div class="row">
                  <div class="col-md-4">
                      <label for="txtMarca" class="form-label">LimiteMinimo</label> 
                      <input id="txtLimiteMinimo" name="txtLimiteMinimo" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtLimiteMax" class="form-label">LimiteMax</label> 
                      <input id="txtLimiteMax" type="text" name="txtLimiteMax" class="form-control" required />
                      <div class="invalid-feedback">
                        El modelo es requerido
                    </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtMagnitud" class="form-label"> Magnitud</label> 
                      <input id="txtMagnitud" type="text" name="txtMagnitud" class="form-control" required />
                  </div>
              </div>
              <div class="row">
              <div class="col-md-4">
                      <label for="txtPrecio" class="form-label">Precio</label> 
                      <input id="txtPrecio" name="txtPrecio" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
               </div>
                <div class="col-md-4">
                      <label for="txtEsFragil" class="form-label">EsFragil</label> 
                      <input id="txtEsFragil" name="txtEsFragil" type="checkbox" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
               </div>
               <div class="col-md-4">
                      <label for="txtImpuesto1" class="form-label">Impuesto1</label> 
                      <input id="txtImpuesto1" name="txtImpuesto1" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
               </div>
                     </div>
                <div class="row">
               <div class="col-md-4">
                      <label for="txtImpuesto2" class="form-label">Impuesto2</label> 
                      <input id="txtImpuesto2" name="txtImpuesto1" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
               </div>
               <div class="col-md-4">
                      <label for="txtPrecioFinal" class="form-label">PrecioTotal</label> 
                      <input id="txtPrecioFinal" name="txtPrecioFinal" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
               </div>
               </div>

                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <input type="submit" class="btn btn-primary" value="Guardar" id="submitListaPrecioAlta">
          
        	
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>