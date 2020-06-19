package clases;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EditarProfesor2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            String eseid, nom, app, apm, gru;
            eseid = request.getParameter("id");
            int id = Integer.parseInt(eseid);
            nom = request.getParameter("nom2");
            app = request.getParameter("app2");
            apm = request.getParameter("apm2");
            gru = request.getParameter("gru2");
            
            Profesor pro = new Profesor();
            pro.setId_pro(id);
            pro.setNom_pro(nom);
            pro.setApp_pro(app);
            pro.setApm_pro(apm);
            pro.setGru_pro(gru);
            System.out.println(pro.getGru_pro());
            
            int estado = ProfesorDatos.Actualizar(pro);
            out.println(estado);
            
            if (estado > 0) {
                response.sendRedirect("Dmenu_grupos");
            } else {
                out.println("what are you doing here Fred?");
            }
            
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
