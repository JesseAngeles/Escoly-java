<%@page import="clases.Profesor"%>
<%@page import="clases.ProfesorDatos"%>
<!DOCTYPE html>
html>
<head>
    <meta charset="utf-8">
    <title>Editar alumnos</title>
    <link rel="stylesheet" type="text/css" href="css/navbar_s.css">
    <link rel="stylesheet" type="text/css" href="css/registrar_profesores.css">
</head>
<body>
    <%
        String eseid = request.getParameter("id");
        int id = Integer.parseInt(eseid);
        Profesor pro = ProfesorDatos.getProfesorById(id);
        String grupo = pro.getGru_pro();
    %>
    <nav id="navbar">
        <h1 class="brand"><%=grupo%></h1>
    </nav>
    <section>
        <div>
            <form name="formulario" method="post" action="SGuardarAlumno">
                <div>
                    <input type="hidden" value="<%=eseid%>" name="id">
                    <header>Datos del alumno</header>
                    <h2>Nombre:</h2>
                    <input type="text" name="nom_alu" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Apellido paterno:</h2>
                    <input type="text" name="app_alu" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Apellido materno:</h2>
                    <input type="text" name="apm_alu" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                </div>
                <div>
                    <header>Datos del tutor</header>
                    <h2>Nombre:</h2>
                    <input type="text" name="nom_tut" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Apellido paterno:</h2>
                    <input type="text" name="app_tut" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Apellido materno:</h2>
                    <input type="text" name="apm_tut" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Correo electronico:</h2>
                    <input type="email" name="ce_usu" value="" size="35" required>
                </div>
                <br><br>
                <input type="submit" name="enviar_profesor" value="enviar" id="btn">
            </form>
            <form action="Dlistado_alumnos">
                <input type="hidden" value="<%=eseid%>" name="id">
                <input type="submit" value="cancelar">
            </form>  
        </div>
    </section>
</body>
</html>