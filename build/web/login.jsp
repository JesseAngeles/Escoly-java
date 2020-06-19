<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="utf-8">
        <title>Inicio de Sesión</title>
        <link rel="stylesheet" type="text/css" href="css/navbar_p.css">
        <link rel="stylesheet" type="text/css" href="css/login.css">
    </head>
    <body>
        <nav id="navbar">
            <a href="index.jsp" class="brand">Escoly</a>
        </nav>
        <section>
            <form name="formulario" method="post" action="SVerificarUsuario">
                <header>
                    Inicio de Sesión
                </header>
                <h5>Correo electrónico:</h5>
                <input type="email" name="ce" required>
                <h5>Contraseña:</h5>
                <input type="password" name="con" id="password" maxlength="8" 
                       required pattern="[ABCDEFGHIJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789@.-_]{8}">
                <br><br><br>
                <input type="submit" name="ingresar" value="INGRESAR" id="btn pass">
            </form>
        </section>
    </body>
</html>