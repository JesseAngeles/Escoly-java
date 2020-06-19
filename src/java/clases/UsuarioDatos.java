package clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDatos {
    
    public static int Guardar(Usuario usu) {
        int estatus = 0;

        try {
            Connection con = Conexion.getConecction();
            
            String sql = "INSERT INTO MUsuarios(ce_usu, con_usu, niv_usu)"
                    + "VALUES (?, ?, ?)";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usu.getCe_usu());
            ps.setString(2, usu.getCon_usu());
            ps.setInt(3, usu.getNiv_usu());
            
            System.out.println(usu.getCe_usu() + usu.getCon_usu() + usu.getNiv_usu());
            
            estatus = ps.executeUpdate();
            con.close();
            System.out.println("Se conecto a la base de datos ProfesorDatos-Guardar");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la base de datos ProfesorDatos-guardar");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return estatus;
    }
    
    public static Usuario getUsuarioByCe(String ce){
        
        Usuario usu = new Usuario();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MUsuarios WHERE ce_usu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ce);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                usu.setId_usu(rs.getInt(1));
                usu.setCe_usu(rs.getString(2));
                usu.setCon_usu(rs.getString(3));
                usu.setNiv_usu(rs.getInt(4));
                
                con.close();
            }
            System.out.println("Se conecto correctamente UsuarioDatos-getUsuarioByCe");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: UsuarioDatos-getUsuarioByCe");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return usu;
        
    }
    
    public static Usuario getUsuarioById(int id){
        
        Usuario usu = new Usuario();
        
        try {
            Connection con = Conexion.getConecction();
            String sql = "SELECT * FROM MUsuarios WHERE id_usu = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                usu.setId_usu(rs.getInt(1));
                usu.setCe_usu(rs.getString(2));
                usu.setCon_usu(rs.getString(3));
                usu.setNiv_usu(rs.getInt(4));
                
                con.close();
            }
            System.out.println("Se conecto correctamente UsuarioDatos-getUsuarioById");
            
        } catch (Exception e) {
            System.out.println("No se conecto a la tabla: UsuarioDatos-getUsuarioById");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        
        return usu;
        
    }

    
}
