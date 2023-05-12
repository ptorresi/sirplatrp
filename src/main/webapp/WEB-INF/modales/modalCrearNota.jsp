<div class="modal fade" id="modalNota" tabindex="-1" aria-labelledby="modalSelectClienteOrigen" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">Escriba la nota</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
        	<form id="frmSelectListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=CLONARLISTAPRECIO" method="post"> 
                <input type="hidden" name="idListaClonada" id="idListaClonada"> 
				<input type="hidden" name="posicion" id="posicion">
				<div class="input-group">
  <textarea class="form-control" aria-label="With textarea"></textarea>
</div>
               
                          
               
                            
                  
	          	<div class="modal-footer">
		          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
		          
		          <button type="button" class="btn btn-primary" id="submitlistaPrecioAlta" onclick="enviarAClonar()" data-bs-dismiss="modal">Enviar</button>
		          
		        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
        </div>