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
              <div class="col-md-6">
               <label for="txtCantidad" class="form-label">Cantidad</label> 
                      <input id="txtCantidad" name="txtCantidad" type="number" class="form-control" required />
               </div>
               <div class="col-md-6">
               <label for="txtCantidadBultos" class="form-label">Cantidad Bultos</label> 
                      <input id="txtCantidadBultos" name="txtCantidadBultos" type="number" class="form-control" required />
               </div>
               </div>
              <div class="row">
              <div class="col-md-2">
                      <label for="txtPeso" class="form-label">Peso (kg)</label> 
                      <input id="txtPeso" name="txtPeso" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                       Peso es requreida

                      </div>
               </div>
                <div class="col-md-2">
               <label for="txtLargo" class="form-label">Largo (cm)</label> 
                      <input id="txtLargo" name="txtLargo" type="number"  class="form-control"  />
                  
               </div>
               <div class="col-md-2">
                      <label for="txtAncho" class="form-label">Ancho (cm)</label> 
                      <input id="txtAncho" name="txtAncho" type="number" class="form-control"  />
                      
               </div>
                     
               <div class="col-md-2">
                      <label for="txtAlto" class="form-label">Alto (cm)</label> 
                      <input id="txtAlto" name="txtAlto" type="number" step=".01" oninput="deshabilitarBotonEnviar()" class="form-control" />
                      
               </div>
             
                <div class="col-md-2">             
                      <label for="txtVolumen" class="form-label">Volumen (cm3)</label>
                  
                      <input id="txtVolumen" name="txtVolumen" class="form-control" disabled  value="0" />
                   	  
               </div>
                <div class="col-md-2">             
                      <label for="txtVDeclarado" class="form-label">V Declarado</label>
                  
                      <input id="txtVDeclarado" name="txtVDeclarado" class="form-control"   />
                   	  
               </div>
               </div>

  <div class="row">
  <div class="mt-3" style="display: flex;justify-content: center;">
  <button class="btn" style="display: grid;justify-content: center;">Precio</button>
   </div>
               <div class="col-md-4">
               <div class="d-flex">
               <label for="txtCobrarPeso" class="form-label">Peso</label> 
                      <div class="form-check form-switch" style="margin-left: 10px;margin-top: 1px;">
  <input class="form-check-input" type="checkbox" id="flexSwitchCheckDefault">
</div>
  </div>
                      <input id="txtCobrarPeso" name="txtCobrarPeso" type="number" step=".01" value="0" oninput="deshabilitarBotonEnviar()" class="form-control"  />
    
                      
                      <p id="listaPrecioPeso"></p>
               </div>
             
                <div class="col-md-4">
               <div class="d-flex">
                                     <label for="txtCobrarVol" class="form-label">Volumen</label>
               
 <div class="form-check form-switch" style="margin-left: 10px;margin-top: 1px;">
  <input class="form-check-input" type="checkbox" id="flexSwitchCheckDefault">
</div>                  
</div>                  
                      <input id="txtCobrarVol" name="txtCobrarVol" class="form-control"  value="0" />
                   	                              <p id="listaPrecioVol"></p>
                   	               
               </div>
                <div class="col-md-4">
               <div class="d-flex">
                                                    <label for="txtCobrarValor" class="form-label">Valor</label>
               
 <div class="form-check form-switch" style="margin-left: 10px;margin-top: 1px;">
  <input class="form-check-input" type="checkbox" id="flexSwitchCheckDefault">
</div>
               </div>
                  
                      <input id="txtCobrarValor" name="txtCobrarValor" class="form-control"  value="0" />
                   	                              <p id="listaPrecioValor"></p>
                   	  
               </div>
<!-- valdar con javascript q si tocas uno el otro descheckeee ya que no encontre la forma de hacerlo con boostrap -->
<!-- tambien esto de lista de precio, cuando se agregue javascript agregarle cual es la lista llamada -->
 <div class="row">
                  <div class="col-md-4">
                      <label for="txtDescuento" class="form-label">Descuento</label> 
                      <input id="txtDescuento" name="txtDescuento" type="number" class="form-control" required />
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                  
                  <div class="col-md-2">
                      <label for="txtMontoDescuento" class="form-label">M Descuento</label> 
                      <input id="txtMontoDescuento" name="txtMontoDescuento" type="number" class="form-control" disabled value="0" required />
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                  
                  <div class="col-md-4">
                      <label for="txtSeguro" class="form-label">Seguro</label> 
                      <input id="txtSeguro" name="txtSeguro" type="number" class="form-control" required  />
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                  
                  
                  <div class="col-md-2">
                      <label for="txtMontoSeguro" class="form-label">M Seguro</label> 
                      <input id="txtMontoSeguro" name="txtMontoSeguro" type="number" class="form-control" required  disabled value="0"/>
                      <div class="invalid-feedback">
                          Descripcion es requerida
                      </div>
                  </div>
                                    </div>
                  
                   <div class="row d-flex flex-row-reverse ">
                  
           <div class="col-md-4 ">             
                      <label for="txtTotal" class="form-label">Total</label>
                  
                      <input id="txtTotal" name="txtTotal" class="form-control" disabled value="0" />
                   	  
               </div>
         </div>         
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <button type="button" class="btn btn-primary" id="submitDetalleService" data-bs-dismiss="modal" onclick="guardarEnMemoriaService()"> Guardar </button>
          
    	   <button type="button" class="btn btn-primary" id="modificarListaPrecioDetalle" data-bs-dismiss="modal" onclick="enviarModificacionDetalle(this)"> Modificar </button>
        
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>