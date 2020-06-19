package clases;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EditarProfesor extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>"
                    + "<meta charset='utf-8'>"
                    + "<title>Editar profesores</title>"
                    + "<link rel='stylesheet' type='text/css' href='css/navbar_s.css'>"
                    + "<script type=\"text/javascript\" src=\"js/funciones.js\"></script>");          
            out.println("</head>");
            out.println("<body>");
            out.println("<nav id='navbar'>"
                    + "<h1 class='brand'>(gru_pro)</h1>"
                    + "</nav>"
                    + "<section>"
                    + "<div>");
            
            String eseid;
            eseid = request.getParameter("id");
            int id = Integer.parseInt(eseid);
            
            Profesor pro = ProfesorDatos.getProfesorById(id);
            
            out.println("<form name='formulario' method='post' action='EditarProfesor2?id="+pro.getId_pro()+"'>"
                    + "<h2>Nombre:</h2>"
                    + " <input type='text' name='nom2' value='"+pro.getNom_pro()+"' size='35' required maxlength='30' pattern='[ A-Za-z]+'>"
                    + "<h2>Apellido paterno:</h2>"
                    + "<input type='text' name='app2' value='"+pro.getApp_pro()+"' size='35' required maxlength='30' pattern='[ A-Za-z]+'>"
                    + "<h2>Apellido materno:</h2>"
                    + "<input type='text' name='apm2' value='"+pro.getApm_pro()+"' size='35' required maxlength='30' pattern='[ A-Za-z]+'>"
                    + "<h2>Grupo:</h2>"
                    + "<input type='text' name='gru2' value='"+pro.getGru_pro()+"' size='9' required maxlength='2' pattern='([1-6]{1}[A-Z]{1})' onkeyup='mayus(this);'>"
                    + "<br><br>"
                    + "<input type='submit' name='Registrar' value='cambiar' id='btn'>"
                    + "<a href='Dmenu_grupos' id='btn'>Cancelar</a>"
                    + "</form>"
                    + "</div>"
                    + "</section>");
            out.println("</body>");
            out.println("</html>");
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}