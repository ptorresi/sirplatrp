<%--
  Created by IntelliJ IDEA.
  User: ptorr
  Date: 01/07/2025
  Time: 6:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java"
pageEncoding="UTF-8" %>
<jsp:useBean id="usuariologin" scope="session" class="entities.Usuario"/>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="${sessionScope.miSesion.locale}"/>

<!DOCTYPE html>
<html>
<head>
    <title>Configuracion de Talonarios</title>
</head>
<body>
    <h5>Talonarios Disponibles</h5>
    <div class="container">
        <table id="listOfTalonarios" class="display" style="width:100%">
            <thead>
                <tr>
                    <th data-priority="1">#</th>
                    <th hidden>idConfiguracion</th>
                    <th hidden>Nombre</th>
                    <th hidden>codigoconfiguracion</th>
                    <th>Ubicacion</th>
                    <th> Descripcion</th>
                    <th hidden>idempresa</th>
                    <th hidden>idubicacion</th>
                    <th>Inicio</th>
                    <th>Final</th>
                    <th>Copias</th>
                    <th>Vigencia</th>
                    <th>Habilitado</th>
                    <th>CodSuc</th>
                    <th>Letra</th>
                    <th>Opciones</th>
                </tr>
            </thead>

        </table>
    </div>
    <!-- <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script> -->
    <script src="https://code.jquery.com/jquery-3.5.1.js"> </script>


    <!-- Vinculo de jquery DAtatables -->
    <script src="https://cdn.datatables.net/1.11.4/js/jquery.dataTables.min.js"></script>

    <!-- Vinculo de responsive Datatables -->
    <script src="https://cdn.datatables.net/responsive/2.2.9/js/dataTables.responsive.min.js"></script>


</body>
</html>
