package clases;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Dlistado_alumnos extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            out.println("<!DOCTYPE html>"
                    + "<html>"
                    + "<head>"
                    + "	<meta charset='utf-8'>"
                    + "	<title>Listado alumnos</title>"
                    + "	<link rel='stylesheet' type='text/css' href='css/navbar_s.css'>"
                    + "</head>"
                    + "<body>");

            String eseid = request.getParameter("id");
            int id = Integer.parseInt(eseid);
            
            Profesor pro = ProfesorDatos.getProfesorById(id);
            List<Alumno> lista = AlumnoDatos.getAllAlumnos(id);

            out.println("<nav id='navbar'>"
                    + "		<h1 class='brand'>" + pro.getGru_pro() + "</h1>"
                    + "		<ul>"
                    + "             <li>"
                    + "                 <form name='formulario' method='post' action='Dregistrar_alumnos.jsp?id="+id+"'>"
                    + "                     <input type='submit' value='Agregar'/>"
                    + "</li>"
                            + "<li><a href='Dmenu_grupos'>Regresar</a></li>"
                    + "		</ul>"
                    + "	</nav>"
                    + "	<section>"
                    + "		<table border='1'>"
                            + "<th>APELLIDO PATERNO</th>"
                            + "<th>APELLIDO MATERNO</th>"
                            + "<th>NOMBRE</th>"
                            + "<th>TUTORES</th>");

            for(Alumno alu: lista){
                int id_tut = TutorAlumnoDatos.getIdTut(alu.getId_alu());
                Tutor tut = TutorDatos.getTutorById(id_tut);
            
            out.println("		<tr>"
                    + "				<td>"+alu.getApp_alu()+"</td>"
                    + "				<td>"+alu.getApm_alu()+"</td>"
                    + "				<td>"+alu.getNom_alu()+"</td>"
                    + "				<td>"+tut.getApp_tut()+ " " + tut.getApm_tut() + " " + tut.getNom_tut() + "</td>"
                    + "			</tr>");

            }
            
            out.println("	</table>"
                    + "	</section>"
                    + "</body>"
                    + "</html>");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
