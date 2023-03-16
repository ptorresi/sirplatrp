<div class="modal" id="modalActualizar" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Actualizar precio</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO" method="post">
                <input type="hidden" name="tipoABMFichaCabecera" id="tipoABMFichaCabecera">
                <input type="hidden" name="idListaPrecio" id="idListaPrecio">
                <div class="row">
                  <div class="col-md-4">
                      <label for="txtNombreLista" class="form-label">PrecioNuevo</label> 
                      <input id="txtNombreLista" name="txtNombreLista" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
              </div>
              
                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <input type="submit" class="btn btn-primary" value="Guardar" id="submitListaPrecioAlta">
          
          <input type="submit" class="btn btn-primary" value="Modificar" id="submitListaPrecioEditar">
          
        	
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>