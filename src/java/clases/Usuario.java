package clases;

import java.sql.*;
import java.sql.PreparedStatement;

public class Usuario {
    
    private int id_usu;
    private String ce_usu;
    private String con_usu;
    private int niv_usu;

    public Usuario() {
    }

    /*-----
    METODOS
    -----*/
    
    public Usuario verificarUsuario(String ce, String con){
        
        Usuario usu = new Usuario();
        
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            cn = Conexion.getConecction();
            String sql = "SELECT * FROM MUsuarios WHERE ce_usu = ? AND con_usu = ?";
            
            ps = cn.prepareStatement(sql);
            ps.setString(1, ce);
            ps.setString(2, con);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
                usu = new Usuario();
                usu.setId_usu(rs.getInt("id_usu"));
                usu.setCe_usu(rs.getString("ce_usu"));
                usu.setCon_usu(rs.getString("con_usu"));
                usu.setNiv_usu(rs.getInt("niv_usu"));
                
                break;
            }
            
        } catch (SQLException e) {
            System.out.println("Error en el SQL Usuario-verificarUsuario");
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
            usu = null;
        } finally{
            try {
                rs.close();
                ps.close();
                cn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return usu;
    }
    
    public Usuario(int id_usu, String ce_usu, String con_usu, int niv_usu) {
        this.id_usu = id_usu;
        this.ce_usu = ce_usu;
        this.con_usu = con_usu;
        this.niv_usu = niv_usu;
    }

    /*----------------
    SETTERS && GETTERS
    ----------------*/
    
    public int getId_usu() {
        return id_usu;
    }

    public void setId_usu(int id_usu) {
        this.id_usu = id_usu;
    }

    public String getCe_usu() {
        return ce_usu;
    }

    public void setCe_usu(String ce_usu) {
        this.ce_usu = ce_usu;
    }

    public String getCon_usu() {
        return con_usu;
    }

    public void setCon_usu(String con_usu) {
        this.con_usu = con_usu;
    }

    public int getNiv_usu() {
        return niv_usu;
    }

    public void setNiv_usu(int niv_usu) {
        this.niv_usu = niv_usu;
    }
    
    
}
