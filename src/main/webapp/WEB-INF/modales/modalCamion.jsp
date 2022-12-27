<div class="modal" id="modalCamion" tabindex="-1" aria-labelledby="modalFichaCamionesTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaCamionesTitle">Ficha de Camion</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaCamiones" action="${pageContext.request.contextPath}/sirplaTransporteServletCamiones?accion=ALTACAMION" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idCamion" id="idCamion">
                <div class="row">
                  <div class="col-md-4">
                      <label for="txtMarca" class="form-label">Marca</label> 
                      <input id="txtMarca" name="txtMarca" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          La marca es requerida
                      </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtModelo" class="form-label">Modelo</label> 
                      <input id="txtModelo" type="text" name="txtModelo" class="form-control" required />
                      <div class="invalid-feedback">
                        El modelo es requerido
                    </div>
                  </div>
                  <div class="col-md-4">
                      <label for="txtNroBien" class="form-label">Nro NroBien</label> 
                      <input id="txtNroBien" type="text" name="txtNroBien" class="form-control" required />
                  </div>
              </div>
                <div class="row">
                  <div class="col-md-6">
                      <label for="txtDescripcion" class="form-label">Descripcion</label> 
                      <input id="txtDescripcion" type="text" name="txtDescripcion" class="form-control"  required />
                  </div>
                  <div class="col-md-2">
                      <label for="txtPatente" class="form-label">Patente</label> 
                      <input id="txtPatente" type="text" name="txtPatente" class="form-control" required/>
                  </div>
  
                  <div class="col-md-2">
                      <label for="txtTara" class="form-label">Tara</label> 
                      <input id="txtTara" name="txtTara" type="Number" class="form-control" />
                  </div>
  
                  <div class="col-md-2">
                      <label for="txtCargaMax" class="form-label">Carga Max</label> 
                      <input id="txtCargaMax" type="Number" name="txtCargaMax" class="form-control" />
                  </div>
              </div>
              <div class="row">
                  
                  
                  
              </div>
              
              </div>
                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <input type="submit" class="btn btn-primary" value="Guardar" id="submitCamionAlta">
          
        	<input type="submit" value="Modificar" class="btn btn-primary" id="modalCamionModificar">
        	
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>