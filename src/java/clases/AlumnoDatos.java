package clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDatos {
    
    public static int Guardar(Alumno alu, int id_tut, int id_pro){
        int estatus = 0;
        System.out.println("valor del id: " + id_pro);

        try {
            Connection con = Conexion.getConecction();

            String sql = "INSERT INTO CAlumnos(id_pro, id_tut_1, nom_alu, app_alu, apm_alu, sal_alu)"
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id_pro);
            ps.setInt(2, id_tut);
            ps.setString(3, alu.getNom_alu());
            ps.setString(4, alu.getApp_alu());
            ps.setString(5, alu.getApm_alu());
            ps.setBoolean(6, false);
            
            estatus = ps.executeUpdate();
            System.out.println(estatus);
            con.close();
            
            con = Conexion.getConecction();

            System.out.println("Se conecto a la base de datos alumnoDatos-Guardar");

        } catch (Exception e) {
            System.out.println("No se conecto a la base de datos alumnoDatos-guardar");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return estatus;

    }    
    
    public static Alumno getAlumnoByNAA(String nom, String app, String apm){
        
        Alumno alu = new Alumno();
        System.out.println(nom + app + apm);
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM CAlumnos WHERE "
                    + "nom_alu LIKE ? AND "
                    + "app_alu LIKE ? AND "
                    + "apm_alu LIKE ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nom);
            ps.setString(2, app);
            ps.setString(3, apm);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                alu.setId_alu(rs.getInt(1));   
                alu.setId_pro(rs.getInt(2));   
                alu.setId_tut_1(rs.getInt(3)); 
                alu.setId_tut_2(rs.getInt(4)); 
                alu.setId_tut_3(rs.getInt(5));
                alu.setNom_alu(rs.getString(6));
                alu.setApp_alu(rs.getString(7));
                alu.setApm_alu(rs.getString(8));
                alu.setSal_alu(rs.getBoolean(9));
                con.close();
            }
            System.out.println("Se conecto correctamente AlumnoDatosDatos-getAlumnoByNAA");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: AlumnoDatosDatos-getAlumnoByAA");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return alu;     
    }
    
    public static Alumno getAlumnoById(int id){
        
        Alumno alu = new Alumno();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM CAlumnos WHERE "
                    + "id_alu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                alu.setId_alu(rs.getInt(1));   
                alu.setId_pro(rs.getInt(2));   
                alu.setId_tut_1(rs.getInt(3)); 
                alu.setId_tut_2(rs.getInt(4)); 
                alu.setId_tut_3(rs.getInt(5));
                alu.setNom_alu(rs.getString(6));
                alu.setApp_alu(rs.getString(7));
                alu.setApm_alu(rs.getString(8));
                alu.setSal_alu(rs.getBoolean(9));
                con.close();
            }
            System.out.println("Se conecto correctamente AlumnoDatosDatos-getAlumnoById");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: AlumnoDatosDatos-getAlumnoById");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return alu;     
    }
    
    public static List<Alumno> getAllAlumnos(int id){
        List<Alumno> lista =  new ArrayList<Alumno>();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM CAlumnos WHERE id_pro = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Alumno alu = new Alumno();
                alu.setId_alu(rs.getInt(1));   
                alu.setId_pro(rs.getInt(2));   
                alu.setId_tut_1(rs.getInt(3)); 
                alu.setId_tut_2(rs.getInt(4)); 
                alu.setId_tut_3(rs.getInt(5));
                alu.setNom_alu(rs.getString(6));
                alu.setApp_alu(rs.getString(7));
                alu.setApm_alu(rs.getString(8));
                alu.setSal_alu(rs.getBoolean(9));
                
                lista.add(alu);
            }
            
            con.close();
            System.out.println("Se conecto a la base de datos ProfesorDatos-GetAllProfesores");
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getAllProfesores");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return lista;
    } 
    
     public static List<Alumno> getAllHijos(int id){
        List<Alumno> lista =  new ArrayList<Alumno>();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM CAlumnos WHERE id_tut_1 = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Alumno alu = new Alumno();
                alu.setId_alu(rs.getInt(1));   
                alu.setId_pro(rs.getInt(2));   
                alu.setId_tut_1(rs.getInt(3)); 
                alu.setId_tut_2(rs.getInt(4)); 
                alu.setId_tut_3(rs.getInt(5));
                alu.setNom_alu(rs.getString(6));
                alu.setApp_alu(rs.getString(7));
                alu.setApm_alu(rs.getString(8));
                alu.setSal_alu(rs.getBoolean(9));
                
                lista.add(alu);
            }
            
            con.close();
            System.out.println("Se conecto a la base de datos ProfesorDatos-GetAllhijos");
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getAllhijos");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return lista;
    } 
 
    public static int Salida(int id){
        int estatus = 0;
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "UPDATE CAlumnos SET sal_alu = false "
                    + "WHERE id_alu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            estatus = ps.executeUpdate();
            con.close();
            
            System.out.println("Se conecto a la base de datos: AlumnoDatos-Salida");
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: AlumnoDatos-Salida");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return estatus;
        
    }
    
    public static int Solicitud(int id){
        int estatus = 0;
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "UPDATE CAlumnos SET sal_alu = true "
                    + "WHERE id_alu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            estatus = ps.executeUpdate();
            con.close();
            
            System.out.println("Se conecto a la base de datos: AlumnoDatos-Salida");
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: AlumnoDatos-Salida");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return estatus;
        
    }
    
}
