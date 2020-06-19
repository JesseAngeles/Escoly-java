package clases;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SSolicitarSalida extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            String eseid = request.getParameter("id");
            int id = Integer.parseInt(eseid);
            
            int said = AlumnoDatos.Solicitud(id);
            
            Alumno alu = AlumnoDatos.getAlumnoById(id);
            Profesor pro = ProfesorDatos.getProfesorById(alu.getId_pro());
            Usuario usu = UsuarioDatos.getUsuarioById(pro.getId_usu());
            
            request.setAttribute("user", usu);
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
    }// </editor-fold>

}
