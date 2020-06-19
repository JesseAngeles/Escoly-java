<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Salidas</title>
        <link rel="stylesheet" type="text/css" href="css/navbar_s.css">
    </head>
    <body>
        <nav id="navbar">
            <h1 class="brand">(nom_esc)</h1>
            <ul>
                <li><a href="index.jsp">Cerrar Sesión</a></li>
            </ul>
        </nav>
        <section>
            <c:forEach var="alu" items="${alu}">
                <c:choose>
                    <c:when test="${alu.isSal_alu() == false}">
                        <div class="container">
                            <div id="header">
                                ${alu.getId_alu()}
                            </div>
                            <div id="section">
                                ${alu.getNom_alu()} ${alu.getApp_alu()} ${alu.getApm_alu()}
                            </div>
                            <div id="footer">
                                <form name="formulario" method="post" action="SSolicitarSalida?id=${alu.getId_alu()}">
                                    <input type="submit" value="Salida" id="btn">
                                </form>
                            </div>

                        </div>
                    </c:when>
                </c:choose>
            </c:forEach>
        </section>
    </body>
</html>