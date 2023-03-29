<div class="modal" id="modalListaPrecio" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Ficha Lista Precio</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIO" method="post">
                <input type="hidden" name="tipoABMFichaCabecera" id="tipoABMFichaCabecera">
                <input type="hidden" name="idListaPrecio" id="idListaPrecio">
                <div class="row">
                  <div class="col-md-4">
                      <label for="txtNombreLista" class="form-label">NombreLista</label> 
                      <input id="txtNombreLista" name="txtNombreLista" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          El nombre es requerido
                      </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtFechaCreacion" class="form-label">fechaCreacion</label> 
                      <input id="txtFechaCreacion" type="date" name="txtFechaCreacion" class="form-control" required />
                      <div class="invalid-feedback">
                        La fecha de Creacion es requerida
                    </div>
                  </div>
                  <div class="col-md-4">
                  <!-- 
                      <label for="txtEstado" class="form-label"> estado</label> 
                      <input id="txtEstado" type="checkbox" name="txtEstado" class="form-control" required />
                   -->	
	                  	<div class="form-check">
		  					<input class="form-check-input" type="checkbox" value="" id="chkEstado">
		  					<label class="form-check-label" for="chkEstado">
							    Lista Activa
							</label>
						</div>
                  
                  </div>
              </div>
              
                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <input type="button" class="btn btn-primary" value="Guardar" id="submitListaPrecioAlta">
          
          <input type="button" class="btn btn-primary" value="Modificar" id="submitListaPrecioEditar">
          
        	
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>