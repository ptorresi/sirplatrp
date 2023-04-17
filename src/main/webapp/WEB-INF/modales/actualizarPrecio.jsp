<div class="modal fade"  id="modalActualizar" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
        <div class="modal-dialog">
          <div class="modal-content">
            <div class="modal-header">
            <input type="hidden" name="mactlpIdListaPrecio" id="mactlpIdListaPrecio">
            <input type="hidden" name="mactlpIndice" id="mactlpIndice">  
              <h5 class="modal-title" id="exampleModalLabel">Actualizar precio</h5>
              <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
             <form id="frmFichaListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=ACTUALIZARLISTAPRECIO" method="post">
            
              <div class="container">
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="flexRadioDefault" id="flexRadioDefault1">
                    <label class="form-check-label" for="flexRadioDefault1">
                Monto <input type="number" class="form-control" name="" id="inputMonto">
                    </label>
                  </div>
                  <div class="form-check">
                    <input class="form-check-input" type="radio" name="flexRadioDefault" id="flexRadioDefault2">
                    <label class="form-check-label" for="flexRadioDefault2">
                Porcentaje 
                <input type="number" class="form-control" id="inputPorcentaje">
                    </label>
                  </div>
                </div>            
                </form>
                </div>
            <div class="modal-footer">
           <input type="submit" class="btn btn-primary" id="btnPrecioAct" data-bs-dismiss="modal">
           </form>
           
            </div>
          </div>
        </div>
      </div>