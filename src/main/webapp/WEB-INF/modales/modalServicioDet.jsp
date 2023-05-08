<div class="modal" id="modalServicioDetalle" tabindex="-1" aria-labelledby="modalFichaListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaListaPrecioTitle">Servicio Detalle</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmFichaListaPrecioDet" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ALTALISTAPRECIODETALLE" method="post">
                <div class="row">
                  <div class="col-md-12">
                      <label for="txtDescripcionEnvio" class="form-label">Descripcion Envio</label> 
                      <input id="txtDescripcionEnvio" name="txtDescripcionEnvio" type="text" class="form-control" required />
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                  
              </div>
              <div class="row">
              <div class="col-md-4">
               <label for="txtCantidad" class="form-label">Cantidad</label> 
                      <input id="txtCantidad" name="txtCantidad" type="number" class="form-control" required />
               </div>
               </div>
              <div class="row">
              <div class="col-md-4">
                      <label for="txtPeso" class="form-label">Peso</label> 
                      <input id="txtPeso" name="txtPeso" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                       Peso es requreida

                      </div>
               </div>
                <div class="col-md-4">
               <label for="txtLargo" class="form-label">Largo</label> 
                      <input id="txtLargo" name="txtLargo" type="number"  class="form-control"  />
                  
               </div>
               <div class="col-md-4">
                      <label for="txtAncho" class="form-label">Ancho</label> 
                      <input id="txtAncho" name="txtAncho" type="number" class="form-control"  />
                      
               </div>
                     </div>
                <div class="row">
               <div class="col-md-4">
                      <label for="txtAlto" class="form-label">Alto</label> 
                      <input id="txtAlto" name="txtAlto" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control" />
                      
               </div>
             
                <div class="col-md-4">             
                      <label for="txtVolumen" class="form-label">Volumen</label>
                  
                      <input id="txtVolumen" name="txtVolumen" class="form-control" disabled  value="0" />
                   	  
               </div>
                <div class="col-md-4">             
                      <label for="txtVDeclarado" class="form-label">Valor Declarado</label>
                  
                      <input id="txtVDeclarado" name="txtVDeclarado" class="form-control"   />
                   	  
               </div>
               </div>

  <div class="row">
  <h5 class="mt-3" style="display: grid;justify-content: center;">Tipo de cobro</h5>
               <div class="col-md-4">
                      <label for="txtCobrarPeso" class="form-label">Peso</label> 
                      <input id="txtCobrarPeso" name="txtCobrarPeso" type="number" step=".01" value="0" oninput="deshabilitarBotonEnviar()" class="form-control" disabled />
                      
               </div>
             
                <div class="col-md-4">             
                      <label for="txtCobrarVol" class="form-label">Volumen</label>
                  
                      <input id="txtCobrarVol" name="txtCobrarVol" class="form-control" disabled value="0" />
                   	  
               </div>
                <div class="col-md-4">             
                      <label for="txtCobrarValor" class="form-label">Valor Declarado</label>
                  
                      <input id="txtCobrarValor" name="txtCobrarValor" class="form-control" disabled value="0" />
                   	  
               </div>
               </div>

 <div class="row">
                  <div class="col-md-6">
                      <label for="txtDescuento" class="form-label">Descuento</label> 
                      <input id="txtDescuento" name="txtDescuento" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                  
                  <div class="col-md-6">
                      <label for="txtSeguro" class="form-label">Seguro</label> 
                      <input id="txtSeguro" name="txtSeguro" type="number" class="form-control" required  />
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                  
              </div>
          <div class="row d-flex flex-row-reverse">
           <div class="col-md-4">             
                      <label for="txtTotal" class="form-label">Total</label>
                  
                      <input id="txtTotal" name="txtTotal" class="form-control" disabled value="0" />
                   	  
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