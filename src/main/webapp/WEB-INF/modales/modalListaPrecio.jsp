<div class="modal" id="modalListaPrecio" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Ficha de Camion</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idCamion" id="idCamion">
                <div class="row">
                  <div class="col-md-4">
                      <label for="txtMarca" class="form-label">NombreLista</label> 
                      <input id="txtNombreLista" name="txtNombreLista" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtModelo" class="form-label">fechaCreacion</label> 
                      <input id="txtFechaCreacion" type="date" name="txtFechaCreacion" class="form-control" required />
                      <div class="invalid-feedback">
                        El modelo es requerido
                    </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtNroBien" class="form-label"> estado</label> 
                      <input id="txtEstado" type="text" name="txtEstado" class="form-control" required />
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