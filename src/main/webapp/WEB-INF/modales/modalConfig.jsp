<div class="modal" id="modalConfig" tabindex="-1" aria-labelledby="modalConfigTittle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaConfiguracionTitle">Configuracion Sistema</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmmodalFichaConfiguracion" action="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=ALTACONFIGURACION" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idConfiguracion" id="idConfiguracionModalDet">
                <div class="row">
                	<p id="ModConfTextRef"></p>
                </div>
                <div class="row">
	                <div class="col-md-6">
	                      <label for="cmbModConfUbicacion" class="form-label"> Ubicacion:</label> 
	                      <select id="cmbModConfUbicacion" name="cmbModConfUbicacion"class="form-select" aria-label="Ubicacion">
							  <option selected>Seleccione una Ubicacion</option>
						  </select>
	                 </div>
	                <div class="col-md-6">
	                      <label for="cmbModConfComprobante" class="form-label"> Comprobante:</label> 
	                      <select id="cmbModConfComprobante" name="cmbModConfComprobante"class="form-select" aria-label="Comprobante">
							  <option selected>Seleccione un Comprobante</option>
							  <option value="NUEVOSERVICIO">Nuevo Servicio</option>
							  <option value="ORDENDESPACHO">Orden Despacho</option>
						  </select>
	                </div>
                </div>
                <div class="row">
              	<p class="text-break fw-normal lh-sm">La configuracion de la mascara de documentos esta compuesto por 3 componentes y una semilla.  La <strong>semilla</strong> indica el valor que tomará el proximo documento.  Los componentes deben tener uno de los siguientes codigos:</p>
              	<p class="text-break fw-normal lh-sm">	<strong>@M</strong> : Equivale a 3 caracteres que hacen referencia al mes actual.</p>
              	<p class="text-break fw-normal lh-sm">	<strong>@U</strong> : Equivale al codigo ingresado en la Ubicación seleccionada.</p>
              	<p class="text-break fw-normal lh-sm">	<strong>@5</strong> (numero del 1 al 10): Equivale a la cantidad de digitos que contendra la parte numerica.</p>
              	<p class="text-break fw-normal lh-sm">	<strong>Cualquier caracter</strong> ingresado fuera de estos codigos se mantendra como constante en la mascara.</p>
              </div>
                <div class="row">
                	<div class="col-md-3">
	                	<label for="txtModalConfiguracionComponente1" class="form-label">Componente 1:</label>
	                	<input id="txtModalConfiguracionComponente1" name="txtModalConfiguracionComponente1" maxlength="5" type="text" class="form-control" required />
	                	<div class="invalid-feedback">
	                		El Componente 1 es un campo requerido
	                	</div>
	                </div>
	                <div class="col-md-3">
	                	<label for="txtModalConfiguracionComponente2" class="form-label">Componente 2:</label>
	                	<input id="txtModalConfiguracionComponente2" name="txtModalConfiguracionComponente2" maxlength="5" type="text" class="form-control" required />
	                	<div class="invalid-feedback">
	                		El Componente 2 es un campo requerido
	                	</div>
	                </div>
	                <div class="col-md-3">
	                	<label for="txtModalConfiguracionComponente3" class="form-label">Componente 3:</label>
	                	<input id="txtModalConfiguracionComponente3" name="txtModalConfiguracionComponente3" maxlength="5" type="text" class="form-control" required />
	                	<div class="invalid-feedback">
	                		El Componente 3 es un campo requerido
	                	</div>
	                </div>
	                 <div class="col-md-3">
	                	<label for="txtModalConfiguracionSemilla" class="form-label">Semilla:</label>
	                	<input id="txtModalConfiguracionSemilla" name="txtModalConfiguracionSemilla"  type="number" value="0" class="form-control" required />
	                	
	                </div>
                </div>
              
              
              <div class="row">
              
                
             
                <div class="col-md-12">             
                      <label for="txtPruebaMascaral" class="form-label">Test Mascara</label>
                  
                      <button type="button" onclick="pruebaMascara()">Testear</button>
                      <input id="txtPruebaMascara" name="txtPruebaMascara"  type="text" class="form-control" disabled  />
                   	  
               </div>
               </div>


                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <button type="button" class="btn btn-primary" id="submitFichaConfiguracion" data-bs-dismiss="modal" > Guardar </button>
          
    	   <button type="button" class="btn btn-primary" id="modificarFichaConfiguracion" data-bs-dismiss="modal" onclick="enviarModificacionDetalle(this)"> Modificar </button>
        
        	
        
        </div>            
                              
            </form>
          
        </div>
        
      </div>
    </div>
  </div>