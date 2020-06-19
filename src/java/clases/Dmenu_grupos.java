package clases;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Dmenu_grupos extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>"
                    + "<meta charset='utf-8'>");
            out.println("<title>Menu Grupos</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/navbar_s.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<nav id='navbar'>"
                    + "<h1 class='brand'>escuela</h1>"
                    + "<ul>"
                    + "<li><a href='Dregistrar_profesores.jsp'>Añadir</a></li>"
                    + "<li><a href='index.jsp'>Cerrar Sesión</a></li>"
                    + "</ul>"
                    + "</nav>"
                    + "<section>");

            List<Profesor> lista = ProfesorDatos.getAllProfesores();
            for (Profesor pro: lista){
                System.out.println(pro.getGru_pro());
            
            out.println("<div class='container'>"     
                    + "<div id='header'>"
                    + ""+pro.getGru_pro()+""
                    + "</div>"
                    + "<div id='section'>"
                    + "" +pro.getNom_pro()+ " " + pro.getApp_pro()+ " " + pro.getApm_pro() + ""
                    + "</div>"
                    + "<div id='footer'>"
                    + "<a href='EditarProfesor?id="+pro.getId_pro()+"' id='btn'>EDITAR PROFESOR</a>"
                    + "<a href='Dlistado_alumnos?id="+pro.getId_pro()+"' id='btn'>EDITAR GRUPO</a>"
                    + "</div>"
                    + "</div>");
            
            }
            
            out.println("</section>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
