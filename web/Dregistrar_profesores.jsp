<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Registrar profesores</title>
        <link rel="stylesheet" type="text/css" href="css/navbar_s.css">
        <link rel="stylesheet" type="text/css" href="css/registrar_profesores.css">
        <script type="text/javascript" src="js/funciones.js"></script>
    </head>
    <body>
        <nav id="navbar">
            <h1 class="brand">Registrar Profesores</h1>
        </nav>
        <section>
            <div>
                <form name="formulario" method="post" action="SGuardarProfesor">
                    <header>Grupo</header>
                    <h2>Nombre del Grupo:</h2>
                    <input type="text" name="gru" value="" size="9" required maxlength="2" pattern="([1-6]{1}[A-Z]{1})" onkeyup="mayus(this);">
                    <br><br>
                    <header>Datos del Profesor</header>
                    <h2>Nombre:</h2>
                    <input type="text" name="nom" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Apellido paterno:</h2>
                    <input type="text" name="app" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Apellido materno:</h2>
                    <input type="text" name="apm" value="" size="35" required maxlength="30" pattern="[ A-Za-z]+">
                    <h2>Correo electronico:</h2>
                    <input type="email" name="ce" value="" required>
                    <br><br>
                    <input type="submit" name="Registrar" value="enviar" id="btn">
                    <a href="Dmenu_grupos" id="btn">Cancelar</a>
                </form>
            </div>
        </section>
    </body>
</html>