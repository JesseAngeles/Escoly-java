package clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TutorDatos {
    
    public static int Guardar(Tutor tut, int id){
        int estatus = 0;
        System.out.println("valor del id: " + id);

        try {
            Connection con = Conexion.getConecction();

            String sql = "INSERT INTO MTutores(id_usu, nom_tut, app_tut, apm_tut)"
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, tut.getNom_tut());
            ps.setString(3, tut.getApp_tut());
            ps.setString(4, tut.getApm_tut());
            estatus = ps.executeUpdate();
            System.out.println(estatus);
            con.close();
            System.out.println("Se conecto a la base de datos TutorDatos-Guardar");

        } catch (Exception e) {
            System.out.println("No se conecto a la base de datos TutorDatos-guardar");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return estatus;

    }
    
    public static Tutor getTutorById_usu(int id_usu){
        
        Tutor tut = new Tutor();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MTutores WHERE id_usu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id_usu);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                tut.setId_tut(rs.getInt(1));
                tut.setId_usu(rs.getInt(2));
                tut.setNom_tut(rs.getString(3));
                tut.setApp_tut(rs.getString(4));
                tut.setApm_tut(rs.getString(5));
                
                
                con.close();
            }
            System.out.println("Se conecto correctamente ProfesorDatos-getUsuarioById");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getUsuarioById");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return tut;     
    }
    
    
    public static Tutor getTutorById(int id){
        
        Tutor tut = new Tutor();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MTutores WHERE id_tut = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                tut.setId_tut(rs.getInt(1));
                tut.setId_usu(rs.getInt(2));
                tut.setNom_tut(rs.getString(3));
                tut.setApp_tut(rs.getString(4));
                tut.setApm_tut(rs.getString(5));
                
                
                con.close();
            }
            System.out.println("Se conecto correctamente ProfesorDatos-getUsuarioById");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getUsuarioById");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return tut;     
    }
    
}
