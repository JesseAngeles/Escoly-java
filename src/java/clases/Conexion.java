package clases;

import java.util.*;
import java.sql.*;

public class Conexion {
   
    public static Connection getConecction(){
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/Escoly";
            String user = "root";
            String password = "n0m3l0";
            
            return DriverManager.getConnection(url, user, password);
            
        } catch (SQLException e) {
            System.out.println("Error en la conexion Conexion-getConnection-SQL");
            System.out.println(e.getMessage());
            System.out.println(e.getSQLState());
            System.out.println(e.getStackTrace());
        } catch(Exception e){
            System.out.println("No se conecto bien la BD Conexion_getConnection");
            System.out.println(e.getStackTrace());
        }
        return null;
    }
    
}
