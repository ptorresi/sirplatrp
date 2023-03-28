<div class="modal fade" id="modalSelectListaPrecio" tabindex="-1" aria-labelledby="modalSelectListaPrecioTitle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">Seleccionar Lista de Precio para clonar</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
        	<form id="frmSelectListaPrecio" action="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=CLONARLISTAPRECIO" method="post"> 
                <input type="hidden" name="idListaClonada" id="idListaClonada"> 
				<input type="hidden" name="posicion" id="posicion">
				<p>Seleccione la lista de la cual quiera copiar los precios </p>
                              
               		<select class="form-select" id="selectListaPrecio" name="selectListaPrecio" aria-label="Default select example">					
					</select>              
               
                            
                  
	          	<div class="modal-footer">
		          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
		          
		          <button type="button" class="btn btn-primary" id="submitlistaPrecioAlta" onclick="enviarAClonar()" data-bs-dismiss="modal">Clonar</button>
		          
		        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
</div>