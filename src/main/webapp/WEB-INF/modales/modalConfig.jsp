
	<input hidden="true" id="tipoAbm" value="${requestScope.tipoABM}" />

<div class="modal" id="modalConfig" tabindex="-1" aria-labelledby="modalConfigTittle" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title" id="modalFichaConfiguracionTitle">Configuracion Sistema</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <form id="frmmodalFichaConfiguracion" 
              action="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=ALTACONFIGDOCUM" method="post">
                <input type="hidden" name="tipoABM" id="tipoABM">
                <input type="hidden" name="idConfiguracion" id="idConfiguracionModalDet">
                <input type="hidden" name="modConfIdEmpresa" id="modConfidEmpresa">
                <input type="hidden" name="modConfValorConfigurable" id="modConfValorConfigurable">
                <div class="row">
                	<p id="ModConfTextRef"></p>
                </div>
                <div class="row">
	                <div class="col-md-6">
	                      <label for="cmbModConfUbicacion" class="form-label"> Ubicacion:</label> 
	                      <select id="cmbModConfUbicacion" name="cmbModConfUbicacion"class="form-select" aria-label="Ubicacion" required>
							  <option selected>Seleccione una Ubicacion</option>
						  </select>
						  <p class="helper" id="helperModConfUbicacion">
	                		* La Ubicacion es un campo requerido
	                	</p>
	                 </div>
	                <div class="col-md-6">
	                      <label for="cmbModConfComprobante" class="form-label"> Comprobante:</label> 
	                      <select id="cmbModConfComprobante" name="cmbModConfComprobante"class="form-select" aria-label="Comprobante" required>
							  <option selected>Seleccione un Comprobante</option>
							  <option value="NUEVOSERVICIO">Nuevo Servicio</option>
							  <option value="ORDENDESPACHO">Orden Despacho</option>
						  </select>
						  <p class="helper" id="helperModConfComprobante">
	                		* El Comprobante es requerido
	                	</p>
	                </div>
                </div>
                </br>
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
	                	<input id="txtModalConfiguracionComponente1" name="txtModalConfiguracionComponente1" maxlength="5" type="text" class="form-control"  />
	                	<p class="helper" id="helperTxtModalConfiguracionComponente1">
	                		El Componente 1 es un campo requerido
	                	</p>
	                </div>
	                <div class="col-md-3">
	                	<label for="txtModalConfiguracionComponente2" class="form-label">Componente 2:</label>
	                	<input id="txtModalConfiguracionComponente2" name="txtModalConfiguracionComponente2" maxlength="5" type="text" class="form-control"  />
	                	<p class="helper" id="helperTxtModalConfiguracionComponente2">
	                		El Componente 2 es un campo requerido
	                	</p>
	                </div>
	                <div class="col-md-3">
	                	<label for="txtModalConfiguracionComponente3" class="form-label">Componente 3:</label>
	                	<input id="txtModalConfiguracionComponente3" name="txtModalConfiguracionComponente3" maxlength="5" type="text" class="form-control"  />
	                	<p class="helper" id="helperTxtModalConfiguracionComponente3">
	                		El Componente 3 es un campo requerido
	                	</p>
	                </div>
	                 <div class="col-md-3">
	                	<label for="txtModalConfiguracionSemilla" class="form-label">Semilla:</label>
	                	<input id="txtModalConfiguracionSemilla" name="txtModalConfiguracionSemilla"  type="number" value="0" class="form-control"  />
	                	<p class="helper" id="helpertxtModalConfiguracionSemilla">
	                		La semilla es un campo requerido
	                	</p>
	                </div>
                </div>
              
              
              <div class="row">
              
                
             
                <div class="col-md-6">             
                      <label for="txtPruebaMascara" class="form-label">Test Mascara</label>
                  
                      <button type="button" onclick="pruebaMascara()">Testear</button>
                      <input id="txtPruebaMascara" name="txtPruebaMascara"  type="text" class="form-control" disabled  />
                   	  
               </div>
               <div class="col-md-6">
               		<label for="txtPruebaMascaraValor" class="form-label">Test Valor</label>                 
                 
                      <input id="txtPruebaMascaraValor" name="txtPruebaMascaraValor"  type="text" class="form-control" disabled  />
                  
               </div>
               </div>


                  
          <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
          
          <button type="submit" class="btn btn-primary" id="submitFichaConfiguracion" > Guardar </button>
          
    	   <button type="submit" class="btn btn-primary" id="modificarFichaConfiguracion"> Modificar </button>
        
        	
        
        </div>            
                              
    </form>
          
        </div>
        
      </div>
    </div>
  </div>