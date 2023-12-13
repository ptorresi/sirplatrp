<div class="modal fade" id="modalNota" tabindex="-1" aria-labelledby="modalSelectClienteOrigen" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">Observaciones:</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
				<div class="input-group">
					<%
					if(request.getAttribute("tipoABM") != "M") {
					%>

					<textarea id="nota" class="form-control" aria-label="With textarea"
						maxlength="500"></textarea>
					<%
					} else {
					%>
					<textarea id="nota" class="form-control" aria-label="With textarea"
						maxlength="500"></textarea>
						

					<%
					}
					%>

				</div>
               
                          
               
                            
                  
	          	<div class="modal-footer">
		          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
		          
<%
					if(request.getAttribute("tipoABM") != "M") {
					%>

							          <button type="button" id="btnGuardarNota" class="btn btn-primary" data-bs-dismiss="modal">Guardar</button>

					<%
					} else {
					%>
							          <button type="button" class="btn btn-primary" onclick="guardarnotaModificacion()" data-bs-dismiss="modal">Modificar</button>						

					<%
					}
					%>		          
		        </div>            
                              
          
        </div>
        
      </div>
    </div>
        </div>