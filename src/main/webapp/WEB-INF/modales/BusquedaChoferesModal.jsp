<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />

<div class="modal" id="BusquedaChoferesModal" tabindex="-1"
	aria-labelledby="BusquedaChoferesModal" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered  modal-lg">
		<input hidden="true" name="modTipoBusquedaChofer" id="modTipoBusquedaChofer"/>
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Busqueda Choferes</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			
			<div class="modal-body">
<%-- 				<jsp:include page="/WEB-INF/listas/busquedaCamion.jsp"></jsp:include> --%>
				
			</div>
			
			
		</div>
	</div>


</div>
<script>