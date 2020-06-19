package clases;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SGuardarAlumno extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            String eseid, nom_alu, app_alu, apm_alu, nom_tut, app_tut, apm_tut, ce;
            eseid = request.getParameter("id");
            int id = Integer.parseInt(eseid);
            System.out.println("el id es: " + eseid + "/" + id);
            nom_alu = request.getParameter("nom_alu");
            app_alu = request.getParameter("app_alu");
            apm_alu = request.getParameter("apm_alu");
            nom_tut = request.getParameter("nom_tut");
            app_tut = request.getParameter("app_tut");
            apm_tut = request.getParameter("apm_tut");
            ce = request.getParameter("ce_usu");
            out.println(id + nom_alu + app_alu + apm_alu + nom_tut + app_tut + apm_tut + ce);

            Contraseña contraseña = new Contraseña();
            String con = contraseña.generadorContraseñas();

            Profesor pro = ProfesorDatos.getProfesorById(id);

            Usuario usu = new Usuario();
            usu.setCe_usu(ce);
            usu.setCon_usu(con);
            usu.setNiv_usu(3);

            Tutor tut = new Tutor();
            tut.setNom_tut(nom_tut);
            tut.setApp_tut(app_tut);
            tut.setApm_tut(apm_tut);

            Alumno alu = new Alumno();
            alu.setNom_alu(nom_alu);
            alu.setApp_alu(app_alu);
            alu.setApm_alu(apm_alu);

            int estado = UsuarioDatos.Guardar(usu);

            Usuario usuOK = UsuarioDatos.getUsuarioByCe(usu.getCe_usu());
            int id_usuOK = usuOK.getId_usu();

            if (estado > 0) {
                estado = TutorDatos.Guardar(tut, id_usuOK);

                Tutor TutorOK = TutorDatos.getTutorById_usu(id_usuOK);
                int id_tutOK = TutorOK.getId_tut();

                if (estado > 0) {
                    estado = AlumnoDatos.Guardar(alu, id_tutOK, id);
                    Alumno AlumnoOK = AlumnoDatos.getAlumnoByNAA(nom_alu, app_alu, apm_alu);
                    int id_AluOK = AlumnoOK.getId_alu();
                    estado = TutorAlumnoDatos.Guardar(id_tutOK, id_AluOK);
                    Email email = new Email();

                    String de = "Escoly.Rediax@gmail.com";
                    String clave = "EscolyRediaxProgramacion";
                    String para = ce;
                    String mensaje = "Su contraseña es: " + con;
                    String asunto = "Contraseña para Escoly";

                    boolean resultado = email.enviarCorreo(de, clave, para, mensaje, asunto);

                    if (resultado) {
                        response.sendRedirect("Dlistado_alumnos?id=" + id + "");
                        System.out.println("Bien");
                    } else {
                        System.out.println("Mal");
                    }
                }
            } else {
                out.println("<h1>No se pudo realizar la operacion: Usuario</h1>");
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
