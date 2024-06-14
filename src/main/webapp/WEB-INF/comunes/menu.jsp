<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_AR" />
	
<!-- Bean de Usuario -->
<jsp:useBean id="usuariologin" class="entities.Usuario" scope="session"></jsp:useBean>
<jsp:useBean id="empresaUsuario" class="entities.Empresa" scope="session"></jsp:useBean>	
<jsp:useBean id="beanConfiguracion" class="entities.beans.BeanConfiguracion" scope="session"></jsp:useBean>
<jsp:useBean id="ubicacionUsuario" class="entities.Ubicacion" scope="session"></jsp:useBean>
<input hidden = "true" name="idUser" id="idUser" value= <jsp:getProperty name="usuariologin" property="idUsuario"></jsp:getProperty>>
<input hidden = "true" name="userName" id="userName" value = <jsp:getProperty name="usuariologin" property="userName"></jsp:getProperty>>
<input hidden = "true" name="idUbicacion" id="idUbicacion" value=<jsp:getProperty name="ubicacionUsuario" property="idUbicacion"></jsp:getProperty>>
<input hidden = "true" name="mnuTipoPermiso" id="mnuTipoPermiso" value=<jsp:getProperty name="usuariologin" property="tipoPermiso"></jsp:getProperty>>
<input hidden = "true" name="mnuidEmpresa" id="mnuidEmpresa" value = <jsp:getProperty name="empresaUsuario" property="idEmpresa"></jsp:getProperty>>
<input hidden = "true" name="muestroIva" id="muestroIva" value = <jsp:getProperty name="beanConfiguracion" property="mostrarIva"></jsp:getProperty>>
<input hidden = "true" name="muestroSeguro" id="muestroSeguro" value = <jsp:getProperty name="beanConfiguracion" property="mostrarSeguro"></jsp:getProperty>/>
<input hidden = "true" name="muestroDescuento" id="muestroDescuento" value = <jsp:getProperty name="beanConfiguracion" property="mostrarDescuento"></jsp:getProperty>/>


<!-- Menu Principal -->
	
	
	<nav class="navbar navbar-expand-lg navbar-light bg-light" style="background-color:#fd7e14">
    <div class="container-fluid">

        <button class="navbar-toggler" type="button"
            data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent"
            aria-controls="navbarSupportedContent" aria-expanded="false"
            aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarSupportedContent">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item dropdown elqsemueve"><a
                    class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
                    role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        Archivos </a>
                    <ul class="dropdown-menu" aria-labelledby="navbarDropdown">
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletUbicacion?accion=LISTARUBICACIONES&usuario=<%= usuariologin.getIdUsuario()%>">Ubicacion</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletCamiones?accion=LISTARCAMIONES&usuario=<%= usuariologin.getIdUsuario()%>">Camiones</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletChofer?accion=LISTARCHOFERES&usuario=<%= usuariologin.getIdUsuario()%>">Choferes</a></li>
                        <li class="d-none"><a class="dropdown-item" href="#">Empresa</a></li>
                    </ul>
                </li>
                <li class="nav-item dropdown"><a
                    class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
                    role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        Servicios </a>
                    <ul class="dropdown-menu" aria-labelledby="navbarDropdown">
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletClientes?accion=LISTARCLIENTES&usuario=<%= usuariologin.getIdUsuario()%>">Clientes</a></li>
                        
                        <c:if test="${usuariologin.tipoPermiso==1 || usuariologin.tipoPermiso==2 || usuariologin.tipoPermiso==5}">
                        	<li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletListaPrecio?accion=LISTARLISTAPRECIO&usuario=<%= usuariologin.getIdUsuario()%>">Lista Precio</a></li>
                        </c:if>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletServicio?accion=LISTARSERVICIOS&usuario=<%= usuariologin.getIdUsuario()%>">Servicios</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletOrdenesEnvio?accion=LISTARORDENESPENDIENTES&usuario=<%= usuariologin.getIdUsuario()%>">Orden de transporte</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletEntregas?accion=LISTARENTREGAS&usuario=<%= usuariologin.getIdUsuario()%>">Entrega</a></li>
                    </ul>
                </li>
            </ul>
            <!-- Mover el elemento "Usuario" a la derecha -->
            <ul class="navbar-nav ml-auto" style="margin-right: 64px;">
                <li class="nav-item dropdown"><a
                    class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
                    role="button" data-bs-toggle="dropdown" aria-expanded="false">
                         <%= usuariologin.getNombre()%>
                          <%= usuariologin.getApellido()%>

                    </a>
                    <ul class="dropdown-menu" aria-labelledby="navbarDropdown">
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/sirplaTransporteServletConfiguracion?accion=LISTARCONFIGURACION&usuario=<%= usuariologin.getIdUsuario()%>">Configuracion</a></li>
                        <li><a class="dropdown-item" href="logout.jsp">Salir</a></li>							
                    </ul>
                </li>
            </ul>
        </div>
    </div>
</nav>
