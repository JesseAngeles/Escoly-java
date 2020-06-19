package clases;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SPermitirSalida extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            String eseid = request.getParameter("id");
            out.println(eseid);
            int id = Integer.parseInt(eseid);
            
            int said = AlumnoDatos.Salida(id);
            out.println(said);
            
            Alumno alu = AlumnoDatos.getAlumnoById(id);
            System.out.println("id alu: " + alu.getId_alu());
            System.out.println("id alu: " + alu.getId_pro());
            Tutor tut = TutorDatos.getTutorById(alu.getId_pro());
            Usuario usu = UsuarioDatos.getUsuarioById(tut.getId_usu());
            
            request.setAttribute("usu", usu);
            request.getRequestDispatcher("SVerificarUsuario").forward(request, response);
            
           
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
