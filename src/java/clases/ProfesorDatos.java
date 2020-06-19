package clases;

import java.util.*;
import java.sql.*;

public class ProfesorDatos {

    public static int Guardar(Profesor pro, int id) {
        int estatus = 0;
        System.out.println("valor del id: " + id);

        try {
            Connection con = Conexion.getConecction();

            String sql = "INSERT INTO MProfesores(id_usu,ccf_dir, nom_pro, app_pro, apm_pro, gru_pro)"
                    + "VALUES (?, '0123456789', ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, pro.getNom_pro());
            ps.setString(3, pro.getApp_pro());
            ps.setString(4, pro.getApm_pro());
            ps.setString(5, pro.getGru_pro());
            estatus = ps.executeUpdate();
            System.out.println(estatus);
            con.close();
            System.out.println("Se conecto a la base de datos ProfesorDatos-Guardar");

        } catch (Exception e) {
            System.out.println("No se conecto a la base de datos ProfesorDatos-guardar");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return estatus;

    }
    
    public static int Actualizar(Profesor pro){
        int estatus = 0;
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "UPDATE MProfesores SET nom_pro = ?, "
                    + "app_pro = ?, "
                    + "apm_pro = ?,"
                    + "gru_pro = ? "
                    + "WHERE id_pro = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, pro.getNom_pro());
            ps.setString(2, pro.getApp_pro());
            ps.setString(3, pro.getApm_pro());
            ps.setString(4, pro.getGru_pro());
            
            ps.setInt(5, pro.getId_pro());
            estatus = ps.executeUpdate();
            con.close();
            
            System.out.println("Se conecto a la base de datos: ProfesorDatos-Actualizar");
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-Actualizar");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return estatus;
        
    }

    public static Profesor getProfesorById(int id){
        
        Profesor pro = new Profesor();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MProfesores WHERE id_pro = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pro.setId_pro(rs.getInt(1));
                pro.setId_usu(rs.getInt(2));
                pro.setCcf_dir(rs.getString(3));
                pro.setNom_pro(rs.getString(4));
                pro.setApp_pro(rs.getString(5));
                pro.setApm_pro(rs.getString(6));
                pro.setGru_pro(rs.getString(7));
                
                
                con.close();
            }
            System.out.println("Se conecto correctamente ProfesorDatos-getUsuarioById");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getUsuarioById");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return pro;     
    }
    
    public static Profesor getProfesorByIdUsu(int id){
        
        Profesor pro = new Profesor();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MProfesores WHERE id_usu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pro.setId_pro(rs.getInt(1));
                pro.setId_usu(rs.getInt(2));
                pro.setCcf_dir(rs.getString(3));
                pro.setNom_pro(rs.getString(4));
                pro.setApp_pro(rs.getString(5));
                pro.setApm_pro(rs.getString(6));
                pro.setGru_pro(rs.getString(7));
                
                
                con.close();
            }
            System.out.println("Se conecto correctamente ProfesorDatos-getUsuarioByIdUsu");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: ProfesorDatos-getUsuarioByIdUsu");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return pro;     
    }
    
    public static List<Profesor> getAllProfesores(){
        List<Profesor> lista =  new ArrayList<Profesor>();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MProfesores WHERE ccf_dir = 0123456789";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Profesor pro = new Profesor();
                pro.setId_pro(rs.getInt(1));
                pro.setId_usu(rs.getInt(2));
                pro.setCcf_dir(rs.getString(3));
                pro.setNom_pro(rs.getString(4));
                pro.setApp_pro(rs.getString(5));
                pro.setApm_pro(rs.getString(6));
                pro.setGru_pro(rs.getString(7));
                
                lista.add(pro);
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
}
