package clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TutorAlumnoDatos {
    
    public static int Guardar(int id_tut, int id_alu){
        int estatus = 0;

        try {
            Connection con = Conexion.getConecction();

            String sql = "INSERT INTO TutoresAlumnos(id_tut, id_alu)"
                    + "VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id_tut);
            ps.setInt(2, id_alu);
            
            estatus = ps.executeUpdate();
            System.out.println(estatus);
            con.close();
            
            con = Conexion.getConecction();

            sql = "INSERT INTO TutoresAlumnos(id_tut, id_alu)"
                    + "VALUES (?, ?)";

            ps = con.prepareStatement(sql);
            ps.setInt(1, id_tut);
            ps.setInt(2, id_alu);
            
            estatus = ps.executeUpdate();
            System.out.println(estatus);
            con.close();
            
            System.out.println("Se conecto a la base de datos TutorAlumnoDatos-Guardar");

        } catch (Exception e) {
            System.out.println("No se conecto a la base de datos TutorAlumnoDatos-guardar");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return estatus;

    } 
    
    public static int getIdTut(int id){
        
        TutorAlumno TA = new TutorAlumno();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT id_tut FROM TutoresAlumnos WHERE id_alu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                TA.setId_tut(rs.getInt(1));
  
                con.close();
            }
            System.out.println("Se conecto correctamente ProfesorDatos-getUsuarioById");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getUsuarioById");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return TA.getId_tut();     
    }
    
}
