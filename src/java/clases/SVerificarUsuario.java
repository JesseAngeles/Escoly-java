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

public class SVerificarUsuario extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            String ce, con;
            
            ce = request.getParameter("ce");
            con = request.getParameter("con");
           
            Usuario usu2 = new Usuario();
            usu2 = (Usuario) request.getAttribute("usu");
            if (usu2 != null) {
                System.out.println("no es nulo" + usu2.getCe_usu() + "++++++++++++");
                Profesor pro = ProfesorDatos.getProfesorByIdUsu(usu2.getId_usu());
                List<Alumno> alumnos = new ArrayList<>();
                alumnos = AlumnoDatos.getAllAlumnos(pro.getId_pro());

                request.setAttribute("alumno", alumnos);
                request.getRequestDispatcher("Psolicitudes.jsp").forward(request, response);
            }
            
            Usuario usu3 = new Usuario();
            usu3 = (Usuario) request.getAttribute("user");
            if (usu3 != null) {
                System.out.println("no es nulo " + usu3.getCe_usu() + "----------------");
                System.out.println(usu3.getId_usu());
                Tutor tut = TutorDatos.getTutorById_usu(usu3.getId_usu());
                List <Alumno> hijos = new ArrayList<>();
                hijos = AlumnoDatos.getAllHijos(tut.getId_tut());
                request.setAttribute("alu", hijos);
                request.getRequestDispatcher("Tsalidas.jsp").forward(request, response);
            }
            
            Usuario usu = new Usuario();
            usu = usu.verificarUsuario(ce, con);
            if (usu != null) {
                HttpSession sesion = request.getSession(true);
                sesion.setAttribute("usuario", usu);
                
                HttpSession sesionOK = request.getSession();
                sesionOK.setAttribute("usuario", ce);
                System.out.println(usu.getId_usu());
                
                switch(usu.getNiv_usu()){
                    case 1:
                        response.sendRedirect("Dmenu_grupos");
                        break;
                    case 2:
                        Profesor pro = ProfesorDatos.getProfesorByIdUsu(usu.getId_usu());
                        List<Alumno> alumnos = new ArrayList<>();
                        alumnos = AlumnoDatos.getAllAlumnos(pro.getId_pro());
                        for (int i = 0; i < alumnos.size(); i++) {
                            System.out.println(alumnos.get(i).getId_alu());
                        }
                        request.setAttribute("alumno", alumnos);
                        request.getRequestDispatcher("Psolicitudes.jsp").forward(request, response);
                        break;
                    case 3:
                        Tutor tut = TutorDatos.getTutorById_usu(usu.getId_usu());
                        List <Alumno> hijos = new ArrayList<>();
                        hijos = AlumnoDatos.getAllHijos(tut.getId_tut());
                        System.out.println(tut.getNom_tut());
                        request.setAttribute("alu", hijos);
                        request.getRequestDispatcher("Tsalidas.jsp").forward(request, response);
                        break;
                    default:
                        response.sendRedirect("login.jsp");
                        break;
                }
            } else {
                response.sendRedirect("error.jsp");
            }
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
