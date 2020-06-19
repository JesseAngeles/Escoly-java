package clases;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SGuardarProfesor extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            String nom, app, apm, gru, ce;
            nom = request.getParameter("nom");
            app = request.getParameter("app");
            apm = request.getParameter("apm");
            gru = request.getParameter("gru");
            ce = request.getParameter("ce");

            out.println(nom + app + apm + gru + ce);
            out.println("<br>");

            Contraseña contraseña = new Contraseña();
            String con = contraseña.generadorContraseñas();

            Usuario usu = new Usuario();
            usu.setCe_usu(ce);
            usu.setCon_usu(con);
            usu.setNiv_usu(2);

            Profesor pro = new Profesor();
            pro.setNom_pro(nom);
            pro.setApp_pro(app);
            pro.setApm_pro(apm);
            pro.setGru_pro(gru);

            out.println(pro.getNom_pro() + " "
                    + pro.getApp_pro() + " "
                    + pro.getApm_pro() + " "
                    + pro.getGru_pro() + " "
                    + usu.getCe_usu() + " "
                    + usu.getCon_usu() + " "
                    + usu.getNiv_usu());

            int estado = UsuarioDatos.Guardar(usu);
            Usuario usuOK = UsuarioDatos.getUsuarioByCe(usu.getCe_usu());
            int id_usuOK = usuOK.getId_usu();

            if (estado > 0) {
                estado = ProfesorDatos.Guardar(pro, id_usuOK);
                if (estado > 0) {
                    Email email = new Email();

                    String de = "Escoly.Rediax@gmail.com";
                    String clave = "EscolyRediaxProgramacion";
                    String para = ce;
                    String mensaje = "Su contraseña es: " + con;
                    String asunto = "Contraseña para Escoly";

                    boolean resultado = email.enviarCorreo(de, clave, para, mensaje, asunto);

                    if (resultado) {
                        response.sendRedirect("Dmenu_grupos");
                        System.out.println("Bien");
                    } else {
                        System.out.println("Mal");
                    }
                } else {
                    out.println("<h1>No se pudo realizar la operacion</h1>");
                    out.println("<h1>O No existe</h1>");
                    out.println("<h1>O Algo salio mal</h1>");
                }
            } else {
                out.println("<h1>No se pudo realizar la operacion</h1>");
                out.println("<h1>O No existe</h1>");
                out.println("<h1>O Algo salio mal</h1>");
            }
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
