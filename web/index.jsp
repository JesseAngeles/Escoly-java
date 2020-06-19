<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title></title>
	<link rel="stylesheet" type="text/css" href="css/navbar_p.css">
	<link rel="stylesheet" type="text/css" href="css/index.css">
</head>
<body>
	<nav id="navbar">
		<a href="#" class="brand">Escoly</a>
		<ul>
			<li><a href="login.jsp">Inicio de Sesión</a></li>
		</ul>
	</nav>
	<section>

		<header>
			<h1 style="color: #000000">Escoly</h1>
			<h1><span>Escuelas seguras, Entregas seguras.</span></h1>
			<br>
		</header>

		<p>
			Escoly busca incrementar la seguridad en las escuelas primarias a través de una página web que una a los profesores como a los padres de familia con un único bien en común, los niños. La seguridad en México es algo que se tiene que tener muy presente, más hoy en día, es necesario contar con métodos y medidas de seguridad para la prevención de accidentes. Te presentamos Escoly...
		</p>
		<h1>¿Qué hace Escoly?</h1>
		<p>
			Escoly les permite a los padres de familia enviar al profesor la solicitud de la salida del niño una vez que el padre se encuentra afuera de la escuela esperando.
			<br>
			El profesor por su parte, confirmara la salida del niño de la escuela esperando la respuesta del padre que el niño, ya llego a salvo.
			<br>
			Por medio de un canal de comunicación especializado entre los padres de familia y los profesores, este canal es intuitivo y muy fácil de seguir para cualquier persona.
		</p>
		<h1>Caracteristicas de Escoly</h1>
		<div id="elementos">
			<div>
				<img src="img/img_index/logo1.jpg">
				<h2>Confirmación directa</h2>
				La comunicación que se lleva a cabo entre los profesores y los padres de familia es directa, por lo que aplicación solo será el medio por el cual asegure la integridad de los menores.
			</div>

			<div>
				<img src="img/img_index/logo2.jpg">
				<h2>Seguridad</h2>
				La seguridad de los niños es lo primordial para Escoly, por eso, será necesario el registro de la escuela, los profesores y los alumnos, toda esta información esta resguardada sin acceso al dominio público. Además, se darán claves únicas para el registro de tutores o personas autorizadas para la recogida del niño.
			</div>

			<div>
				<img src="img/img_index/logo3.jpg">
				<h2>Librar Responsabilidades</h2>
				En ocasiones los padres de familia tienen problemas o dificultades a la hora de recoger a los niños, ¿Y si alguien de confianza pudiera recogerlo en su lugar?, pues, con Escoly es posible, ya que cuenta con 2 permisos adicionales al del titular que le otorgan esos permisos.
			</div>

			<div>
				<img src="img/img_index/logo4.jpg">
				<h2>Registros de entradas y salidas</h2>
				El padre tendrá que confirmar la entrada del niño mientras que esta tiene que ser confirmada con el profesor para checar su asistencia.
				<br>
				Al final de las clases, se realizará el proceso de salida donde el padre solicita la salida del niño del colegio.
				
			</div>

			<div>
				<img src="img/img_index/logo5.jpg">
				<h2>Alerta</h2>
				Durante el proceso de salida de los niños, los padres y los profesores estarán en modo "ALERTA", Si el niño tarda en llegar con el padre de familia, se desplegarán números de emergencia y notificara al profesor y al padre del retraso del niño.
			</div>

			<div>
				<img src="img/img_index/logo7.jpg">
				<h2>Ups...</h2>
				Se te olvido que tenías que ir a recoger a tu niño, Escoly te notificara con anticipación la hora de salida. De igual forma, puedes compartir responsabilidades en cualquier momento
			</div>
		</div>
	</section>

	<footer>
		<div class="title">
			<h1>Escoly</h1>
			<h1><span>Escuelas seguras, entregas seguras</span></h1>
		</div>
		<div class="info">
			Informacion de contacto:
			<br><br>
			Centro de Estudios Cientificos y Tecnologicos N° 9 "Juan de Dios Batiz"
			<br><br>
			5526641710
			<br><br>
		  	rediax.p@gmail.com
		</div>
		<div>
			<a href="#">Acerca de</a>
			<br><br>
			<a href="#">Politicas y privacidad</a>
			<br><br>
			<a href="#">Terminos y Condiciones</a>
		</div>
	</footer>

	<script type="text/javascript">
		var LastScrollTop = 0;
		navbar = document.getElementById("navbar");
		window.addEventListener("scroll",function () {
			var scrollTop = window.pageYOffset || document.documentElement.scrollTop;
			if (scrollTop > LastScrollTop) {
				navbar.style.top = "-80px";
			} else {
				navbar.style.top = "0px";
			}
			LastScrollTop = scrollTop;
		})
	</script>

</body>
</html>
