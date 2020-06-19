<%@page import="clases.AlumnoDatos"%>
<%@page import="clases.Alumno"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Solicitudes</title>
        <link rel="stylesheet" type="text/css" href="css/navbar_s.css">
    </head>
    <body>
        <nav id="navbar">
            <h1 class="brand">(gru_pro)</h1>
            <ul>
                <li><a href="index.jsp">Cerrar Sesión</a></li>
                <li><a href="Plistado_tutores.jsp">Listado de alumnos</a></li>
            </ul>
        </nav>
        <section>
                <table border="1">
                    <th>APELLIDO PATERNO</th>
                    <th>APELLIDO MATERNO</th>
                    <th>NOMBRES</th>
                    <th>ACCION</th>

                    <c:forEach var="alu" items="${alumno}">
                        <c:choose>
                            <c:when test="${alu.isSal_alu() == true}">
                                <form name="formulario" method="post" action="SPermitirSalida?id=${alu.getId_alu()}">
                                    <tr>
                                    <td>${alu.getApp_alu()}</td>
                                    <td>${alu.getApm_alu()}</td>
                                    <td>${alu.getNom_alu()}</td>
                                    <td><input type="submit" value="Enviar" id="btn"></td>
                                    </tr>
                                </form>
                            </c:when> 
                        </c:choose>                     
                    </c:forEach> 
                </table>
        </section>
        <script>
            setTimeout('document.location.reload()',7500);
        </script>
    </body>
    
</html>